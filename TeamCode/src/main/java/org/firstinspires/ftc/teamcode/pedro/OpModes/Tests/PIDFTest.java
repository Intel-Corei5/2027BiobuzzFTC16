package org.firstinspires.ftc.teamcode.pedro.OpModes.Tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name="PIDFTest")
public class PIDFTest extends OpMode {

    public DcMotorEx flywheelMotor;
    public DcMotorEx flywheelMotor2;
    public DcMotorEx backShooter;
    public double highVelocity = 1600;
    public double lowVelocity = 900;
    double currentTargetVelocity = highVelocity;
    double P = 0;
    double F = 0;
    double[] stepSizes = {10.0, 1.0, 0.1, 0.001, 0.0001};
    int stepIndex = 0;

    @Override
    public void init() {
        flywheelMotor = hardwareMap.get(DcMotorEx.class,"pollenShooter1");
        flywheelMotor2 = hardwareMap.get(DcMotorEx.class,"pollenShooter2");
        backShooter = hardwareMap.get(DcMotorEx.class, "backShooter");
        backShooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backShooter.setDirection(DcMotorSimple.Direction.REVERSE);
        flywheelMotor2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheelMotor2.setDirection(DcMotorSimple.Direction.FORWARD);
        flywheelMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheelMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        flywheelMotor2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        backShooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        telemetry.addLine("Init Complete");


    }

    @Override
    public void loop() {

        if(gamepad1.yWasPressed()){
            if(currentTargetVelocity== highVelocity){
                currentTargetVelocity = lowVelocity;
            } else {
                currentTargetVelocity = highVelocity;
            }
        }

        if(gamepad1.bWasPressed()){stepIndex = (stepIndex + 1) %stepSizes.length;}

        if(gamepad1.dpadLeftWasPressed()){
            F -= stepSizes[stepIndex];
        }
        if (gamepad1.dpadRightWasPressed()) {
            F += stepSizes[stepIndex];
        }
        if(gamepad1.dpadDownWasPressed()){
            P -= stepSizes[stepIndex];
        }
        if(gamepad1.dpadUpWasPressed()){
            P += stepSizes[stepIndex];
        }
        PIDFCoefficients pidfCoefficients = new PIDFCoefficients(P, 0, 0, F);
        flywheelMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        flywheelMotor2.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);
        backShooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfCoefficients);

        flywheelMotor.setVelocity(currentTargetVelocity);
        flywheelMotor2.setVelocity(currentTargetVelocity);
        backShooter.setVelocity(currentTargetVelocity);

        double currentVelocity = flywheelMotor.getVelocity();
        double errror = currentTargetVelocity - currentVelocity;


        telemetry.addData("TargetVelocity", currentTargetVelocity);
        telemetry.addData("CurrentVelocity","%.2f", currentVelocity);
        telemetry.addData("CurrentMotor1",flywheelMotor.getVelocity() );
        telemetry.addData("CurrentMotor2", flywheelMotor2);
        telemetry.addData("Error", "%.2f", errror);
        telemetry.addLine("--------------------------------------------");
        telemetry.addData("Tuning P", "%.4f (D-Pad U/D", P);
        telemetry.addData("Tuning F", "%.4f (D-Pad R/L", F);
        telemetry.addData("Step Size", "%.4f (B-Button)", stepSizes[stepIndex]);

    }
}
