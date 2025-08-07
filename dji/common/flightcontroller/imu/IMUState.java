package dji.common.flightcontroller.imu;

public class IMUState {
    public interface Callback {
        void onUpdate(IMUState arg1);
    }

    private SensorState accelerometerState;
    private float accelerometerValue;
    private int calibrationProgress;
    private CalibrationState calibrationState;
    private boolean[] currentDownside;
    private int currentSideStatus;
    private boolean[] finishCalibrationSide;
    private SensorState gyroscopeState;
    private float gyroscopeValue;
    private int index;
    private boolean isConnected;
    private boolean isMultiSideCalibrationType;
    private MultipleOrientationCalibrationHint multiOrientationCalibrationHint;
    private boolean[] needCalibrationSide;
    private IMUState[] subIMUState;

    public IMUState() {
    }

    public IMUState(int v) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public SensorState getAccelerometerState() {
    }

    public float getAccelerometerValue() {
    }

    public int getCalibrationProgress() {
    }

    public CalibrationState getCalibrationState() {
    }

    public boolean[] getCurrentDownside() {
    }

    public int getCurrentSideStatus() {
    }

    public boolean[] getFinishCalibrationSide() {
    }

    public SensorState getGyroscopeState() {
        return this.gyroscopeState;
    }

    public float getGyroscopeValue() {
    }

    public int getIndex() {
        return this.index;
    }

    public MultipleOrientationCalibrationHint getMultipleOrientationCalibrationHint() {
    }

    public boolean[] getNeedCalibrationSide() {
    }

    public IMUState[] getSubIMUState() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isConnected() {
    }

    public boolean isMultiSideCalibrationType() {
    }

    public void setAccelerometerState(SensorState sensorState0) {
    }

    public void setAccelerometerValue(float f) {
    }

    public void setCalibrationProgress(int v) {
    }

    public void setCalibrationState(CalibrationState calibrationState0) {
    }

    public void setCurrentDownside(boolean[] arr_z) {
    }

    public void setCurrentSideStatus(int v) {
    }

    public void setFinishCalibrationSide(boolean[] arr_z) {
    }

    public void setGyroscopeState(SensorState sensorState0) {
    }

    public void setGyroscopeValue(float f) {
    }

    public void setIndex(int v) {
        this.index = v;
    }

    public void setIsConnected(boolean z) {
        this.isConnected = z;
    }

    public void setMultiOrientationCalibrationHint(MultipleOrientationCalibrationHint multipleOrientationCalibrationHint0) {
        this.multiOrientationCalibrationHint = multipleOrientationCalibrationHint0;
    }

    public void setMultiSideCalibrationType(boolean z) {
    }

    public void setNeedCalibrationSide(boolean[] arr_z) {
        this.needCalibrationSide = arr_z;
    }
}

