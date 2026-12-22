package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.PuissanceMoteur;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Moteur {
    // Adapter ces trois noms à la configuration du Driver Hub.
    static final String MECANISME = "motor";
    static final String GAUCHE = "leftmotor";
    static final String DROITE = "rightmotor";

    // Page 31
    private DcMotorEx motor;

    public void init(HardwareMap hwMap) {
        motor = hwMap.get(DcMotorEx.class, MECANISME);
        motor.setPower(0);
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        motor.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    // Page 32
    public void setMotorPower(double power) {
        motor.setPower(power);
    }

    public void stopMotor() {
        motor.setPower(0);
    }

    public double getMotorPower() {
        return motor.getPower();
    }

    // Diagnostic du banc d'essai
    public int getTicks() {
        return motor.getCurrentPosition();
    }

    public double getVitesse() {
        return motor.getVelocity();
    }
}

// Page 37. Classe de la base dans le même fichier pour limiter la copie à trois fichiers.
class BaseTankTest {
    private DcMotorEx leftMotor, rightMotor;

    public void init(HardwareMap hwMap) {
        leftMotor = hwMap.get(DcMotorEx.class, Moteur.GAUCHE);
        rightMotor = hwMap.get(DcMotorEx.class, Moteur.DROITE);
        if (leftMotor == rightMotor) throw new IllegalArgumentException("Ports gauche et droit identiques");
        setDrivePower(0, 0);
        leftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        leftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        rightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void setDrivePower(double leftPower, double rightPower) {
        leftMotor.setPower(leftPower);
        rightMotor.setPower(rightPower);
    }
}
