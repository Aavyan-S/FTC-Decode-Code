package org.firstinspires.ftc.teamcode.KRONOS.Mechanisms;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Kicks extends LinearOpMode {
    private Servo k1, k2, k3;
    private static final int DELAY = 450;

    public void initialize(HardwareMap hwMap) {
        k1 = hwMap.get(Servo.class, "k1");
        k2 = hwMap.get(Servo.class, "k2");
        k3 = hwMap.get(Servo.class, "k3");
    }

    public void reset() {
        k1.setPosition(0.0);
        k2.setPosition(0.4);
        k3.setPosition(1.0);
    }

    public boolean kick() {
        reset();
        k1.setPosition(0.4);
        sleep(DELAY);
        reset();
        k2.setPosition(0.0);
        sleep(DELAY);
        reset();
        k3.setPosition(0.6);
        sleep(DELAY);
        reset();
        return true;
    }

    public void runOpMode() {
    }
}
