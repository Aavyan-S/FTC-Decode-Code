package org.firstinspires.ftc.teamcode.KRONOS.Mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    private DcMotor intake;

    public void initialize(HardwareMap hwMap) {
        intake = hwMap.get(DcMotor.class, "intake");
    }

    public void intake() {
        intake.setPower(1.0);
    }
    public void outIntake() {
        intake.setPower(-1.0);
    }
    public void intakeStop() {
        intake.setPower(0.0);
    }
}
