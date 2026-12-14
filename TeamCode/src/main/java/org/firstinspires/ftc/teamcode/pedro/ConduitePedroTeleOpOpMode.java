package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

public class ConduitePedroTeleOpOpMode extends OpMode {

    ConduitePedro drive = new ConduitePedro();

    double forward, strafe, rotate;

    @Override
    public void init() {
        drive.init(hardwareMap);
    }

    @Override
    public void loop() {

        // Contrôles de la base
        forward = gamepad1.right_trigger - gamepad1.left_trigger;
        strafe = -gamepad1.left_stick_x;
        rotate = -gamepad1.right_stick_x;

        drive.drive(forward,strafe,rotate);
        drive.update();

        //Télémétrie
        telemetry.addData("Position X", drive.getX());
        telemetry.addData("Position Y", drive.getY());
        telemetry.addData("Heading deg", drive.getHeading());
        telemetry.addData("Heading rad", drive.getHeadingRadians());

        telemetry.update();
    }
}
