package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.TestServo;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
@Disabled
@TeleOp(name = "Servo standard - TeleOp", group = "Sec2")
public class ServoStandardTeleOp extends OpMode {
    // Une seule ligne TEST active, puis redéployer.
    //private final int TEST = 1; // p. 47 - A = 0.25 | B = 0.75
    //private final int TEST = 2; // p. 48 - A alterne 0.75 et 0.25
    private final int TEST = 3; // p. 48 - A maintenu = 0.75 | relâché = 0.25

    private final ServoStandard servo = new ServoStandard();
    private boolean deuxiemePosition = false;
    private final String[] consignes = {
        "A = 0.25 | B = 0.75",
        "A alterne 0.75 et 0.25",
        "A maintenu = 0.75 | relâché = 0.25"
    };

    @Override
    public void init() {
        servo.init(hardwareMap);
        servo.setServoPosition(0.25);
        afficher();
    }

    @Override
    public void loop() {
        if (TEST == 1) { // Page 47
            if (gamepad1.aWasPressed()) {
                servo.setServoPosition(0.25);
            } else if (gamepad1.bWasPressed()) {
                servo.setServoPosition(0.75);
            }
        }

        if (TEST == 2) { // Page 48
            if (gamepad1.aWasPressed()) {
                deuxiemePosition = !deuxiemePosition;
                if (deuxiemePosition) {
                    servo.setServoPosition(0.75);
                } else {
                    servo.setServoPosition(0.25);
                }
            }
        }

        if (TEST == 3) { // Page 48
            if (gamepad1.a) {
                servo.setServoPosition(0.75);
            } else {
                servo.setServoPosition(0.25);
            }
        }

        afficher();
    }

    private void afficher() {
        telemetry.addData("Test", TEST);
        telemetry.addLine(consignes[TEST - 1]);
        telemetry.addData("Position demandée", servo.getServoPosition());
        telemetry.update();
    }
}
