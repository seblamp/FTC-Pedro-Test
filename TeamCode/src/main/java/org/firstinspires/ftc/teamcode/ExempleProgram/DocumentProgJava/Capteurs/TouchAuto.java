package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.Capteurs;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
@Disabled
@Autonomous(name = "Capteurs - Tactile 62-63 - Auto", group = "Sec2")
public class TouchAuto extends LinearOpMode {
    //private final int TEST = 1;    // p. 62 - Arrêt à +0.5
    private final int TEST = 2; // p. 63 - Homing à -0.2

    private final Moteur moteur = new Moteur();
    private final CapteurTactile touch = new CapteurTactile();

    @Override
    public void runOpMode() {
        moteur.init(hardwareMap);
        touch.init(hardwareMap);
        telemetry.addData("Test", TEST);
        telemetry.addData("Capteur enfoncé", touch.isPressed());
        telemetry.update();
        waitForStart();
        if (!opModeIsActive()) return;

        // Mémoriser la cause de l'arrêt. Un appui après le délai ne valide pas le zéro.
        boolean contact = false;
        resetRuntime();
        try {
            while (opModeIsActive() && getRuntime() < 5) {
                contact = touch.isPressed();
                if (contact) break;
                if (TEST == 1) moteur.setMotorPower(0.5);
                if (TEST == 2) moteur.setMotorPower(-0.2);
                telemetry.addData("Temps (s)", getRuntime());
                telemetry.addData("Position", moteur.getMotorPosition());
                telemetry.update();
            }
        } finally {
            moteur.stopMotor();
        }

        if (!opModeIsActive()) return;
        int avant = moteur.getMotorPosition();
        String bilan = "Délai atteint, aucun zéro";
        if (contact) {
            bilan = "Contact, moteur arrêté";
            if (TEST == 2) {
                moteur.resetEncoder();
                bilan = "Contact, zéro demandé";
            }
        }
        // Garder le résultat visible. Aucune autre commande de mouvement.
        while (opModeIsActive()) {
            telemetry.addLine(bilan);
            telemetry.addData("Position à l'arrêt", avant);
            telemetry.addData("Position actuelle", moteur.getMotorPosition());
            telemetry.addLine("STOP pour terminer");
            telemetry.update();
            sleep(100);
        }
    }
}
