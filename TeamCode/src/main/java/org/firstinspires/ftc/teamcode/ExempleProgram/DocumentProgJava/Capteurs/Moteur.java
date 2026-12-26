package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.Capteurs;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Moteur {
    private DcMotorEx motor;

    public void init(HardwareMap hwMap) {
        motor = hwMap.get(DcMotorEx.class, "motor");
        motor.setPower(0);
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        motor.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public void setMotorPower(double power) { motor.setPower(power); }
    public double getMotorPower() { return motor.getPower(); }
    public void stopMotor() { if (motor != null) motor.setPower(0); }
    public int getMotorPosition() { return motor.getCurrentPosition(); }

    public void resetEncoder() {
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
}
