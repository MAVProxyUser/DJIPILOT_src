package com.mapbox.mapboxsdk.offline;

import android.content.Context;
import android.os.Handler;
import com.mapbox.mapboxsdk.storage.FileSource;

public class OfflineRegion {
    public @interface DownloadState {
    }

    public interface OfflineRegionDeleteCallback {
        void onDelete();

        void onError(String arg1);
    }

    public interface OfflineRegionInvalidateCallback {
        void onError(String arg1);

        void onInvalidate();
    }

    public interface OfflineRegionObserver {
        void mapboxTileCountLimitExceeded(long arg1);

        void onError(OfflineRegionError arg1);

        void onStatusChanged(OfflineRegionStatus arg1);
    }

    public interface OfflineRegionStatusCallback {
        void onError(String arg1);

        void onStatus(OfflineRegionStatus arg1);
    }

    public interface OfflineRegionUpdateMetadataCallback {
        void onError(String arg1);

        void onUpdate(byte[] arg1);
    }

    public static final int STATE_ACTIVE;
    public static final int STATE_INACTIVE;
    private final Context context;
    private final Handler handler;
    private long id;
    private FileSource ijw;
    private boolean imC;
    private OfflineRegionDefinition imD;
    private byte[] imE;
    private boolean imF;
    private long nativePtr;
    private int state;

    static {
    }

    private OfflineRegion(long v, FileSource fileSource0, long v1, OfflineRegionDefinition offlineRegionDefinition0, byte[] arr_b) {
    }

    public void BO(int v) {
    }

    static FileSource Wwwww(OfflineRegion offlineRegion0) {
    }

    static boolean Wwwwwww(OfflineRegion offlineRegion0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, boolean z) {
    }

