package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class TourelleTracking {

    private CRServo servoTourelle;
    private DcMotorEx encodeurTourelle;
    private DigitalChannel magneticSwitch;
    private boolean wasMagSwitchClosed;
    private boolean isTurretHome;
    private static final double ticks_per_rev = 8192.0;
    private static final double gearRatio = 2.23;
    private int previousTurretTicks;
    private int encoderZero = 0;
    private static final double kP = 0.04;
    private static final double maxTurretPower = 1.0;
    private static final double angleTolerance = 1.0;
    private static final double angleMinTurret = -135.0;
    private  static final double angleMaxTurret = 135.0;


    public void init(HardwareMap hwMap){
        encodeurTourelle = hwMap.get(DcMotorEx.class, "intake");

        servoTourelle = hwMap.get(CRServo.class,"turret");
        servoTourelle.setDirection(DcMotorSimple.Direction.FORWARD);
        servoTourelle.setPower(0.0);

        magneticSwitch =  hwMap.get(DigitalChannel.class, "turretSwitch");
        magneticSwitch.setMode(DigitalChannel.Mode.INPUT);

        isTurretHome = false;
        wasMagSwitchClosed = isMagSwitchClosed();
        previousTurretTicks = encodeurTourelle.getCurrentPosition();

    }

    public void setTourellePower(double power) {
        servoTourelle.setPower(power);
    }

    public double getTourellePower() {
        return servoTourelle.getPower();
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
