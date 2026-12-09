package org.firstinspires.ftc.teamcode.ExempleProgram.FlyWheelPID;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
@Disabled
@TeleOp
public class kVTuner extends OpMode {

    ShooterFlyWheelWithPID flyWheel = new ShooterFlyWheelWithPID();
    public double kV = 0.0001;
    public double kS = 0.095;  //Valeur trouvée avec kSTuner
    public double goalRPM = 1500; //Valeur de RPM pour le highest point qu'on veut lancer (le plus loin ?)

    double[] increments = {0.000001, 0.00001, 0.0001, 0.001, 0.01 };
    int incrementsIdx = 4;

    @Override
    public void init() {
        flyWheel.init(hardwareMap);
    }

    @Override
    public void loop() {

        if(gamepad1.dpadRightWasPressed() && incrementsIdx <4){              //Up in increments
            incrementsIdx ++;
        } else if (gamepad1.dpadLeftWasPressed() && incrementsIdx > 0) {     //Down in increments
            incrementsIdx--;
        }

        if (gamepad1.x){
            goalRPM = 1500;
        }
        else if (gamepad1.y){
            goalRPM = 800;
        }

        double currentStep = increments[incrementsIdx];

        if(gamepad1.aWasPressed())  {kV += currentStep;}
        if(gamepad1.bWasPressed())  {kV -= currentStep;}

        double power = ((kV*goalRPM)+kS) ;
        flyWheel.setMotorPower(power);

        telemetry.addData("Step", "%6f",currentStep);
        telemetry.addData("kV", "%.6f", kV);
        telemetry.addData("RPM", flyWheel.getRPM());
        telemetry.addData("Ticks per seconds", flyWheel.getTicksPerSec());
        telemetry.addData("Goal RPM", goalRPM);
    }
}


