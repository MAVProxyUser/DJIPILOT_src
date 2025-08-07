package dji.pilot.flyforbid;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.dji.mapkit.core.models.DJILatLng;
import dji.midware.data.forbid.db.FlyforbidDbManager;
import dji.midware.data.forbid.db.FlyfrbTfrDbManager;
import dji.midware.data.forbid.util.NFZLogUtil;
import dji.pilot.flyforbid.update.state.FlyforbidUpdateStateMachine;
import dji.pilot.flyunlimit.interfaces.FlyforbidDataUpdateBaseCallback;
import dji.thirdparty.okhttp3.Call;
import dji.thirdparty.okhttp3.Callback;
import dji.thirdparty.okhttp3.Response;
import java.io.IOException;

public class FlyforbidDataUpdateManager {
    private FlyforbidUpdateStateMachine iRM;
    private static final String jBI;
    private String luL;
    private DJILatLng luM;
    private long luN;
    private FlyforbidDbManager luO;
    private FlyfrbTfrDbManager luP;
    private FlyforbidEventManager luQ;
    private Context mContext;
    private String mCountry;
    private Handler mHandler;

    public FlyforbidDataUpdateManager(Context context0, HandlerThread handlerThread0, FlyforbidEventManager flyforbidEventManager0) {
        this.mCountry = "unknown";
        this.luL = "airmap";
        this.luM = new DJILatLng(0.0, 0.0);
        this.luN = 0L;
        this.mContext = context0.getApplicationContext();
        this.luO = FlyforbidDbManager.getInstance();
        this.luP = FlyfrbTfrDbManager.getInstance();
        this.mHandler = new Handler(handlerThread0.getLooper());
        this.luQ = flyforbidEventManager0;
        this.iRM = new FlyforbidUpdateStateMachine("FlyforbidDataUpdateManager", handlerThread0.getLooper(), this);
        this.iRM.start();
    }

    public void IIllllll(double f, double f1) {
    }

    public void IIlllllll(double f, double f1) {
    }

    static FlyfrbTfrDbManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidDataUpdateManager flyforbidDataUpdateManager0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidDataUpdateManager flyforbidDataUpdateManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, FlyforbidDataUpdateBaseCallback flyforbidDataUpdateBaseCallback0) {

        class dji.pilot.flyforbid.FlyforbidDataUpdateManager.1 implements Callback {
            final double hnV;
            final double hnW;
            final FlyforbidDataUpdateBaseCallback luR;
            final FlyforbidDataUpdateManager luS;

            dji.pilot.flyforbid.FlyforbidDataUpdateManager.1(FlyforbidDataUpdateManager flyforbidDataUpdateManager0, FlyforbidDataUpdateBaseCallback flyforbidDataUpdateBaseCallback0, double f, double f1) {
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onFailure(Call call0, IOException iOException0) {
                FlyforbidDataUpdateBaseCallback flyforbidDataUpdateBaseCallback0 = this.luR;
                if(flyforbidDataUpdateBaseCallback0 != null) {
                    flyforbidDataUpdateBaseCallback0.GU();
                }
                NFZLogUtil.savedLOGE(("Fetch circle tfrs onFailure: " + iOException0));
            }

            @Override  // dji.thirdparty.okhttp3.Callback
            public void onResponse(Call call0, Response response0) throws IOException {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResetTfrFetchCondition flyforbidEventManager$ResetTfrFetchCondition0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrbDataSentListener flyfrbDataSender$FrbDataSentListener0) {
    }
}

