package org.firstinspires.ftc.teamcode.TutorielOpMode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

//@Disabled
@TeleOp
public class Tutoriel1 extends OpMode {

    int encodeurMoteurGauche = 1000;
    double vitesse = 0.8;
    boolean modeSlow = false;
    String message = "Hello";


    @Override
    public void init() {
        telemetry.addLine("Initialisation du programme");
        telemetry.update();

    }

    @Override
    public void loop() {

        if (gamepad1.a) {
            message = "Bouton A";
        } else if (gamepad1.b) {
            message = "Bouton B";
        } else if (gamepad1.x) {
            message = "Bouton X";
        } else if (gamepad1.y) {
            message = "Bouton Y";
        } else {
            message = "Aucun bouton";

        }

        vitesse = -gamepad1.left_stick_y;
        modeSlow = gamepad1.right_bumper;

        if (modeSlow){
            vitesse = 0.4 * vitesse;
        }

        telemetry.addData("Position moteur gauche", encodeurMoteurGauche);
        telemetry.addData("Message", message);
        telemetry.addData("Vitesse", vitesse);
        telemetry.addData(" Mode lent", modeSlow);
        telemetry.addData("Joystick gauche x", gamepad1.left_stick_x);
        telemetry.addData("Joystick gauche y", gamepad1.left_stick_y);
        telemetry.addData("Gachette droite", gamepad1.right_trigger);
        telemetry.update();
    }

}
