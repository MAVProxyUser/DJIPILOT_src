package dji.midware.interfaces;

import dji.midware.data.config.P3.Ccode;

public interface DJIDataCallBack {
    void onFailure(Ccode arg1);

    void onSuccess(Object arg1);
}

