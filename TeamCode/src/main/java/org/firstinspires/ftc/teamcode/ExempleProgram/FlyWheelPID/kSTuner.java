package org.firstinspires.ftc.teamcode.ExempleProgram.FlyWheelPID;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@Disabled
@TeleOp
public class kSTuner extends OpMode {

    ShooterFlyWheelWithPID flyWheel = new ShooterFlyWheelWithPID();
    public double kS = 0.0;

    double[] increments = {0.000001, 0.00001, 0.0001, 0.001, 0.01 };
    int incrementsIdx = 4;

    @Override
    public void init() {
        flyWheel.init(hardwareMap);
    }

    @Override
    public void loop() {

        if(gamepad1.dpadRightWasPressed() && incrementsIdx <4){              //Up in increments
            incrementsIdx ++;
        } else if (gamepad1.dpadLeftWasPressed() && incrementsIdx > 0) {     //Down in increments
            incrementsIdx--;
        }

        double currentStep = increments[incrementsIdx];

        if(gamepad1.aWasPressed())  {kS += currentStep;}
        if(gamepad1.bWasPressed())  {kS -= currentStep;}

        flyWheel.setMotorPower(kS);

        telemetry.addData("Step", "%6f",currentStep);
        telemetry.addData("kS", "%.6f", kS);
        telemetry.addData("RPM", flyWheel.getRPM());
        telemetry.addData("Ticks per seconds", flyWheel.getTicksPerSec());

    }
}
