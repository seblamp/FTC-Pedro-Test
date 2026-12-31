package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.Capteurs;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@Disabled
@TeleOp(name = "Capteurs - Distance 64-66", group = "Sec2")
public class DistanceTeleOp extends OpMode {
    //private final int TEST = 1;    // p. 65 - Lecture en cm et seuil de 10 cm
    //private final int TEST = 2; // p. 66 - A maintenu et moteur
    private final int TEST = 3; // p. 66 - Pince, seuil de 5 cm
    private final boolean SERVO_REEL = false; // true avec un servo standard nommé "servo"

    private final CapteurDistance distance = new CapteurDistance();
    private final Moteur moteur = new Moteur();
    private final ServoStandard servo = new ServoStandard();

    @Override
    public void init() {
        distance.init(hardwareMap);
        if (TEST == 2) moteur.init(hardwareMap);
        if (TEST == 3 && SERVO_REEL) servo.init(hardwareMap);
        telemetry.addData("Test", TEST);
        telemetry.update();
    }

    @Override
    public void loop() {
        double cm = distance.getDistance();
        boolean valide = distance.mesureValide(cm);
        telemetry.addData("Test", TEST);
        telemetry.addData("Distance (cm)", cm);
        if (!valide) telemetry.addLine("Hors plage. Moteur arrêté, consigne de pince conservée.");
        if (TEST == 1 && valide) {
            telemetry.addData("Objet à moins de 10 cm", distance.isObjectDetected(10, cm));
        }
        if (TEST == 2) {
            if (gamepad1.a && valide && !distance.isObjectDetected(10, cm)) {
                moteur.setMotorPower(0.7);
            } else {
                moteur.stopMotor();
            }
            telemetry.addLine("Maintenir A. Redémarrage possible si la cible s'éloigne.");
            telemetry.addData("Puissance", moteur.getMotorPower());
        }
        if (TEST == 3) {
            if (valide) {
                if (distance.isObjectDetected(5, cm)) servo.setServoPosition(0.25);
                else servo.setServoPosition(0.75);
            }
            telemetry.addData("Pince", SERVO_REEL ? "réelle" : "simulée");
            telemetry.addData("Consigne", servo.getServoPosition());
        }
        telemetry.update();
    }

    @Override
    public void stop() { moteur.stopMotor(); }
}
