package org.firstinspires.ftc.teamcode.pedro;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.teamcode.TeleOp.TeleOp.timer;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;


public class PedoCommandLibrary {
    public DcMotorEx Launcher = hardwareMap.get(DcMotorEx.class, "Launcher");
    public DcMotor intake = hardwareMap.get(DcMotor.class, "intake");
    public Servo PollenGate = hardwareMap.get(Servo.class, "S1");
    public Servo NectorGate = hardwareMap.get(Servo.class, "S2");
    public Servo PollenTurret = hardwareMap.get(Servo.class, "S3");
    public Servo NectorTurret = hardwareMap.get(Servo.class, "S4");
    public DcMotorEx BR = hardwareMap.get(DcMotorEx.class, "BR");
    public DcMotorEx BL = hardwareMap.get(DcMotorEx.class, "BL");
    public DcMotorEx FL = hardwareMap.get(DcMotorEx.class, "FL");
    public DcMotorEx FR = hardwareMap.get(DcMotorEx.class, "FR");
    public ElapsedTime timer = new ElapsedTime();
    public double shoottime;
    public double intaketime;
    Command shootBalls = Command.build()
            .setStart(() -> {
                // executed on start

                PollenGate.setPosition(.15);
                shoottime = timer.milliseconds();

            })
            .setExecute(() -> {
                intake.setPower(1);
            })
            .setDone(() -> {
                if(shoottime+1000<timer.milliseconds())return(true);
                return (false);

                // return true to end the command
            })
            .setEnd(endCondition -> {
                // executed on end
                PollenGate.setPosition(.3);
                intake.setPower(0);
            });

    Command intakeBalls = Command.build()
            .setStart(() -> {
                intake.setPower(1);
                // executed on start
            })
            .setExecute(() -> {
                // executed on execute
            })
            .setDone(() -> {
                // return true to end the command
                return false;
            })
            .setEnd(endCondition -> {
                // executed on end
                intake.setPower(0);
            });
}
