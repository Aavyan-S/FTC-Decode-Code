package org.firstinspires.ftc.teamcode.KRONOS.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.KRONOS.CONSTANTS;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Kicks;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Outtake;

@TeleOp
public class ShooterKickTest extends OpMode {
    private Kicks kicks = new Kicks();
    private Outtake shooter = new Outtake();
    private Intake intake = new Intake();
    private CONSTANTS constants = new CONSTANTS();

    public void init() {
        kicks.initialize(hardwareMap);
        shooter.initialize(hardwareMap);
        intake.initialize(hardwareMap);
    }

    public void loop() {
        intake.intake();
        shooter.readyShooter(constants.CLOSE_VELOCITY, constants.HOOD_CLOSE);
        if (gamepad1.y) {
            kicks.kick();
        }
    }
}
