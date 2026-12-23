package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.TestServo;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

// Page 46
public class ServoStandard {
    private Servo servo;

    public void init(HardwareMap hwMap) {
        servo = hwMap.get(Servo.class, "servo_pos");
    }

    public void setServoPosition(double position) {
        servo.setPosition(position);
    }

    // Dernière consigne, même si le mouvement se poursuit.
    public double getServoPosition() {
        return servo.getPosition();
    }
}
