package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

public class TourelleTrackingMotor {

    private DcMotorEx tourelle;
    private DcMotorEx encodeurTourelle;
    private DigitalChannel magneticSwitch;
    private boolean wasMagSwitchClosed;
    private boolean isTurretHome;
    private static final double ticks_per_rev = 8192.0;    // À vérifier
    private static final double gearRatio = 2.25;           // Â vérifier
    private int previousTurretTicks;
    private int encoderZero = 0;
    private static final double kP = 0.04;                  // À calibrer
    private static final double maxTurretPower = 0.15;
    private static final double angleTolerance = 1.0;
    private static final double angleMinTurret = -100.0;     // À mesurer
    private  static final double angleMaxTurret = 100.0;    // À mesurer


    public void init(HardwareMap hwMap){
        encodeurTourelle = hwMap.get(DcMotorEx.class, "intake");  // Vérifier nom dans config

        tourelle = hwMap.get(DcMotorEx.class,"turret");         // Vérifier nom dans config
        tourelle.setDirection(DcMotorSimple.Direction.FORWARD);             // Vérifier sens avec test
        tourelle.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);              // Le code à son propre contrôlleur
        tourelle.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);     // Fait du sens pour une tourelle d'être en brake
        tourelle.setPower(0.0);

        magneticSwitch =  hwMap.get(DigitalChannel.class, "turretSwitch");   // Vérifier nom dans config
        magneticSwitch.setMode(DigitalChannel.Mode.INPUT);

        isTurretHome = false;
        wasMagSwitchClosed = isMagSwitchClosed();
        previousTurretTicks = encodeurTourelle.getCurrentPosition();

    }

    public void setTourellePower(double power) {

        if (power > maxTurretPower) {
            power = maxTurretPower;
        }
        else if (power < -maxTurretPower) {
            power = -maxTurretPower;
        }

        if (isTurretHomed()) {
            power = limitTurretRotation(power);
        }
        tourelle.setPower(power);
    }

    public double getTourellePower() {
        return tourelle.getPower();
    }

    public double getTurretCurrentDraw (){
        return tourelle.getCurrent(CurrentUnit.AMPS);
    }

    public double getTurretVelocity() {
        double ticksPerSecond = encodeurTourelle.getVelocity();

        return ticksPerSecond * 360.0 / (ticks_per_rev * gearRatio);
    }

    public boolean isMagSwitchClosed() {
        return !magneticSwitch.getState();
    }


    public void updateTurretEncoder() {

        boolean magnetDetected = isMagSwitchClosed();
        int currentTurretTicks = encodeurTourelle.getCurrentPosition();

        boolean rotationPositive = currentTurretTicks > previousTurretTicks;

        if (magnetDetected && !wasMagSwitchClosed && rotationPositive) {

            encoderZero = currentTurretTicks;
            isTurretHome = true;
        }
        wasMagSwitchClosed= magnetDetected;
        previousTurretTicks = currentTurretTicks;
    }
    public double limitTurretRotation (double power){
        double currentAngle = getTurretAngle();
        if (currentAngle >= angleMaxTurret && power > 0){
            return 0.0;
        }
        if (currentAngle <= angleMinTurret && power < 0){
            return 0.0;
        }
        return power;
    }

    public  void goToAngle (double turretTarget){
        if (!isTurretHomed()){
            setTourellePower(0.0);
            return;
        }
        double power = calculTurretPower(turretTarget);

        power = limitTurretRotation(power);

        setTourellePower(power);

    }

    public int getTurretTicks() {
        return encodeurTourelle.getCurrentPosition() - encoderZero;
    }
    public double getTurretAngle() {
        return getTurretTicks() * 360.0 / (ticks_per_rev * gearRatio);
    }
    public double getTurretError (double turretTarget){
        return turretTarget -getTurretAngle();
    }
    public boolean isTurretHomed() {
        return isTurretHome;
    }

    public double calculTurretPower (double turretTarget){
        double error = getTurretError(turretTarget);

        if (Math.abs(error)<= angleTolerance){
            return 0.0;
        }
        double power = error * kP;

        if (power > maxTurretPower) {
            power = maxTurretPower;
        }

        else if (power < -maxTurretPower) {
            power = -maxTurretPower;
        }
        return power;
    }

}
