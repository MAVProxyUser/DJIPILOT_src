package dji.midware.data.model.P3;

public class DataRTKPushGlonassSnrAnt1 extends DataRTKPushSnr {
    private static DataRTKPushGlonassSnrAnt1 kBp;

    static {
    }

    @Override  // dji.midware.data.model.P3.DataRTKPushSnr
    public long dwA() {
    }

    @Override  // dji.midware.data.model.P3.DataRTKPushSnr
    public int[] dwz() {
        return super.dwz();
    }

    public static DataRTKPushGlonassSnrAnt1 getInstance() {
    }

    @Override  // dji.midware.data.model.P3.DataRTKPushSnr
    public int[] getSnrValues() {
        return super.getSnrValues();
    }

    @Override  // dji.midware.data.model.P3.DataRTKPushSnr
    public void setRecData(byte[] arr_b) {
    }
}

