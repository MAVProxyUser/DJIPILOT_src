package dji.midware.interfaces;

import dji.midware.data.config.P3.Ccode;
import java.lang.ref.WeakReference;

public abstract class DJIStaticDataCallBack implements DJIDataCallBack {
    protected final WeakReference gfk;

    public DJIStaticDataCallBack(Object object0) {
    }

    @Override  // dji.midware.interfaces.DJIDataCallBack
    public void onFailure(Ccode ccode0) {
    }

    @Override  // dji.midware.interfaces.DJIDataCallBack
    public void onSuccess(Object object0) {
    }
}

