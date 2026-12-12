package org.firstinspires.ftc.teamcode.Tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name="fire")
public class EverythingIsOnFire extends LinearOpMode {

    @Override
    public void runOpMode() {

        telemetry.addLine("Testing HardwareMap");
        telemetry.update();

        DcMotor transfer = hardwareMap.get(DcMotor.class, "transfer");
        Servo PollenGate = hardwareMap.get(Servo.class, "S1");
        DcMotor intake = hardwareMap.get(DcMotor.class, "intake");

        telemetry.addLine("HardwareMap works!");
        telemetry.update();

        waitForStart();
        while(opModeIsActive()){
            PollenGate.setPosition(.15);
            intake.setPower(1);
            if(gamepad1.b){
                transfer.setPower(.6);
            }else {
                transfer.setPower(-1);
            }
        }
    }
}