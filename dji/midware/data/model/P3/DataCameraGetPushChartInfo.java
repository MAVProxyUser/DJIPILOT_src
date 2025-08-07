package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import java.util.Arrays;

public class DataCameraGetPushChartInfo extends DataBase {
    public static final int MAX_LENGTH;
    private static DataCameraGetPushChartInfo instance;
    private final short[] mLightValues;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetPushChartInfo getInstance() {
    }

    public short[] getParams() {
        Arrays.fill(this.mLightValues, 0);
        if(this._recData != null && this._recData.length > 0) {
            for(int v = 0; v < this._recData.length; ++v) {
                this.mLightValues[v] = (short)(this._recData[v] & 0xFF);
            }
        }
        return this.mLightValues;
    }
}

