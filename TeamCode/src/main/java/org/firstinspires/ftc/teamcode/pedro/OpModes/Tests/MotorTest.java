// Jack Slayer, To test the shooter motor on BioBuzz Robot.

package org.firstinspires.ftc.teamcode.pedro.OpModes.Tests;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "MotorTest", group = "Test")
public class MotorTest extends LinearOpMode {

    @Override
    public void runOpMode() {
        DcMotorEx test;
        DcMotorEx test2;
        DcMotorEx test3;
        test = hardwareMap.get(DcMotorEx.class, "pollenShooter1");
        test2 = hardwareMap.get(DcMotorEx.class, "pollenShooter2");
        test3 = hardwareMap.get(DcMotorEx.class, "backShooter");
        double targetVelocityPollen = 1600;


        waitForStart();

        while(opModeIsActive()) {



            telemetry.update();
        }

    }
}
