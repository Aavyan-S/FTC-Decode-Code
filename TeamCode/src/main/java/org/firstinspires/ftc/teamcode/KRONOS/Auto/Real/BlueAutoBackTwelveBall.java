package org.firstinspires.ftc.teamcode.KRONOS.Auto.Real;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.KRONOS.CONSTANTS;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.DFAutoAlign;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Kicks;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Outtake;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Autonomous
public class BlueAutoBackTwelveBall extends OpMode {
    private Follower follower;
    private Pose2D startingPose = new Pose2D(DistanceUnit.INCH, -16, -16, AngleUnit.DEGREES, 0);
    private Timer pathTimer, opModeTimer;
    private Outtake shooter = new Outtake();
    private Intake intake = new Intake();
    private Kicks kicks = new Kicks();
    private DFAutoAlign autoAlign = new DFAutoAlign();
    private CONSTANTS constants = new CONSTANTS();


    private enum PathState {
        DRIVE_START_SHOOT,
        SHOOT_PRELOAD,
        DRIVE_SHOT_1_INTAKE_1_START_POSE,
        DRIVE_INTAKE_1,
        DRIVE_INTAKE_1_END_POSE_SHOOT_POSE,
        SHOOT_2,
        DRIVE_SHOT_2_INTAKE_2,
        DRIVE_INTAKE_2_INTAKE_2_REST_POSE,
        DRIVE_INTAKE_2_REST_POSE_INTAKE_2,
        DRIVE_INTAKE_2_SHOOT_POSE,
        SHOOT_3,
        DRIVE_SHOT_3_INTAKE_3,
        DRIVE_INTAKE_3_SHOT_4,
        SHOOT_4,
        DRIVE_SHOT_4_LEAVE,
        ALL_DONE
    }

    private PathState pathState;


    private Pose startPose = new Pose(56, 8, Math.toRadians(180));
    private Pose shootPose = new Pose(56, 20, Math.toRadians(180));
    private Pose intake1startPose = new Pose(45, 33, Math.toRadians(180));
    private Pose intake1endPose = new Pose(11.5, 33, Math.toRadians(180));
    private Pose intake2pose = new Pose(11, 11, Math.toRadians(191.7));
    private Pose intake2restPose = new Pose(26, 14, Math.toRadians(191.7));
    private Pose intake3pose = new Pose(11, 30, Math.toRadians(180));
    private Pose leavePose = new Pose(56, 35, Math.toRadians(180));

    private PathChain driveStartPoseShootPose,
            driveShootPoseIntake1StartPose,
            driveIntake1,
            driveIntake1EndPoseShootPose,
            driveshootPoseIntake2Pose,
            driveIntake2PoseIntake2RestPose,
            driveIntake2RestPoseIntake2Pose,
            driveIntake2PoseShootPose,
            driveShootPoseIntake3Pose,
            driveIntake3PoseShootPose,
            driveShootPoseLeavePose;


    private void buildPaths() {
        driveStartPoseShootPose = follower.pathBuilder()
                .addPath(new BezierLine(startPose, shootPose))
                .setConstantHeadingInterpolation(Math.toRadians(180))
                .build();
        driveShootPoseIntake1StartPose = follower.pathBuilder()
                .addPath(new BezierLine(shootPose, intake1startPose))
                .setConstantHeadingInterpolation(Math.toRadians(180))
                .build();
        driveIntake1 = follower.pathBuilder()
                .addPath(new BezierLine(intake1startPose, intake1endPose))
                .setConstantHeadingInterpolation(Math.toRadians(180))
                .build();
        driveIntake1EndPoseShootPose = follower.pathBuilder()
                .addPath(new BezierLine(intake1endPose, shootPose))
                .setConstantHeadingInterpolation(Math.toRadians(180))
                .build();
        driveshootPoseIntake2Pose = follower.pathBuilder()
                .addPath(new BezierLine(shootPose, intake2pose))
                .setLinearHeadingInterpolation(shootPose.getHeading(), intake2pose.getHeading())
                .build();
        driveIntake2PoseIntake2RestPose = follower.pathBuilder()
                .addPath(new BezierLine(intake2pose, intake2restPose))
                .setConstantHeadingInterpolation(Math.toRadians(191.7))
                .build();
        driveIntake2RestPoseIntake2Pose = follower.pathBuilder()
                .addPath(new BezierLine(intake2restPose, intake2pose))
                .setConstantHeadingInterpolation(Math.toRadians(191.7))
                .build();
        driveIntake2PoseShootPose = follower.pathBuilder()
                .addPath(new BezierLine(intake2pose, shootPose))
                .setLinearHeadingInterpolation(intake2pose.getHeading(), shootPose.getHeading())
                .build();
        driveShootPoseIntake3Pose = follower.pathBuilder()
                .addPath(new BezierLine(shootPose, intake3pose))
                .setConstantHeadingInterpolation(Math.toRadians(180))
                .build();
        driveIntake3PoseShootPose = follower.pathBuilder()
                .addPath(new BezierLine(intake3pose, shootPose))
                .setConstantHeadingInterpolation(Math.toRadians(180))
                .build();
        driveShootPoseLeavePose = follower.pathBuilder()
                .addPath(new BezierLine(shootPose, leavePose))
                .setConstantHeadingInterpolation(Math.toRadians(180))
                .build();
    }

