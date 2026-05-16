package org.firstinspires.ftc.teamcode.KRONOS.DiffySwerve;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "Differential Swerve Single Pod")
public class SinglePodCode extends LinearOpMode {
    private DcMotorEx motor1, motor2;
    private void initialize() {
        motor1 = hardwareMap.get(DcMotorEx.class, "motor1");
        motor2 = hardwareMap.get(DcMotorEx.class, "motor2");
    }

    public void runOpMode() {
        initialize();
        waitForStart();
        while(opModeIsActive()) {
            motor1.setPower(0.3);
            motor2.setPower(-0.3);
        }
    }
}
