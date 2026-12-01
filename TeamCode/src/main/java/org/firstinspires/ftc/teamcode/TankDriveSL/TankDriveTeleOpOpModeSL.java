package org.firstinspires.ftc.teamcode.TankDriveSL;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

//@Disabled
@TeleOp
public class TankDriveTeleOpOpModeSL extends OpMode {

    TankDriveTrainSL drivetrain = new TankDriveTrainSL();
    double forward,turn;

    @Override
    public void init() {
        drivetrain.init(hardwareMap);
        drivetrain.resetDriveEncoders();
    }

    @Override
    public void loop() {
        forward = -gamepad1.left_stick_y;
        //forward = (gamepad1.right_trigger - gamepad1.left_trigger);
        turn = gamepad1.right_stick_x;

        if (gamepad1.left_bumper || gamepad1.right_bumper){
            drivetrain.setSpeedMultiplier(0.4);
        }
        else{
            drivetrain.setSpeedMultiplier(1.0);
        }
        drivetrain.drive(forward,turn);

        telemetry.addData("Left Motor",drivetrain.leftMotorPosition());
        telemetry.addData("Right Motor",drivetrain.rightMotorPosition());
        telemetry.addData("Direction",drivetrain.driveTrainHeading(AngleUnit.DEGREES));
        telemetry.update();
    }

}
