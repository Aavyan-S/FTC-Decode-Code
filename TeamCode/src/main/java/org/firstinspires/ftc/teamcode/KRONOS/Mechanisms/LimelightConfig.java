package org.firstinspires.ftc.teamcode.KRONOS.Mechanisms;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class LimelightConfig {

    public Limelight3A limelight;
    public Turret turret = new Turret();
    double pValue = 0.005;
    public final double tolerance = 12;

    public void redInit(HardwareMap hwMap) {
        limelight = hwMap.get(Limelight3A.class, "limelight");
        turret.init(hwMap);

        limelight.pipelineSwitch(0);
        limelight.start();
    }
    public void blueInit(HardwareMap hwMap) {
        limelight = hwMap.get(Limelight3A.class, "limelight");
        turret.init(hwMap);

        limelight.pipelineSwitch(8);
        limelight.start();
    }

    private LLResult getSafeResult() {
        LLResult result = limelight.getLatestResult();
        if (result == null || !result.isValid()) return null;
        return result;
    }

    public boolean hasTarget() {
        LLResult result = getSafeResult();
        return result != null &&
                result.getFiducialResults() != null &&
                !result.getFiducialResults().isEmpty();
    }

    public double getTx() {
        LLResult result = getSafeResult();
        if (result == null) return 0;
        return result.getTx();
    }

    public boolean alignR(double defaultPower) {
        if (!hasTarget()) {
            turret.setPower(defaultPower);
            return false;
        }

        double tx = getTx();

        double power = tx * pValue;

        power = Math.max(-defaultPower, Math.min(defaultPower, power)); // clamp

        if(Math.abs(tx) <= tolerance){
            turret.Stop();
            return true;
        }
        turret.setPower(power);
        return false;
    }

    public boolean alignL(double defaultPower) {
        if (!hasTarget()) {
            turret.setPower(-defaultPower);
            return false;
        }

        double tx = getTx();

        double power = tx * pValue;

        power = Math.max(-0.4, Math.min(0.4, power)); // clamp

        if(Math.abs(tx) <= tolerance){
            turret.Stop();
            return true;
        }
        turret.setPower(power);

        return false;
    }
}
