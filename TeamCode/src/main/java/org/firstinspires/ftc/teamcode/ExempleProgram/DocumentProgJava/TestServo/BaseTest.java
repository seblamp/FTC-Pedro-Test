package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.TestServo;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

// Méthodes temporisées des pages 37 et 38, communes aux deux autonomes.
public abstract class BaseTest extends LinearOpMode {
    private DcMotorEx gauche, droite;

    protected void initBase() {
        gauche = hardwareMap.get(DcMotorEx.class, "leftmotor");
        droite = hardwareMap.get(DcMotorEx.class, "rightmotor");
        arreter();
        gauche.setDirection(DcMotorSimple.Direction.FORWARD);
        droite.setDirection(DcMotorSimple.Direction.REVERSE);
        for (DcMotorEx moteur : new DcMotorEx[]{gauche, droite}) {
            moteur.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            moteur.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }
    }

    protected void arreter() {
        if (gauche != null) gauche.setPower(0);
        if (droite != null) droite.setPower(0);
    }

    private void rouler(double g, double d, long duree) {
        if (!opModeIsActive()) return;
        try {
            gauche.setPower(g);
            droite.setPower(d);
            sleep(duree);
        } finally {
            arreter();
        }
    }

    protected void avancer(double p, long duree) { rouler(p, p, duree); }
    protected void reculer(double p, long duree) { rouler(-p, -p, duree); }
    protected void tournerDroite(double p, long duree) { rouler(p, -p, duree); }
}
