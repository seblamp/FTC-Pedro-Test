package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.TestServo;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
@Disabled
@TeleOp(name = "Servo continu - TeleOp", group = "Sec2")
public class ServoContinuTeleOp extends OpMode {
    // Une seule ligne TEST active, puis redéployer.
    //private final int TEST = 1; // p. 51 - Joystick gauche Y
    //private final int TEST = 2; // p. 51 - Joystick gauche Y limité à 0.5
    //private final int TEST = 3; // p. 51 - Gâchette droite moins gâchette gauche
    //private final int TEST = 4; // p. 52 - A maintenu = 0.7 | relâché = arrêt
    //private final int TEST = 5; // p. 52 - A = 0.7 | B = -0.7 | X = arrêt
     private final int TEST = 6; // p. 53 - A alterne marche et arrêt

    private final ServoContinu servo = new ServoContinu();
    private boolean servoActif = false;
    private final String[] consignes = {
        "Joystick gauche Y",
        "Joystick gauche Y limité à 0.5",
        "Gâchette droite moins gâchette gauche",
        "A maintenu = 0.7 | relâché = arrêt",
        "A = 0.7 | B = -0.7 | X = arrêt",
        "A alterne marche et arrêt"
    };

    @Override
    public void init() {
        servo.init(hardwareMap);
        afficher();
    }

    @Override
    public void loop() {
        if (TEST == 1) { // Page 51
            servo.setServoPower(-gamepad1.left_stick_y);
        }

        if (TEST == 2) { // Page 51
            servo.setServoPower(-gamepad1.left_stick_y * 0.5);
        }

        if (TEST == 3) { // Page 51
            servo.setServoPower(gamepad1.right_trigger - gamepad1.left_trigger);
        }

        if (TEST == 4) { // Page 52
            if (gamepad1.a) {
                servo.setServoPower(0.7);
            } else {
                servo.stopServo();
            }
        }

        if (TEST == 5) { // Page 52
            if (gamepad1.aWasPressed()) {
                servo.setServoPower(0.7);
            } else if (gamepad1.bWasPressed()) {
                servo.setServoPower(-0.7);
            } else if (gamepad1.xWasPressed()) {
                servo.stopServo();
            }
        }

        if (TEST == 6) { // Page 53
            if (gamepad1.aWasPressed()) {
                servoActif = !servoActif;
                if (servoActif) {
                    servo.setServoPower(0.7);
                } else {
                    servo.stopServo();
                }
            }
        }

        afficher();
    }

    @Override
    public void stop() {
        servo.stopServo();
    }

    private void afficher() {
        telemetry.addData("Test", TEST);
        telemetry.addLine(consignes[TEST - 1]);
        telemetry.addData("Puissance servo", servo.getServoPower());
        telemetry.update();
    }
}
