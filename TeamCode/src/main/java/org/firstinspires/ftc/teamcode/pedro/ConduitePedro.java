package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class ConduitePedro {

    private Follower follower;

    //Initialisation
    public void init(HardwareMap hardwareMap){
        follower =Constants.create(hardwareMap);
    }

    // Conduite en Robot Centric
    public void drive(double forward, double strafe, double rotate){
        follower.manual(forward,strafe,rotate);
    }

    // Conduite en Field Centric
    public void driveFieldCentric(double forward, double strafe, double rotate){
        DrivePowers powers = ManualDrive.fieldCentric(forward,strafe,rotate,follower.pose().heading());

        follower.manual(powers);
    }

    // Update
    public void update(){
        follower.update();
    }

    // Informations de localisation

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


    //Passer le pose de l'autonome au TeleOp
    public void OpModeStorage() {
        Pose autonomousEndPose = new Pose(0, 0, 0);

    }


    //Réinitialisation pinpoint au complet
    public void resetPinpoint(){
        Pose resetPinpoint = new Pose(0,0,0);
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
