package org.firstinspires.ftc.teamcode.TankDriveSL;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
@Disabled
@Autonomous
// LinearOpMode permet de faire des manœuvres dans l'ordre
public class TestTankDriveAutoOpModeSL extends LinearOpMode {
    // On crée un objet de notre classe TestTankDriveTrainSL
    TestTankDriveTrainSL drivetrain = new TestTankDriveTrainSL();

    @Override
    public void runOpMode() {
        // Méthode principale de l'autonome (remplace init et loop)
        drivetrain.init(hardwareMap); // On initialise les moteurs et le IMU

        drivetrain.resetDriveEncoders(); // On remet les encodeurs des moteurs à zéro
        telemetry.addLine("Robot is ready");
        telemetry.update();

        waitForStart();
        // Le programme attend qu'on appuie sur START sur le Driver Hub
        if(isStopRequested()){ // Si on appuie sur STOP, on sort du programme
            return;
        }

        // ------------------------- PARCOURS AUTONOME -------------------------
        // On peut changer les valeurs et faire du copier/coller pour modifier le trajet
        // Les commandes sont exécutées dans l'ordre, une manœuvre à la fois
        avancer(80,0.8);              // Avance 80 cm à 80 % de power
        pause(500);                 // pause de 500 millisecondes
        tournerDroite(90,0.5); // Tourne à droite 90 degrés à 50 % maximum de power
        pause(1000);                 // Pause de 1000 millisecondes
        reculer(60,0.7);             // Recule 60 cm à 70 % de power
    }

    // ------------------------- MÉTHODES POUR LES MOUVEMENTS -------------------------

    // Méthode pour avancer en cm
    public void avancer(double distance, double puissance){

        if(!opModeIsActive()) return; // Si l'autonome n'est plus actif, on quitte la méthode
        // Distance positive pour avancer
        drivetrain.driveDistance(Math.abs(distance),puissance);

        // Tant que les moteurs n'ont pas atteint leur cible
        while (opModeIsActive() && drivetrain.isDriveBusy()) {
            // On affiche la manœuvre et les informations des moteurs
            afficherTelemetrie("AVANCE");
            idle();         // On laisse du temps au système pour ses autres tâches
        }
    }

    // Méthode pour reculer en cm
    public void reculer(double distance, double puissance){
        if(!opModeIsActive()) return;
        // Distance négative pour reculer
        drivetrain.driveDistance(-Math.abs(distance),puissance);

        // On attend que les moteurs terminent leur déplacement
        while (opModeIsActive() && drivetrain.isDriveBusy()) {
            afficherTelemetrie("RECULE");
            idle();
        }
    }

    // Méthode pour tourner à droite en degrés
    public void tournerDroite(double angle, double puissance){
        if(!opModeIsActive()) return;
        drivetrain.turnDegrees(
            TestTankDriveTrainSL.TurnDirection.RIGHT, // On choisit la direction du virage
            angle,                   // Angle désiré en degrés
            puissance);                 // Puissance utilisée pour tourner
        // Tant que le virage n'est pas terminé
        while (opModeIsActive() && drivetrain.isTurning()){
            // On vérifie le heading et on ajuste la commande des moteurs
            drivetrain.updateTurn();
            afficherTelemetrie("TOURNE A DROITE");
            idle();
        }
    }

    // Méthode pour tourner à gauche en degrés
    public void tournerGauche(double angle, double puissance){
        if(!opModeIsActive()) return;
        drivetrain.turnDegrees(
            TestTankDriveTrainSL.TurnDirection.LEFT, // On choisit la direction du virage
            angle,                 // Angle désiré en degrés
            puissance);               // Puissance utilisée pour tourner

        // On attend que le robot atteigne l'angle désiré
        while (opModeIsActive() && drivetrain.isTurning()){
            drivetrain.updateTurn(); // On lit le IMU et on continue ou termine le virage
            afficherTelemetrie("TOURNE A GAUCHE");
            idle();
        }
    }

    private void pause (long milliseconds){
        sleep(milliseconds);
    }

    // ------------------------- MÉTHODE POUR LA TÉLÉMÉTRIE -------------------------
    // String permet de recevoir le nom de la manœuvre
    public void afficherTelemetrie(String manoeuvre){
        // Affiche ce que le robot est en train de faire
        telemetry.addData("Manoeuvre", manoeuvre);
        // Position de l'encodeur gauche en ticks
        telemetry.addData("Left Motor", drivetrain.leftMotorPosition());
        // Position de l'encodeur droit en ticks
        telemetry.addData("Right Motor", drivetrain.rightMotorPosition());
        // Distance calculée à partir de l'encodeur gauche
        telemetry.addData("Distance gauche", drivetrain.distanceLeftMotor());
        // Distance calculée à partir de l'encodeur droit
        telemetry.addData("Distance droite", drivetrain.distanceRightMotor());
        // Orientation du robot selon le IMU
        telemetry.addData("Direction", drivetrain.driveTrainHeading(AngleUnit.DEGREES));
        telemetry.update();          // Envoie les nouvelles données au Driver Hub
    }
}
