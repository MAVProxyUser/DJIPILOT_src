package dji.midware.media.record;

import androidx.documentfile.provider.DocumentFile;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.media.MediaLogger;
import dji.midware.media.external.DJIExternalStorageController.ExternalStorageEvent;
import dji.midware.media.metadata.VideoRecordInfo;
import dji.midware.media.metadata.VideoRecordInfoSetter;

public abstract class RecorderBase implements RecorderInterface {
    public static class EventVideoCacheCompletion {
        private final String filePath;

        public EventVideoCacheCompletion(String s) {
        }

        public String apI() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LogDataMode extends Enum {
        public static final enum LogDataMode Audio;
        public static final enum LogDataMode Video;
        private static final LogDataMode[] ldf;

        static {
        }

        private LogDataMode(String s, int v) {
        }

        public static LogDataMode valueOf(String s) {
        }

        public static LogDataMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RecorderStatus extends Enum {
        public static final enum RecorderStatus RECORDING;
        public static final enum RecorderStatus STANDBY;
        private static final RecorderStatus[] ldg;

        static {
        }

        private RecorderStatus(String s, int v) {
            super(s, v);
        }

        public static RecorderStatus valueOf(String s) {
        }

        public static RecorderStatus[] values() {
            return (RecorderStatus[])RecorderStatus.ldg.clone();
        }
    }

    class ServiceEventHandler extends Thread {
        final RecorderBase ldd;
        private Service_Action ldh;

        public ServiceEventHandler(RecorderBase recorderBase0, Service_Action recorderManager$Service_Action0) {
        }

        @Override
        public void run() {

            class dji.midware.media.record.RecorderBase.ServiceEventHandler.1 extends Thread {
                final ServiceEventHandler ldi;

                dji.midware.media.record.RecorderBase.ServiceEventHandler.1(ServiceEventHandler recorderBase$ServiceEventHandler0, String s) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    public int kWT;
    protected static final int lcL;
    private static final int lcM;
    private static final int lcN;
    private static final int lcO;
    protected Object lcP;
    protected RecorderStatus lcQ;
    protected VideoRecordInfo lcR;
    protected VideoRecordInfoSetter lcS;
    protected ExternalSdRecordingHelper lcT;
    protected DocumentFile lcU;
    protected String lcV;
    protected long lcW;
    private long lcX;
    private int lcY;
    private long lcZ;
    private int lda;
    private int ldb;
    private long[] ldc;

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderBase recorderBase0, int v, int v1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderStatus recorderBase$RecorderStatus0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, LogDataMode recorderBase$LogDataMode0) {
        long v1 = System.currentTimeMillis();
        if(v1 - this.ldc[recorderBase$LogDataMode0.ordinal()] > ((long)v)) {
            RecorderBase.log2File(s);
            this.ldc[recorderBase$LogDataMode0.ordinal()] = v1;
        }
    }

    @Override  // dji.midware.media.record.RecorderInterface
    public String cTu() {
    }

    private boolean cY(int v, int v1) {
    }

    protected abstract String dCQ();

    protected int[] dDY() {
    }

    protected String dDZ() {
    }

    protected abstract void dEa();

    protected abstract void dEb();

    public int dEf() {
    }

    public RecorderStatus dEg() {
    }

    protected void dEh() {
    }

    protected void dEi() {
        ExternalSdRecordingHelper externalSdRecordingHelper0 = this.lcT;
        if(externalSdRecordingHelper0 != null) {
            externalSdRecordingHelper0.aD(true);
            this.lcT = null;
        }
    }

    protected boolean dEj() {
        return this == RecorderManager.dEC();
    }

    protected void dEk() {
    }

    protected void dEl() {
    }

    protected void dEm() {
    }

    protected void dEn() {
    }

    protected void dEo() {
    }

    protected String dEp() {
    }

    @Override  // dji.midware.media.record.RecorderInterface
    public boolean dEq() {
    }

    public static void log2File(String s) {
    }

    protected void onDestroy() {

        class dji.midware.media.record.RecorderBase.1 extends Thread {
            final RecorderBase ldd;

            dji.midware.media.record.RecorderBase.1(RecorderBase recorderBase0, String s) {
            }

            @Override
            public void run() {
                Object object0 = this.ldd.lcP;
                __monitor_enter(object0);
                try {
                    MediaLogger.yQ(("Status=" + this.ldd.lcQ + " event=ON_DESTROY"));
                }
                catch(Throwable throwable0) {
                    goto label_14;
                }
                if(this.ldd.lcQ == RecorderStatus.RECORDING) {
                    try {
                        this.ldd.dEb();
                        goto label_10;
                    }
                    catch(Exception exception0) {
                    }
                    catch(Throwable throwable0) {
                        goto label_14;
                    }
                    try {
                        MediaLogger.Wwwwwwwwwwwwwwwww(exception0);
                    label_10:
                        this.ldd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderStatus.STANDBY);
                    label_11:
                        __monitor_exit(object0);
                        return;
                    label_14:
                        __monitor_exit(object0);
                        throw throwable0;
                    }
                    catch(Throwable throwable0) {
                        goto label_14;
                    }
                }
                goto label_11;
            }
        }

    }

    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    public void onEvent3BackgroundThread(ExternalStorageEvent dJIExternalStorageController$ExternalStorageEvent0) {
    }

    @Override  // dji.midware.media.record.RecorderInterface
    public void onEvent3BackgroundThread(Service_Action recorderManager$Service_Action0) {
    }

    protected void zv(String s) {
    }

    class dji.midware.media.record.RecorderBase.2 {
        static final int[] lde;

        static {
        }
    }

}

