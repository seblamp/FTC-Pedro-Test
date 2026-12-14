package org.firstinspires.ftc.teamcode.ExempleProgram;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class MoteurPositions {

    private DcMotorEx  motorPosition;

    private int position1 = 0;
    private int position2 = 500;

    private boolean secondPosition = false;

    public void init(HardwareMap hwMap){
        motorPosition = hwMap.get(DcMotorEx.class, "motorPosition");
        motorPosition.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        motorPosition.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        motorPosition.setTargetPosition(position1);

        motorPosition.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motorPosition.setPower(0);
    }

    public void changePosition(){
        secondPosition = !secondPosition;
        if (secondPosition){
            motorPosition.setTargetPosition(position2);
        }
        else {
            motorPosition.setTargetPosition(position1);
        }
        motorPosition.setPower(0.5);
    }

    public int getmotorPositionPosition(){
        return motorPosition.getCurrentPosition();
    }

    public int targetPosition(){
        return motorPosition.getTargetPosition();
    }
}
