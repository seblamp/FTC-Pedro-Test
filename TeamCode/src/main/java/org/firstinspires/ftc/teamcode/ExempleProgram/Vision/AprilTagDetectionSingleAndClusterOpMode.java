package org.firstinspires.ftc.teamcode.ExempleProgram.Vision;


import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

@Disabled
@TeleOp
public class AprilTagDetectionSingleAndClusterOpMode extends OpMode {

    AprilTagDetectionSingleAndCluster vision = new AprilTagDetectionSingleAndCluster();


    @Override
    public void init() {
        vision.init(hardwareMap, telemetry);
    }

    @Override
    public void loop(){
        vision.update();
        telemetry.addData("Nombre de detections", vision.getDetectedTags().size());

        for (AprilTagDetection detection : vision.getDetectedTags()){
            vision.displayDetectionTelemetry(detection);
        }
        AprilTagSingleDetection singleTag = vision.getTagBySpecificId(30);
        telemetry.addData("Tag 30 detected", singleTag != null);

        AprilTagClusterDetection cluster = vision.getClusterByName("RED SCORING");
        telemetry.addData("RED SCORING detected", cluster != null);

        telemetry.update();

    }

    @Override
    public void stop() {
        vision.stop();
    }
}
