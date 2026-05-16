package org.firstinspires.ftc.teamcode.KRONOS.Mechanisms;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

public class Outtake {
    private DcMotorEx shooter;
    private Servo hood;

    private int motorDips = 0;
    private double targetVelocity;

    private PIDFCoefficients pdf = new PIDFCoefficients(
            500, // P
            0, // I
            0.17, // D
            20 // F
    );

    public void initialize(HardwareMap hwMap) {

        shooter = hwMap.get(DcMotorEx.class, "shooter");
        hood = hwMap.get(Servo.class, "hood");

        shooter.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pdf);

    }

    public boolean readyShooter(double velocity, double hood_pos) {
        motorDips = 0;
        targetVelocity=velocity;
        hood.setPosition(hood_pos);
        shooter.setVelocity(targetVelocity);
        return Math.abs(shooter.getVelocity() - targetVelocity) < 25;
    }
    public void stopShooter() {
        shooter.setPower(0.0);
    }
    public double getVelocity() {
        return shooter.getVelocity();
    }
    public int motorDipped() {
        if (shooter.getVelocity()<targetVelocity) {
            motorDips=motorDips+1;
        }
        return motorDips;
    }
    public boolean dippedThrice() {
        return motorDips == 3;
    }
}
