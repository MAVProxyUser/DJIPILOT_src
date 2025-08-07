package com.dji.mapkit.amap.offlinemap;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.widget.Toast;
import androidx.core.app.NotificationCompat.Builder;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.offlinemap.OfflineMapManager.OfflineLoadedListener;
import com.amap.api.maps.offlinemap.OfflineMapManager.OfflineMapDownloadListener;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.dji.mapkit.amap.status.AMapOfflineMapDownloadStatus;
import java.lang.ref.WeakReference;
import java.util.List;

public class AmapOfflineMapManager implements OfflineLoadedListener, OfflineMapDownloadListener {
    public interface AmapOfflineMapInitListener {
        void bRE();
    }

    static class InternalHandler extends Handler {
        private WeakReference gSo;

        public InternalHandler(AmapOfflineMapManager amapOfflineMapManager0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
            if(this.gSo != null && this.gSo.get() != null && message0.what == 1) {
                AmapOfflineMapManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AmapOfflineMapManager)this.gSo.get())).stop();
                AmapOfflineMapManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AmapOfflineMapManager)this.gSo.get()), false);
                if((message0.obj instanceof StopCallback)) {
                    ((StopCallback)message0.obj).onStopped();
                }
            }
        }
    }

    public class NetworkConnectChangedReceiver extends BroadcastReceiver {
        final AmapOfflineMapManager gSn;

        public NetworkConnectChangedReceiver(AmapOfflineMapManager amapOfflineMapManager0) {
        }

        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
        }

        private String yc(int v) {
        }
    }

    public interface StopCallback {
        void bRF();

        void onStopped();
    }

    private Builder MS;
    private static final String TAG;
    private boolean bIK;
    private OfflineMapManager gSc;
    private AmapOfflineMapInitListener gSd;
    private OfflineMapAmapViewWrap gSe;
    private List gSf;
    String[] gSg;
    private NetworkConnectChangedReceiver gSh;
    private boolean gSi;
    private boolean gSj;
    private boolean gSk;
    private static AmapOfflineMapManager gSl;
    private static final int gSm;
    private Handler handler;
    private HandlerThread handlerThread;
    private Context mContext;
    private Handler mHandler;
    private NotificationManager mNotificationManager;

    public boolean FQ() {
    }

    static OfflineMapManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AmapOfflineMapManager amapOfflineMapManager0) {
        return amapOfflineMapManager0.gSc;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AmapOfflineMapManager amapOfflineMapManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AmapOfflineMapManager amapOfflineMapManager0, boolean z) {
        amapOfflineMapManager0.gSk = z;
        return z;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AmapOfflineMapInitListener amapOfflineMapManager$AmapOfflineMapInitListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StopCallback amapOfflineMapManager$StopCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineMapAmapViewWrap offlineMapAmapViewWrap0) {
    }

    public String[] bRA() {
    }

    private void bRB() {
    }

    public void bRC() {
    }

    private String bRD() {
    }

    public List bRx() {
        return this.gSf;
    }

    public List bRy() {
    }

    public List bRz() {
        return this.gSc.getDownloadOfflineMapCityList();
    }

    public void dispose() {
    }

    public void downloadByCityCode(String s) throws AMapException {
    }

    public void downloadByCityName(String s) throws AMapException {
    }

    public void downloadByProvinceName(String s) throws AMapException {
    }

    public static AmapOfflineMapManager getInstance() {
    }

    public void init(Context context0) {
    }

    @Override  // com.amap.api.maps.offlinemap.OfflineMapManager$OfflineMapDownloadListener
    public void onCheckUpdate(boolean z, String s) {
    }

    @Override  // com.amap.api.maps.offlinemap.OfflineMapManager$OfflineMapDownloadListener
    public void onDownload(int v, int v1, String s) {
        switch(v) {
            case -1: {
                this.mNotificationManager.cancel(0);
                Log.e("AmapOfflineMapManager", "download:  ERROR " + s);
                break;
            }
            case 0: {
                this.gSj = false;
                if(this.gSi) {
                    this.pause();
                    return;
                }
                this.yb(v1);
                Log.d("AmapOfflineMapManager", "download: " + v1 + "%," + s);
                break;
            }
            case 1: {
                Log.d("AmapOfflineMapManager", "unzip: " + v1 + "%," + s);
                break;
            }
            case 2: {
                Log.d("AmapOfflineMapManager", "WAITING: " + v1 + "%," + s);
                break;
            }
            case 3: {
                Log.d("AmapOfflineMapManager", "pause: " + v1 + "%," + s);
                this.mNotificationManager.cancel(0);
                break;
            }
            case 4: {
                AMapOfflineMapDownloadStatus.getInstance().bRY();
                Builder notificationCompat$Builder0 = this.MS;
                Context context0 = this.mContext;
                Object[] arr_object = {this.bRD()};
                notificationCompat$Builder0.Wwwwwwwwwwwww(context0.getString(string.offline_map_download_text, arr_object)).Wwwwwwwwwwww(this.mContext.getText(string.offline_map_downloaded)).Llllllllll(drawable.offline_map_downloading);
                this.MS.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(100, 100, false);
                this.mNotificationManager.notify(0, this.MS.build());
                break;
            }
            case 5: {
                this.mNotificationManager.cancel(0);
                break;
            }
            case 101: {
                Log.e("AmapOfflineMapManager", "download:  EXCEPTION_NETWORK_LOADING " + s);
                if(!this.gSj) {
                    this.gSj = true;
                    Toast.makeText(this.mContext, string.offline_map_network_exception, 0).show();
                }
                this.gSc.pause();
                break;
            }
            case 102: {
                this.mNotificationManager.cancel(0);
                Log.e("AmapOfflineMapManager", "download:  EXCEPTION_AMAP " + s);
                Toast.makeText(this.mContext, string.offline_map_network_exception, 0).show();
                break;
            }
            case 103: {
                Log.e("AmapOfflineMapManager", "download:  EXCEPTION_SDCARD " + s);
                if(!this.gSj) {
                    this.gSj = true;
                    Toast.makeText(this.mContext, string.offline_map_storage_space_no_enough_hint, 0).show();
                }
            }
        }
        OfflineMapAmapViewWrap offlineMapAmapViewWrap0 = this.gSe;
        if(offlineMapAmapViewWrap0 != null) {
            offlineMapAmapViewWrap0.ED();
        }
    }

    @Override  // com.amap.api.maps.offlinemap.OfflineMapManager$OfflineMapDownloadListener
    public void onRemove(boolean z, String s, String s1) {
    }

    @Override  // com.amap.api.maps.offlinemap.OfflineMapManager$OfflineLoadedListener
    public void onVerifyComplete() {

        class com.dji.mapkit.amap.offlinemap.AmapOfflineMapManager.1 implements Runnable {
            final AmapOfflineMapManager gSn;

            com.dji.mapkit.amap.offlinemap.AmapOfflineMapManager.1(AmapOfflineMapManager amapOfflineMapManager0) {
            }

            @Override
            public void run() {
                if(this.gSn.gSd != null) {
                    this.gSn.gSd.bRE();
                }
            }
        }

    }

    public void pause() {
        this.gSc.pause();
    }

    public void remove(String s) {
    }

    public void restart() {
    }

    public void updateOfflineCityByCode(String s) throws AMapException {
    }

    private void yb(int v) {
    }
}

