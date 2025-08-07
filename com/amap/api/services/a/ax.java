package com.amap.api.services.a;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.INearbySearch;
import com.amap.api.services.nearby.NearbySearch.NearbyListener;
import com.amap.api.services.nearby.NearbySearch.NearbyQuery;
import com.amap.api.services.nearby.NearbySearchResult;
import com.amap.api.services.nearby.UploadInfo;
import com.amap.api.services.nearby.UploadInfoCallback;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;

public class ax implements INearbySearch {
    class a extends TimerTask {
        final ax a;

        private a(ax ax0) {
        }

        a(com.amap.api.services.a.ax.1 ax$10) {
        }

        @Override
        public void run() {
        }
    }

    private List a;
    private String b;
    private Context c;
    private t d;
    private static long e;
    private ExecutorService f;
    private LatLonPoint g;
    private String h;
    private boolean i;
    private Timer j;
    private UploadInfoCallback k;
    private TimerTask l;

    static {
    }

    public ax(Context context0) {
        this.a = new ArrayList();
        this.g = null;
        this.h = null;
        this.i = false;
        this.j = new Timer();
        this.c = context0.getApplicationContext();
        this.d = t.a();
    }

    private int a() throws AMapException {
    }

    static int a(ax ax0, UploadInfo uploadInfo0) {
    }

    private int a(UploadInfo uploadInfo0) {
    }

    static t a(ax ax0) {
    }

    private boolean a(NearbyQuery nearbySearch$NearbyQuery0) {
        return nearbySearch$NearbyQuery0 == null ? false : nearbySearch$NearbyQuery0.getCenterPoint() != null;
    }

    private boolean a(String s) {
    }

    @Override  // com.amap.api.services.interfaces.INearbySearch
    public void addNearbyListener(NearbyListener nearbySearch$NearbyListener0) {
    }

    static int b(ax ax0, UploadInfo uploadInfo0) {
    }

    private int b(UploadInfo uploadInfo0) {
    }

    static List b(ax ax0) {
    }

    static int c(ax ax0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.INearbySearch
    public void clearUserInfoAsyn() {

        class com.amap.api.services.a.ax.1 implements Runnable {
            final ax a;

            com.amap.api.services.a.ax.1() {
                ax.this = ax0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    static UploadInfoCallback d(ax ax0) {
    }

    @Override  // com.amap.api.services.interfaces.INearbySearch
    public void destroy() {
    }

    @Override  // com.amap.api.services.interfaces.INearbySearch
    public void removeNearbyListener(NearbyListener nearbySearch$NearbyListener0) {
    }

    @Override  // com.amap.api.services.interfaces.INearbySearch
    public NearbySearchResult searchNearbyInfo(NearbyQuery nearbySearch$NearbyQuery0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.INearbySearch
    public void searchNearbyInfoAsyn(NearbyQuery nearbySearch$NearbyQuery0) {

        class com.amap.api.services.a.ax.3 implements Runnable {
            final NearbyQuery a;
            final ax b;

            com.amap.api.services.a.ax.3(ax ax0, NearbyQuery nearbySearch$NearbyQuery0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.INearbySearch
    public void setUserID(String s) {
    }

    @Override  // com.amap.api.services.interfaces.INearbySearch
    public void startUploadNearbyInfoAuto(UploadInfoCallback uploadInfoCallback0, int v) {
    }

    @Override  // com.amap.api.services.interfaces.INearbySearch
    public void stopUploadNearbyInfoAuto() {
        __monitor_enter(this);
        try {
            if(this.l != null) {
                this.l.cancel();
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            try {
                j.a(throwable0, "NearbySearch", "stopUploadNearbyInfoAuto");
            label_8:
                this.i = false;
                this.l = null;
            }
            catch(Throwable throwable1) {
                __monitor_exit(this);
                throw throwable1;
            }
        }
        __monitor_exit(this);
    }

    @Override  // com.amap.api.services.interfaces.INearbySearch
    public void uploadNearbyInfoAsyn(UploadInfo uploadInfo0) {

        class com.amap.api.services.a.ax.2 implements Runnable {
            final UploadInfo a;
            final ax b;

            com.amap.api.services.a.ax.2(ax ax0, UploadInfo uploadInfo0) {
            }

            @Override
            public void run() {
            }
        }

    }
}

