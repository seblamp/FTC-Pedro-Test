package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class ConduitePedroTeleOpOpMode extends OpMode {

    ConduitePedro drive = new ConduitePedro();
    double forward, strafe, rotate;
    boolean fieldOriented = false;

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

        // // Alterner robot et field centric
        if (fieldOriented) {
            drive.driveFieldCentric(forward, strafe, rotate);
        } else {
            drive.drive(forward, strafe, rotate);
        }
        drive.update();

        if (gamepad1.yWasPressed()) {
            fieldOriented = !fieldOriented;
        }

        // Reset heading à 0 degré
        if (gamepad1.startWasPressed()) {
            drive.resetYaw();
        }

        // Réinitialisation complète du pinpoint
        if (gamepad1.backWasPressed()) {
            drive.resetPinpoint();
        }


        //Télémétrie
        telemetry.addData("Mode", fieldOriented ? "FIELD CENTRIC" : "ROBOT CENTRIC");
        telemetry.addData("Position X", drive.getX());
        telemetry.addData("Position Y", drive.getY());
        telemetry.addData("Heading deg", drive.getHeading());
        telemetry.addData("Heading rad", drive.getHeadingRadians());

        telemetry.update();
    }
}
