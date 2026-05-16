package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.control.FilteredPIDFCoefficients;
import com.pedropathing.control.PIDFCoefficients;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.FollowerConstants;
import com.pedropathing.ftc.drivetrains.MecanumConstants;
import com.pedropathing.ftc.FollowerBuilder;
import com.pedropathing.ftc.localization.constants.PinpointConstants;
import com.pedropathing.paths.PathConstraints;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static FollowerConstants followerConstants = new FollowerConstants()
            .mass(13.608)
            .forwardZeroPowerAcceleration(-76.1233822905347026) //-70.99352566988068-17.165113810556633-84.20301292793884-118.85572611301208-89.39953293128528
            .lateralZeroPowerAcceleration(-93.7201737062414688) //-27.868376653437004-87.61212101736277-90.04696559035864-164.33608318455214-98.73732208549679
            // Old values as of Feb 20 night: P: 0.1085, I: 0, D: 0.002, F: 0
            .translationalPIDFCoefficients(new PIDFCoefficients(0.0755, 0, 0.0001, 0.015))
            // Old values as of Feb 20 night: P: 0.625, I: 0, D: 0.002, F: 0.05
            .headingPIDFCoefficients(new PIDFCoefficients(0.5, 0,0.000275, 0.02)) // OLD P: 0.17 OOGA BOOGA OOGABOOGA OOGA BOOGA OH OOGABOOGA
            // Old values as of Feb 20 night: P: 0.01, I: 0, D: 0, T: 0.6, F: 0.01
            .drivePIDFCoefficients(new FilteredPIDFCoefficients(0.007, 0, 0.0001, 0.6, 0.1))
            .centripetalScaling(0.0005)
            ;
    public static MecanumConstants driveConstants = new MecanumConstants()
            .maxPower(1)
            .rightFrontMotorName("frontRight")
            .rightRearMotorName("backRight")
            .leftRearMotorName("backLeft")
            .leftFrontMotorName("frontLeft")
            .leftFrontMotorDirection(DcMotorSimple.Direction.REVERSE)
            .leftRearMotorDirection(DcMotorSimple.Direction.REVERSE)
            .rightFrontMotorDirection(DcMotorSimple.Direction.FORWARD)
            .rightRearMotorDirection(DcMotorSimple.Direction.FORWARD)
            // 48 Inches Test
            // .xVelocity(69.35752019807111) //65.64880827655944+61.48309854822835+76.28268850131299+69.7938854788232+73.57912018543155
            // .yVelocity(46.14234058049719) //49.18833818210392+42.54749388206662+53.56554863396592+41.1114498348686+44.29887236948089

            // 72 Inches Test
            .xVelocity(83.268633072019566) //80.46192751906989+90.32163124384843+81.44699889656127+82.10800242987206+82.00460527074618
            .yVelocity(60.432656668114854) //54.27798053411048+63.3589010163555+63.52816075602855+60.69745065283588+60.30079038124386
            ;

    public static PinpointConstants localizerConstants = new PinpointConstants()
            .forwardPodY(-3.6)
            .strafePodX(-6.46)
            .distanceUnit(DistanceUnit.INCH)
            .hardwareMapName("pinpoint")
            .encoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD)
            .forwardEncoderDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD)
            .strafeEncoderDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD)
            ;

    public static PathConstraints pathConstraints = new PathConstraints(
            0.99,
            100,
            // Old values Feb 20 night: Braking Strength: 0.75, Braking Start: 1
            0.9,
            0.8)
            ;

    public static Follower createFollower(HardwareMap hardwareMap) {
        return new FollowerBuilder(followerConstants, hardwareMap)
                .pinpointLocalizer(localizerConstants)
                .pathConstraints(pathConstraints)
                .mecanumDrivetrain(driveConstants)
                .build()
                ;
    }
}
