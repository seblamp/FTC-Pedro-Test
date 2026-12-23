package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.TestPourPositions;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
@Disabled
@TeleOp(name = "Position 41-43 - TeleOp", group = "Sec2")
public class PositionTeleOp1 extends OpMode {
    // Modifier le chiffre ou laisser une seule ligne TEST sans //, puis redéployer.
    //private final int TEST = 1;    // p. 41 - Calibration
    //private final int TEST = 2; // p. 41 - Positions prédéfinies
     //private final int TEST = 3; // p. 42 - Toggle
    //private final int TEST = 4; // p. 42 - Retour au relâchement
    private final int TEST = 5; // p. 43 - Pas de 50 ticks

    private final MoteurPos moteur = new MoteurPos();
    private boolean deuxiemePosition = false;
    private int position = 0;
    private final String[] consignes = {
        "Joystick gauche Y | puissance limitee a 0.30",
        "A : 0 | B : 500 | Y : 1000",
        "A : alterner 500 et 0",
        "A maintenu : 500 | relache : 0",
        "Croix haut/bas : +/- 50 ticks par appui"
    };

    @Override
    public void init() {
        moteur.init(hardwareMap);
        moteur.resetEncoder();
        telemetry.addData("Test", TEST);
        telemetry.addLine(consignes[TEST - 1]);
        telemetry.addLine("Position actuelle definie comme zero");
        telemetry.update();
    }

    @Override
    public void loop() {
        // Page 41
        if (TEST == 1) {
            moteur.setMotorPower(-gamepad1.left_stick_y * 0.3);
        }

        if (TEST == 2) {
            if (gamepad1.aWasPressed()) {
                moteur.setMotorPosition(0, 0.5);
            } else if (gamepad1.bWasPressed()) {
                moteur.setMotorPosition(500, 0.5);
            } else if (gamepad1.yWasPressed()) {
                moteur.setMotorPosition(1000, 0.5);
            }
        }

        // Page 42
        if (TEST == 3 && gamepad1.aWasPressed()) {
            deuxiemePosition = !deuxiemePosition;
            if (deuxiemePosition) {
                moteur.setMotorPosition(500, 0.5);
            } else {
                moteur.setMotorPosition(0, 0.5);
            }
        }

        if (TEST == 4) {
            if (gamepad1.a) {
                moteur.setMotorPosition(500, 0.5);
            } else {
                moteur.setMotorPosition(0, 0.5);
            }
        }

        // Page 43. Moteur libre uniquement : aucune butée logicielle.
        if (TEST == 5) {
            if (gamepad1.dpadUpWasPressed()) {
                position = position + 50;
                moteur.setMotorPosition(position, 0.1);
            }
            if (gamepad1.dpadDownWasPressed()) {
                position = position - 50;
                moteur.setMotorPosition(position, 0.1);
            }
        }


        telemetry.addData("Test", TEST);
        telemetry.addLine(consignes[TEST - 1]);
        telemetry.addData("Position actuelle", moteur.getMotorPosition());
        if (TEST == 1) {
            telemetry.addData("Puissance", moteur.getMotorPower());
        } else {
            telemetry.addData("Position cible", moteur.getTargetPosition());
            telemetry.addData("Moteur occupe", moteur.isMotorBusy());
        }
        telemetry.update();
    }

    @Override
    public void stop() {
        moteur.stopMotor();
    }
}
