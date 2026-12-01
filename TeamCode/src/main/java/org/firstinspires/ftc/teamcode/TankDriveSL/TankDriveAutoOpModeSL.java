package org.firstinspires.ftc.teamcode.TankDriveSL;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

//@Disabled
@Autonomous
public class TankDriveAutoOpModeSL extends LinearOpMode {
    TankDriveTrainSL drivetrain = new TankDriveTrainSL();

    @Override
    public void runOpMode() {
        drivetrain.init(hardwareMap);
        drivetrain.resetDriveEncoders();

        telemetry.addLine("Robot is ready");
        telemetry.update();

        waitForStart();
        if(isStopRequested()){
            return;
        }

        avancer(80,0.8);
        pause(500);
        tournerDroite(90,0.5);
        pause(1000);
        reculer(60,0.7);
    }
    public void avancer(double distance, double puissance){
        if(!opModeIsActive()) return;
        drivetrain.driveDistance(Math.abs(distance),puissance);

        while (opModeIsActive() && drivetrain.isDriveBusy()) {
            afficherTelemetrie("AVANCE");
            idle();
        }
    }

    public void reculer(double distance, double puissance){
        if(!opModeIsActive()) return;
        drivetrain.driveDistance(-Math.abs(distance),puissance);

        while (opModeIsActive() && drivetrain.isDriveBusy()) {
            afficherTelemetrie("RECULE");
            idle();
        }
    }

    public void tournerDroite(double angle, double puissance){
        if(!opModeIsActive()) return;

        drivetrain.turnDegrees(TankDriveTrainSL.TurnDirection.RIGHT, angle, puissance);

        while (opModeIsActive() && drivetrain.isTurning()){
            drivetrain.updateTurn();
            afficherTelemetrie("TOURNE A DROITE");
            idle();
        }
    }

    public void tournerGauche(double angle, double puissance){
        if(!opModeIsActive()) return;

        drivetrain.turnDegrees(TankDriveTrainSL.TurnDirection.LEFT, angle, puissance);

        while (opModeIsActive() && drivetrain.isTurning()){
            drivetrain.updateTurn();
            afficherTelemetrie("TOURNE A GAUCHE");
            idle();
        }
    }

    private  void pause (long milliseconds){
        sleep(milliseconds);
    }
    public void afficherTelemetrie(String manoeuvre){
        telemetry.addData("Manoeuvre", manoeuvre);
        telemetry.addData("Left Motor", drivetrain.leftMotorPosition());
        telemetry.addData("Right Motor", drivetrain.rightMotorPosition());
        telemetry.addData("Distance gauche", drivetrain.distanceLeftMotor());
        telemetry.addData("Distance droite", drivetrain.distanceRightMotor());
        telemetry.addData("Direction", drivetrain.driveTrainHeading(AngleUnit.DEGREES));
        telemetry.update();
    }
}
