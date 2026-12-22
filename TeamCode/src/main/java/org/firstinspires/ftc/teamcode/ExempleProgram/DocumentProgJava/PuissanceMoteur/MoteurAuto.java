package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.PuissanceMoteur;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Disabled
@Autonomous(name = "Pages 35-39 - Moteur et Tank", group = "Sec2")
public class MoteurAuto extends LinearOpMode {

    // CHOIX DU TEST : laisser UNE SEULE ligne TEST active, puis redéployer.
    //private final int TEST = 1;    // p. 35 - Démarrer et arrêter
    //private final int TEST = 2; // p. 35 - Moteur pendant 3 secondes
    //private final int TEST = 3; // p. 36 - Séquence du mécanisme
    // private final int TEST = 4; // p. 37-38 - Base Tank seule
    //private final int TEST = 5; // p. 39 - Base Tank et mécanisme
    //private final int TEST = 6; // Raccourci : tests 1, 2 et 3 en série
     private final int TEST = 7; // Raccourci : tests 1 à 5 en série

    private Moteur moteur = new Moteur();
    private BaseTankTest drivetrain = new BaseTankTest();

    @Override
    public void runOpMode() {
        boolean avecMoteur = TEST != 4;
        boolean avecBase = TEST == 4 || TEST == 5 || TEST == 7;
        if (avecBase && avecMoteur && (Moteur.MECANISME.equals(Moteur.GAUCHE)
                || Moteur.MECANISME.equals(Moteur.DROITE))) {
            throw new IllegalArgumentException("Utiliser trois noms de moteurs distincts");
        }
        if (avecMoteur) moteur.init(hardwareMap);
        if (avecBase) drivetrain.init(hardwareMap);
        telemetry.addData("Test autonome", TEST);
        telemetry.addData("Base Tank active", avecBase);
        telemetry.addData("Mecanisme actif", avecMoteur);
        telemetry.update();

        waitForStart();
        if (isStopRequested()) return;

        try {
            if (TEST == 1 || TEST == 6 || TEST == 7) {
                annoncer("1 - Demarrage et arret");
                moteur.setMotorPower(0.7);
                sleep(1000); // Remplace les « autres instructions » p. 35 pour voir le mouvement.
                moteur.stopMotor();
                if (TEST != 1) pause(500);
            }
            if (!opModeIsActive()) return;

            if (TEST == 2 || TEST == 6 || TEST == 7) {
                annoncer("2 - Trois secondes");
                moteur.setMotorPower(0.7);
                sleep(3000);
                moteur.stopMotor();
                if (TEST != 2) pause(500);
            }
            if (!opModeIsActive()) return;

            if (TEST == 3 || TEST == 6 || TEST == 7) {
                annoncer("3 - Sequence du mecanisme");
                activerMoteur(0.7, 3000);
                pause(1000);
                activerMoteur(-0.5, 2000);
                pause(500);
                activerMoteur(0.3, 1000);
                if (TEST == 7) pause(500);
            }
            if (!opModeIsActive()) return;

            if (TEST == 4 || TEST == 7) {
                annoncer("4 - Base Tank seule");
                avancer(0.5, 2000);
                tournerDroite(0.4, 750);
                avancer(0.5, 1500);
                reculer(0.3, 1000); // 1000 ms = 1 seconde
                tournerGauche(0.4, 750);
                arreter();
                if (TEST == 7) pause(500);
            }
            if (!opModeIsActive()) return;

            if (TEST == 5 || TEST == 7) {
                annoncer("5 - Base et mecanisme");
                avancer(0.5, 2000);
                if (!opModeIsActive()) return;
                moteur.setMotorPower(0.7);
                avancer(0.3, 1500);
                moteur.stopMotor();
                reculer(0.5, 1000);
                tournerDroite(0.4, 750);
            }
        } finally {
            if (avecMoteur) moteur.stopMotor();
            if (avecBase) arreter();
        }
    }

    private void annoncer(String nom) {
        telemetry.addData("Essai", nom);
        telemetry.update();
    }

    // Page 36
    private void pause(long milliseconds) {
        if (opModeIsActive()) sleep(milliseconds);
    }

    private void activerMoteur(double puissance, long duree) {
        if (!opModeIsActive()) return;
        moteur.setMotorPower(puissance);
        pause(duree);
        moteur.stopMotor();
    }

    // Pages 37 et 38
    private void arreter() {
        drivetrain.setDrivePower(0, 0);
    }

    private void avancer(double puissance, long duree) {
        if (!opModeIsActive()) return;
        drivetrain.setDrivePower(puissance, puissance);
        sleep(duree);
        arreter();
    }

    private void reculer(double puissance, long duree) {
        if (!opModeIsActive()) return;
        drivetrain.setDrivePower(-puissance, -puissance);
        sleep(duree);
        arreter();
    }

    private void tournerDroite(double puissance, long duree) {
        if (!opModeIsActive()) return;
        drivetrain.setDrivePower(puissance, -puissance);
        sleep(duree);
        arreter();
    }

    private void tournerGauche(double puissance, long duree) {
        if (!opModeIsActive()) return;
        drivetrain.setDrivePower(-puissance, puissance);
        sleep(duree);
        arreter();
    }
}
