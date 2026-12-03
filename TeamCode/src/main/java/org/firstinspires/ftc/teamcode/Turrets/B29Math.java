package org.firstinspires.ftc.teamcode.Turrets;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;
import static org.firstinspires.ftc.teamcode.TeleOp.TeleOp.red;
import static java.lang.Math.abs;
import static java.lang.Math.atan2;
import static java.lang.Math.max;
import static java.lang.Math.min;
import static java.lang.Math.sqrt;
import static java.lang.Math.toRadians;

import com.qualcomm.hardware.digitalchickenlabs.OctoQuad;

import org.firstinspires.ftc.teamcode.Octomom.OctoQuadFWv3;

public class B29Math {
    public static double distane;
    public static double AimerMath(OctoQuad.LocalizerDataBlock localizer){
        float robotx = localizer.posX_mm;
        float roboty = localizer.posY_mm;
        float robotangleR = localizer.heading_rad;
        float robotvx = localizer.velX_mmS;
        float robotvy = localizer.velY_mmS;
        float targetx;
        float targety;
        if(red)targety = 290F;
        else targety = -290F;
        if(robotx > 0)targetx = 254F;
        else targetx = -254F;

        float xdelta = targetx - robotx;
        float ydelta = targety - roboty;
        double distance = sqrt(xdelta*xdelta+ydelta*ydelta);
        distane = distance;
        double ballvel = distance * 1;
        double time = distance/ballvel;
        double rawangle = atan2(ydelta,xdelta);//  rawangle = atan2(ydelta + robotvy * time,xdelta + robotvx * time);
        double realangle =  rawangle - robotangleR ;
        double turretPosition = (realangle + Math.PI/2)/(Math.PI);
        //turretPosition = min(turretPosition,1);
        //turretPosition = max(turretPosition,0);
        //telemetry.addData("mathangle",rawangle);
        //telemetry.addData("truemathangle",realangle);
        return(1-turretPosition);
    }
}
