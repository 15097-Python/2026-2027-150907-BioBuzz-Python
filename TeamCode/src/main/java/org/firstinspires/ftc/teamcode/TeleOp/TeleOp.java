//Crosby//Jack//Crosby
package org.firstinspires.ftc.teamcode.TeleOp;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.teamcode.DrivetrainMath.MotorpowerInputMath.MotorPowerArray;
import static org.firstinspires.ftc.teamcode.Octomom.OctomomInitialization.OctomomInitializations;
import static org.firstinspires.ftc.teamcode.Turrets.B29Math.AimerMath;

import com.qualcomm.hardware.digitalchickenlabs.OctoQuad;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.DrivetrainMath.AccelLimit;
import org.firstinspires.ftc.teamcode.DrivetrainMath.MotorpowerInputMath;

import org.firstinspires.ftc.teamcode.Octomom.OctoQuadFWv3;
import org.firstinspires.ftc.teamcode.Octomom.OctomomInitialization.*;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "!TeleOp")
public class TeleOp extends LinearOpMode {
  float robotHeadingR;
  short robotMMPosX;
  short robotMMPosY;
  final double motorMaxVelocity = 2400;//2400
  public AccelLimit yStick = new AccelLimit();
  public AccelLimit xStick = new AccelLimit();
  public AccelLimit turn = new AccelLimit();
  public double launcherVelocity;
  public short xoffset = 0;
  public short yoffset = 0;
  public float rotationoffset = 0;
  public double intakepower = 0;
  public static Boolean red;
  public static ElapsedTime timer = new ElapsedTime();
  @Override
  public void runOpMode(){
    //setting motors up
    OctoQuadFWv3 oq =  hardwareMap.get(OctoQuadFWv3.class, "OctoQuadFWv3");
    OctoQuadFWv3.LocalizerDataBlock localizer;
    localizer = new OctoQuadFWv3.LocalizerDataBlock();
    DcMotorEx BR = hardwareMap.get(DcMotorEx.class, "BR");
    DcMotorEx BL = hardwareMap.get(DcMotorEx.class, "BL");
    DcMotorEx FL = hardwareMap.get(DcMotorEx.class, "FL");
    DcMotorEx FR = hardwareMap.get(DcMotorEx.class, "FR");
    DcMotorEx Launcher = hardwareMap.get(DcMotorEx.class, "Launcher");
    DcMotor intake = hardwareMap.get(DcMotor.class, "intake");
    Servo PollenGate = hardwareMap.get(Servo.class, "S1");
    Servo NectorGate = hardwareMap.get(Servo.class, "S2");
    Servo PollenTurret = hardwareMap.get(Servo.class, "S3");
    Servo NectorTurret = hardwareMap.get(Servo.class, "S4");
    FL.setDirection(DcMotor.Direction.REVERSE);
    BL.setDirection(DcMotor.Direction.REVERSE);
    FR.setDirection(DcMotor.Direction.FORWARD);
    BR.setDirection(DcMotor.Direction.FORWARD);
    BR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    FR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    FL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    OctomomInitializations(oq);
    if (gamepad1.b) red = true;
    if (gamepad1.x) red = false;

    if(red) {
      oq.setLocalizerPose(-1600,958,0);
    }else{
      oq.setLocalizerPose(1600,-958,(float)(Math.PI));
    }
    telemetry.addData("red",red);
    telemetry.update();
    waitForStart();
    while (opModeIsActive()) {
      double slowmode = gamepad1.left_trigger_pressed ? .25 : 1;
      boolean fireinthehole = gamepad1.right_trigger_pressed;
      oq.readLocalizerData(localizer);
      if(gamepad1.a){ oq.resetLocalizerAndCalibrateIMU();
        oq.setLocalizerPose(-1600,1600,0);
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


      double turretangle = AimerMath(localizer);
      PollenTurret.setPosition(turretangle);
      NectorTurret.setPosition(turretangle);
      double[] motorpowerarray = MotorPowerArray(-xStick.targetVelocity, yStick.targetVelocity, turn.targetVelocity , robotHeadingR);
      double BRmotorpower = motorpowerarray[0] * slowmode;
      double BLmotorpower = motorpowerarray[1] * slowmode;
      double FRmotorpower = motorpowerarray[2] * slowmode;
      double FLmotorpower = motorpowerarray[3] * slowmode;
      BR.setVelocity(BRmotorpower*motorMaxVelocity);
      BL.setVelocity(BLmotorpower*motorMaxVelocity);
      FR.setVelocity(FRmotorpower*motorMaxVelocity);
      FL.setVelocity(FLmotorpower*motorMaxVelocity);

      launcherVelocity += gamepad1.dpadUpWasPressed() ? 100 : 0;
      launcherVelocity -= gamepad1.dpadDownWasPressed() ? 100 : 0;
      launcherVelocity += gamepad1.dpadRightWasPressed() ? 10 : 0;
      launcherVelocity -= gamepad1.dpadLeftWasPressed() ? 10 : 0;
      Launcher.setVelocity(launcherVelocity);

      if(fireinthehole)PollenGate.setPosition(0);
      else PollenGate.setPosition(1);
      if(fireinthehole)NectorGate.setPosition(0);
      else NectorGate.setPosition(1);

      if(gamepad1.right_bumper) intakepower = 1;
      else if(gamepad1.left_bumper) intakepower = -1;
      else intakepower = 0;

      intake.setPower(intakepower);

      telemetry.addData("x",localizer.posX_mm);
      telemetry.addData("y",localizer.posY_mm);
      telemetry.addData("BRmotorpower",BRmotorpower);
      telemetry.addData("BLmotorpower",BLmotorpower);
      telemetry.addData("FRmotorpower",FRmotorpower);
      telemetry.addData("FLmotorpower",FLmotorpower);
      telemetry.addData("robotheading",robotHeadingR);
      telemetry.addData("BRmotorspeed",BR.getVelocity());
      telemetry.addData("BLmotorspeed",BL.getVelocity());
      telemetry.addData("FRmotorspeed",FR.getVelocity());
      telemetry.addData("FLmotorspeed",FL.getVelocity());
      telemetry.addData("LauncherTargetVelocity",launcherVelocity);
      telemetry.addData("LauncherRealVelocity",Launcher.getVelocity());
      telemetry.addData("firing",fireinthehole);
      telemetry.addData("turretPosition",turretangle);
      telemetry.update();

    }
  }
}





