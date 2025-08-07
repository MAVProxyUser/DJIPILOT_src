package com.mapbox.mapboxsdk.offline;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mapbox.mapboxsdk.net.ConnectivityReceiver;
import com.mapbox.mapboxsdk.storage.FileSource;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

public class OfflineManager {
    public interface CreateOfflineRegionCallback {
        void onCreate(OfflineRegion arg1);

        void onError(String arg1);
    }

    public interface FileSourceCallback {
        void onError(String arg1);

        void onSuccess();
    }

    public interface ListOfflineRegionsCallback {
        void onError(String arg1);

        void onList(OfflineRegion[] arg1);
    }

    public interface MergeOfflineRegionsCallback {
        void onError(String arg1);

        void onMerge(OfflineRegion[] arg1);
    }

    private static final String TAG;
    private Context context;
    private final Handler handler;
    private final FileSource ijw;
    private static OfflineManager imh;
    private long nativePtr;

    static {
    }

    private OfflineManager(Context context0) {
        this.handler = new Handler(Looper.getMainLooper());
        this.context = context0.getApplicationContext();
        this.ijw = FileSource.getInstance(this.context);
        this.initialize(this.ijw);
        this.bP(this.context);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1) throws IOException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, File file1) throws IOException {
        FileChannel fileChannel2;
        FileChannel fileChannel1;
        if(!file1.exists() && !file1.createNewFile()) {
            throw new IOException("Unable to copy database file for merge.");
        }
        FileChannel fileChannel0 = null;
        try {
            fileChannel1 = new FileInputStream(file0).getChannel();
        }
        catch(IOException iOException0) {
            fileChannel2 = null;
            throw new IOException(String.format("Unable to copy database file for merge. %s", iOException0.getMessage()));
        }
        catch(Throwable throwable0) {
            fileChannel2 = null;
            goto label_36;
        }
        try {
            fileChannel2 = new FileOutputStream(file1).getChannel();
        }
        catch(IOException iOException1) {
            fileChannel0 = fileChannel1;
            iOException0 = iOException1;
            fileChannel2 = null;
            throw new IOException(String.format("Unable to copy database file for merge. %s", iOException0.getMessage()));
        }
        catch(Throwable throwable1) {
            fileChannel0 = fileChannel1;
            throwable0 = throwable1;
            fileChannel2 = null;
            goto label_36;
        }
        try {
            fileChannel2.transferFrom(fileChannel1, 0L, fileChannel1.size());
            goto label_41;
        }
        catch(IOException iOException2) {
            fileChannel0 = fileChannel1;
            iOException0 = iOException2;
            try {
                throw new IOException(String.format("Unable to copy database file for merge. %s", iOException0.getMessage()));
            }
            catch(Throwable throwable0) {
            }
        }
        catch(Throwable throwable2) {
            fileChannel0 = fileChannel1;
            throwable0 = throwable2;
        }
    label_36:
        if(fileChannel0 != null) {
            fileChannel0.close();
        }
        if(fileChannel2 != null) {
            fileChannel2.close();
        }
        throw throwable0;
    label_41:
        if(fileChannel1 != null) {
            fileChannel1.close();
        }
        if(fileChannel2 != null) {
            fileChannel2.close();
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileSourceCallback offlineManager$FileSourceCallback0) {

        class com.mapbox.mapboxsdk.offline.OfflineManager.6 implements FileSourceCallback {
            final OfflineManager imj;
            final FileSourceCallback imq;

            com.mapbox.mapboxsdk.offline.OfflineManager.6(OfflineManager offlineManager0, FileSourceCallback offlineManager$FileSourceCallback0) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$FileSourceCallback
            public void onError(String s) {

                class com.mapbox.mapboxsdk.offline.OfflineManager.6.2 implements Runnable {
                    final String ims;
                    final com.mapbox.mapboxsdk.offline.OfflineManager.6 imw;

                    com.mapbox.mapboxsdk.offline.OfflineManager.6.2(com.mapbox.mapboxsdk.offline.OfflineManager.6 offlineManager$60, String s) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$FileSourceCallback
            public void onSuccess() {

                class com.mapbox.mapboxsdk.offline.OfflineManager.6.1 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineManager.6 imw;

                    com.mapbox.mapboxsdk.offline.OfflineManager.6.1(com.mapbox.mapboxsdk.offline.OfflineManager.6 offlineManager$60) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineManager offlineManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileSourceCallback offlineManager$FileSourceCallback0) {
        this.ijw.activate();
        this.nativeInvalidateAmbientCache(new FileSourceCallback(offlineManager$FileSourceCallback0) {
            final OfflineManager imj;
            final FileSourceCallback imq;

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$FileSourceCallback
            public void onError(String s) {

                class com.mapbox.mapboxsdk.offline.OfflineManager.5.2 implements Runnable {
                    final String ims;
                    final com.mapbox.mapboxsdk.offline.OfflineManager.5 imv;

                    com.mapbox.mapboxsdk.offline.OfflineManager.5.2(com.mapbox.mapboxsdk.offline.OfflineManager.5 offlineManager$50, String s) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$FileSourceCallback
            public void onSuccess() {

                class com.mapbox.mapboxsdk.offline.OfflineManager.5.1 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineManager.5 imv;

                    com.mapbox.mapboxsdk.offline.OfflineManager.5.1(com.mapbox.mapboxsdk.offline.OfflineManager.5 offlineManager$50) {
                    }

                    @Override
                    public void run() {
                        this.imv.imj.ijw.deactivate();
                        if(this.imv.imq != null) {
                            this.imv.imq.onSuccess();
                        }
                    }
                }

            }
        });
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineManager offlineManager0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegionDefinition offlineRegionDefinition0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileSourceCallback offlineManager$FileSourceCallback0) {
        this.ijw.activate();
        this.nativePackDatabase(new FileSourceCallback(offlineManager$FileSourceCallback0) {
            final OfflineManager imj;
            final FileSourceCallback imq;

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$FileSourceCallback
            public void onError(String s) {

                class com.mapbox.mapboxsdk.offline.OfflineManager.4.2 implements Runnable {
                    final String ims;
                    final com.mapbox.mapboxsdk.offline.OfflineManager.4 imt;

                    com.mapbox.mapboxsdk.offline.OfflineManager.4.2(com.mapbox.mapboxsdk.offline.OfflineManager.4 offlineManager$40, String s) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$FileSourceCallback
            public void onSuccess() {

                class com.mapbox.mapboxsdk.offline.OfflineManager.4.1 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineManager.4 imt;

                    com.mapbox.mapboxsdk.offline.OfflineManager.4.1(com.mapbox.mapboxsdk.offline.OfflineManager.4 offlineManager$40) {
                    }

                    @Override
                    public void run() {
                        this.imt.imj.ijw.deactivate();
                        if(this.imt.imq != null) {
                            this.imt.imq.onSuccess();
                        }
                    }
                }

            }
        });
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineManager offlineManager0, File file0, MergeOfflineRegionsCallback offlineManager$MergeOfflineRegionsCallback0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, MergeOfflineRegionsCallback offlineManager$MergeOfflineRegionsCallback0, boolean z) {

        class com.mapbox.mapboxsdk.offline.OfflineManager.8 implements MergeOfflineRegionsCallback {
            final OfflineManager imj;
            final MergeOfflineRegionsCallback imn;
            final boolean imy;
            final File val$file;

            com.mapbox.mapboxsdk.offline.OfflineManager.8(OfflineManager offlineManager0, boolean z, File file0, MergeOfflineRegionsCallback offlineManager$MergeOfflineRegionsCallback0) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$MergeOfflineRegionsCallback
            public void onError(String s) {

                class com.mapbox.mapboxsdk.offline.OfflineManager.8.2 implements Runnable {
                    final String imm;
                    final com.mapbox.mapboxsdk.offline.OfflineManager.8 imz;

                    com.mapbox.mapboxsdk.offline.OfflineManager.8.2(com.mapbox.mapboxsdk.offline.OfflineManager.8 offlineManager$80, String s) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$MergeOfflineRegionsCallback
            public void onMerge(OfflineRegion[] arr_offlineRegion) {

                class com.mapbox.mapboxsdk.offline.OfflineManager.8.1 implements Runnable {
                    final OfflineRegion[] imk;
                    final com.mapbox.mapboxsdk.offline.OfflineManager.8 imz;

                    com.mapbox.mapboxsdk.offline.OfflineManager.8.1(OfflineRegion[] arr_offlineRegion) {
                        com.mapbox.mapboxsdk.offline.OfflineManager.8.this = offlineManager$80;
                        this.imk = arr_offlineRegion;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, FileSourceCallback offlineManager$FileSourceCallback0) {

        class com.mapbox.mapboxsdk.offline.OfflineManager.7 implements FileSourceCallback {
            final OfflineManager imj;
            final FileSourceCallback imq;

            com.mapbox.mapboxsdk.offline.OfflineManager.7(FileSourceCallback offlineManager$FileSourceCallback0) {
                OfflineManager.this = offlineManager0;
                this.imq = offlineManager$FileSourceCallback0;
                super();
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$FileSourceCallback
            public void onError(String s) {

                class com.mapbox.mapboxsdk.offline.OfflineManager.7.2 implements Runnable {
                    final String ims;
                    final com.mapbox.mapboxsdk.offline.OfflineManager.7 imx;

                    com.mapbox.mapboxsdk.offline.OfflineManager.7.2(com.mapbox.mapboxsdk.offline.OfflineManager.7 offlineManager$70, String s) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$FileSourceCallback
            public void onSuccess() {

                class com.mapbox.mapboxsdk.offline.OfflineManager.7.1 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineManager.7 imx;

                    com.mapbox.mapboxsdk.offline.OfflineManager.7.1(com.mapbox.mapboxsdk.offline.OfflineManager.7 offlineManager$70) {
                    }

                    @Override
                    public void run() {
                        OfflineManager.this.ijw.deactivate();
                        if(this.imx.imq != null) {
                            this.imx.imq.onSuccess();
                        }
                    }
                }

            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileSourceCallback offlineManager$FileSourceCallback0) {

        class com.mapbox.mapboxsdk.offline.OfflineManager.3 implements FileSourceCallback {
            final OfflineManager imj;
            final FileSourceCallback imq;

            com.mapbox.mapboxsdk.offline.OfflineManager.3(OfflineManager offlineManager0, FileSourceCallback offlineManager$FileSourceCallback0) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$FileSourceCallback
            public void onError(String s) {

                class com.mapbox.mapboxsdk.offline.OfflineManager.3.2 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineManager.3 imr;
                    final String ims;

                    com.mapbox.mapboxsdk.offline.OfflineManager.3.2(com.mapbox.mapboxsdk.offline.OfflineManager.3 offlineManager$30, String s) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$FileSourceCallback
            public void onSuccess() {
                OfflineManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.imj).post(new Runnable() {
                    final com.mapbox.mapboxsdk.offline.OfflineManager.3 imr;

                    @Override
                    public void run() {
                    }
                });
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ListOfflineRegionsCallback offlineManager$ListOfflineRegionsCallback0) {

        class com.mapbox.mapboxsdk.offline.OfflineManager.1 implements ListOfflineRegionsCallback {
            final ListOfflineRegionsCallback imi;
            final OfflineManager imj;

            com.mapbox.mapboxsdk.offline.OfflineManager.1(OfflineManager offlineManager0, ListOfflineRegionsCallback offlineManager$ListOfflineRegionsCallback0) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$ListOfflineRegionsCallback
            public void onError(String s) {

                class com.mapbox.mapboxsdk.offline.OfflineManager.1.2 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineManager.1 iml;
                    final String imm;

                    com.mapbox.mapboxsdk.offline.OfflineManager.1.2(com.mapbox.mapboxsdk.offline.OfflineManager.1 offlineManager$10, String s) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$ListOfflineRegionsCallback
            public void onList(OfflineRegion[] arr_offlineRegion) {
                com.mapbox.mapboxsdk.offline.OfflineManager.1.1 offlineManager$1$10 = new Runnable(arr_offlineRegion) {
                    final OfflineRegion[] imk;
                    final com.mapbox.mapboxsdk.offline.OfflineManager.1 iml;

                    @Override
                    public void run() {
                    }
                };
                OfflineManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.imj).post(offlineManager$1$10);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineRegionDefinition offlineRegionDefinition0, byte[] arr_b, CreateOfflineRegionCallback offlineManager$CreateOfflineRegionCallback0) {

        class com.mapbox.mapboxsdk.offline.OfflineManager.9 implements CreateOfflineRegionCallback {
            final CreateOfflineRegionCallback imA;
            final OfflineManager imj;

            com.mapbox.mapboxsdk.offline.OfflineManager.9(OfflineManager offlineManager0, CreateOfflineRegionCallback offlineManager$CreateOfflineRegionCallback0) {
            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$CreateOfflineRegionCallback
            public void onCreate(OfflineRegion offlineRegion0) {

                class com.mapbox.mapboxsdk.offline.OfflineManager.9.1 implements Runnable {
                    final OfflineRegion hek;
                    final com.mapbox.mapboxsdk.offline.OfflineManager.9 imB;

                    com.mapbox.mapboxsdk.offline.OfflineManager.9.1(com.mapbox.mapboxsdk.offline.OfflineManager.9 offlineManager$90, OfflineRegion offlineRegion0) {
                    }

                    @Override
                    public void run() {
                        ConnectivityReceiver.bO(OfflineManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.imB.imj)).deactivate();
                        FileSource.getInstance(OfflineManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.imB.imj)).deactivate();
                        this.imB.imA.onCreate(this.hek);
                    }
                }

            }

            @Override  // com.mapbox.mapboxsdk.offline.OfflineManager$CreateOfflineRegionCallback
            public void onError(String s) {

                class com.mapbox.mapboxsdk.offline.OfflineManager.9.2 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineManager.9 imB;
                    final String imm;

                    com.mapbox.mapboxsdk.offline.OfflineManager.9.2(String s) {
                        com.mapbox.mapboxsdk.offline.OfflineManager.9.this = offlineManager$90;
                        this.imm = s;
                        super();
                    }

                    @Override
                    public void run() {
                        ConnectivityReceiver.bO(OfflineManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(com.mapbox.mapboxsdk.offline.OfflineManager.9.this.imj)).deactivate();
                        FileSource.getInstance(OfflineManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(com.mapbox.mapboxsdk.offline.OfflineManager.9.this.imj)).deactivate();
                        com.mapbox.mapboxsdk.offline.OfflineManager.9.this.imA.onError(this.imm);
                    }
                }

            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, MergeOfflineRegionsCallback offlineManager$MergeOfflineRegionsCallback0) {

        class com.mapbox.mapboxsdk.offline.OfflineManager.2 implements Runnable {
            final OfflineManager imj;
            final MergeOfflineRegionsCallback imn;
            final File val$src;

            com.mapbox.mapboxsdk.offline.OfflineManager.2(File file0, MergeOfflineRegionsCallback offlineManager$MergeOfflineRegionsCallback0) {
                OfflineManager.this = offlineManager0;
                this.val$src = file0;
                this.imn = offlineManager$MergeOfflineRegionsCallback0;
                super();
            }

            @Override
            public void run() {

                class com.mapbox.mapboxsdk.offline.OfflineManager.2.1 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineManager.2 imo;

                    com.mapbox.mapboxsdk.offline.OfflineManager.2.1(com.mapbox.mapboxsdk.offline.OfflineManager.2 offlineManager$20) {
                    }

                    @Override
                    public void run() {
                    }
                }


                class com.mapbox.mapboxsdk.offline.OfflineManager.2.2 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineManager.2 imo;
                    final File val$dst;

                    com.mapbox.mapboxsdk.offline.OfflineManager.2.2(com.mapbox.mapboxsdk.offline.OfflineManager.2 offlineManager$20, File file0) {
                    }

                    @Override
                    public void run() {
                    }
                }


                class com.mapbox.mapboxsdk.offline.OfflineManager.2.3 implements Runnable {
                    final com.mapbox.mapboxsdk.offline.OfflineManager.2 imo;
                    final String imp;

                    com.mapbox.mapboxsdk.offline.OfflineManager.2.3(String s) {
                        com.mapbox.mapboxsdk.offline.OfflineManager.2.this = offlineManager$20;
                        this.imp = s;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    private void bP(Context context0) {
    }

    private native void createOfflineRegion(FileSource arg1, OfflineRegionDefinition arg2, byte[] arg3, CreateOfflineRegionCallback arg4) {
    }

    @Override
    protected native void finalize() throws Throwable {
    }

    public static OfflineManager getInstance(Context context0) {
    }

    private native void initialize(FileSource arg1) {
    }

    private native void listOfflineRegions(FileSource arg1, ListOfflineRegionsCallback arg2) {
    }

    private native void mergeOfflineRegions(FileSource arg1, String arg2, MergeOfflineRegionsCallback arg3) {
    }

    private native void nativeClearAmbientCache(FileSourceCallback arg1) {
    }

    private native void nativeInvalidateAmbientCache(FileSourceCallback arg1) {
    }

    private native void nativePackDatabase(FileSourceCallback arg1) {
    }

    private native void nativeResetDatabase(FileSourceCallback arg1) {
    }

    private native void nativeSetMaximumAmbientCacheSize(long arg1, FileSourceCallback arg2) {
    }

    public native void putResourceWithUrl(String arg1, byte[] arg2, long arg3, long arg4, String arg5, boolean arg6) {
    }

    public native void runPackDatabaseAutomatically(boolean arg1) {
    }

    public native void setOfflineMapboxTileCountLimit(long arg1) {
    }
}

