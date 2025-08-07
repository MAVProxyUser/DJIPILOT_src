package dji.midware.data.model.P3;

import dji.midware.util.BytesUtil;

public class DataCameraTauParamDigitalInc extends DataCameraTauParamer {
    public DataCameraTauParamDigitalInc Lc(int v) {
        this.kom = BytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((short)v));
        return this;
    }

    public int getValue() {
    }
}

