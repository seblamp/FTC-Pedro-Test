package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.TestServo;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

// Page 50
public class ServoContinu {
    private CRServo servo;

    public void init(HardwareMap hwMap) {
        servo = hwMap.get(CRServo.class, "servo_cont");
        servo.setDirection(DcMotorSimple.Direction.FORWARD);
        servo.setPower(0);
    }

    public void setServoPower(double power) {
        servo.setPower(power);
    }

    public void stopServo() {
        if (servo != null) servo.setPower(0);
    }

    public double getServoPower() {
        return servo.getPower();
    }
}
