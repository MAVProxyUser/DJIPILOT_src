package com.amap.api.maps.offlinemap;

import android.content.Context;
import android.os.Handler;
import com.amap.api.mapcore.util.az;
import com.amap.api.mapcore.util.ba.a;
import com.amap.api.mapcore.util.ba;
import com.amap.api.mapcore.util.be;
import com.amap.api.mapcore.util.hd;
import com.amap.api.maps.AMap;
import com.amap.api.maps.AMapException;
import java.util.ArrayList;

public final class OfflineMapManager {
    public interface OfflineLoadedListener {
        void onVerifyComplete();
    }

    public interface OfflineMapDownloadListener {
        void onCheckUpdate(boolean arg1, String arg2);

        void onDownload(int arg1, int arg2, String arg3);

        void onRemove(boolean arg1, String arg2, String arg3);
    }

    be a;
    ba b;
    private Context c;
    private OfflineMapDownloadListener d;
    private OfflineLoadedListener e;
    private Handler f;
    private Handler g;

    public OfflineMapManager(Context context0, OfflineMapDownloadListener offlineMapManager$OfflineMapDownloadListener0) {
    }

    public OfflineMapManager(Context context0, OfflineMapDownloadListener offlineMapManager$OfflineMapDownloadListener0, AMap aMap0) {
    }

    static OfflineMapDownloadListener a(OfflineMapManager offlineMapManager0) {
    }

    private void a() throws AMapException {
    }

    private void a(Context context0) {

        class com.amap.api.maps.offlinemap.OfflineMapManager.1 implements a {
            final OfflineMapManager a;

            com.amap.api.maps.offlinemap.OfflineMapManager.1(OfflineMapManager offlineMapManager0) {
            }

            @Override  // com.amap.api.mapcore.util.ba$a
            public void a() {

                class com.amap.api.maps.offlinemap.OfflineMapManager.1.4 implements Runnable {
                    final com.amap.api.maps.offlinemap.OfflineMapManager.1 a;

                    com.amap.api.maps.offlinemap.OfflineMapManager.1.4(com.amap.api.maps.offlinemap.OfflineMapManager.1 offlineMapManager$10) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.amap.api.mapcore.util.ba$a
            public void a(az az0) {

                class com.amap.api.maps.offlinemap.OfflineMapManager.1.1 implements Runnable {
                    final az a;
                    final com.amap.api.maps.offlinemap.OfflineMapManager.1 b;

                    com.amap.api.maps.offlinemap.OfflineMapManager.1.1(com.amap.api.maps.offlinemap.OfflineMapManager.1 offlineMapManager$10, az az0) {
                    }

                    @Override
                    public void run() {
                        try {
                            int v = this.a.getcompleteCode();
                            String s = this.a.getCity();
                            OfflineMapManager.a(this.b.a).onDownload(this.a.c().b(), v, s);
                        }
                        catch(Throwable throwable0) {
                            throwable0.printStackTrace();
                        }
                    }
                }

            }

            @Override  // com.amap.api.mapcore.util.ba$a
            public void b(az az0) {
                if(OfflineMapManager.a(this.a) != null && az0 != null) {
                    OfflineMapManager.b(this.a).post(new Runnable(az0) {
                        final az a;
                        final com.amap.api.maps.offlinemap.OfflineMapManager.1 b;

                        @Override
                        public void run() {
                        }
                    });
                }
            }

            @Override  // com.amap.api.mapcore.util.ba$a
            public void c(az az0) {
                if(OfflineMapManager.a(this.a) != null && az0 != null) {
                    com.amap.api.maps.offlinemap.OfflineMapManager.1.3 offlineMapManager$1$30 = new Runnable(az0) {
                        final az a;
                        final com.amap.api.maps.offlinemap.OfflineMapManager.1 b;

                        @Override
                        public void run() {
                        }
                    };
                    OfflineMapManager.b(this.a).post(offlineMapManager$1$30);
                }
            }
        }

    }

    private void a(String s, String s1) throws AMapException {
    }

    static Handler b(OfflineMapManager offlineMapManager0) {
    }

    private void b() {
    }

    static OfflineLoadedListener c(OfflineMapManager offlineMapManager0) {
    }

    public void destroy() {
    }

    public void downloadByCityCode(String s) throws AMapException {
        try {
            this.b.e(s);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public void downloadByCityName(String s) throws AMapException {
        try {
            this.b.d(s);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public void downloadByProvinceName(String s) throws AMapException {

        class com.amap.api.maps.offlinemap.OfflineMapManager.2 implements Runnable {
            final String a;
            final OfflineMapManager b;

            com.amap.api.maps.offlinemap.OfflineMapManager.2(OfflineMapManager offlineMapManager0, String s) {
            }

            @Override
            public void run() {
                try {
                    this.b.b.d(this.a);
                }
                catch(AMapException aMapException0) {
                    hd.c(aMapException0, "OfflineMapManager", "downloadByProvinceName");
                }
            }
        }

    }

    public ArrayList getDownloadOfflineMapCityList() {
    }

    public ArrayList getDownloadOfflineMapProvinceList() {
    }

    public ArrayList getDownloadingCityList() {
    }

    public ArrayList getDownloadingProvinceList() {
    }

    public OfflineMapCity getItemByCityCode(String s) {
    }

    public OfflineMapCity getItemByCityName(String s) {
    }

    public OfflineMapProvince getItemByProvinceName(String s) {
    }

    public ArrayList getOfflineMapCityList() {
    }

    public ArrayList getOfflineMapProvinceList() {
    }

    public void pause() {
    }

    public void remove(String s) {

        class com.amap.api.maps.offlinemap.OfflineMapManager.3 implements Runnable {
            final String a;
            final OfflineMapManager b;

            com.amap.api.maps.offlinemap.OfflineMapManager.3(OfflineMapManager offlineMapManager0, String s) {
            }

            @Override
            public void run() {
                this.b.b.c(this.a);
            }
        }

    }

    public void restart() {
    }

    public void setOnOfflineLoadedListener(OfflineLoadedListener offlineMapManager$OfflineLoadedListener0) {
    }

    public void stop() {
    }

    public void updateOfflineCityByCode(String s) throws AMapException {
    }

    public void updateOfflineCityByName(String s) throws AMapException {
    }

    public void updateOfflineMapProvinceByName(String s) throws AMapException {
        this.a(s, "cityname");
    }
}

