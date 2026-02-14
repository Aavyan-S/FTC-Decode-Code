package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "Test Motor")
public class TestMotor extends OpMode {

    private DcMotor motor;

    public void init() {
        motor = hardwareMap.get(DcMotor.class, "intake");
    }

    public void loop() {
        if (gamepad1.left_trigger > 0.7) {
            motor.setPower(1.0);
        } else if (gamepad1.right_trigger > 0.7) {
            motor.setPower(-1.0);
        }
        else {
            motor.setPower(0.0);
        }
    }
}
