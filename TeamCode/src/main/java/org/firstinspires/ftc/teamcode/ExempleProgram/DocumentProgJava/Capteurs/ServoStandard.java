package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.Capteurs;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

// Sans servo, on peut quand même vérifier la consigne calculée.
public class ServoStandard {
    private Servo servo;
    private double consigne = 0.5;

    public void init(HardwareMap hwMap) {
        servo = hwMap.get(Servo.class, "servo");
        setServoPosition(0.5);
    }

    public void setServoPosition(double position) {
        consigne = position;
        if (servo != null) servo.setPosition(position);
    }

    public double getServoPosition() { return consigne; }
}
