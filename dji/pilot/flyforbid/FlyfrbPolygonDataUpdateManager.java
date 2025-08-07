package dji.pilot.flyforbid;

import android.content.Context;
import android.os.HandlerThread;
import com.dji.mapkit.core.models.DJILatLng;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.forbid.db.FlyfrbTfrDbManager;
import dji.midware.data.forbid.util.FlyforbidUtils;
import dji.midware.data.forbid.util.NFZLogUtil;
import dji.midware.data.model.P3.DataFlycUpdateFlyforbidArea;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.pilot.flyforbid.update.state.FlyfrbPolygonUpdateStateMachine;
import dji.pilot.flyforbid.update.state.FlyfrbUpdateHelper;
import dji.pilot.flyunlimit.interfaces.FlyforbidDataUpdateBaseCallback;
import dji.pilot.flyunlimit.interfaces.PolygonUpdateCmpUuidCallback;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FlyfrbPolygonDataUpdateManager {
    private static final String jBI;
    private long luN;
    private FlyfrbTfrDbManager lwj;
    private DJILatLng lwk;
    private static boolean lwl;
    private DJILatLng lwm;
    private FlyfrbPolygonUpdateStateMachine lwn;
    private String lwo;
    private Context mContext;
    private DJILatLng mCurProcessPos;

    static {
    }

    public FlyfrbPolygonDataUpdateManager(Context context0, HandlerThread handlerThread0) {
        this.lwk = new DJILatLng(0.0, 0.0);
        this.lwm = new DJILatLng(0.0, 0.0);
        this.luN = 0L;
        this.mCurProcessPos = new DJILatLng(0.0, 0.0);
        this.lwo = "";
        this.mContext = context0.getApplicationContext();
        this.lwj = FlyfrbTfrDbManager.getInstance();
        this.lwn = new FlyfrbPolygonUpdateStateMachine("FlyfrbPolygonDataUpdateManager", handlerThread0.getLooper(), this);
        this.lwn.start();
        DJIEventBusUtil.register(this);
    }

    public boolean IIlll(double f, double f1) {
        return FlyfrbPolygonDataUpdateManager.lwl ? true : ((double)FlyforbidUtils.getDistance(f, f1, this.lwk.latitude, this.lwk.longitude)) > 5000.0;
    }

    public void IIllll(double f, double f1) {
    }

    public void IIlllllll(double f, double f1) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbPolygonDataUpdateManager flyfrbPolygonDataUpdateManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, FlyforbidDataUpdateBaseCallback flyforbidDataUpdateBaseCallback0) {

        class dji.pilot.flyforbid.FlyfrbPolygonDataUpdateManager.1 implements Callback {
            final double hnV;
            final double hnW;
            final FlyforbidDataUpdateBaseCallback luR;
            final FlyfrbPolygonDataUpdateManager lwp;
            final long val$timestamp;

            dji.pilot.flyforbid.FlyfrbPolygonDataUpdateManager.1(FlyfrbPolygonDataUpdateManager flyfrbPolygonDataUpdateManager0, FlyforbidDataUpdateBaseCallback flyforbidDataUpdateBaseCallback0, long v, double f, double f1) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidDataUpdateBaseCallback flyforbidDataUpdateBaseCallback0) {
        new DataFlycUpdateFlyforbidArea().MS(2).start(new DJIDataCallBack(flyforbidDataUpdateBaseCallback0) {
            final FlyforbidDataUpdateBaseCallback luR;
            final FlyfrbPolygonDataUpdateManager lwp;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    static DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbPolygonDataUpdateManager flyfrbPolygonDataUpdateManager0, DJILatLng dJILatLng0) {
        flyfrbPolygonDataUpdateManager0.lwk = dJILatLng0;
        return dJILatLng0;
    }

    static FlyfrbTfrDbManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbPolygonDataUpdateManager flyfrbPolygonDataUpdateManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResetTfrFetchCondition flyforbidEventManager$ResetTfrFetchCondition0) {
        if(FlyfrbUpdateHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyforbidEventManager$ResetTfrFetchCondition0)) {
            return;
        }
        this.lwm = new DJILatLng(0.0, 0.0);
        this.lwk = new DJILatLng(0.0, 0.0);
        this.lwn.sendMessage(FlyfrbPolygonUpdateStateMachine.iZA);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidDataUpdateBaseCallback flyforbidDataUpdateBaseCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolygonUpdateCmpUuidCallback polygonUpdateCmpUuidCallback0) {

        class dji.pilot.flyforbid.FlyfrbPolygonDataUpdateManager.2 implements DJIDataCallBack {
            final FlyfrbPolygonDataUpdateManager lwp;
            final String lwq;
            final PolygonUpdateCmpUuidCallback lwr;

            dji.pilot.flyforbid.FlyfrbPolygonDataUpdateManager.2(FlyfrbPolygonDataUpdateManager flyfrbPolygonDataUpdateManager0, String s, PolygonUpdateCmpUuidCallback polygonUpdateCmpUuidCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, int v2, FlyforbidDataUpdateBaseCallback flyforbidDataUpdateBaseCallback0) {

        class dji.pilot.flyforbid.FlyfrbPolygonDataUpdateManager.3 implements DJIDataCallBack {
            final FlyforbidDataUpdateBaseCallback luR;
            final FlyfrbPolygonDataUpdateManager lwp;
            final int lws;
            final byte[] lwt;
            final int lwu;
            final int val$index;

            dji.pilot.flyforbid.FlyfrbPolygonDataUpdateManager.3(FlyfrbPolygonDataUpdateManager flyfrbPolygonDataUpdateManager0, int v, int v1, FlyforbidDataUpdateBaseCallback flyforbidDataUpdateBaseCallback0, byte[] arr_b, int v2) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
        if(dJINetWorkReceiver$DJINetWorkStatusEvent0 == DJINetWorkStatusEvent.CONNECT_OK && (this.IIlll(this.mCurProcessPos.latitude, this.mCurProcessPos.longitude))) {
            NFZLogUtil.savedLOGD("polygon update network switch to connect ok");
            this.lwn.sendMessage(FlyfrbPolygonUpdateStateMachine.iZA);
        }
    }

    static boolean uL(boolean z) {
    }
}

