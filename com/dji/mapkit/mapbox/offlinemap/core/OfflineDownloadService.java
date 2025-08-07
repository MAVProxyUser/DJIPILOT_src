package com.dji.mapkit.mapbox.offlinemap.core;

import com.dji.mapkit.mapbox.offlinemap.status.MapboxOfflineMapDownloadStatus;
import com.dji.mapkit.mapbox.offlinemap.utils.OfflineLog;
import com.dji.mapkit.mapbox.offlinemap.utils.OfflineMapboxUtils;
import com.mapbox.mapboxsdk.offline.OfflineRegion.OfflineRegionDeleteCallback;
import com.mapbox.mapboxsdk.offline.OfflineRegion.OfflineRegionObserver;
import com.mapbox.mapboxsdk.offline.OfflineRegion.OfflineRegionUpdateMetadataCallback;
import com.mapbox.mapboxsdk.offline.OfflineRegion;
import com.mapbox.mapboxsdk.offline.OfflineRegionError;
import com.mapbox.mapboxsdk.offline.OfflineRegionStatus;
import java.util.List;

public class OfflineDownloadService {
    class MapboxOfflineRegionObserver implements OfflineRegionObserver {
        final OfflineDownloadService hel;
        private OfflineRegion hem;
        private boolean hen;

        MapboxOfflineRegionObserver(OfflineDownloadService offlineDownloadService0, OfflineRegion offlineRegion0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxOfflineRegionObserver offlineDownloadService$MapboxOfflineRegionObserver0) {
            return offlineDownloadService$MapboxOfflineRegionObserver0.hen;
        }

        static OfflineRegion Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxOfflineRegionObserver offlineDownloadService$MapboxOfflineRegionObserver0) {
            return offlineDownloadService$MapboxOfflineRegionObserver0.hem;
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxOfflineRegionObserver offlineDownloadService$MapboxOfflineRegionObserver0, boolean z) {
        }

        @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionObserver
        public void mapboxTileCountLimitExceeded(long v) {
            if(!this.hen) {
                this.hen = true;
                OfflineDownloadService.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hel);
                OfflineDownloadService.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hel, this.hem);
            }
        }

        @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionObserver
        public void onError(OfflineRegionError offlineRegionError0) {
        }

        @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionObserver
        public void onStatusChanged(OfflineRegionStatus offlineRegionStatus0) {

            class com.dji.mapkit.mapbox.offlinemap.core.OfflineDownloadService.MapboxOfflineRegionObserver.1 implements OfflineRegionUpdateMetadataCallback {
                final long heo;
                final MapboxOfflineRegionObserver hep;

                com.dji.mapkit.mapbox.offlinemap.core.OfflineDownloadService.MapboxOfflineRegionObserver.1(MapboxOfflineRegionObserver offlineDownloadService$MapboxOfflineRegionObserver0, long v) {
                }

                @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionUpdateMetadataCallback
                public void onError(String s) {
                }

                @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionUpdateMetadataCallback
                public void onUpdate(byte[] arr_b) {
                    OfflineRegion offlineRegion0 = MapboxOfflineRegionObserver.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hep);
                    OfflineDownloadService.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hep.hel, offlineRegion0);
                    MapboxOfflineMapDownloadStatus.getInstance().Xxxxx(this.heo);
                }
            }

        }
    }

    private static OfflineDownloadService hee;
    private static boolean hef;
    private IUIController heg;
    public static final int heh;
    private static int hei;
    private static OfflineRegion hej;
    private List mListeners;

    static {
    }

    private void Wwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    private void Wwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
        OfflineLog.i("===notifyDownloadStart===");
        OfflineDownloadService.hef = true;
        OfflineDownloadService.hej = offlineRegion0;
        for(Object object0: this.mListeners) {
            ((IMapDownloadListener)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(offlineRegion0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {

        class com.dji.mapkit.mapbox.offlinemap.core.OfflineDownloadService.2 implements OfflineRegionDeleteCallback {
            final OfflineRegion hek;
            final OfflineDownloadService hel;

            com.dji.mapkit.mapbox.offlinemap.core.OfflineDownloadService.2(OfflineDownloadService offlineDownloadService0, OfflineRegion offlineRegion0) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionDeleteCallback
            public void onDelete() {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionDeleteCallback
            public void onError(String s) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0) {
        OfflineDownloadService.hei = -1;
        OfflineDownloadService.hej = offlineRegion0;
        OfflineDownloadService.hef = true;
        this.Wwwwwwwwwwwwwwwwwwwwwww(offlineRegion0);
        offlineRegion0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MapboxOfflineRegionObserver(this, offlineRegion0));
        offlineRegion0.BO(1);
    }

    Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineDownloadService offlineDownloadService0, OfflineRegion offlineRegion0) {
        offlineDownloadService0.Wwwwwwwwwwwwwwwwww(offlineRegion0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineDownloadService offlineDownloadService0, OfflineRegion offlineRegion0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineDownloadService offlineDownloadService0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineDownloadService offlineDownloadService0, OfflineRegion offlineRegion0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMapDownloadListener iMapDownloadListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, String s) {
        OfflineMapboxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(offlineRegion0, s, 0L, 1, new OfflineRegionUpdateMetadataCallback(offlineRegion0) {
            final OfflineRegion hek;
            final OfflineDownloadService hel;

            {
                OfflineDownloadService.this = offlineDownloadService0;
                this.hek = offlineRegion0;
                super();
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionUpdateMetadataCallback
            public void onError(String s) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionUpdateMetadataCallback
            public void onUpdate(byte[] arr_b) {
                OfflineDownloadService.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineDownloadService.this, this.hek);
            }
        });
        offlineRegion0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MapboxOfflineRegionObserver(this, offlineRegion0));
        offlineRegion0.BO(1);
    }

    static IUIController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineDownloadService offlineDownloadService0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineDownloadService offlineDownloadService0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineDownloadService offlineDownloadService0, OfflineRegion offlineRegion0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineDownloadService offlineDownloadService0, OfflineRegion offlineRegion0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMapDownloadListener iMapDownloadListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IUIController iUIController0) {
    }

    public void bYj() {
    }

    private void bYk() {
    }

    public static boolean bYl() {
    }

    public static int bYm() {
    }

    public static OfflineRegion bYn() {
    }

    static int bYo() {
    }

    public static OfflineDownloadService getInstance() {
        OfflineDownloadService offlineDownloadService0;
        Class class0 = OfflineDownloadService.class;
        synchronized(class0) {
            if(OfflineDownloadService.hee == null) {
                OfflineDownloadService.hee = new OfflineDownloadService();
            }
            offlineDownloadService0 = OfflineDownloadService.hee;
        }
        return offlineDownloadService0;
    }

    private void yU(int v) {
    }

    static int yV(int v) {
    }
}

