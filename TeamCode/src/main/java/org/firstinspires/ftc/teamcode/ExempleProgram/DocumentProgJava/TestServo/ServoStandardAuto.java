package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.TestServo;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

@Disabled
@Autonomous(name = "Servo standard - Auto", group = "Sec2")
public class ServoStandardAuto extends BaseTest {
    // Une seule ligne TEST active, puis redéployer.
    //private final int TEST = 1; // p. 49 - 0.75 et avance immédiate de 2 s
     private final int TEST = 2; // p. 49 - 0.75, pause, avance, 0.25, pause, recul

    private final ServoStandard servo = new ServoStandard();
    private final String[] consignes = {
        "0.75 et avance immédiate de 2 s",
        "0.75, pause, avance, 0.25, pause, recul"
    };

    @Override
    public void runOpMode() {
        servo.init(hardwareMap);
        initBase();
        servo.setServoPosition(0.25);
        afficher();
        waitForStart();
        try {
            if (!opModeIsActive()) return;
            if (TEST == 1) { // Page 49
                servo.setServoPosition(0.75);
                avancer(0.5, 2000);
            }

            if (TEST == 2) { // Page 49
                servo.setServoPosition(0.75);
                sleep(1000);
                if (!opModeIsActive()) return;
                avancer(0.5, 2000);
                if (!opModeIsActive()) return;
                servo.setServoPosition(0.25);
                sleep(750);
                reculer(0.5, 1000);
            }
        } finally {
            arreter();
        }
    }

    private void afficher() {
        telemetry.addData("Test", TEST);
        telemetry.addLine(consignes[TEST - 1]);
        telemetry.update();
    }
}
