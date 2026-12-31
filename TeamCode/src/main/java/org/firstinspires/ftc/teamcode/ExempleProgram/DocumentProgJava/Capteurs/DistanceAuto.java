package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.Capteurs;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
@Disabled
@Autonomous(name = "Capteurs - Distance 67", group = "Sec2")
public class DistanceAuto extends LinearOpMode {
    //private final int TEST = 1;    // Banc à un moteur "motor"
    private final int TEST = 2; // Base tank réelle "leftmotor" et "rightmotor"

    private final CapteurDistance distance = new CapteurDistance();
    private final Moteur moteur = new Moteur();
    private DcMotorEx gauche, droite;

    private void initBase() {
        gauche = hardwareMap.get(DcMotorEx.class, "leftmotor");
        droite = hardwareMap.get(DcMotorEx.class, "rightmotor");
        gauche.setDirection(DcMotorSimple.Direction.FORWARD);
        droite.setDirection(DcMotorSimple.Direction.REVERSE);
        for (DcMotorEx roue : new DcMotorEx[]{gauche, droite}) {
            roue.setPower(0);
            roue.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            roue.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }
    }

    private void avancer(double puissance) {
        if (TEST == 1) moteur.setMotorPower(puissance);
        if (TEST == 2) {
            gauche.setPower(puissance);
            droite.setPower(puissance);
        }
    }

    @Override
    public void runOpMode() {
        distance.init(hardwareMap);
        if (TEST == 1) moteur.init(hardwareMap);
        if (TEST == 2) initBase();
        telemetry.addLine(TEST == 1 ? "Banc : motor" : "Base tank réelle");
        telemetry.addLine("Cible à plus de 20 cm. Arrêt sous 20 cm ou après 5 s.");
        telemetry.addData("Distance initiale (cm)", distance.getDistance());
        telemetry.update();
        waitForStart();
        if (!opModeIsActive()) return;
        String bilan = "Délai atteint";
        double cm = Double.NaN;
        resetRuntime();
        try {
            while (opModeIsActive() && getRuntime() < 5) {
                cm = distance.getDistance();
                if (!distance.mesureValide(cm)) {
                    bilan = "Lecture hors plage";
                    break;
                }
                if (distance.isObjectDetected(20, cm)) {
                    bilan = "Objet à moins de 20 cm";
                    break;
                }
                if (!opModeIsActive() || getRuntime() >= 5) break;
                avancer(0.3);
                telemetry.addData("Distance (cm)", cm);
                telemetry.addData("Temps (s)", getRuntime());
                telemetry.update();
            }
        } finally {
            avancer(0);
        }
        while (opModeIsActive()) {
            telemetry.addData("Arrêt", bilan);
            telemetry.addData("Dernière lecture (cm)", cm);
            telemetry.addLine("STOP pour terminer");
            telemetry.update();
            sleep(100);
        }
    }
}
