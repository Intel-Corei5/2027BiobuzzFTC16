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

    //Servo NecterServo;
    private Servo PollenServo;
    //DcMotorEx NecterMotor;
    private DcMotorEx PollenMotor;
    private CRServo armLeft;
    //private double necterGateClosed = 1;
    //private double necterGateOpened = 0;
    private double pollenGateClosed = 1;
    private double pollenGateOpened = 0;
    private double targetVelocityPollen = 1600;
    //private double targetVelocityNecter = 1725;
    private double currentVelocity;
    private ElapsedTime shotTimer = new ElapsedTime();
    private double shotSeconds;

    private HuskyLens huskyLens;



    public Shooter(HardwareMap hardwareMap) {
        huskyLens = hardwareMap.get(HuskyLens.class, "huskylens");
        PollenMotor = hardwareMap.get(DcMotorEx.class, "pollenShooter");
        PollenServo = hardwareMap.get(Servo.class, "pollenGate");
        armLeft  = hardwareMap.get(CRServo.class, "intakeArmLeft");
        PIDFCoefficients pidfpollenCoeffeciants = new PIDFCoefficients(27, 0, 0, 13);
        PIDFCoefficients pidfNecterCoeffeciants = new PIDFCoefficients(1.33199187, 0.133199187, 0, 13.319918699);
        PollenServo.setPosition(pollenGateClosed);
        PollenMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        armLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        PollenMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,pidfpollenCoeffeciants);

    }


    //public void rapidNecter(Gamepad gamepad) {

        //NecterMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        //if (gamepad.right_trigger_pressed) {
            //NecterMotor.setVelocity(targetVelocityNecter);

           // if (NecterMotor.getVelocity() >= targetVelocityNecter) {
               // NecterServo.setPosition(necterGateOpened);
            //}

       // } else {
           // NecterServo.setPosition(necterGateClosed);
            //NecterMotor.setVelocity(0);
        //}
   // }


    public void rapidPollen(Gamepad gamepad) {
        if (gamepad.left_trigger_pressed) {
            PollenMotor.setVelocity(targetVelocityPollen);

            if (PollenMotor.getVelocity() >= targetVelocityPollen) {
                PollenServo.setPosition(pollenGateOpened);
            }
        } else {
            PollenServo.setPosition(pollenGateClosed);
            PollenMotor.setVelocity(0);
        }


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
    public void telemetry(){
        telemetry.addData("Velocity",PollenMotor.getVelocity());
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

