package dji.midware.component.rc;

import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.interfaces.DJIDataCallBack;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class DM368GBlockRequest {
    public final String TAG;
    private DataCommonGetVersion kcO;
    private boolean kcP;
    private CountDownLatch latch;

    static CountDownLatch Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DM368GBlockRequest dM368GBlockRequest0) {
        return dM368GBlockRequest0.latch;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DM368GBlockRequest dM368GBlockRequest0, boolean z) {
    }

    public DataCommonGetVersion doN() {
        this.latch = new CountDownLatch(1);
        this.kcO = new DataCommonGetVersion();
        this.kcO.setDeviceType(DeviceType.DM368_G);
        this.kcP = false;
        this.kcO.start(new DJIDataCallBack() {
            final DM368GBlockRequest kcQ;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
        try {
            this.latch.await(3000L, TimeUnit.MILLISECONDS);
        }
        catch(InterruptedException interruptedException0) {
            interruptedException0.printStackTrace();
        }
        DJILog.d("DM368GBlockRequest", "getDM368Block()", new Object[0]);
        return null;
    }
}

