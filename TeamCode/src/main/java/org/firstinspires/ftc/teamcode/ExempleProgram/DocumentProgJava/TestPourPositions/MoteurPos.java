package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.TestPourPositions;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class MoteurPos {
    // Noms du Driver Hub. Utiliser trois ports distincts en autonome.
    static final String MECANISME = "motor";
    static final String GAUCHE = "leftmotor";
    static final String DROITE = "rightmotor";
    private DcMotorEx motor;

    public void init(HardwareMap hwMap) {
        init(hwMap, MECANISME, DcMotorSimple.Direction.FORWARD);
    }

    // Surcharge pour réutiliser la même classe pour les deux roues.
    public void init(HardwareMap hwMap, String nom, DcMotorSimple.Direction sens) {
        motor = hwMap.get(DcMotorEx.class, nom);
        motor.setPower(0);
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        motor.setDirection(sens);
        motor.setTargetPositionTolerance(15);
    }

    public void setMotorPower(double power) {
        motor.setPower(power);
    }

    public void stopMotor() {
        if (motor != null) motor.setPower(0);
    }

    public double getMotorPower() {
        return motor.getPower();
    }

    // Pages 39 et 40. Réinitialiser une seule fois, à la position de référence.
    public void resetEncoder() {
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public int getMotorPosition() {
        return motor.getCurrentPosition();
    }

    public void setMotorPosition(int position, double power) {
        motor.setTargetPosition(position);
        motor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        motor.setPower(Math.abs(power));
    }

    public int getTargetPosition() {
        return motor.getTargetPosition();
    }

    public boolean isMotorBusy() {
        return motor.isBusy();
    }
}
