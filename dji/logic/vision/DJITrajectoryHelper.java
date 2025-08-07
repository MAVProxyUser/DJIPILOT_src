package dji.logic.vision;

import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.model.P3.DataEyeGetPushTrajectory.PolynomialTrajectory;
import dji.midware.data.model.P3.DataEyeGetPushTrajectory;
import java.util.TreeSet;

public class DJITrajectoryHelper {
    static final class SingletonHolder {
        private static final DJITrajectoryHelper jSV;

        static {
        }

        static DJITrajectoryHelper diS() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TrajectoryEvent extends Enum {
        public static final enum TrajectoryEvent TRAJECTORY_FINISHED;
        private static final TrajectoryEvent[] jSW;

        static {
        }

        private TrajectoryEvent(String s, int v) {
            super(s, v);
        }

        public static TrajectoryEvent valueOf(String s) {
        }

        public static TrajectoryEvent[] values() {
        }
    }

    public static final class TrajectoryInfo implements Comparable {
        public int jSX;
        public boolean jSY;
        public int jSZ;
        public PolynomialTrajectory[] jTa;
        public int mCount;

        public TrajectoryInfo(int v, boolean z, int v1, int v2, PolynomialTrajectory[] arr_dataEyeGetPushTrajectory$PolynomialTrajectory) {
            this.jSX = 0;
            this.jSY = false;
            this.jSZ = 0;
            this.mCount = 0;
            this.jTa = null;
            this.jSX = v;
            this.jSY = z;
            this.jSZ = v1;
            this.mCount = v2;
            this.jTa = arr_dataEyeGetPushTrajectory$PolynomialTrajectory;
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrajectoryInfo dJITrajectoryHelper$TrajectoryInfo0) {
        }

        @Override
        public int compareTo(Object object0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    private final TreeSet jSU;

    private DJITrajectoryHelper() {
    }

    DJITrajectoryHelper(dji.logic.vision.DJITrajectoryHelper.1 dJITrajectoryHelper$10) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataEyeGetPushTrajectory dataEyeGetPushTrajectory0) {
    }

    public TreeSet diP() {
        return this.jSU;
    }

    public void diQ() {
    }

    public void diR() {
    }

    public static DJITrajectoryHelper getInstance() {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    class dji.logic.vision.DJITrajectoryHelper.1 {
    }

}

