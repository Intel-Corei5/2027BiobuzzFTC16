package org.firstinspires.ftc.teamcode.pedro.OpModes;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.pedro.subsystem.Intake;
import org.firstinspires.ftc.teamcode.pedro.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.pedro.Constants;

// Stuff in which needs to be done and can be done while they are rebuilding the robot.
// 1. Cameras
// 2. TeleOp (Can be programmed and not tested
// 3. A slam dunk auto.
@TeleOp(name = "RobotCentricTeleOp")
public class RobotCentricTeleOp extends OpMode {

    private Follower follower;
    private Intake Intake;
    private Shooter Shooter;


    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        Intake =  new Intake(hardwareMap);
        Shooter = new Shooter(hardwareMap);
    }

    @Override
    public void loop() {
        follower.manual(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x
        );

        follower.update();
        Shooter.arm(gamepad2);
        Intake.intake(gamepad2);
        Shooter.rapidPollen(gamepad2);

    }
}