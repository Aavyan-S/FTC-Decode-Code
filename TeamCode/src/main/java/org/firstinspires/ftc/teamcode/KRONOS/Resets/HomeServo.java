package org.firstinspires.ftc.teamcode.KRONOS.Resets;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Reset/Home Servo", group = "Resets")
public class HomeServo extends OpMode {
    private Servo servo;

    public void init() {
        servo = hardwareMap.get(Servo.class, "turret");
    }
    public void loop() {
        servo.setPosition(0.0);
    }
}
