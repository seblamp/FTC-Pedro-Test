package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.PuissanceMoteur;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@Disabled
@TeleOp(name = "Pages 31-34 - Moteur", group = "Sec2")
public class MoteurTeleOp extends OpMode {

    // CHOIX DU TEST : laisser UNE SEULE ligne TEST active, puis redéployer.
    //private final int TEST = 1;    // p. 33 - Joystick gauche
    //private final int TEST = 2; // p. 33 - Gâchettes
     //private final int TEST = 3; // p. 33 - Maintenir A
    //private final int TEST = 4; // p. 33 - A avant, B arrière, X arrêt
    // private final int TEST = 5; // p. 34 - A, B, Y puissances, X arrêt
    private final int TEST = 6; // p. 34 - A marche/arrêt

    private Moteur moteur = new Moteur();
    private boolean moteurActif = false;

    @Override
    public void init() {
        moteur.init(hardwareMap);
        telemetry.addData("Test TeleOp", TEST);
        telemetry.addLine("Manette 1 | STOP pour terminer");
        telemetry.update();
    }

    @Override
    public void loop() {
        // Page 33
        if (TEST == 1) {
            moteur.setMotorPower(-gamepad1.left_stick_y);
        }

        if (TEST == 2) {
            moteur.setMotorPower(gamepad1.right_trigger - gamepad1.left_trigger);
        }

        if (TEST == 3) {
            if (gamepad1.a) {
                moteur.setMotorPower(0.6);
            } else {
                moteur.stopMotor();
            }
        }

        if (TEST == 4) {
            if (gamepad1.aWasPressed()) {
                moteur.setMotorPower(0.7);
            } else if (gamepad1.bWasPressed()) {
                moteur.setMotorPower(-0.7);
            } else if (gamepad1.xWasPressed()) {
                moteur.stopMotor();
            }
        }

        // Page 34
        if (TEST == 5) {
            if (gamepad1.aWasPressed()) {
                moteur.setMotorPower(0.25);
            } else if (gamepad1.bWasPressed()) {
                moteur.setMotorPower(0.50);
            } else if (gamepad1.yWasPressed()) {
                moteur.setMotorPower(1.0);
            } else if (gamepad1.xWasPressed()) {
                moteur.stopMotor();
            }
        }

        if (TEST == 6) {
            if (gamepad1.aWasPressed()) {
                moteurActif = !moteurActif;
            }
            if (moteurActif) {
                moteur.setMotorPower(0.5);
            } else {
                moteur.stopMotor();
            }
        }

        telemetry.addData("Test TeleOp", TEST);
        telemetry.addData("Puissance moteur", moteur.getMotorPower());
        telemetry.addData("Position (ticks)", moteur.getTicks());
        telemetry.addData("Vitesse (ticks/s)", moteur.getVitesse());
        telemetry.update();
    }

    @Override
    public void stop() {
        moteur.stopMotor();
    }
}