    private void statePathUpdate() {
        switch (pathState) {
            case DRIVE_START_SHOOT:
                shooter.readyShooter(constants.FAR_VELOCITY, constants.HOOD_FAR);
                if(!follower.isBusy()) {
                    follower.followPath(driveStartPoseShootPose);
                    setPathState(PathState.SHOOT_PRELOAD);
                }
                break;

            case SHOOT_PRELOAD:
                if (!follower.isBusy() && pathTimer.getElapsedTimeSeconds() > 4) {
                    if (kicks.kick()) {
                        setPathState(PathState.DRIVE_SHOT_1_INTAKE_1_START_POSE);
                    }
                }
                break;

            case DRIVE_SHOT_1_INTAKE_1_START_POSE:
                if (!follower.isBusy()) {
                    follower.followPath(driveShootPoseIntake1StartPose);
                    setPathState(PathState.DRIVE_INTAKE_1);
                }
                break;

            case DRIVE_INTAKE_1:
                intake.intake();
                if (!follower.isBusy()) {
                    follower.followPath(driveIntake1);
                    setPathState(PathState.DRIVE_INTAKE_1_END_POSE_SHOOT_POSE);
                }
                break;

            case DRIVE_INTAKE_1_END_POSE_SHOOT_POSE:
                //intake.outIntake();
                if (!follower.isBusy() && pathTimer.getElapsedTimeSeconds() > 2) {
                    follower.followPath(driveIntake1EndPoseShootPose);
                    if (pathTimer.getElapsedTimeSeconds() > 4) {
                        setPathState(PathState.SHOOT_2);
                    }
                }
                break;

            case SHOOT_2:
                if (!follower.isBusy() && pathTimer.getElapsedTimeSeconds() > 2) {
                    if (kicks.kick()) {
                        setPathState(PathState.DRIVE_SHOT_2_INTAKE_2);
                    }
                }
                break;

            case DRIVE_SHOT_2_INTAKE_2:
                intake.intake();
                if (!follower.isBusy()) {
                    follower.followPath(driveshootPoseIntake2Pose);
                    setPathState(PathState.DRIVE_INTAKE_2_INTAKE_2_REST_POSE);
                }
                break;

            case DRIVE_INTAKE_2_INTAKE_2_REST_POSE:
                if (!follower.isBusy() && pathTimer.getElapsedTimeSeconds() > 2) {
                    follower.followPath(driveIntake2PoseIntake2RestPose);
                    setPathState(PathState.DRIVE_INTAKE_2_REST_POSE_INTAKE_2);
                }
                break;

            case DRIVE_INTAKE_2_REST_POSE_INTAKE_2:
                if (!follower.isBusy()) {
                    follower.followPath(driveIntake2RestPoseIntake2Pose);
                    setPathState(PathState.DRIVE_INTAKE_2_SHOOT_POSE);
                }
                break;

            case DRIVE_INTAKE_2_SHOOT_POSE:
                //intake.outIntake();
                if (!follower.isBusy() && pathTimer.getElapsedTimeSeconds() > 2) {
                    follower.followPath(driveIntake2PoseShootPose);
                    if (pathTimer.getElapsedTimeSeconds() > 3) {
                        setPathState(PathState.SHOOT_3);
                    }
                }
                break;

            case SHOOT_3:
                if (!follower.isBusy() && pathTimer.getElapsedTimeSeconds() > 2) {
                    if (kicks.kick()) {
                        setPathState(PathState.DRIVE_SHOT_3_INTAKE_3);
                    }
                }
                break;

            case DRIVE_SHOT_3_INTAKE_3:
                intake.intake();
                if (!follower.isBusy()) {
                    follower.followPath(driveshootPoseIntake2Pose);
                    setPathState(PathState.DRIVE_INTAKE_3_SHOT_4);
                }
                break;

            case DRIVE_INTAKE_3_SHOT_4:
                if (!follower.isBusy() && pathTimer.getElapsedTimeSeconds() > 2) {
                    follower.followPath(driveIntake2PoseShootPose);
                    if (pathTimer.getElapsedTimeSeconds() > 3) {
                        setPathState(PathState.SHOOT_4);
                    }
                }
                break;

            case SHOOT_4:
                if (!follower.isBusy() && pathTimer.getElapsedTimeSeconds() > 2) {
                    if (kicks.kick()) {
                        setPathState(PathState.DRIVE_SHOT_4_LEAVE);
                    }
                }
                break;

            case DRIVE_SHOT_4_LEAVE:
                if (!follower.isBusy()) {
                    follower.followPath(driveShootPoseLeavePose);
                    setPathState(PathState.ALL_DONE);
                }
                break;

            case ALL_DONE:
                if (!follower.isBusy()) {
                    telemetry.addLine("All States Completed");
                }
        }
    }

    private void setPathState(PathState newState) {
        pathState = newState;
        pathTimer.resetTimer();
    }

    public void init() {
        shooter.initialize(hardwareMap);
        intake.initialize(hardwareMap);
        kicks.initialize(hardwareMap);
        autoAlign.initialize(hardwareMap, startingPose);

        pathTimer = new Timer();
        opModeTimer = new Timer();
        opModeTimer.resetTimer();

        follower = Constants.createFollower(hardwareMap);
        buildPaths();
        follower.setStartingPose(startPose);
    }

    public void start() {
        opModeTimer.resetTimer();
        setPathState(PathState.DRIVE_START_SHOOT);
    }

    public void loop() {
        autoAlign.turret.setPosition(0.34);
        shooter.readyShooter(constants.FAR_VELOCITY, constants.HOOD_FAR);
        follower.update();
        statePathUpdate();
        if (pathState != PathState.ALL_DONE) {
            telemetry.addData("path state", pathState);
            telemetry.addData("x", follower.getPose().getX());
            telemetry.addData("y", follower.getPose().getY());
            telemetry.addData("heading", follower.getHeading());
            telemetry.update();
        }
    }

}