    static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegion offlineRegion0, byte[] arr_b) {
        offlineRegion0.imE = arr_b;
        return arr_b;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegionDeleteCallback offlineRegion$OfflineRegionDeleteCallback0) {
        if(!this.imC) {
            this.imC = true;
            this.ijw.activate();
            this.deleteOfflineRegion(new OfflineRegionDeleteCallback(offlineRegion$OfflineRegionDeleteCallback0) {
                final OfflineRegion imH;
                final OfflineRegionDeleteCallback imO;

                {
                    OfflineRegion.this = offlineRegion0;
                    this.imO = offlineRegion$OfflineRegionDeleteCallback0;
                    super();
                }

                @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionDeleteCallback
                public void onDelete() {

                    class com.mapbox.mapboxsdk.offline.OfflineRegion.3.1 implements Runnable {
                        final com.mapbox.mapboxsdk.offline.OfflineRegion.3 imP;

                        com.mapbox.mapboxsdk.offline.OfflineRegion.3.1(com.mapbox.mapboxsdk.offline.OfflineRegion.3 offlineRegion$30) {
                        }

                        @Override
                        public void run() {
                        }
                    }

                }

                @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionDeleteCallback
                public void onError(String s) {

                    class com.mapbox.mapboxsdk.offline.OfflineRegion.3.2 implements Runnable {
                        final com.mapbox.mapboxsdk.offline.OfflineRegion.3 imP;
                        final String imm;

                        com.mapbox.mapboxsdk.offline.OfflineRegion.3.2(com.mapbox.mapboxsdk.offline.OfflineRegion.3 offlineRegion$30, String s) {
                        }

                        @Override
                        public void run() {
                        }
                    }

                }
            });
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegionInvalidateCallback offlineRegion$OfflineRegionInvalidateCallback0) {

        class com.mapbox.mapboxsdk.offline.OfflineRegion.4 implements OfflineRegionInvalidateCallback {
            final OfflineRegion imH;
            final OfflineRegionInvalidateCallback imQ;

            com.mapbox.mapboxsdk.offline.OfflineRegion.4(OfflineRegion offlineRegion0, OfflineRegionInvalidateCallback offlineRegion$OfflineRegionInvalidateCallback0) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionInvalidateCallback
            public void onError(String s) {

                class com.mapbox.mapboxsdk.offline.OfflineRegion.4.2 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineRegion.4 imR;
                    final String ims;

                    com.mapbox.mapboxsdk.offline.OfflineRegion.4.2(String s) {
                        com.mapbox.mapboxsdk.offline.OfflineRegion.4.this = offlineRegion$40;
                        this.ims = s;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionInvalidateCallback
            public void onInvalidate() {

                class com.mapbox.mapboxsdk.offline.OfflineRegion.4.1 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineRegion.4 imR;

                    com.mapbox.mapboxsdk.offline.OfflineRegion.4.1(com.mapbox.mapboxsdk.offline.OfflineRegion.4 offlineRegion$40) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegionObserver offlineRegion$OfflineRegionObserver0) {

        class com.mapbox.mapboxsdk.offline.OfflineRegion.1 implements OfflineRegionObserver {
            final OfflineRegionObserver imG;
            final OfflineRegion imH;

            com.mapbox.mapboxsdk.offline.OfflineRegion.1(OfflineRegion offlineRegion0, OfflineRegionObserver offlineRegion$OfflineRegionObserver0) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionObserver
            public void mapboxTileCountLimitExceeded(long v) {

                class com.mapbox.mapboxsdk.offline.OfflineRegion.1.3 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineRegion.1 imJ;
                    final long imL;

                    com.mapbox.mapboxsdk.offline.OfflineRegion.1.3(long v) {
                        com.mapbox.mapboxsdk.offline.OfflineRegion.1.this = offlineRegion$10;
                        this.imL = v;
                        super();
                    }

                    @Override
                    public void run() {
                        if(com.mapbox.mapboxsdk.offline.OfflineRegion.1.this.imG != null) {
                            com.mapbox.mapboxsdk.offline.OfflineRegion.1.this.imG.mapboxTileCountLimitExceeded(this.imL);
                        }
                    }
                }

            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionObserver
            public void onError(OfflineRegionError offlineRegionError0) {

                class com.mapbox.mapboxsdk.offline.OfflineRegion.1.2 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineRegion.1 imJ;
                    final OfflineRegionError imK;

                    com.mapbox.mapboxsdk.offline.OfflineRegion.1.2(com.mapbox.mapboxsdk.offline.OfflineRegion.1 offlineRegion$10, OfflineRegionError offlineRegionError0) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionObserver
            public void onStatusChanged(OfflineRegionStatus offlineRegionStatus0) {
                if(OfflineRegion.Wwwwwww(this.imH)) {
                    this.imH.handler.post(new Runnable(offlineRegionStatus0) {
                        final OfflineRegionStatus imI;
                        final com.mapbox.mapboxsdk.offline.OfflineRegion.1 imJ;

                        @Override
                        public void run() {
                        }
                    });
                }
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegionStatusCallback offlineRegion$OfflineRegionStatusCallback0) {

        class com.mapbox.mapboxsdk.offline.OfflineRegion.2 implements OfflineRegionStatusCallback {
            final OfflineRegion imH;
            final OfflineRegionStatusCallback imM;

            com.mapbox.mapboxsdk.offline.OfflineRegion.2(OfflineRegion offlineRegion0, OfflineRegionStatusCallback offlineRegion$OfflineRegionStatusCallback0) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionStatusCallback
            public void onError(String s) {

                class com.mapbox.mapboxsdk.offline.OfflineRegion.2.2 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineRegion.2 imN;
                    final String imm;

                    com.mapbox.mapboxsdk.offline.OfflineRegion.2.2(String s) {
                        com.mapbox.mapboxsdk.offline.OfflineRegion.2.this = offlineRegion$20;
                        this.imm = s;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionStatusCallback
            public void onStatus(OfflineRegionStatus offlineRegionStatus0) {

                class com.mapbox.mapboxsdk.offline.OfflineRegion.2.1 implements Runnable {
                    final OfflineRegionStatus imI;
                    final com.mapbox.mapboxsdk.offline.OfflineRegion.2 imN;

                    com.mapbox.mapboxsdk.offline.OfflineRegion.2.1(com.mapbox.mapboxsdk.offline.OfflineRegion.2 offlineRegion$20, OfflineRegionStatus offlineRegionStatus0) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, OfflineRegionUpdateMetadataCallback offlineRegion$OfflineRegionUpdateMetadataCallback0) {

        class com.mapbox.mapboxsdk.offline.OfflineRegion.5 implements OfflineRegionUpdateMetadataCallback {
            final OfflineRegion imH;
            final OfflineRegionUpdateMetadataCallback imS;

            com.mapbox.mapboxsdk.offline.OfflineRegion.5(OfflineRegion offlineRegion0, OfflineRegionUpdateMetadataCallback offlineRegion$OfflineRegionUpdateMetadataCallback0) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionUpdateMetadataCallback
            public void onError(String s) {

                class com.mapbox.mapboxsdk.offline.OfflineRegion.5.2 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineRegion.5 imU;
                    final String imm;

                    com.mapbox.mapboxsdk.offline.OfflineRegion.5.2(com.mapbox.mapboxsdk.offline.OfflineRegion.5 offlineRegion$50, String s) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineRegion$OfflineRegionUpdateMetadataCallback
            public void onUpdate(byte[] arr_b) {

                class com.mapbox.mapboxsdk.offline.OfflineRegion.5.1 implements Runnable {
                    final byte[] imT;
                    final com.mapbox.mapboxsdk.offline.OfflineRegion.5 imU;

                    com.mapbox.mapboxsdk.offline.OfflineRegion.5.1(com.mapbox.mapboxsdk.offline.OfflineRegion.5 offlineRegion$50, byte[] arr_b) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    public boolean cwS() {
    }

    private boolean cwT() {
    }

    public OfflineRegionDefinition cwU() {
    }

    public byte[] cwV() {
        return this.imE;
    }

    private native void deleteOfflineRegion(OfflineRegionDeleteCallback arg1) {
    }

    @Override
    protected native void finalize() {
    }

    public long getID() {
    }

    private native void getOfflineRegionStatus(OfflineRegionStatusCallback arg1) {
    }

    private native void initialize(long arg1, FileSource arg2) {
    }

    private native void invalidateOfflineRegion(OfflineRegionInvalidateCallback arg1) {
    }

    public void ow(boolean z) {
        this.imF = z;
    }

    private native void setOfflineRegionDownloadState(int arg1) {
    }

    private native void setOfflineRegionObserver(OfflineRegionObserver arg1) {
    }

    private native void updateOfflineRegionMetadata(byte[] arg1, OfflineRegionUpdateMetadataCallback arg2) {
    }
}

