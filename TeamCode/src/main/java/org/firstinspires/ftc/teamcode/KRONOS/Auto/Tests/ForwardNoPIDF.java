package org.firstinspires.ftc.teamcode.KRONOS.Auto.Tests;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Autonomous
public class ForwardNoPIDF extends OpMode {
    private DcMotorEx fl, fr, bl, br;
    private static final double SPEED = 0.4;
    private static final double KP = 0.5;
    private double direction = 1;
    private double targetPos = 384.5*3;

    public void init() {
        fl = hardwareMap.get(DcMotorEx.class, "frontLeft");
        fr = hardwareMap.get(DcMotorEx.class, "frontRight");
        bl = hardwareMap.get(DcMotorEx.class, "backLeft");
        br = hardwareMap.get(DcMotorEx.class, "backRight");

        fl.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        fr.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        bl.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        br.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);

        fl.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        fr.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        bl.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        br.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

        fl.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        fr.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        bl.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        br.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

        fl.setDirection(DcMotorSimple.Direction.REVERSE);
        fr.setDirection(DcMotorSimple.Direction.FORWARD);
        bl.setDirection(DcMotorSimple.Direction.REVERSE);
        br.setDirection(DcMotorSimple.Direction.FORWARD);

    }

    public void loop() {
        double error = Math.abs((targetPos)-(direction*Math.abs(fl.getCurrentPosition())));
        double power = Math.min(Math.abs(KP * error / 384.5), Math.abs(SPEED));

        telemetry.addData("Error", error*direction);
        telemetry.addData("Direction", direction);
        telemetry.addData("Power", power);
//        telemetry.addData("Front Left Velocity", fl.getVelocity());
//        telemetry.addData("Front Right Velocity", fr.getVelocity());
//        telemetry.addData("Back Left Velocity", bl.getVelocity());
//        telemetry.addData("Back Right Velocity", br.getVelocity());
//
//        telemetry.addData("Front Left Position", fl.getCurrentPosition());
//        telemetry.addData("Front Right Position", fr.getCurrentPosition());
//        telemetry.addData("Back Left Position", bl.getCurrentPosition());
//        telemetry.addData("Back Right Position", br.getCurrentPosition());
        fr.setPower(power*direction);
        fl.setPower(power*direction);
        bl.setPower(power*direction);
        br.setPower(power*direction);

        if(fl.getCurrentPosition()>384.5*3) {
            direction = -1;
            targetPos = 0;
        }
        else if(fl.getCurrentPosition()<0) {
            direction = 1;
            targetPos = 384.5*3;
        }
//        else if(fl.getCurrentPosition()>384.5) {
//            fr.setPower(1);
//            fl.setPower(1);
//            bl.setPower(1);
//            br.setPower(1);
//        }
    }
}
