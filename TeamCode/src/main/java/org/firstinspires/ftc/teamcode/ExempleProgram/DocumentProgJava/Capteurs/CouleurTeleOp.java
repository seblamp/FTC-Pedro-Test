package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.Capteurs;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@Disabled
@TeleOp(name = "Capteurs - Couleur 68-72", group = "Sec2")
public class CouleurTeleOp extends OpMode {
    // private final int TEST = 1;    // p. 70 - RGB
    // private final int TEST = 2; // p. 70 - Dominante
    // private final int TEST = 3; // p. 71 - Tri
    private final int TEST = 4; // p. 72 - Jaune
    private final boolean SERVO_REEL = false; // true avec un servo standard nommé "servo"

    private final CapteurCouleur couleur = new CapteurCouleur();
    private final ServoStandard servo = new ServoStandard();
    private String capture = "Appuyer sur A pour mémoriser les valeurs RGB";

    private String capturePourcentages = "";
    private String captureResultat = "";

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
        boolean memoriser = gamepad1.aWasPressed();
        String rgb = r + " / " + g + " / " + b;
        if (memoriser) capture = rgb;
        telemetry.addData("Test", TEST);
        if (TEST == 4) {
            double total = r + g + b;
            boolean jaune = couleur.isYellow();
            String proportions = "Indéfinies (total nul)";
            if (total > 0) {
                proportions = String.format(java.util.Locale.CANADA_FRENCH,
                        "%.1f %% / %.1f %% / %.1f %%",
                        r * 100.0 / total, g * 100.0 / total, b * 100.0 / total);
            }
            if (memoriser) {
                capturePourcentages = proportions;
                captureResultat = jaune ? "Oui" : "Non";
            }
            telemetry.addData("R / G / B", rgb);
            telemetry.addData("Total", (int) total);
            telemetry.addData("Proportions R / G / B", proportions);
            telemetry.addData("Jaune détecté", jaune ? "Oui" : "Non");
            telemetry.addData("Capture A", capture);
            if (!capturePourcentages.isEmpty()) {
                telemetry.addData("Capture R / G / B (%)", capturePourcentages);
                telemetry.addData("Jaune à la capture", captureResultat);
            }
        } else {
            telemetry.addData("Rouge", r);
            telemetry.addData("Vert", g);
            telemetry.addData("Bleu", b);
            telemetry.addData("Capture A", capture);
        }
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
        telemetry.update();
    }
}
