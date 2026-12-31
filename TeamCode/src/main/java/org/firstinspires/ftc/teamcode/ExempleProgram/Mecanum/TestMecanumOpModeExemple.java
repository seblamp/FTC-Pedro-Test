package org.firstinspires.ftc.teamcode.ExempleProgram.Mecanum;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
@Disabled
@TeleOp //TeleOp, Autonomous ou Disabled

public class TestMecanumOpModeExemple extends OpMode {

    //Création de l'instance Mecanum drive à partir de notre classe TestMecanumDriveExemple
    TestMecanumDriveExemple drive = new TestMecanumDriveExemple();
    double forward, strafe, rotate; //Variables pour les contrôles
    boolean fieldOriented = true;     //Variables pour passer de Robot à Field Oriented

    @Override
    public void init() {
        drive.init(hardwareMap); //Initialisation du matériel
    }

    @Override
    public void loop() {

        //Attribution des contrôles
        //forward = gamepad1.left_stick_y;
        forward = (gamepad1.left_trigger - gamepad1.right_trigger);
        // enlever le commentaire et mettre devant l'autre forward pour changer les contrôles
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        //Boutons pour ralentir le robot
        if (gamepad1.left_bumper || gamepad1.right_bumper) {
            forward *= 0.4;
            strafe *= 0.7;
            rotate *=0.4;
        }

        // Bouton pour remettre l'angle du gyro à 0
        if (gamepad1.startWasPressed()) {
            drive.stopHoldingHeading();
            drive.resetYaw();
        }

        //Corrections pour ligne droite
        //Si le robot avance /recule ou si le robot strafe, la correction ligne droite active
        boolean drivingStraight = ((Math.abs(forward) > 0.05 && Math.abs(strafe) < 0.05) ||
            (Math.abs(strafe) > 0.05 && Math.abs(forward) < 0.05))
        && Math.abs(rotate) < 0.05;

        //Si le robot va droit et qu'il n'était pas en train d'appliquer une correction ligne droite
        if (drivingStraight && !drive.isHoldingHeading()) {
            drive.startHoldingHeading();                //Active la correction ligne droite
        }

        //Si le robot n'est pas en train de rouler droit et qu'il y avait une correction ligne droite active
        else if (!drivingStraight && drive.isHoldingHeading()) {
            drive.stopHoldingHeading();             // Arrête la correction ligne droite
        }

        //Si le robot roule droit, l’erreur du heading donne le rotate
        if (drive.isHoldingHeading()) {
            //rotate = -drive.headingCorrection();
            //enlever le signe négatif si le robot fait le contraire de ce qu'on veut
        }

        // Passage de Robot à Field Oriented
        if (gamepad1.backWasPressed()) {
            fieldOriented = !fieldOriented;
            // On switch le mode du robot (robot à field ou field à robot)
        }
        if (fieldOriented) {
            drive.driveFieldRelative(forward, strafe, rotate);
            // Méthode à utiliser si Field Oriented
        }
        else {

            drive.drive(forward, strafe, rotate);
            //Méthode à utiliser si robot Oriented
        }

        telemetry.addData("Mode", fieldOriented ? "FIELD ORIENTED" : "ROBOT ORIENTED");
        telemetry.addData("Heading", drive.BotHeading(AngleUnit.DEGREES));
        telemetry.addData("Correction active", drive.isHoldingHeading());
        telemetry.addData("Heading Error", drive.headingError());
        telemetry.addData("Correction", drive.headingCorrection());
        telemetry.update();

    }
}
