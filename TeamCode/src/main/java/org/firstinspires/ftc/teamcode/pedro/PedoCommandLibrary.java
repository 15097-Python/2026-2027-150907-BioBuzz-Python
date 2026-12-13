package org.firstinspires.ftc.teamcode.pedro;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.teamcode.TeleOp.TeleOp.timer;

import com.pedropathing.ivy.Command;
import com.qualcomm.hardware.digitalchickenlabs.OctoQuad;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;


public class PedoCommandLibrary {
    private DcMotorEx Launcher;
    private DcMotor intake;
    private Servo PollenGate;
    private DcMotor transfer;
    private Servo PollenTurret;
    private Servo NectorTurret;
    private Servo NectorGate;
    private ElapsedTime timer = new ElapsedTime();

    private double shoottime;
    private double intaketime;

    public PedoCommandLibrary(HardwareMap hardwareMap) {
        this.Launcher = hardwareMap.get(DcMotorEx.class, "Launcher");
        this.intake = hardwareMap.get(DcMotor.class, "intake");
        this.transfer = hardwareMap.get(DcMotor.class, "transfer");
        this.PollenGate = hardwareMap.get(Servo.class, "S1");
        this.PollenTurret = hardwareMap.get(Servo.class, "S3");
        this.NectorGate = hardwareMap.get(Servo.class, "S2");
        this.NectorTurret = hardwareMap.get(Servo.class, "S4");
    }

    public Command shootBalls() {
        return Command.build()
                .setStart(() -> {
                    // executed on start

                    PollenGate.setPosition(3);
                    NectorGate.setPosition(3);

                    shoottime = timer.milliseconds();
                    intake.setPower(.5);
                    transfer.setPower(-1);

                })
                .setExecute(() -> {
                    if (shoottime + 3000 < timer.milliseconds()) {
                        PollenGate.setPosition(.15);
                        NectorGate.setPosition(.15);
                    }
                })
                .setDone(() -> {
                    if (shoottime + 5000 < timer.milliseconds()) return (true);
                    return (false);

                    // return true to end the command
                })
                .setEnd(endCondition -> {
                    // executed on end
                    PollenGate.setPosition(.3);
                    NectorGate.setPosition(.3);
                    intake.setPower(0);
                    transfer.setPower(0);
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
                    if (intaketime + 3000 < timer.milliseconds()) return (true);
                    return (false);
                })
                .setEnd(endCondition -> {
                    // executed on end
                    intake.setPower(0);
                });
    }
    public Command launchPower() {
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
    public Command turretAngle() {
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
