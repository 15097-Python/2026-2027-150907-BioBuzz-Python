package org.firstinspires.ftc.teamcode.Auto;

import static org.firstinspires.ftc.teamcode.Octomom.OctomomInitialization.OctomomInitializations;

import com.qualcomm.hardware.digitalchickenlabs.OctoQuad;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.Octomom.OctoQuadFWv3;

@com.qualcomm.robotcore.eventloop.opmode.Autonomous(name = "PushAuto")
public class PushAuto extends LinearOpMode {

    public static int endautoposx = 0;
    public static int endautoposy = 0;
    public static float endautorot = 0;
    @Override
    public void runOpMode() throws InterruptedException {
        DcMotorEx BR = hardwareMap.get(DcMotorEx.class, "BR");
        DcMotorEx BL = hardwareMap.get(DcMotorEx.class, "BL");
        DcMotorEx FL = hardwareMap.get(DcMotorEx.class, "FL");
        DcMotorEx FR = hardwareMap.get(DcMotorEx.class, "FR");
        FL.setDirection(DcMotor.Direction.REVERSE);
        BL.setDirection(DcMotor.Direction.REVERSE);
        FR.setDirection(DcMotor.Direction.FORWARD);
        BR.setDirection(DcMotor.Direction.FORWARD);
        BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        OctoQuad oq =  hardwareMap.get(OctoQuad.class, "OctoQuadFWv3");
        OctoQuad.LocalizerDataBlock localizer;
        localizer = new OctoQuad.LocalizerDataBlock();
        OctomomInitializations(oq);
        waitForStart();
        while(opModeIsActive()){
            FL.setPower(1);
            FR.setPower(1);
            BR.setPower(1);
            BL.setPower(1);
        }
        endautoposx = localizer.posX_mm;
        endautoposy = localizer.posY_mm;
        endautorot = localizer.heading_rad;
        telemetry.addLine("stopping");
        telemetry.update();
    }
}
