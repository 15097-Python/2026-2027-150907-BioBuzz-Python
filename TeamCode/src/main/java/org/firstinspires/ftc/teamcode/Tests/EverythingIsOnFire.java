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

        Servo PollenGate = hardwareMap.get(Servo.class, "S1");

        telemetry.addLine("HardwareMap works!");
        telemetry.update();

        waitForStart();
    }
}