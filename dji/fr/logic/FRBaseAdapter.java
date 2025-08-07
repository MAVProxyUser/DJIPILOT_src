package dji.fr.logic;

import android.content.Context;
import dji.midware.util.DJIEventBusUtil;

public abstract class FRBaseAdapter {
    protected final String TAG;
    protected Context mContext;

    public FRBaseAdapter(Context context0) {
    }

    protected void LOGD(String s) {
    }

    protected void LOGE(String s) {
    }

    protected abstract void cSR();

    protected abstract void cSS();

    public void register() {
        DJIEventBusUtil.register(this);
        this.cSR();
    }

    public void unregister() {
    }
}

