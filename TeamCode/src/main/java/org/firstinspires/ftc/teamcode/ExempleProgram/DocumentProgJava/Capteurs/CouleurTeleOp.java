package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.Capteurs;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Capteurs - Couleur 68-72", group = "Sec2")
public class CouleurTeleOp extends OpMode {
    private final int TEST = 1;    // p. 70 - RGB
    // private final int TEST = 2; // p. 70 - Dominante
    // private final int TEST = 3; // p. 71 - Tri
    // private final int TEST = 4; // p. 72 - Jaune
    private final boolean SERVO_REEL = false; // true avec un servo standard nommé "servo"

    private final CapteurCouleur couleur = new CapteurCouleur();
    private final ServoStandard servo = new ServoStandard();
    private String capture = "Appuyer sur A pour mémoriser les valeurs RGB";

    @Override
    public void init() {
        couleur.init(hardwareMap);
        if (TEST == 3 && SERVO_REEL) servo.init(hardwareMap);
        telemetry.addData("Test", TEST);
        telemetry.update();
    }

    @Override
    public void loop() {
        couleur.lireRGB();
        int r = couleur.getRed();
        int g = couleur.getGreen();
        int b = couleur.getBlue();
        if (gamepad1.aWasPressed()) capture = r + " / " + g + " / " + b;
        telemetry.addData("Test", TEST);
        telemetry.addData("Rouge", r);
        telemetry.addData("Vert", g);
        telemetry.addData("Bleu", b);
        telemetry.addData("Capture A", capture);
        if (TEST == 2 || TEST == 3) {
            if (couleur.isRed()) {
                telemetry.addLine("Rouge"); // Probablement
            } else if (couleur.isBlue()) {
                telemetry.addLine("Bleu"); // Probablement
            } else {
                telemetry.addLine("Autre ou indéterminée");
            }
        }
        if (TEST == 3) {
            if (couleur.isRed()) servo.setServoPosition(0.25);
            else if (couleur.isBlue()) servo.setServoPosition(0.75);
            else servo.setServoPosition(0.5);
            telemetry.addData("Tri", SERVO_REEL ? "servo réel" : "simulation");
            telemetry.addData("Consigne", servo.getServoPosition());
        }
        if (TEST == 4) {
            telemetry.addData("Objet jaune détecté", couleur.isYellow());
            telemetry.addLine("Ajuster les bornes dans CapteurCouleur.isYellow()");
        }
        telemetry.update();
    }
}
