//Crosby//Jack//Crosby
package org.firstinspires.ftc.teamcode.TeleOp;
import static org.firstinspires.ftc.teamcode.Auto.PushAuto.endautoposx;
import static org.firstinspires.ftc.teamcode.Auto.PushAuto.endautoposy;
import static org.firstinspires.ftc.teamcode.Auto.PushAuto.endautorot;
import static org.firstinspires.ftc.teamcode.DrivetrainMath.MotorpowerInputMath.MotorPowerArray;
import static org.firstinspires.ftc.teamcode.Octomom.OctomomInitialization.OctomomInitializations;
import static org.firstinspires.ftc.teamcode.Turrets.B29Math.AimerMath;
import static org.firstinspires.ftc.teamcode.Turrets.B29Math.distane;
import static org.firstinspires.ftc.teamcode.Publiouos.Variables.*;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.hardware.digitalchickenlabs.OctoQuad;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.DrivetrainMath.AccelLimit;

import org.firstinspires.ftc.teamcode.Octomom.OctoQuadFWv3;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "!TeleOp")
@Config
public class TeleOp extends LinearOpMode {
  public static Boolean normalTelemetry = false;
  public static Boolean pidfTelemetry = false;
  final double motorMaxVelocity = 2400;//2400
  public AccelLimit yStick = new AccelLimit();
  public AccelLimit xStick = new AccelLimit();
  public AccelLimit turn = new AccelLimit();
  public double launcherVelocityoffset;
  public double turretAimOffset;
  public short xoffset = 0;
  public short yoffset = 0;
  public float rotationoffset = 0;
  public double intakepower = 0;
  public double transferpower = 0;
  public static Boolean red;
  public static ElapsedTime timer = new ElapsedTime();
  public static double ppp = 250;
  public static double f = 12.25;
  public static double firepoweradd = 1806.75676;
  public static double firepowermultiplier = 0.108108;


