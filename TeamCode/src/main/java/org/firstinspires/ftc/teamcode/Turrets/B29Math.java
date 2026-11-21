package org.firstinspires.ftc.teamcode.Turrets;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;
import static java.lang.Math.abs;
import static java.lang.Math.atan2;
import static java.lang.Math.max;
import static java.lang.Math.min;
import static java.lang.Math.sqrt;
import static java.lang.Math.toRadians;

import org.firstinspires.ftc.teamcode.Octomom.OctoQuadFWv3;

public class B29Math {
    public static double AimerMath(OctoQuadFWv3.LocalizerDataBlock localizer){
        float robotx = localizer.posX_mm;
        float roboty = localizer.posY_mm;
        float robotangleR = localizer.heading_rad;
        float robotvx = localizer.velX_mmS;
        float robotvy = localizer.velY_mmS;
        float targetx = 100;
        float targety = 100;
        float xdelta = robotx - targetx;
        float ydelta = roboty - targety;
        double distance = sqrt(xdelta*xdelta+ydelta*ydelta);
        double ballvel = distance * 1;
        double time = distance/ballvel;
        double rawangle = atan2(ydelta + robotvy * time,xdelta + robotvx * time);
        double realangle = rawangle - robotangleR + (Math.PI/2);
        double turretPosition = (realangle * ((double) 68/35))/Math.PI;
        turretPosition = min(turretPosition,1);
        turretPosition = max(turretPosition,0);
        telemetry.addData("mathangle",rawangle);
        telemetry.addData("truemathangle",realangle);
        return(turretPosition);
    }
}
