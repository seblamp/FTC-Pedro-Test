package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.Capteurs;

import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class CapteurDistance {
    private DistanceSensor distanceSensor;

    public void init(HardwareMap hwMap) {
        distanceSensor = hwMap.get(DistanceSensor.class, "distanceSensor");
    }

    public double getDistance() {
        return distanceSensor.getDistance(DistanceUnit.CM);
    }

    public boolean isObjectDetected(double seuil) {
        return getDistance() < seuil;
    }

    // Pour les essais, comparer et afficher la même lecture, en cm.
    public boolean mesureValide(double cm) {
        return cm > 0 && cm <= 200;
    }

    public boolean isObjectDetected(double seuil, double cm) {
        return mesureValide(cm) && cm < seuil;
    }
}
