package org.firstinspires.ftc.teamcode.ExempleProgram.Vision;

import android.util.Size;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;
import java.util.Locale;

import java.util.ArrayList;
import java.util.List;

public class AprilTagDetectionSingleAndCluster {

    private AprilTagProcessor aprilTagProcessor;
    private VisionPortal visionPortal;
    private List<AprilTagDetection> detectedTags = new ArrayList<>();
    private Telemetry telemetry;

public void init(HardwareMap hwMap, Telemetry telemetry){
    this.telemetry = telemetry;

    aprilTagProcessor = new AprilTagProcessor.Builder()
            .setDrawTagID(true)
            .setDrawTagOutline(true)
            .setDrawAxes(true)
            .setDrawCubeProjection(true)
            .setOutputUnits(DistanceUnit.CM, AngleUnit.DEGREES)
            .build();

    VisionPortal.Builder builder = new VisionPortal.Builder();
    builder.setCamera(hwMap.get(WebcamName.class,"Webcam 1"));
    builder.setCameraResolution(new Size(640,480));
    builder.addProcessor(aprilTagProcessor);

    visionPortal = builder.build();
}
public void update(){
    detectedTags = aprilTagProcessor.getDetections();
    }
public List<AprilTagDetection> getDetectedTags(){
    return detectedTags;
}

    public void displayDetectionTelemetry(AprilTagDetection detectedID){
    if (detectedID == null){return;}
        if (detectedID instanceof AprilTagSingleDetection) {

            AprilTagSingleDetection singleDet =
                    (AprilTagSingleDetection) detectedID;

            if (singleDet.metadata != null) {
                telemetry.addData("ID", singleDet.id);
                telemetry.addData("Name", singleDet.metadata.name);
            } else {
                telemetry.addData("Unknown ID", singleDet.id);
                telemetry.addData("Center X", singleDet.center.x);
                telemetry.addData("Center Y", singleDet.center.y);
            }

        } else if (detectedID instanceof AprilTagClusterDetection) {

            AprilTagClusterDetection clusterDet =
                    (AprilTagClusterDetection) detectedID;

            telemetry.addData("Cluster", clusterDet.metadata.name);
            telemetry.addData("Percent found", clusterDet.percentClusterFound);
        }

        if (detectedID.ftcPose != null) {
            telemetry.addLine(String.format(Locale.US, "XYZ %6.1f %6.1f %6.1f (cm)",
                    detectedID.ftcPose.x, detectedID.ftcPose.y, detectedID.ftcPose.z));

            telemetry.addLine(String.format(Locale.US,"PRY %6.1f %6.1f %6.1f (deg)",
                    detectedID.ftcPose.pitch, detectedID.ftcPose.roll, detectedID.ftcPose.yaw));

            telemetry.addLine(String.format(Locale.US,"RBE %6.1f %6.1f %6.1f (cm, deg, deg)",
                    detectedID.ftcPose.range, detectedID.ftcPose.bearing, detectedID.ftcPose.elevation));
        }
    }

public AprilTagSingleDetection getTagBySpecificId(int id){
    for (AprilTagDetection detection : detectedTags) {
        if (detection instanceof AprilTagSingleDetection) {

            AprilTagSingleDetection singleDet =
                    (AprilTagSingleDetection) detection;

            if (singleDet.id == id) {
                return singleDet;
            }
        }
    }
    return null;
}

    public AprilTagClusterDetection getClusterByName(String name) {
        for (AprilTagDetection detection : detectedTags) {
            if (detection instanceof AprilTagClusterDetection) {

                AprilTagClusterDetection clusterDet =
                        (AprilTagClusterDetection) detection;

                if (clusterDet.metadata.name.equals(name)) {
                    return clusterDet;
                }
            }
        }
        return null;
    }

public void stop(){
    if (visionPortal != null){
        visionPortal.close();
    }
}
}
