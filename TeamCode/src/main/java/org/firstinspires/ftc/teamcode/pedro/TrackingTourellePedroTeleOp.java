package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@Disabled
@TeleOp
public class TrackingTourellePedroTeleOp extends OpMode {

    ConduitePedro drive = new ConduitePedro();
    double forward, strafe, rotate;
    boolean fieldOriented = false;
    boolean holdActivated = false;
    boolean blueAlliance = true;
    boolean trackingActivated = false;
    boolean playerSide = true;

    @Override
    public void init() {
        drive.init(hardwareMap);
        drive.allianceColor(blueAlliance);
    }


    @Override
    public void start() {
        drive.setPose(OpModeStorage.autonomousEndPose);
        drive.update();
    }

    @Override
    public void loop() {

        // Contrôles de la base
        forward = gamepad1.right_trigger - gamepad1.left_trigger;
        strafe = -gamepad1.left_stick_x;
        rotate = -gamepad1.right_stick_x;

        // Holding activé ou désactivé
        if (gamepad1.aWasPressed()) {
            holdActivated = !holdActivated;
        }
        // Activer / désactiver le Tracking
        if (gamepad1.xWasPressed()) {
            trackingActivated = !trackingActivated;
        }
        // Alterner Players Side / Audience Side
        if (gamepad1.dpadUpWasPressed()) {
            playerSide = !playerSide;
        }
        // Alterner Robot et Field Centric
        if (gamepad1.yWasPressed()) {
            fieldOriented = !fieldOriented;
        }
        // Alterner entre l'alliance bleu ou rouge
        if (gamepad1.bWasPressed()) {
            blueAlliance = !blueAlliance;
            drive.allianceColor(blueAlliance);
        }
        // Reset heading à 0 degré
        if (gamepad1.startWasPressed()) {
            drive.resetYaw();
        }
        // Réinitialisation complète du Pinpoint
        if (gamepad1.backWasPressed()) {
            drive.resetPinpoint();
        }
        // Mode de conduite
        if (trackingActivated) {

            drive.driveTracking(forward, strafe,
                    fieldOriented, playerSide);

        } else if (fieldOriented) {

            if (holdActivated) {
                drive.driveFieldCentricHold(forward, strafe, rotate);
            } else {
                drive.driveFieldCentric(forward, strafe, rotate);
            }

        } else {

            if (holdActivated) {
                drive.driveHold(forward, strafe, rotate);
            } else {
                drive.drive(forward, strafe, rotate);
            }
        }
        drive.update();

        //Télémétrie
        telemetry.addData("Mode", fieldOriented ? "FIELD CENTRIC" : "ROBOT CENTRIC");
        telemetry.addData("Holding", holdActivated ? "ON" : "OFF");
        telemetry.addData("Alliance", blueAlliance ? "BLUE" : "RED");
        telemetry.addData("Tracking", trackingActivated ? "ON" : "OFF");
        telemetry.addData("Hive Target", playerSide ? "BLUE PLAYERS SIDE" : "BLUE AUDIENCE SIDE");
        if (trackingActivated) {
            telemetry.addData("Target Heading", drive.getTargetHeading());}

        telemetry.addData("Position X", drive.getX());
        telemetry.addData("Position Y", drive.getY());
        telemetry.addData("Heading deg", drive.getHeading());
        telemetry.addData("Heading rad", drive.getHeadingRadians());

        telemetry.update();
        }
    }

