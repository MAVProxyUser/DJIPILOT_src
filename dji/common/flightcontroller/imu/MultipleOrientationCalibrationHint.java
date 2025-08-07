package dji.common.flightcontroller.imu;

import java.util.HashSet;

public class MultipleOrientationCalibrationHint {
    private HashSet orientationsCalibrated;
    private HashSet orientationsToCalibrate;
    private OrientationCalibrationState state;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            if(this.getOrientationsCalibrated() != null) {
                if(this.getOrientationsCalibrated().equals(((MultipleOrientationCalibrationHint)object0).getOrientationsCalibrated())) {
                    goto label_8;
                }
                return false;
            }
            if(((MultipleOrientationCalibrationHint)object0).getOrientationsCalibrated() != null) {
                return false;
            }
        label_8:
            if(this.getOrientationsToCalibrate() != null) {
                return this.getOrientationsToCalibrate().equals(((MultipleOrientationCalibrationHint)object0).getOrientationsToCalibrate()) ? this.getState() == ((MultipleOrientationCalibrationHint)object0).getState() : false;
            }
            return ((MultipleOrientationCalibrationHint)object0).getOrientationsToCalibrate() != null ? false : this.getState() == ((MultipleOrientationCalibrationHint)object0).getState();
        }
        return false;
    }

    public HashSet getOrientationsCalibrated() {
    }

    public HashSet getOrientationsToCalibrate() {
    }

    public OrientationCalibrationState getState() {
    }

    @Override
    public int hashCode() {
    }

    public void setOrientationsCalibrated(HashSet hashSet0) {
    }

    public void setOrientationsToCalibrate(HashSet hashSet0) {
    }

    public void setState(OrientationCalibrationState orientationCalibrationState0) {
        this.state = orientationCalibrationState0;
    }
}

