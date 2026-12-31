package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.Capteurs;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@Disabled
@TeleOp(name = "Capteurs - 0 Diagnostic", group = "Sec2")
public class DiagnosticCapteurs extends OpMode {
    private final CapteurTactile touch = new CapteurTactile();
    private final CapteurDistance distance = new CapteurDistance();
    private final CapteurCouleur couleur = new CapteurCouleur();
    private final Moteur moteur = new Moteur();

    @Override
    public void init() {
        moteur.init(hardwareMap);
        touch.init(hardwareMap);
        distance.init(hardwareMap);
        couleur.init(hardwareMap);
        telemetry.addLine("Prêt. Aucune rotation commandée.");
        telemetry.update();
    }

    @Override
    public void loop() {
        couleur.lireRGB();
        double cm = distance.getDistance();
        telemetry.addData("Contact", touch.isPressed());
        telemetry.addData("Distance (cm)", cm);
        telemetry.addData("Mesure entre 0 exclu et 200 cm", distance.mesureValide(cm));
        telemetry.addData("R / G / B", "%d / %d / %d", couleur.getRed(), couleur.getGreen(), couleur.getBlue());
        telemetry.addData("Encodeur (ticks)", moteur.getMotorPosition());
        telemetry.update();
    }
}
