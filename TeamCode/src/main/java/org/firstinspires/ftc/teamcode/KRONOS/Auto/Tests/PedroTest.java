package org.firstinspires.ftc.teamcode.KRONOS.Auto.Tests;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Autonomous(name = "Pedro Test", group = "Tests")
public class PedroTest extends OpMode {
    private Follower follower;
    private Timer pathTimer, opModeTimer;
    private int pathState;

    private final Pose 
            startPose = new Pose(20, 123.5, Math.toRadians(144)), 
            shootPose = new Pose(48, 96, Math.toRadians(135)), 
            intakeStartPose = new Pose(48, 84, Math.toRadians(180)),
            intakeEndPose = new Pose(16, 84, Math.toRadians(180)),
            leavePose = new Pose(48, 115, Math.toRadians(180));
    private PathChain start_shoot, shoot_intake, intake, intake_shoot, shoot_leave;

    public void buildPaths() {
        start_shoot = follower.pathBuilder()
                .addPath(new BezierLine(startPose, shootPose))
                .setLinearHeadingInterpolation(startPose.getHeading(), shootPose.getHeading())
                .build();

        shoot_intake = follower.pathBuilder()
                .addPath(new BezierLine(shootPose, intakeStartPose))
                .setLinearHeadingInterpolation(shootPose.getHeading(), intakeStartPose.getHeading())
                .build();
        intake = follower.pathBuilder()
                .addPath(new BezierLine(intakeStartPose, intakeEndPose))
                .setConstantHeadingInterpolation(intakeStartPose.getHeading())
                .build();
        intake_shoot = follower.pathBuilder()
                .addPath(new BezierLine(intakeEndPose, shootPose))
                .setLinearHeadingInterpolation(intakeEndPose.getHeading(), shootPose.getHeading())
                .build();
        shoot_leave = follower.pathBuilder()
                .addPath(new BezierLine(shootPose, leavePose))
                .setLinearHeadingInterpolation(shootPose.getHeading(), leavePose.getHeading())
                .build();
    }

    public void autonomousPathUpdate() {
        switch (pathState) {
            case 0:
                if (!follower.isBusy()) {
                    follower.followPath(start_shoot);
                    setPathState(1);
                }
                break;
            case 1:
                if (pathTimer.getElapsedTimeSeconds() > 2) {
                    if (!follower.isBusy()) {
                        follower.followPath(shoot_intake);
                        setPathState(2);
                    }
                }
                break;
            case 2:
                if (!follower.isBusy()) {
                    follower.followPath(intake);
                    setPathState(3);
                }
                break;
            case 3:
                if (!follower.isBusy()) {
                    follower.followPath(intake_shoot);
                    setPathState(4);
                }
                break;
            case 4:
                if (pathTimer.getElapsedTimeSeconds() > 2) {
                    if (!follower.isBusy()) {
                        follower.followPath(shoot_leave);
                        setPathState(-1);
                    }
                }
                break;
            default:
                telemetry.addData("pathState", pathState);
                telemetry.update();
        }

    }

    public void setPathState(int newState) {
        pathState = newState;
        pathTimer.resetTimer();
    }

    public void init() {
        pathTimer = new Timer();
        opModeTimer = new Timer();
        opModeTimer.resetTimer();

        follower = Constants.createFollower(hardwareMap);
        buildPaths();
        follower.setStartingPose(startPose);
    }

    public void start() {
        opModeTimer.resetTimer();
        setPathState(0);
    }

    public void loop() {
        follower.update();
        autonomousPathUpdate();
        if (pathState != -1) {
            telemetry.addData("path state", pathState);
            telemetry.addData("x", follower.getPose().getX());
            telemetry.addData("y", follower.getPose().getY());
            telemetry.addData("heading", follower.getHeading());
            telemetry.update();
        }
    }
}
