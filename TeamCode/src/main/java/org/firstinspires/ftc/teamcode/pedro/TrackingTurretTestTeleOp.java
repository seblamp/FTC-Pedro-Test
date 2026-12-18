package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


//@Disabled
@TeleOp
public class TrackingTurretTestTeleOp extends OpMode {

    TourelleTracking tourelle = new TourelleTracking();
    double turretPower;
    private static final double maxPower = 0.15;

    boolean automaticMode = false;
    double turretTarget = 0.0;

    @Override
    public void init() {
        tourelle.init(hardwareMap);
    }

    @Override
    public void loop() {
        tourelle.updateTurretEncoder();

        if (gamepad1.aWasPressed()) {
            automaticMode = true;
            turretTarget = 0.0;
        }

        if (gamepad1.xWasPressed()) {
            automaticMode = true;
            turretTarget = 45.0;
        }

        if (gamepad1.bWasPressed()) {
            automaticMode = true;
            turretTarget = -45.0;
        }

        if (gamepad1.yWasPressed()) {
            automaticMode = false;
        }

        if (automaticMode) {
            tourelle.goToAngle(turretTarget);
        }

        else {
            turretPower = -gamepad1.right_stick_x * maxPower;

            if (tourelle.isTurretHomed()) {
                turretPower = tourelle.limitTurretRotation(turretPower);
            }
            tourelle.setTourellePower(turretPower);
        }

        telemetry.addData("Mode", automaticMode ? "AUTOMATIC" : "MANUAL");
        telemetry.addData("Target Angle", turretTarget);
        telemetry.addData("Angle Error", tourelle.getTurretError(turretTarget));
        telemetry.addData("Magnetic Switch", tourelle.isMagSwitchClosed());
        telemetry.addData("Turret Homed", tourelle.isTurretHomed());
        telemetry.addData("Turret Ticks", tourelle.getTurretTicks());
        telemetry.addData("Turret Angle", tourelle.getTurretAngle());
        telemetry.addData("Turret Power", tourelle.getTourellePower());

        telemetry.update();

    }
}
