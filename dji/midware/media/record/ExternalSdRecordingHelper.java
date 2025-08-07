package dji.midware.media.record;

import androidx.documentfile.provider.DocumentFile;
import dji.midware.media.external.DJIBaseExternalStorageHelper;
import dji.midware.media.external.DJIExternalStorageController;
import dji.midware.util.DJIEventBusUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Comparator;

public class ExternalSdRecordingHelper extends DJIBaseExternalStorageHelper {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ExternalStorageUiEvent extends Enum {
        public static final enum ExternalStorageUiEvent CreateFileError;
        public static final enum ExternalStorageUiEvent SdcardMounted;
        public static final enum ExternalStorageUiEvent SdcardUnMounted;
        private static final ExternalStorageUiEvent[] lck;

        static {
        }

        private ExternalStorageUiEvent(String s, int v) {
        }

        public static ExternalStorageUiEvent valueOf(String s) {
        }

        public static ExternalStorageUiEvent[] values() {
        }
    }

    private static final boolean DEBUG;
    private static final String TAG;
    private static final String kTS;
    private static final String lch;
    private String lci;

    public ExternalSdRecordingHelper(String s, DocumentFile documentFile0) {
    }

    public ExternalSdRecordingHelper(String s, String s1) {
        super(s);
        this.lci = s1;
        File file0 = new File(this.lci);
        try {
            this.kTR = new FileOutputStream(file0);
        }
        catch(FileNotFoundException fileNotFoundException0) {
            fileNotFoundException0.printStackTrace();
        }
    }

    private static void D(String s, String s1) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DocumentFile documentFile0) {
    }

    public static DocumentFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DocumentFile documentFile0, String s, String s1) {
        return DJIExternalStorageController.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(documentFile0, s, s1);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, DocumentFile documentFile0, boolean z) throws IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, RandomAccessFile randomAccessFile0) throws IOException {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExternalSdRecordingHelper externalSdRecordingHelper0) {
    }

    @Override  // dji.midware.media.external.DJIBaseExternalStorageHelper
    public void aD(boolean z) {
    }

    public static boolean dBD() {
    }

    public static boolean dBE() {
    }

    @Override  // dji.midware.media.external.DJIBaseExternalStorageHelper
    public int dBv() throws IOException {
    }

    private static String dBw() {
    }

    public static void dBx() {
    }

    public static boolean dDP() {
    }

    public static DocumentFile dDQ() {
    }

    private boolean dDR() {
        if(this.kTP == null) {
            return false;
        }
        long v = ExternalSdRecordingHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kTP.iU());
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("checkDirSizeAndRelease: avail size: ");
        stringBuilder0.append(v / RecorderManager.eLA);
        stringBuilder0.append("MB");
        return v > RecorderManager.ldD;

        class dji.midware.media.record.ExternalSdRecordingHelper.2 implements Comparator {
            final ExternalSdRecordingHelper lcj;

            dji.midware.media.record.ExternalSdRecordingHelper.2(ExternalSdRecordingHelper externalSdRecordingHelper0) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DocumentFile documentFile0, DocumentFile documentFile1) {
                int v = Long.compare(documentFile0.lastModified() - documentFile1.lastModified(), 0L);
                if(v < 0) {
                    return -1;
                }
                return v <= 0 ? 0 : 1;
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        }

    }

    private RandomAccessFile dDS() throws FileNotFoundException {
    }

    private int dDT() throws IOException {
    }

    public static String dDU() {
    }

    @Override  // dji.midware.media.external.DJIBaseExternalStorageHelper
    public void start() {
        if(this.dDR()) {
            ExternalSdRecordingHelper.yS(this.filePath);
            super.start();
            new Thread(new Runnable() {
                final ExternalSdRecordingHelper lcj;

                @Override
                public void run() {
                }
            }, "externalStart").start();
            return;
        }
        DJIEventBusUtil.getDefault().post(Service_Action.END_RECORD);
        DJIEventBusUtil.getDefault().post(Video_Buffer_Notify.NO_SPACE);
    }

    public static void uT(boolean z) {
    }

    private static void yS(String s) {
    }
}

