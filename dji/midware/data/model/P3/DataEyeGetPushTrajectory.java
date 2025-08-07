package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataAsync2Listener;

public class DataEyeGetPushTrajectory extends DataBase implements DJIDataAsync2Listener {
    public static final class PolynomialTrajectory {
        public float[] mPolyXAxis;
        public float[] mPolyYAxis;
        public float[] mPolyZAxis;

        public PolynomialTrajectory() {
        }

        public PolynomialTrajectory(float[] arr_f, float[] arr_f1, float[] arr_f2) {
        }
    }

    private static final int POLY_PARAM_LENGTH;
    private static DataEyeGetPushTrajectory instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getCount() {
    }

    public int getFragmentIndex() {
    }

    public static DataEyeGetPushTrajectory getInstance() {
    }

    public PolynomialTrajectory[] getPolynomialTrajectory() {
    }

    public int getSessionId() {
    }

    public boolean isLastFragment() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }

    @Override  // dji.midware.interfaces.DJIDataAsync2Listener
    public void start() {
    }
}

