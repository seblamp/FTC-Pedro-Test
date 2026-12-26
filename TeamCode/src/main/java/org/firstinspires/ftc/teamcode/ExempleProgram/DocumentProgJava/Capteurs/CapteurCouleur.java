package org.firstinspires.ftc.teamcode.ExempleProgram.DocumentProgJava.Capteurs;

import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class CapteurCouleur {
    private ColorSensor colorSensor;
    private int rouge, vert, bleu;

    public void init(HardwareMap hwMap) {
        colorSensor = hwMap.get(ColorSensor.class, "colorSensor");
    }

    // Appeler une fois par loop pour réutiliser les valeurs affichées.
    public void lireRGB() {
        rouge = colorSensor.red();
        vert = colorSensor.green();
        bleu = colorSensor.blue();
    }

    public int getRed() { return rouge; }
    public int getGreen() { return vert; }
    public int getBlue() { return bleu; }

    public boolean isRed() {
        return getRed() > getBlue() && getRed() > getGreen();
    }

    public boolean isBlue() {
        return getBlue() > getRed() && getBlue() > getGreen();
    }

    // Page 72. Remplacer les six bornes fictives par celles du banc d'essai.
    public boolean isYellow() {
        return getRed() > 170 && getRed() < 200
            && getGreen() > 150 && getGreen() < 180
            && getBlue() > 20 && getBlue() < 40;
    }
}
