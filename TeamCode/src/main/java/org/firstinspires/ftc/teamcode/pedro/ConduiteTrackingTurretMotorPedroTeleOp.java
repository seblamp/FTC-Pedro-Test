package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class ConduiteTrackingTurretMotorPedroTeleOp extends OpMode {

    ConduitePedro drive = new ConduitePedro();
    TourelleTrackingMotor tourelle = new TourelleTrackingMotor();
    double forward, strafe, rotate;
    boolean fieldOriented = false;
    boolean holdActivated = false;
    boolean blueAlliance = true;
    boolean trackingActivated = false;
    boolean playerSide = true;
    double hiveHeading;
    double turretTarget;

    @Override
    public void init() {
        drive.init(hardwareMap);
        drive.allianceColor(blueAlliance);
        tourelle.init(hardwareMap);
    }


    @Override
    public void start() {
        drive.setPose(OpModeStorage.autonomousEndPose);
        drive.update();
    }

    @Override
    public void loop() {

        //Actualiser encodeur tourelle
        tourelle.updateTurretEncoder();

        // Contrôles de la base
        forward = gamepad1.right_trigger - gamepad1.left_trigger;
        strafe = -gamepad1.left_stick_x;
        rotate = -gamepad1.right_stick_x;

        // Holding activé ou désactivé
        if (gamepad1.aWasPressed()) {
            holdActivated = !holdActivated;
        }
        // Activer / désactiver le tracking
        if (gamepad1.xWasPressed()) {
            trackingActivated = !trackingActivated;

            if (trackingActivated && tourelle.isTurretHomed()) {
                tourelle.initializeTracking();
            } else {
                trackingActivated = false;
            }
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
        /*if (gamepad1.startWasPressed()) {
            drive.resetYaw();
        }*/
        // Réinitialisation complète du Pinpoint
        if (gamepad1.dpadDownWasPressed()) {
            drive.resetPinpoint();
        }
        // Mode de conduite
        if (fieldOriented) {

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

        //Calcul de l'angle du hive p/r robot
        hiveHeading = Math.toDegrees(drive.calculateHiveHeading(playerSide));

        // Calcul de l'angle da la tourelle p/r au robot
        turretTarget = hiveHeading - drive.getHeading();

        while (turretTarget > 180) {
            turretTarget -= 360;
        }
        while (turretTarget < -180) {
            turretTarget += 360;
        }

        //Tracking de la tourelle
        if (trackingActivated) {
            turretTarget = tourelle.getTrackingTarget(turretTarget);
            tourelle.goToAngle(turretTarget);
        }
        else {
            double turretPower = -gamepad2.right_stick_x *0.50;

            tourelle.setTourellePower(turretPower);
        }

        //Télémétrie
        telemetry.addData("Mode", fieldOriented ? "FIELD CENTRIC" : "ROBOT CENTRIC");
        telemetry.addData("Holding", holdActivated ? "ON" : "OFF");
        telemetry.addData("Alliance", blueAlliance ? "BLUE" : "RED");

        telemetry.addData("Position X/Y", "%.1f / %.1f", drive.getX(), drive.getY());
        telemetry.addData("Heading", "%.1f°", drive.getHeading());

        telemetry.addData("Tracking", trackingActivated ? "ON" : "OFF");
        telemetry.addData("Hive Target", playerSide ? "PLAYERS SIDE" : "AUDIENCE SIDE");
        telemetry.addData("Hive Heading", hiveHeading);
        telemetry.addData("Turret Homed", tourelle.isTurretHomed());
        telemetry.addData("Turret Angle", tourelle.getTurretAngle());

        telemetry.addData("Turret Power", tourelle.getTourellePower());
        telemetry.addData("Current (A)", tourelle.getTurretCurrentDraw());
        telemetry.addData("Velocity (deg/s)", tourelle.getTurretVelocity());

        if (trackingActivated) {
            telemetry.addData("Turret Target", "%.1f°", turretTarget);
            telemetry.addData("Turret Error", "%.1f°", tourelle.getTurretError(turretTarget));
        }

        telemetry.update();
        }
    }

