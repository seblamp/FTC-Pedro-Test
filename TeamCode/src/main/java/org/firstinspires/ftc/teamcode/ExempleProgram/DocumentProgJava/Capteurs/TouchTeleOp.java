package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.Capteurs;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@Disabled
@TeleOp(name = "Capteurs - Tactile 57-61 - TeleOp", group = "Sec2")
public class TouchTeleOp extends OpMode {
    // Une seule ligne TEST active. Redéployer après modification.
    //private final int TEST = 1;    // p. 58 - Capteur seul
    //private final int TEST = 2; // p. 59 - Intake
    //private final int TEST = 3; // p. 60 - Limite basse
    //private final int TEST = 4; // p. 60 - Zéro seul
    private final int TEST = 5; // p. 61 - Limite et zéro

    private final CapteurTactile touch = new CapteurTactile();
    private final Moteur moteur = new Moteur();
    private boolean touchBefore = false;
    private int nombreResets = 0;
    private final String[] consignes = {
        "Appuyer et relâcher le capteur",
        "A = marche | B ou capteur = arrêt",
        "Joystick gauche Y | limite basse",
        "Moteur arrêté | actionner le capteur",
        "Joystick gauche Y | limite et zéro"
    };

    @Override
    public void init() {
        touch.init(hardwareMap);
        if (TEST != 1) moteur.init(hardwareMap);
        telemetry.addLine(consignes[TEST - 1]);
        telemetry.update();
    }

    @Override
    public void loop() {
        boolean touchNow = touch.isPressed();

        if (TEST == 2) {
            // Lire les deux appuis même quand le capteur bloque le démarrage.
            boolean demarrer = gamepad1.aWasPressed();
            boolean arreter = gamepad1.bWasPressed();
            if (touchNow || arreter) {
                moteur.stopMotor();
            } else if (demarrer) {
                moteur.setMotorPower(0.7);
            }
        }

        if (TEST == 4 || TEST == 5) {
            if (touchNow && !touchBefore) {
                moteur.resetEncoder();
                nombreResets++;
            }
            touchBefore = touchNow;
            telemetry.addData("Remises à zéro", nombreResets);
        }

        if (TEST == 3 || TEST == 5) {
            double power = -gamepad1.left_stick_y;
            if (touchNow && power < 0) {
                moteur.stopMotor();
            } else {
                moteur.setMotorPower(power);
            }
        }

        telemetry.addData("Test", TEST);
        telemetry.addLine(consignes[TEST - 1]);
        telemetry.addData("Capteur enfoncé", touchNow);
        if (TEST != 1) {
            telemetry.addData("Position moteur", moteur.getMotorPosition());
            telemetry.addData("Puissance", moteur.getMotorPower());
        }
        telemetry.update();
    }

    @Override
    public void stop() {
        moteur.stopMotor();
    }
}
