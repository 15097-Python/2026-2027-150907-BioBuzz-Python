package org.firstinspires.ftc.teamcode.pedro;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.teamcode.TeleOp.TeleOp.timer;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;


public class PedoCommandLibrary {
    private DcMotorEx Launcher;
    private DcMotor intake;
    private Servo PollenGate;
    private ElapsedTime timer = new ElapsedTime();

    private double shoottime;
    private double intaketime;

    public PedoCommandLibrary(HardwareMap hardwareMap) {
        Launcher = hardwareMap.get(DcMotorEx.class, "Launcher");
        intake = hardwareMap.get(DcMotor.class, "intake");
        PollenGate = hardwareMap.get(Servo.class, "S1");
    }

    public Command shootBalls() {
        return Command.build()
                .setStart(() -> {
                    // executed on start

                    PollenGate.setPosition(.15);
                    shoottime = timer.milliseconds();

                })
                .setExecute(() -> {
                    intake.setPower(1);
                })
                .setDone(() -> {
                    if (shoottime + 1000 < timer.milliseconds()) return (true);
                    return (false);

                    // return true to end the command
                })
                .setEnd(endCondition -> {
                    // executed on end
                    PollenGate.setPosition(.3);
                    intake.setPower(0);
                });
    }
    public Command intakeBalls() {
        return Command.build()
                .setStart(() -> {
                    intake.setPower(1);
                    intaketime = timer.milliseconds();
                    // executed on start
                })
                .setExecute(() -> {
                    // executed on execute
                })
                .setDone(() -> {
                    if (intaketime + 1000 < timer.milliseconds()) return (true);
                    return (false);
                })
                .setEnd(endCondition -> {
                    // executed on end
                    intake.setPower(0);
                });
    }
}
