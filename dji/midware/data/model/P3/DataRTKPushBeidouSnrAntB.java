package dji.midware.data.model.P3;

public class DataRTKPushBeidouSnrAntB extends DataRTKPushSnr {
    private static DataRTKPushBeidouSnrAntB kBl;

    static {
    }

    @Override  // dji.midware.data.model.P3.DataRTKPushSnr
    public long dwA() {
    }

    @Override  // dji.midware.data.model.P3.DataRTKPushSnr
    public int[] dwz() {
        return super.dwz();
    }

    public static DataRTKPushBeidouSnrAntB getInstance() {
    }

    @Override  // dji.midware.data.model.P3.DataRTKPushSnr
    public int[] getSnrValues() {
    }

    @Override  // dji.midware.data.model.P3.DataRTKPushSnr
    public void setRecData(byte[] arr_b) {
    }
}

