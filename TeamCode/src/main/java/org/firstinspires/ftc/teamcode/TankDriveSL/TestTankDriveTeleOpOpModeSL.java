package org.firstinspires.ftc.teamcode.TankDriveSL;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
@Disabled
@TeleOp
public class TestTankDriveTeleOpOpModeSL extends OpMode {

    // on appelle notre classe TestTankDriveTrainSL
    TestTankDriveTrainSL drivetrain = new TestTankDriveTrainSL();
    double forward,turn;         // variables pour le drivetrain

    @Override
    public void init() {    // Init sur le Driver Hub
        drivetrain.init(hardwareMap); // On initialise le matériel
        drivetrain.resetDriveEncoders(); // On reset les encodeurs de tous les moteurs
    }

    @Override
    public void loop() {
        /* -----------------------------Contrôles------------------------------------------
        Avance/recule : joystick de gauche ou gâchette droite et gauche
        Tourne : joystick de droite
        Ralentir robot : bumper gauche ou droite
        */

        // Contrôles de la base
        //Choisir une des deux options pour avancer et reculer
        forward = -gamepad1.left_stick_y;
        //forward = (gamepad1.right_trigger - gamepad1.left_trigger);
        // enlever le commentaire pour activer
        turn = gamepad1.right_stick_x;

        if (gamepad1.left_bumper || gamepad1.right_bumper){
            drivetrain.setSpeedMultiplier(0.4);
        }
        else{
            drivetrain.setSpeedMultiplier(1.0);
        }
        drivetrain.drive(forward,turn);

        // Télémétrie des moteurs et du gyro
        telemetry.addData("Left Motor",drivetrain.leftMotorPosition());
        telemetry.addData("Right Motor",drivetrain.rightMotorPosition());
        telemetry.addData("Direction",drivetrain.driveTrainHeading(AngleUnit.DEGREES));
        telemetry.update();
    }
}
