package org.firstinspires.ftc.teamcode.TankDriveSL;

import static java.lang.Math.PI;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class TestTankDriveTrainSL {

    private DcMotor leftMotor, rightMotor; // Variables pour moteurs
    private IMU imu;            // variable pour IMU
    private double speedMultiplier = 1.0; // variable pour ralentir le robot
    private static final double ticksPerRevolution = 636.0; // à vérifier
    private static final double wheelDiameter = 9.0; // à vérifier

    // Variables pour les virages avec le IMU
    private double turnTargetHeading; // Cible pour le virage
    private double turnPower; // Puissance maximale pendant le virage

    // Tolérance en degrés pour terminer le virage
    private static final double TURN_TOLERANCE = 1.0;
    // Constante qui permet d'ajuster le power selon l'erreur
    private static final double TURN_KP = 0.01;

    private boolean turning = false; // Variable pour vérifier si le virage est terminé

    public enum TurnDirection{ // Énumération utilisée pour choisir la direction d'un virage
        LEFT,RIGHT
    }

    public void init(HardwareMap hwMap) {
        // Les noms doivent correspondre à la configuration du DriverHub
        leftMotor = hwMap.get(DcMotor.class, "leftmotor");
        rightMotor = hwMap.get(DcMotor.class, "rightmotor");

        leftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        // On utilise les encodeurs

        // On inverse un moteur par rapport à l’autre puisqu’ils sont installées à l’opposé
        leftMotor.setDirection(DcMotorSimple.Direction.FORWARD);
        rightMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        // Mode brake pour des mouvements plus précis
        leftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        imu = hwMap.get(IMU.class,"imu"); // Par défaut le IMU se nomme "imu"
        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
            RevHubOrientationOnRobot.LogoFacingDirection.RIGHT, // à vérifier
            RevHubOrientationOnRobot.UsbFacingDirection.UP); // à vérifier

        imu.initialize(new IMU.Parameters(RevOrientation));
        imu.resetYaw();        // Orientation à 0 degré lorsque initialisé
    }

    // méthode pour avoir un bouton pour ralentir le robot pour des contrôles plus précis
    public void setSpeedMultiplier(double multiplier) {
        speedMultiplier = multiplier;
    }

    // Méthode qui permet de contrôler une base tank en téléop
    public void drive(double forward, double turn){
        double leftPower = forward + turn; // formules pour avancer et tourner
        double rightPower = forward - turn;

        // ajustement pour ne pas dépasser une valeur de 1 pour l'input
        double largest = Math.max(Math.abs(leftPower),Math.abs(rightPower));
        if (largest > 1.0){
            leftPower /= largest;
            rightPower /= largest;
        }

        // permet de ralentir le robot quand un appui sur un bouton
        leftMotor.setPower(leftPower*speedMultiplier);
        rightMotor.setPower(rightPower*speedMultiplier);
    }

    // Méthodes de télémétrie (encodeur, distance en cm, heading en degrés)

    public int leftMotorPosition(){ // methode pour avoir la télémétrie du moteur gauche
        return leftMotor.getCurrentPosition();
    }

    public int rightMotorPosition(){ // methode pour avoir la télémétrie du moteur droit
        return rightMotor.getCurrentPosition();
    }

    // méthode pour avoir le heading du robot de -180 à 180 ou -π à π
    public double driveTrainHeading(AngleUnit angleUnit){
        return imu.getRobotYawPitchRollAngles().getYaw(angleUnit);
    }

    public void resetDriveEncoders(){ // Méthode pour remettre les encodeurs à zéro
        turning = false;      // On cesse toutes manœuvres
        leftMotor.setPower(0);
        rightMotor.setPower(0);

        leftMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // encodeurs à 0
        // On remet les moteurs dans le bon mode
        leftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    // Méthodes pour le mode autonome
    // Méthode pour bouger en Autonome selon une valeur d'encodeur
    public void driveAuto (int leftTarget, int rightTarget, double speedAuto){
        // La cible est la position actuelle + le mouvement voulu
        int targetLeft = leftMotor.getCurrentPosition() + leftTarget;
        int targetRight = rightMotor.getCurrentPosition() + rightTarget;

        leftMotor.setTargetPosition(targetLeft); // on met les moteurs à la cible
        rightMotor.setTargetPosition(targetRight);

        leftMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        rightMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        // Moteur en run to position

        leftMotor.setPower(Math.abs(speedAuto));
        rightMotor.setPower(Math.abs(speedAuto)); // le power des moteurs à speed
    }

    // Vérifier si les moteurs sont occupés, que la manœuvre n'est pas terminée
    public boolean isDriveBusy(){
        return leftMotor.isBusy() || rightMotor.isBusy(); // un moteur OU l’autre
    }

    // méthode pour transformer les cm en ticks
    public int cmToTicks(double distanceCm){
        double wheelCircumference = PI * wheelDiameter;
        double rotations = distanceCm / wheelCircumference;
        return (int) Math.round(rotations*ticksPerRevolution);
    }

    public void driveDistance(double distanceCm, double speed){
        int ticks = cmToTicks((distanceCm));
        driveAuto(ticks,ticks,speed);
    }

    public double distanceLeftMotor(){
        // calcul de la distance en cm, roue gauche
        return (leftMotor.getCurrentPosition()/ticksPerRevolution)*PI*wheelDiameter;

    }

    public double distanceRightMotor(){
        // calcul de la distance en cm, roue droite
        return (rightMotor.getCurrentPosition()/ticksPerRevolution)*PI*wheelDiameter;
    }

    // Méthode pour éviter le problème du -180 qui se téléporte à 180 degrés
    private double notmalizeAngle(double angle){
        while (angle > 180){
            angle -= 360;
        }
        while (angle < -180){
            angle += 360;
        }
        return angle;
    }

    // Méthode pour tourner avec le IMU en autonome
    public void turnDegrees (TurnDirection direction, double degrees, double power) {
        // On s'assure que les moteurs sont à 0 avant de tourner
        leftMotor.setPower(0);
        rightMotor.setPower(0);

        // On remet les moteurs dans le bon mode
        leftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        // On va lire l'angle actuel
        double currentHeading = driveTrainHeading(AngleUnit.DEGREES);
        turnPower = Math.abs(power);

        if (direction == TurnDirection.RIGHT){
            // Si on veut virer à droite, on fait le heading moins l'angle désiré
            turnTargetHeading = currentHeading - degrees;
        } else {
            // Si on veut virer à gauche, on fait le heading plus l'angle désiré
            turnTargetHeading = currentHeading + degrees;
        }

        // Correction pour gérer le passage de -180 à 180 degrés

        turnTargetHeading = notmalizeAngle((turnTargetHeading));
        turning = true;
    }

    // Méthode qui fait tourner le robot jusqu'à atteindre l'angle voulu
    public void updateTurn() {
        if (!turning) {    // Si on ne tourne pas, quitter cette méthode
            return;
        }

        // On vérifie la direction actuelle du robot
        double currentHeading = driveTrainHeading(AngleUnit.DEGREES);
        // On calcule l'écart avec la direction voulue
        double error = notmalizeAngle(turnTargetHeading - currentHeading);

        if (Math.abs(error) <= TURN_TOLERANCE) {
            drive(0,0);        // Si on est en dedans de la tolérance, les moteurs arrêtent
            turning = false;
        }
        else {
            // La puissance est proportionnelle à l'erreur angulaire
            double turnCorrection = error * TURN_KP;
            // On limite la puissance à la valeur demandée dans l'autonome
            if (turnCorrection > turnPower) {
                turnCorrection = turnPower;
            }
            if (turnCorrection < -turnPower){
                turnCorrection = -turnPower;
            }

            drive(0, -turnCorrection); // On tourne en ralentissant à l'approche de la cible
        }
    }

    public boolean isTurning(){      // Méthode qui retourne si le robot est en train de tourner
        return turning;
    }
}
