package dji.logic.Handheld;

import android.content.Context;
import android.os.Handler;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataCommonPushHeart;
import dji.midware.data.model.P3.DataOsdSetLED;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.BackgroundLooper;
import java.util.Timer;
import java.util.TimerTask;

public class DJIHandheldHelper {
    static final class SingletonHolder {
        private static final DJIHandheldHelper jPi;

        static {
        }

        static DJIHandheldHelper dhG() {
            return SingletonHolder.jPi;
        }
    }

    private static final String TAG;
    public boolean jPa;
    public boolean jPb;
    public static String jPc;
    public static String jPd;
    private static Runnable jPe;
    private Context mCtx;
    private Timer mHeartTimer;

    static {
    }

    private DJIHandheldHelper() {
    }

    DJIHandheldHelper(dji.logic.Handheld.DJIHandheldHelper.1 dJIHandheldHelper$10) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIHandheldHelper dJIHandheldHelper0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, int v) {

        class dji.logic.Handheld.DJIHandheldHelper.2 extends TimerTask {
            final DataCommonPushHeart jPf;
            final DJIHandheldHelper jPg;

            dji.logic.Handheld.DJIHandheldHelper.2(DJIHandheldHelper dJIHandheldHelper0, DataCommonPushHeart dataCommonPushHeart0) {
            }

            @Override
            public void run() {
                this.jPf.start(null);
            }
        }

    }

    public void dhC() {

        class dji.logic.Handheld.DJIHandheldHelper.1 extends TimerTask {
            final DataCommonPushHeart jPf;
            final DJIHandheldHelper jPg;

            dji.logic.Handheld.DJIHandheldHelper.1(DJIHandheldHelper dJIHandheldHelper0, DataCommonPushHeart dataCommonPushHeart0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void dhD() {
    }

    public void dhE() {
        new Handler(BackgroundLooper.getLooper()).postDelayed(DJIHandheldHelper.jPe, 2000L);
    }

    private void dhF() {

        class dji.logic.Handheld.DJIHandheldHelper.4 implements DJIDataCallBack {
            final DJIHandheldHelper jPg;
            final DataCommonGetVersion jda;

            dji.logic.Handheld.DJIHandheldHelper.4(DJIHandheldHelper dJIHandheldHelper0, DataCommonGetVersion dataCommonGetVersion0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public static DJIHandheldHelper getInstance() {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void ql(boolean z) {
    }

    public void setContext(Context context0) {
    }

    final class dji.logic.Handheld.DJIHandheldHelper.3 implements Runnable {
        @Override
        public void run() {
            new DataOsdSetLED().dvT().Kkkkkkkkkkkkkkkkkkkk(1, -1, 0x20, 0xFF).start(new DJIDataCallBack() {
                final dji.logic.Handheld.DJIHandheldHelper.3 jPh;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
        }
    }

}

