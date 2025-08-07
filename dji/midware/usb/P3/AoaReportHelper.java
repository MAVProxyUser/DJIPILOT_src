package dji.midware.usb.P3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.log.DJILog;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.util.FileRecorder;

public class AoaReportHelper {
    public interface AoaReportListener {
        void dHP();

        void dHQ();

        void dHR();
    }

    static class SingletonHolder {
        private static final AoaReportHelper lnF;

        static {
        }

        static AoaReportHelper dHS() {
            return SingletonHolder.lnF;
        }
    }

    private static int MSG_TIMEOUT;
    private static final String TAG;
    private Handler handler;
    private long lastT;
    private long lnA;
    private FileRecorder lnB;
    private String lnC;
    private boolean lnD;
    public static final String lnv;
    private static int lnw;
    private AoaReportListener lnx;
    private long lny;
    private DataCameraEvent lnz;

    static {
    }

    private AoaReportHelper() {
    }

    AoaReportHelper(dji.midware.usb.P3.AoaReportHelper.1 aoaReportHelper$10) {
    }

    public void Kkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v, int v1) {
    }

    public void Kkkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v, int v1) {
    }

    private void Sa(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AoaReportListener aoaReportHelper$AoaReportListener0) {
    }

    static int cVJ() {
        return AoaReportHelper.MSG_TIMEOUT;
    }

    public void dHJ() {
        AoaReportListener aoaReportHelper$AoaReportListener0 = this.lnx;
        if(aoaReportHelper$AoaReportListener0 != null) {
            aoaReportHelper$AoaReportListener0.dHP();
        }
        DJILog.saveAsync("AoaReportHelper", System.currentTimeMillis() + " readError");
    }

    public void dHK() {
    }

    public void dHL() {
    }

    public void dHM() {
    }

    private void dHN() {
    }

    private void dHO() {
    }

    public static AoaReportHelper getInstance() {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    class dji.midware.usb.P3.AoaReportHelper.1 extends Handler {
        final AoaReportHelper lnE;

        dji.midware.usb.P3.AoaReportHelper.1(AoaReportHelper aoaReportHelper0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

}

