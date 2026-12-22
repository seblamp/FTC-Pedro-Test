package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.TestServo;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

@Disabled
@Autonomous(name = "Servo continu - Auto", group = "Sec2")
public class ServoContinuAuto extends BaseTest {
    // Une seule ligne TEST active, puis redéployer.
    //private final int TEST = 1; // p. 54 - Marche puis arrêt après 1 s
    //private final int TEST = 2; // p. 54 - Marche pendant 3 s
    //private final int TEST = 3; // p. 55 - Servo et base ensemble pendant 2 s
    //private final int TEST = 4; // p. 55 - Servo 2 s puis avance 2 s
    private final int TEST = 5; // p. 55 - Intake, recul, virage à droite, avance et éjection

    private final ServoContinu servo = new ServoContinu();
    private final String[] consignes = {
        "Marche puis arrêt après 1 s",
        "Marche pendant 3 s",
        "Servo et base ensemble pendant 2 s",
        "Servo 2 s puis avance 2 s",
        "Intake, recul, virage à droite, avance et éjection"
    };

    @Override
    public void runOpMode() {
        servo.init(hardwareMap);
        if (TEST >= 3) initBase();
        afficher();
        waitForStart();
        try {
            if (!opModeIsActive()) return;
            if (TEST == 1) { // Page 54
                servo.setServoPower(0.7);
                sleep(1000); // Remplace les autres instructions pour rendre le mouvement visible.
                servo.stopServo();
            }

            if (TEST == 2) { // Page 54
                servo.setServoPower(0.7);
                sleep(3000);
                servo.stopServo();
            }

            if (TEST == 3) { // Page 55
                servo.setServoPower(0.7);
                avancer(0.5, 2000);
                servo.stopServo();
            }

            if (TEST == 4) { // Page 55
                servo.setServoPower(0.7);
                sleep(2000);
                servo.stopServo();
                avancer(0.5, 2000);
            }

            if (TEST == 5) { // Page 55
                servo.setServoPower(0.8);
                avancer(0.4, 3000);
                servo.stopServo();
                reculer(0.5, 1500);
                tournerDroite(0.4, 750);
                avancer(0.5, 2000);
                if (!opModeIsActive()) return;
                servo.setServoPower(-0.8);
                sleep(1500);
                servo.stopServo();
            }
        } finally {
            servo.stopServo();
            arreter();
        }
    }

    private void afficher() {
        telemetry.addData("Test", TEST);
        telemetry.addLine(consignes[TEST - 1]);
        telemetry.update();
    }
}
