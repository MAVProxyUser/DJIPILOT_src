package dji.internal.version;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.interfaces.DJIDataCallBack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;

public class DJIDeviceVersionRequest {
    class GetVersionCallBack implements DJIDataCallBack {
        private long MIN_VALUE;
        final DJIDeviceVersionRequest jNF;
        private DJIDeviceVersion jNH;

        public GetVersionCallBack(DJIDeviceVersionRequest dJIDeviceVersionRequest0, DJIDeviceVersion dJIDeviceVersion0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onFailure(Ccode ccode0) {
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("fail : ");
            stringBuilder0.append(this.jNH.firmware);
            this.jNH.version = this.MIN_VALUE;
            this.jNF.dgS();
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onSuccess(Object object0) {
            if((DeviceType.isFLYC(this.jNH.deviceType)) && this.jNH.moduleId == 5) {
                this.jNH.setVersion(((DataCommonGetVersion)object0).getLoader("."));
            }
            else if((DeviceType.isCAMERA(this.jNH.deviceType)) && this.jNH.moduleId == 1) {
                this.jNH.setVersion(((DataCommonGetVersion)object0).getLoader("."));
            }
            else {
                this.jNH.setVersion(((DataCommonGetVersion)object0).getFirmVer("."));
            }
            if((DeviceType.isDM368_G(this.jNH.deviceType)) || (DeviceType.isFPGA_G(this.jNH.deviceType)) || (DeviceType.isTRANSFORM_G(this.jNH.deviceType)) || (DeviceType.isOSD(this.jNH.deviceType))) {
                int v = ((DataCommonGetVersion)object0).getLoaderByte(2);
                if(this.jNH.moduleId != v) {
                    this.jNH.version = this.MIN_VALUE;
                    this.jNH.versionStr = null;
                }
            }
            if((DeviceType.isDM368_G(this.jNH.deviceType)) && this.jNH.version == 0L) {
                this.jNH.version = this.MIN_VALUE;
                this.jNH.versionStr = null;
            }
            this.jNF.jNA.remove(this.jNH.firmware);
            this.jNF.dgS();
        }
    }

    public interface ResultCallBack {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, ArrayList arg2);
    }

    private static final int MAX_RETRY;
    private static final String TAG;
    private Handler handler;
    private HashMap jNA;
    private ArrayList jNB;
    private ResultCallBack jNC;
    private static final int jND;
    private ArrayList jNE;
    private String[] jNz;
    private int retryTime;

    public DJIDeviceVersionRequest(String[] arr_s, ResultCallBack dJIDeviceVersionRequest$ResultCallBack0) {

        class dji.internal.version.DJIDeviceVersionRequest.1 implements Handler.Callback {
            final DJIDeviceVersionRequest jNF;

            dji.internal.version.DJIDeviceVersionRequest.1(DJIDeviceVersionRequest dJIDeviceVersionRequest0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {

                class dji.internal.version.DJIDeviceVersionRequest.1.1 extends Thread {
                    final dji.internal.version.DJIDeviceVersionRequest.1 jNG;

                    dji.internal.version.DJIDeviceVersionRequest.1.1() {
                        dji.internal.version.DJIDeviceVersionRequest.1.this = dJIDeviceVersionRequest$10;
                        super();
                    }

                    @Override
                    public void run() {
                        DJIDeviceVersionRequest.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.internal.version.DJIDeviceVersionRequest.1.this.jNF);
                    }
                }

            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDeviceVersionRequest dJIDeviceVersionRequest0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDeviceVersionRequest dJIDeviceVersionRequest0, String s) {
    }

    private void dgR() {
        this.jNE = new ArrayList();
        for(Object object0: this.jNA.entrySet()) {
            this.jNE.add(((Map.Entry)object0).getValue());
        }
        this.dgS();
    }

    private void dgS() {
    }

    private void log(String s) {
    }

    private void qk(boolean z) {
    }
}

