package org.firstinspires.ftc.teamcode.ExempleProgram;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@Disabled
@TeleOp
public class MoteurPositionsOpMode extends OpMode {

MoteurPositions position = new MoteurPositions();
    @Override
    public void init() {

        position.init(hardwareMap);

    }

    @Override
    public void loop() {

        if(gamepad2.aWasPressed()) {
            position.changePosition();
        }
        telemetry.addData("Position", position.getmotorPositionPosition());
        telemetry.addData("Target", position.targetPosition());
        telemetry.update();

    }
}
