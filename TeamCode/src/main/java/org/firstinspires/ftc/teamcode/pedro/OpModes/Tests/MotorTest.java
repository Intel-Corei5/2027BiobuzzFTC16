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

    private DcMotorEx test4;

    @Override
    public void runOpMode() {


        test4 = hardwareMap.get(DcMotorEx.class, "intake");
        test4.setMode(DcMotor.RunMode.RUN_USING_ENCODER);


        waitForStart();

        while(opModeIsActive()) {

            if(gamepad1.a){
                test4.setVelocity(1000);
            }

            telemetry.update();
        }

    }
}
