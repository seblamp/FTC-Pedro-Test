package org.firstinspires.ftc.teamcode.ExempleProgram.Vision;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

public class AprilTagClusterDetect {

    AprilTagProcessor aprilTag;
    private VisionPortal visionPortal;

    public void init(HardwareMap hwMap){
            aprilTag = AprilTagProcessor.easyCreateWithDefaults();

        visionPortal = VisionPortal.easyCreateWithDefaults(
                hwMap.get(WebcamName.class, "webcam"), aprilTag);

    }

}
