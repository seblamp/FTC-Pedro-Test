package org.firstinspires.ftc.teamcode.ExempleProgram.FlyWheelPID;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ShooterFlyWheelWithPID {

    private DcMotorEx testFlywheel; //le moteur du mécanisme qu'on teste
    private double encoderTicksPerRotation = 28.0;

    private double gearRatio = 1.0; //Exemple : si étage 3:1 sur le moteur on met 3.0 comme gear ratio

    private  double kS = 0.095, kV = 0.000116, kP = 0.0015;

    public void init(HardwareMap hwMap) {   //configuration du moteur

        testFlywheel = hwMap.get(DcMotorEx.class, "motor"); //en vert "motor" doit être le nom exact de la configuration sur le Driver Hub
        testFlywheel.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER); // On peut lire la valeur de l'encodeur quand même
        testFlywheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT); // Brake ou float
        testFlywheel.setDirection(DcMotorSimple.Direction.FORWARD); //si on a besoin d'inverser le moteur, attention aux sens si deux moteurs sur le shooteur
    }
    public void setMotorPower (double power) {   //Méthode qui met la puissance du moteur à la variable power
        testFlywheel.setPower(power);
    }

    public void stopMotors(){
        testFlywheel.setPower(0.0);
    }

    public void setMotorRPM (double targetRPM){
        double error = targetRPM - getRPM();
        double ff = (kV*targetRPM) + kS;
        double fb = error * kP;
        double power = ff + fb;

        setMotorPower(power);
    }
    public double getTicksPerSec(){
        return testFlywheel.getVelocity();
    }
    public double getRPM(){
        return ((getTicksPerSec()/encoderTicksPerRotation)*60/gearRatio);  // Revient à faire le nombre de rotation par secondes x 60 divisé par le gear ratio
    }
    
}


