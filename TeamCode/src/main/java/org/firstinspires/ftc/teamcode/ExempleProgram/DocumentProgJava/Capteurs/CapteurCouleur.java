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

    // Page 72. Bornes provisoires du pollen, à vérifier avec le nectar et sans objet.
    public boolean isYellow() {
        double red = getRed();
        double green = getGreen();
        double blue = getBlue();

        double total = red + green + blue;
        if (total == 0) {
            return false;
        }

        double percentRed = red * 100.0 / total;
        double percentGreen = green * 100.0 / total;
        double percentBlue = blue * 100.0 / total;

        return percentRed > 28 && percentRed < 37
            && percentGreen > 47 && percentGreen < 57
            && percentBlue > 12 && percentBlue < 19;
    }
}
