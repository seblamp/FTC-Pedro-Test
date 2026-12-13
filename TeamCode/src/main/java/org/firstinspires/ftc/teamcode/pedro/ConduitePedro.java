package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.pedro.Constants;

public class ConduitePedro {

    private Follower follower;

    //Initialisation
    public void init(HardwareMap hardwareMap){
        follower =Constants.create(hardwareMap);
    }

    // Conduite en teleOp
    public void drive(double forward, double strafe, double rotate){
        follower.manual(forward,strafe,rotate);
    }

    // Update
    public void update(){
        follower.update();
    }

    // Informations de localisation
    public double getX() {
        return follower.pose().x();
    }

    public double getY() {
        return follower.pose().y();
    }

    public double getHeadingRadians() {
        return follower.pose().heading();
    }

    public double getHeading() {
        return Math.toDegrees(getHeadingRadians());
    }

}
