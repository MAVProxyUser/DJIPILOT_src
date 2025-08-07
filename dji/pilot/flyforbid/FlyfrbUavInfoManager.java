package dji.pilot.flyforbid;

import android.content.Context;
import android.location.Location;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.midware.broadcastReceivers.DJINetWorkReceiver;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataADSBGetFlycKeyVersion;
import dji.midware.data.model.P3.DataFlycSendGpsToFlyc;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.pilot.flyunlimit.util.FUUtils;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FlyfrbUavInfoManager {
    public interface OnKeyVersionGotListener {
        void dKX();

        void dKY();
    }

    private static FlyfrbUavInfoManager lwG;
    private static final int lwH;
    private static final int lwI;
    private static final int lwJ;
    private static final int lwK;
    private static final int lwL;
    private static final int lwM;
    private Handler lwN;
    private static final int lwO;
    public static int lwP;
    private Context mContext;
    private Location mCurPhoneLoc;

    static {
    }

    private FlyfrbUavInfoManager(Context context0, Looper looper0) {
        this.mContext = context0.getApplicationContext();
        if(!DJIEventBusUtil.getDefault().isRegistered(this)) {
            DJIEventBusUtil.getDefault().register(this);
        }
        this.lwN = new Handler(looper0, new Handler.Callback() {
            final FlyfrbUavInfoManager lwQ;

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        });
        if(ServiceManager.getInstance().isRemoteOK()) {
            this.dKS();
            this.dKT();
            this.dKU();
        }
    }

    public void Wwwwwwwww(Location location0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbUavInfoManager flyfrbUavInfoManager0) {
        flyfrbUavInfoManager0.dKU();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbUavInfoManager flyfrbUavInfoManager0) {
    }

    public static FlyfrbUavInfoManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Looper looper0) {
        FlyfrbUavInfoManager flyfrbUavInfoManager0;
        Class class0 = FlyfrbUavInfoManager.class;
        synchronized(class0) {
            if(FlyfrbUavInfoManager.lwG == null) {
                FlyfrbUavInfoManager.lwG = new FlyfrbUavInfoManager(context0, looper0);
            }
            flyfrbUavInfoManager0 = FlyfrbUavInfoManager.lwG;
        }
        return flyfrbUavInfoManager0;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbUavInfoManager flyfrbUavInfoManager0) {
        flyfrbUavInfoManager0.dKS();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnKeyVersionGotListener flyfrbUavInfoManager$OnKeyVersionGotListener0) {
        if(!FUUtils.dLI() && FlyfrbUavInfoManager.lwP == -1) {
            DataADSBGetFlycKeyVersion.getInstance().setRepeatTime(1).start(new DJIDataCallBack(flyfrbUavInfoManager$OnKeyVersionGotListener0) {
                final FlyfrbUavInfoManager lwQ;
                final OnKeyVersionGotListener lwR;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        if(flyfrbUavInfoManager$OnKeyVersionGotListener0 != null) {
            flyfrbUavInfoManager$OnKeyVersionGotListener0.dKX();
        }
    }

    private void dKS() {
        boolean z;
        double f1;
        Location location0 = this.mCurPhoneLoc;
        double f = 0.0;
        if(location0 == null) {
            z = false;
            f1 = 0.0;
        }
        else {
            f = location0.getLatitude();
            f1 = this.mCurPhoneLoc.getLongitude();
            z = true;
        }
        new DataFlycSendGpsToFlyc().sm(z).QQOOOOOOOOO(f).QQOOOOOOOO(f1).so(DJINetWorkReceiver.cR(this.mContext)).sn(true).V(System.currentTimeMillis()).start(null);
        this.lwN.sendEmptyMessageDelayed(7, 10000L);
    }

    private void dKT() {
    }

    private void dKU() {
        DataADSBGetFlycKeyVersion.getInstance().setRepeatTime(10).start(new DJIDataCallBack() {
            final FlyfrbUavInfoManager lwQ;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    private void dKV() {
    }

    public boolean dKW() {
        return FUUtils.dLI() ? true : FlyfrbUavInfoManager.lwP != -1;
    }

    public static FlyfrbUavInfoManager getInstance() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
        if(dataCameraEvent0.equals(DataCameraEvent.ConnectLose)) {
            this.lwN.removeMessages(7);
            this.lwN.removeMessages(9);
            this.dKV();
            return;
        }
        if(dataCameraEvent0.equals(DataCameraEvent.ConnectOK)) {
            if(!this.lwN.hasMessages(7)) {
                this.lwN.sendEmptyMessageDelayed(7, 2000L);
            }
            if(!this.lwN.hasMessages(9)) {
                this.lwN.sendEmptyMessageDelayed(9, 2000L);
            }
            this.lwN.removeMessages(8);
            this.lwN.sendEmptyMessageDelayed(8, 1000L);
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
        if(dataEvent0.equals(DataEvent.ConnectLose)) {
            this.lwN.removeMessages(7);
            this.lwN.removeMessages(9);
            this.dKV();
        }
    }
}

