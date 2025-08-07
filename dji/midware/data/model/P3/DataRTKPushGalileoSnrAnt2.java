package dji.midware.data.model.P3;

public class DataRTKPushGalileoSnrAnt2 extends DataRTKPushSnr {
    private static DataRTKPushGalileoSnrAnt2 kBn;

    static {
    }

    @Override  // dji.midware.data.model.P3.DataRTKPushSnr
    public long dwA() {
    }

    @Override  // dji.midware.data.model.P3.DataRTKPushSnr
    public int[] dwz() {
    }

    public static DataRTKPushGalileoSnrAnt2 getInstance() {
        DataRTKPushGalileoSnrAnt2 dataRTKPushGalileoSnrAnt20;
        Class class0 = DataRTKPushGalileoSnrAnt2.class;
        synchronized(class0) {
            if(DataRTKPushGalileoSnrAnt2.kBn == null) {
                DataRTKPushGalileoSnrAnt2.kBn = new DataRTKPushGalileoSnrAnt2();
            }
            dataRTKPushGalileoSnrAnt20 = DataRTKPushGalileoSnrAnt2.kBn;
        }
        return dataRTKPushGalileoSnrAnt20;
    }

    @Override  // dji.midware.data.model.P3.DataRTKPushSnr
    public int[] getSnrValues() {
    }

    @Override  // dji.midware.data.model.P3.DataRTKPushSnr
    public void setRecData(byte[] arr_b) {
    }
}