  @Override
  public void runOpMode(){
    telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
    //setting motors up
    DcMotorEx Launcher = hardwareMap.get(DcMotorEx.class, "Launcher");
    Launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    DcMotor intake = hardwareMap.get(DcMotor.class, "intake");
    DcMotor transfer = hardwareMap.get(DcMotor.class, "transfer");
    Servo PollenGate = hardwareMap.get(Servo.class, "S1");
    Servo NectorGate = hardwareMap.get(Servo.class, "S2");
    Servo PollenTurret = hardwareMap.get(Servo.class, "S3");
    Servo NectorTurret = hardwareMap.get(Servo.class, "S4");

    DcMotorEx BR = hardwareMap.get(DcMotorEx.class, "BR");
    DcMotorEx BL = hardwareMap.get(DcMotorEx.class, "BL");
    DcMotorEx FL = hardwareMap.get(DcMotorEx.class, "FL");
    DcMotorEx FR = hardwareMap.get(DcMotorEx.class, "FR");
    OctoQuad oq =  hardwareMap.get(OctoQuad.class, "OQ");
    OctoQuad.LocalizerDataBlock localizer;
    localizer = new OctoQuad.LocalizerDataBlock();

    FL.setDirection(DcMotor.Direction.REVERSE);
    BL.setDirection(DcMotor.Direction.REVERSE);
    FR.setDirection(DcMotor.Direction.FORWARD);
    BR.setDirection(DcMotor.Direction.FORWARD);
    BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    BL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    OctomomInitializations(oq);
    if (gamepad1.b) red = true;
    if (gamepad1.x) red = false;

    if(robotMMPosX == 0 && robotMMPosY == 0) {
      if (red) {
        oq.setLocalizerPose(-1600, 958, 0);
      } else {
        oq.setLocalizerPose(1600, -958, (float) (Math.PI));
      }
    }else {
      oq.setLocalizerPose(endautoposx, endautoposy, endautorot);
      telemetry.addLine("Auto Ran");
    }
    telemetry.addData("red",red);
    telemetry.update();
    waitForStart();
    while (opModeIsActive()) {

      Launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(ppp, 0, 0, f));

      double slowmode = gamepad1.left_trigger_pressed ? .25 : 1;
      boolean fireinthehole = gamepad1.right_trigger_pressed;
      oq.readLocalizerData(localizer);
      if(gamepad1.a){
        oq.setLocalizerPose(robotMMPosX,robotMMPosY,0);
      }
      if(gamepad1.y){
        oq.resetLocalizerAndCalibrateIMU();
        oq.setLocalizerPose(-1600,-914,0);
      }
      if (localizer.crcOk) {
        // Read and display valid localizer data here
        robotHeadingR = localizer.heading_rad;
        robotMMPosX = (short) (localizer.posX_mm + xoffset);
        robotMMPosY = (short) (localizer.posY_mm + yoffset);
      }

      //Stick inputting, evaluating, and setting motor power

      yStick.setTargetVelocity(gamepad1.left_stick_y);
      xStick.setTargetVelocity(gamepad1.left_stick_x);
      turn.setTargetVelocity(gamepad1.right_stick_x);
      yStick.LimitAcceleration();
      xStick.LimitAcceleration();
      turn.LimitAcceleration();



      double[] motorpowerarray = MotorPowerArray(-xStick.targetVelocity, yStick.targetVelocity, turn.targetVelocity , robotHeadingR);
      double BRmotorpower = motorpowerarray[0] * slowmode;
      double BLmotorpower = motorpowerarray[1] * slowmode;
      double FRmotorpower = motorpowerarray[2] * slowmode;
      double FLmotorpower = motorpowerarray[3] * slowmode;
      BR.setVelocity(BRmotorpower*motorMaxVelocity);
      BL.setVelocity(BLmotorpower*motorMaxVelocity);
      FR.setVelocity(FRmotorpower*motorMaxVelocity);
      FL.setVelocity(FLmotorpower*motorMaxVelocity);

      if(gamepad1.x) {
        ppp += gamepad1.dpadUpWasPressed() ? 10 : 0;
        ppp -= gamepad1.dpadDownWasPressed() ? 10 : 0;
        ppp += gamepad1.dpadRightWasPressed() ? 1 : 0;
        ppp -= gamepad1.dpadLeftWasPressed() ? 1 : 0;
      } else if (gamepad1.b) {
        f += gamepad1.dpadUpWasPressed() ? 1 : 0;
        f -= gamepad1.dpadDownWasPressed() ? 1 : 0;
        f += gamepad1.dpadRightWasPressed() ? .1 : 0;
        f -= gamepad1.dpadLeftWasPressed() ? .1 : 0;
      }

      launcherVelocityoffset += gamepad2.dpadUpWasPressed() ? 10 : 0;
      launcherVelocityoffset -= gamepad2.dpadDownWasPressed() ? 10 : 0;
      double launchPower = firepowermultiplier*distane+firepoweradd;
      Launcher.setVelocity(launchPower + launcherVelocityoffset);

      turretAimOffset += gamepad2.dpadRightWasPressed() ? .01 : 0;
      turretAimOffset -= gamepad2.dpadLeftWasPressed() ? .01 : 0;
      double turretangle = AimerMath(localizer);
      PollenTurret.setPosition(turretangle + turretAimOffset);
      NectorTurret.setPosition(turretangle + turretAimOffset);

      if(fireinthehole)PollenGate.setPosition(.15);
      else PollenGate.setPosition(.3);
      if(fireinthehole)NectorGate.setPosition(.15);
      else NectorGate.setPosition(.3);

      if(gamepad1.right_bumper) intakepower = 1;
      else if(gamepad1.left_bumper) intakepower = -.5;
      else intakepower = 0;
      //MAXHERHERJHERHERHEHHRHERHHERHHEHRHEHRH
      if(fireinthehole){
        intakepower = 1;
        transferpower = 1;
      }else transferpower = 0;
      //MAXHERHERJHERHERHEHHRHERHHERHHEHRHEHRH
      intake.setPower(intakepower);
      transfer.setPower(-transferpower);

      telemetry.addData("x", localizer.posX_mm);
      telemetry.addData("y", localizer.posY_mm);
      telemetry.addData("BRmotorpower", BRmotorpower);
      telemetry.addData("BLmotorpower", BLmotorpower);
      telemetry.addData("FRmotorpower", FRmotorpower);
      telemetry.addData("FLmotorpower", FLmotorpower);
      telemetry.addData("robotheading", robotHeadingR);
      telemetry.addData("BRmotorspeed", BR.getVelocity());
      telemetry.addData("BLmotorspeed", BL.getVelocity());
      telemetry.addData("FRmotorspeed", FR.getVelocity());
      telemetry.addData("FLmotorspeed", FL.getVelocity());
      telemetry.addData("distance", distane);
      telemetry.addData("LauncherTargetVelocity", launcherVelocityoffset + launchPower);
      telemetry.addData("LauncherRealVelocity", Launcher.getVelocity());
      telemetry.addData("firing", fireinthehole);
      telemetry.addData("turretPosition", turretangle + turretAimOffset);
      telemetry.addData("motorP",Launcher.getPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER));
      telemetry.addData("dashP",ppp);
      telemetry.addData("dashF",f);
      /*if(pidfTelemetry) {
        //telemetry.setAutoClear(false);
        if (launchPower < 2100 && launchPower > 2050) telemetry.addLine("---------------------8");
        else if (launchPower < 2050 && launchPower > 2000)
          telemetry.addLine("--------------------8-");
        else if (launchPower < 2000 && launchPower > 1950)
          telemetry.addLine("-------------------8--");
        else if (launchPower < 1950 && launchPower > 1900)
          telemetry.addLine("------------------8---");
        else if (launchPower < 1900 && launchPower > 1850)
          telemetry.addLine("-----------------8----");
        else if (launchPower < 1850 && launchPower > 1800)
          telemetry.addLine("----------------8-----");
        else if (launchPower < 1800 && launchPower > 1750)
          telemetry.addLine("---------------8------");
        else if (launchPower < 1750 && launchPower > 1700)
          telemetry.addLine("--------------8-------");
        else if (launchPower < 1700 && launchPower > 1650)
          telemetry.addLine("-------------8--------");
        else if (launchPower < 1650 && launchPower > 1600)
          telemetry.addLine("------------8---------");
        else if (launchPower < 1600 && launchPower > 1550)
          telemetry.addLine("-----------8----------");
        else if (launchPower < 1550 && launchPower > 1500)
          telemetry.addLine("----------8-----------");
        else if (launchPower < 1500 && launchPower > 1450)
          telemetry.addLine("---------8------------");
        else if (launchPower < 1450 && launchPower > 1400)
          telemetry.addLine("--------8-------------");
        else if (launchPower < 1400 && launchPower > 1350)
          telemetry.addLine("-------8--------------");
        else if (launchPower < 1350 && launchPower > 1300)
          telemetry.addLine("------8---------------");
        else if (launchPower < 1300 && launchPower > 1250)
          telemetry.addLine("-----8----------------");
        else if (launchPower < 1250 && launchPower > 1200)
          telemetry.addLine("----8-----------------");
        else if (launchPower < 1200 && launchPower > 1150)
          telemetry.addLine("---8------------------");
        else if (launchPower < 1150 && launchPower > 1100)
          telemetry.addLine("--8-------------------");
      }*/
      telemetry.update();
      if(gamepad1.left_trigger_pressed)telemetry.clear();
    }
  }
}





