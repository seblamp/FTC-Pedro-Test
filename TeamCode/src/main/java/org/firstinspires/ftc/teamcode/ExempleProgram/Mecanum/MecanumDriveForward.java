package org.firstinspires.ftc.teamcode.ExempleProgram.Mecanum;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class MecanumDriveForward {

    /* ------------------------------------------------------------------------------------------
    -----------------------------------VARIABLES -----------------------------------------------*/
    private DcMotor frontLeft, backLeft, frontRight, backRight; // Déclaration des moteurs
    private IMU imu; // Déclaration du Gyro du Control Hub
    private double targetHeading; // Variable pour la correction en ligne droite
    private boolean holdingHeading = false;
    // Variable pour vérifier si on était déjà en train de rouler en ligne droite avec un heading
    private static final double DRIVE_KP = 0.03;
    // Variable qui gère l'ampleur de la correction en ligne droite

    /* ------------------------------------------------------------------------------------------
    -----------------------------INITIALISATION DU MATÉRIEL ------------------------------------*/

    // Méthode qui initialise les moteurs et le IMU
    public void init (HardwareMap hwMap) {
        // Les noms doivent être identiques à la configuration sur le Driver Hub
        frontLeft = hwMap.get(DcMotor.class, "frontLeft");
        backLeft = hwMap.get(DcMotor.class, "backLeft");
        frontRight = hwMap.get(DcMotor.class, "frontRight");
        backRight = hwMap.get(DcMotor.class, "backRight");

        // Observer la base lorsqu'elle avance et inverser les moteurs au besoin
        frontLeft.setDirection(DcMotorSimple.Direction.FORWARD);
        backLeft.setDirection(DcMotorSimple.Direction.FORWARD);
        frontRight.setDirection(DcMotorSimple.Direction.FORWARD);
        backRight.setDirection(DcMotorSimple.Direction.FORWARD);

        // Les moteurs utilisent leur PID interne pour maintenir la vitesse demandée
        frontLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        // Les moteurs freinent quand le power demandé est de 0
        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        imu = hwMap.get(IMU.class, "imu");
        // imu devrait être le nom par défaut dans la configuration du Driver Hub
        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
            RevHubOrientationOnRobot.LogoFacingDirection.RIGHT,
        // Changer UP et RIGHT pour ce que vous avez réellement sur votre robot
            RevHubOrientationOnRobot.UsbFacingDirection.UP
        );
        // Le Control Hub devrait toujours être aligné à la structure du robot
        imu.initialize(new IMU.Parameters(RevOrientation));
    }

    /* -----------------------------------------------------------------------------------------
    ---------------------------DÉPLACEMENT DE LA BASE -----------------------------------------*/

    // Méthode pour la base en RobotOriented
    // déclaration des variables
    public void drive (double forward, double strafe, double rotate) {
        // Formules qui gèrent le power aux roues.
        double frontLeftPower = forward - strafe - rotate;
        double backLeftPower = forward + strafe - rotate;
        double frontRightPower = forward + strafe + rotate;
        double backRightPower = forward - strafe + rotate;

        // 1. Tester avance/recule et inverser les moteurs au besoin
        // 2. Tester le strafe et inverser le signe du joystick au besoin
        // 3. Tester la rotation et inverser le signe du joystick au besoin

        double maxPower = 1.0;
        double maxSpeed = 1.0; // Ajustement de la vitesse maximale au besoin
        maxPower = Math.max(maxPower, Math.abs(frontLeftPower));
        // On trouve le plus grand power demandé par les 4 moteurs.
        maxPower = Math.max(maxPower, Math.abs(backLeftPower));
        // Le minimum est 1.0 et on divise uniquement si on a un input plus grand que 1.0
        maxPower = Math.max(maxPower, Math.abs(frontRightPower));
        maxPower = Math.max(maxPower, Math.abs(backRightPower));

        // Calcul du power de chaque moteur qui ne peut pas dépasser 1.0
        frontLeft.setPower(maxSpeed * (frontLeftPower / maxPower));
        backLeft.setPower(maxSpeed * (backLeftPower / maxPower));
        frontRight.setPower(maxSpeed * (frontRightPower / maxPower));
        backRight.setPower(maxSpeed * (backRightPower / maxPower));
    }

    // Méthode pour piloter en Field Oriented
    public void driveFieldRelative(double forward, double strafe, double rotate) {
        double theta = Math.atan2(forward, strafe);
        // On transforme les valeurs en coordonnées polaires avec de la trigonométrie
        double r = Math.hypot(strafe, forward);

        theta = AngleUnit.normalizeRadians(theta +
            imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS));

        // retransformation en coordonnées cartésiennes
        double newForward = r * Math.sin(theta);
        double newStrafe = r * Math.cos(theta);
        this.drive(newForward, newStrafe, rotate);
        // On appelle la méthode drive avec les nouvelles variables
    }

    /*---------------------------------------------------------------------------------------
    ------------------------------------MÉTHODES DU IMU --------------------------------------*/

    // Méthode pour connaître le heading (le Yaw) actuel du robot
    public double getHeading() {
        return imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
    }

    // Méthode pour remettre l'orientation du robot à zéro
    public void resetYaw() {
        imu.resetYaw();
    }

    /*----------------------------------------------------------------------------------------------
    -----------------------------TÉLÉOP : CORRECTION LIGNE DROITE ------------------------------*/

    // Méthode qui démarre la correction en ligne droite
    public void startHoldingHeading() {
        targetHeading = getHeading();       // Le heading initial devient le target heading
        holdingHeading = true;
        // La condition "es-tu en train de rouler droit ?" devient vraie
    }

    // Méthode qui arrête la correction de la ligne droite
    public void stopHoldingHeading() {
        holdingHeading = false;
        // La condition "es-tu en train de rouler droit ?" redevient fausse
    }

    // Méthode pour que le robot vérifie si la correction en ligne droite est active
    public boolean isHoldingHeading() {
        return holdingHeading;        // Retourne cette variable true or false
    }

    // Méthode qui calcule l'erreur entre le target et la réalité
    public double headingError() {
        return AngleUnit.normalizeDegrees(targetHeading - getHeading());
        // Ajuste la valeur de l'Angle au cas où on passe de 180 à -180 degrés
    }

    // Méthode qui transforme l'erreur du heading en power que les moteurs vont avoir
    public double headingCorrection() {
        return headingError() * DRIVE_KP;
        // Exemple : 3 degrés d'erreur * 0.03 = 0.09 de power de plus ou moins pour le moteur
    }

    // Méthode pour avoir le heading du robot de -180° à 180° ou de -π à π
    public double BotHeading(AngleUnit angleUnit) {
        return imu.getRobotYawPitchRollAngles().getYaw(angleUnit);
    }
}
