package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.TestPourPositions;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.ElapsedTime;
@Disabled
@Autonomous(name = "Position 44 - Auto Tank", group = "Sec2")
public class PositionAuto1 extends LinearOpMode {
    // Une seule ligne TEST active. Redéployer après modification.
    //private final int TEST = 1;    // Commandes simultanées
    private final int TEST = 2; // Commandes séquentielles

    private final MoteurPos moteur = new MoteurPos();
    private final MoteurPos gauche = new MoteurPos();
    private final MoteurPos droite = new MoteurPos();
    private final ElapsedTime chrono = new ElapsedTime();
    private static final int CIBLE = 500;
    private static final int TOLERANCE = 10; // ticks, contrôle complémentaire du banc
    private static final double LIMITE = 5.0; // secondes depuis la commande du mécanisme

    @Override
    public void runOpMode() {
        if (MoteurPos.GAUCHE.equals(MoteurPos.DROITE) || MoteurPos.MECANISME.equals(MoteurPos.GAUCHE)
                || MoteurPos.MECANISME.equals(MoteurPos.DROITE)) {
            throw new IllegalArgumentException("Utiliser trois noms de moteurs distincts");
        }
        moteur.init(hardwareMap);
        moteur.resetEncoder();
        gauche.init(hardwareMap, MoteurPos.GAUCHE, DcMotorSimple.Direction.FORWARD);
        droite.init(hardwareMap, MoteurPos.DROITE, DcMotorSimple.Direction.REVERSE);
        telemetry.addData("Test", TEST == 1 ? "1 - Simultane" : "2 - Sequentiel");
        telemetry.addLine("Mecanisme : 500 ticks | Tank : 0.5 pendant 2 s");
        telemetry.update();
        waitForStart();
        if (isStopRequested()) return;

        try {
            chrono.reset();
            if (TEST == 1) {
                moteur.setMotorPosition(CIBLE, 0.5);
                avancer(0.5, 2000);
                // Laisser finir un mécanisme plus lent que la base.
                if (!attendreCible()) return;
            } else if (TEST == 2) {
                moteur.setMotorPosition(CIBLE, 0.5);
                if (!attendreCible()) return;
                avancer(0.5, 2000);
            }
            if (opModeIsActive()) {
                afficher("Fin du test");
                sleep(500);
            }
        } finally {
            gauche.stopMotor();
            droite.stopMotor();
            moteur.stopMotor();
        }
    }

    // Page 44 : même attente, avec limite de temps et validation de la position.
    private boolean attendreCible() {
        while (opModeIsActive() && moteur.isMotorBusy() && chrono.seconds() < LIMITE) {
            afficher("Base arretee | attente de la cible");
            idle();
        }
        if (!opModeIsActive()) return false;
        if (moteur.isMotorBusy() || Math.abs(CIBLE - moteur.getMotorPosition()) > TOLERANCE) {
            moteur.stopMotor();
            afficher("Echec : delai ou ecart de position");
            sleep(1500);
            return false;
        }
        return true;
    }

    // Base temporisée, sans IMU. La boucle permet de voir les ticks en direct.
    private void avancer(double puissance, long duree) {
        if (!opModeIsActive()) return;
        gauche.setMotorPower(puissance);
        droite.setMotorPower(puissance);
        double debut = chrono.milliseconds();
        while (opModeIsActive() && chrono.milliseconds() - debut < duree) {
            afficher("Base en mouvement");
            idle();
        }
        gauche.stopMotor();
        droite.stopMotor();
    }

    private void afficher(String phase) {
        telemetry.addData("Test", TEST);
        telemetry.addData("Phase", phase);
        telemetry.addData("Secondes", "%.2f", chrono.seconds());
        telemetry.addData("Position actuelle", moteur.getMotorPosition());
        telemetry.addData("Position cible", moteur.getTargetPosition());
        telemetry.addData("Moteur occupe", moteur.isMotorBusy());
        telemetry.update();
    }
}
