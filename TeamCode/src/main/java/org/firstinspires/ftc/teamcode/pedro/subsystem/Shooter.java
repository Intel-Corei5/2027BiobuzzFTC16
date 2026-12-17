package org.firstinspires.ftc.teamcode.pedro.subsystem;

import static android.os.SystemClock.sleep;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.ivy.Command;
import com.qualcomm.hardware.dfrobot.HuskyLens;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.hardware.dfrobot.HuskyLens;
import org.firstinspires.ftc.robotcore.external.Telemetry;

public class Shooter {
    private Servo RightPollenGate ;
    private Servo LeftPollenGate;
    private DcMotorEx RightPollenMotor;
    private DcMotorEx LeftPollenMotor;
    private CRServo armLeft;
    private double pollenGateClosed = 1;
    private double pollenGateOpened = 0;
    private double targetVelocityPollen = 1600;
    private double currentVelocity;
    private ElapsedTime shotTimer = new ElapsedTime();
    private double shotSeconds;
    private HuskyLens huskyLens;



    public Shooter(HardwareMap hardwareMap) {
        huskyLens = hardwareMap.get(HuskyLens.class, "huskylens");
        RightPollenMotor = hardwareMap.get(DcMotorEx.class, "pollenShooter1");
        LeftPollenMotor = hardwareMap.get(DcMotorEx.class, "pollenShooter2");
        armLeft  = hardwareMap.get(CRServo.class, "intakeArmLeft");
        RightPollenGate = hardwareMap.get(Servo.class, "RightPollenGate");
        //LeftPollenGate =


    }



    public void powerHandling(Gamepad gamepad) {
        if (gamepad.left_bumper) {
            targetVelocityPollen  -= 50;
        } else if (gamepad.right_bumper) {
            targetVelocityPollen += + 50;
        } else {
            targetVelocityPollen = 1600;
        }

    }
    public void arm(Gamepad gamepad){
        if(gamepad.dpad_down){
            armLeft.setPower(.3);
        }else{
            armLeft.setPower(-1);
        }
    }

    public static Command autoPollen(DcMotorEx PollenMotor, Servo PollenServo, double pollenGateClosed, double pollenGateOpened, double targetVelocityPollen,  ElapsedTime shotTimer, double shotSeconds) {

        return Command.build()
                .setStart(() -> PollenServo.setPosition(pollenGateClosed) )
                .setExecute(() -> {PollenMotor.setVelocity(targetVelocityPollen);
                 if (PollenMotor.getVelocity() >= targetVelocityPollen){
                     shotTimer.reset();
                     PollenServo.setPosition(pollenGateOpened);
                 }
                 })
                .setDone(() -> shotTimer.seconds() >= shotSeconds)
                .setEnd(endCondition -> {
                    PollenServo.setPosition(pollenGateClosed);
                    PollenMotor.setVelocity(0);
                })
                .requiring(PollenMotor, PollenServo);
    }

}

