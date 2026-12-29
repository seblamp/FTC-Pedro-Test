package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.pedropathing.controllers.Controller;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class ConduitePedro {

    private Follower follower;
    private double fieldCentricOffset = Math.toRadians(180);  // pour que le field centric soit dans la bonne orientation
    private  double XBlueHive = 84;
    private  double YBlueHiveAudience = 50;
    private  double YBlueHivePlayers = 87;
    private double targetHeading = 0;

    // Heading Feedback de l'auto-tuning (fichier Constants.java)

    private Controller headingFeedback =
            ConstantsOlivier.foresightConfig.headingFeedback.get();
    private double headingLinear =
            ConstantsOlivier.foresightConfig.headingBrakeCoefficients.get().x();
    private double headingQuadratic =
            ConstantsOlivier.foresightConfig.headingBrakeCoefficients.get().y();

    // Heading Feedback de l'auto-tuning de Charlotte
    /*private Controller headingFeedback =
            ConstantsCharlou.foresightConfig.headingFeedback.get();
    private double headingLinear =
            ConstantsCharlou.foresightConfig.headingBrakeCoefficients.get().x();
    private double headingQuadratic =
            ConstantsCharlou.foresightConfig.headingBrakeCoefficients.get().y();*/

    /*private Controller headingFeedback =
            Constants.foresightConfig.headingFeedback.get();
    private double headingLinear =
            Constants.foresightConfig.headingBrakeCoefficients.get().x();
    private double headingQuadratic =
            Constants.foresightConfig.headingBrakeCoefficients.get().y();*/

    //Initialisation

    public void init(HardwareMap hardwareMap){
        follower = ConstantsOlivier.create(hardwareMap);
    }

    /*public void init(HardwareMap hardwareMap){
        follower = ConstantsCharlou.create(hardwareMap);
    }*/
    
    /*public void init(HardwareMap hardwareMap){
        follower =Constants.create(hardwareMap);
    }*/

    //Décider de l'alliance
    public void allianceColor(boolean blueAlliance) {
        if (blueAlliance) {
            fieldCentricOffset = Math.toRadians(180);
        } else {
            fieldCentricOffset = 0;
        }
    }

    // Calcul du heading vers le Blue Hive
    public double calculateHiveHeading(boolean playerSide) {
        double hiveY;
        if (playerSide) {
            hiveY = YBlueHivePlayers;
        } else {
            hiveY = YBlueHiveAudience;
        }
        double deltaX = XBlueHive - getX();
        double deltaY = hiveY - getY();
        return Math.atan2(deltaY, deltaX);
    }

    //Tracking de l'ouverture des hive selon le côté où il est levé
    public void driveTracking(double forward, double strafe, boolean fieldOriented, boolean playerSide) {
        targetHeading = calculateHiveHeading(playerSide);

        DrivePowers powers;
        if (fieldOriented) {
            powers = ManualDrive.fieldCentric(forward, strafe, 0, follower.pose().heading(), fieldCentricOffset);
        } else {
            powers = new DrivePowers(forward, strafe, 0);
        }
        powers = ManualDrive.headingLock(
                follower, headingFeedback, powers, targetHeading, headingLinear, headingQuadratic);
        follower.manual(powers);
    }


    // Conduite en Robot Centric
    public void drive(double forward, double strafe, double rotate){
        follower.manual(forward,strafe,rotate);
    }

    // Conduite en Field Centric
    public void driveFieldCentric(double forward, double strafe, double rotate){
        DrivePowers powers = ManualDrive.fieldCentric(forward,strafe,rotate,follower.pose().heading(),fieldCentricOffset);

        follower.manual(powers);
    }

    //Conduire robot oriented avec un hold (Robot lutte pour rester en place)
    public void driveHold (double forward, double strafe, double rotate){
        ManualDrive.driveOrHold(follower,forward,strafe,rotate);
    }

    //Conduire field oriented avec un hold (Robot lutte pour rester en place)
    public void driveFieldCentricHold (double forward, double strafe, double rotate){
        DrivePowers powers = ManualDrive.fieldCentric(forward,strafe,rotate,follower.pose().heading(),fieldCentricOffset);
        ManualDrive.driveOrHold(follower,powers);
    }


    // Update
    public void update(){
        follower.update();
    }

    // Informations de localisation

    public double getTargetHeading() {
    return Math.toDegrees(targetHeading);
    }

    public double getX() {
        Pose robotPose = follower.pose();
        return robotPose.x();
    }

    public double getY() {
        Pose robotPose = follower.pose();
        return robotPose.y();
    }

    public double getHeadingRadians() {
        Pose robotPose = follower.pose();
        return robotPose.heading();
    }

    public double getHeading() {
        return Math.toDegrees(getHeadingRadians());
    }


    // Créer la pose du robot
    public void setPose(Pose robotPose) {
        follower.setPose(robotPose);
    }


    //Réinitialisation pinpoint au complet
    public void resetPinpoint(){
        Pose resetPinpoint = new Pose(133,8,Math.toRadians(90));
        follower.setPose(resetPinpoint);
    }

    //Réinitialisation du heading
    // Réinitialisation du heading seulement

    public void resetYaw() {
        Pose robotPose = follower.pose();
        Pose resetYaw = new Pose(robotPose.x(), robotPose.y(), 0);
        follower.setPose(resetYaw);
    }



}
