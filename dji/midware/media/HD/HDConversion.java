package dji.midware.media.HD;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import dji.log.DJILogHelper;
import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.model.DJIAlbumPullErrorType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraControlTransCode.ControlType;
import dji.midware.data.model.P3.DataCameraControlTransCode.DJIFragmentModel;
import dji.midware.data.model.P3.DataCameraControlTransCode.ToFps;
import dji.midware.data.model.P3.DataCameraControlTransCode.ToResolution;
import dji.midware.data.model.P3.DataCameraControlTransCode;
import dji.midware.data.model.P3.DataCameraGetFileParams;
import dji.midware.data.model.P3.DataCameraGetMode.MODE;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.media.DJIVideoUtil;
import dji.midware.media.MediaLogger;
import dji.midware.media.metadata.VideoRecordInfo;
import java.util.ArrayList;
import java.util.Vector;

public class HDConversion {
    public static class Action {
        public final long kRy;
        public final Object kRz;
        public final int type;

        public Action(int v, long v1) {
        }

        public Action(int v, long v1, Object object0) {
            this.type = v;
            this.kRy = v1;
            this.kRz = object0;
        }

        public int dAR() {
        }
    }

    public interface CallBackGetHD {
        void Wwwwwwwwwwwwwwwwww(Exception arg1);

        void onProgress(int arg1);

        void onStart();

        void onSuccess();
    }

    class Controller extends Handler {
        private Action kRA;
        private boolean kRB;
        final HDConversion kRu;

        public Controller(HDConversion hDConversion0, Looper looper0) {
        }

        private void QY(int v) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1, long v2, Object object0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1, long v2, Object object0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, long v1, Object object0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action hDConversion$Action0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Controller hDConversion$Controller0, int v, long v1, long v2, Object object0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
            this.kRA = (Action)message0.obj;
            try {
                MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, "HDConversion", "Start to process CMD " + EventType.getName(this.kRA.type) + " at state " + this.kRu.kRk);
                this.kRB = true;
                switch(this.kRA.dAR()) {
                    case 0: {
                        if(this.kRu.kRk == State.Uninitialized) {
                            this.kRu.cYw();
                        }
                        else {
                            this.kRB = false;
                        }
                        break;
                    }
                    case 1: {
                        if(this.kRu.kRk == State.Started) {
                            this.kRu.dAO();
                        }
                        else {
                            this.kRB = false;
                        }
                        break;
                    }
                    case 2: {
                        if(this.kRu.kRk == State.SentGetOriginalMode) {
                            this.kRu.dAN();
                        }
                        else {
                            this.kRB = false;
                        }
                        break;
                    }
                    case 3: {
                        if(this.kRu.kRk != State.SentGetOriginalMode && this.kRu.kRk != State.SentSwithToTranscode) {
                            this.kRB = false;
                        }
                        else {
                            this.kRu.dAM();
                        }
                        break;
                    }
                    case 4: {
                        if(this.kRu.kRk == State.SentGetFileParams) {
                            this.kRu.dAL();
                        }
                        else {
                            this.kRB = false;
                        }
                        break;
                    }
                    case 5: {
                        if(this.kRu.kRk == State.SentRequestTranscoding) {
                            this.kRu.dAI();
                        }
                        else {
                            this.kRB = false;
                        }
                        break;
                    }
                    case 6: {
                        if(this.kRu.kRk == State.SentQueryTranscodeStatus) {
                            this.kRu.dAJ();
                        }
                        else {
                            this.kRB = false;
                        }
                        break;
                    }
                    case 7: {
                        if(this.kRu.kRk == State.AllFileDownloaded) {
                            this.kRu.dAH();
                        }
                        else {
                            this.kRB = false;
                        }
                        break;
                    }
                    case 8: {
                        this.kRu.fc(this.kRA.kRz);
                        break;
                    }
                    case 9: {
                        if(this.kRu.kRk == State.WaitForDownloading) {
                            this.kRu.dAQ();
                        }
                        else {
                            this.kRB = false;
                        }
                        break;
                    }
                    case 10: {
                        if(this.kRu.kRk == State.SentSwitchBack) {
                            this.kRu.dAP();
                        }
                        else {
                            this.kRB = true;
                        }
                        break;
                    }
                    default: {
                        this.kRB = false;
                    }
                }
                if(!this.kRB) {
                    MediaLogger.e("HDConversion", "Ignore CMD " + EventType.getName(this.kRA.type) + " at state " + this.kRu.kRk);
                }
            }
            catch(Exception exception0) {
                try {
                    MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("HDConversion", exception0);
                    if(this.kRu.kRa != null) {
                        this.kRu.kRa.Wwwwwwwwwwwwwwwwww(exception0);
                    }
                    this.release();
                }
                catch(Throwable throwable0) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kRA);
                    throw throwable0;
                }
            }
            catch(Throwable throwable0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kRA);
                throw throwable0;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kRA);
        }

        public void release() {
            this.removeCallbacksAndMessages(null);
            if(DJIVideoUtil.dAu() >= 18) {
                HDConversion.Wwwwwwwwwwwwwwwwwwwwww(this.kRu).quitSafely();
                return;
            }
            HDConversion.Wwwwwwwwwwwwwwwwwwwwww(this.kRu).quit();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class ErrorType extends Enum {
        public static final enum ErrorType kRC;
        public static final enum ErrorType kRD;
        public static final enum ErrorType kRE;
        public static final enum ErrorType kRF;
        private static final ErrorType[] kRG;

        static {
        }

        private ErrorType(String s, int v) {
            super(s, v);
        }

        public static ErrorType valueOf(String s) {
        }

        public static ErrorType[] values() {
        }
    }

    public static class EventType {
        static final int kRH;
        static final int kRI;
        static final int kRJ;
        static final int kRK;
        static final int kRL;
        static final int kRM;
        static final int kRN;
        static final int kRO;
        static final int kRP;
        static final int kRQ;
        static final int kRR;
        static final int kRS;

        public static String getName(int v) {
            switch(v) {
                case 0: {
                    return "Start";
                }
                case 1: {
                    return "GetOriginalMode";
                }
                case 2: {
                    return "SwitchToTranscoding";
                }
                case 3: {
                    return "GetFileParams";
                }
                case 4: {
                    return "RequestTranscoding";
                }
                case 5: {
                    return "QueryTranscodingStatus";
                }
                case 6: {
                    return "AnalyzeTranscodeStatus";
                }
                case 7: {
                    return "RestoreToOriginalMode";
                }
                case 8: {
                    return "OnError";
                }
                case 9: {
                    return "WaitForDownloading";
                }
                case 10: {
                    return "OnSuccess";
                }
                default: {
                    return "Unrecognised";
                }
            }
        }
    }

    public static class HDSegment {
        private final int end;
        private final int start;

        public HDSegment(int v, int v1) {
        }

        public int dAS() {
        }

        public int dAT() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class SegmentStatus extends Enum {
        public static final enum SegmentStatus kRT;
        public static final enum SegmentStatus kRU;
        public static final enum SegmentStatus kRV;
        public static final enum SegmentStatus kRW;
        private static final SegmentStatus[] kRX;

        static {
            SegmentStatus.kRT = new SegmentStatus("PendingTranscodeResult", 0);
            SegmentStatus.kRU = new SegmentStatus("ToDownload", 1);
            SegmentStatus.kRV = new SegmentStatus("HasDownloaded", 2);
            SegmentStatus.kRW = new SegmentStatus("Failure", 3);
            SegmentStatus.kRX = new SegmentStatus[]{SegmentStatus.kRT, SegmentStatus.kRU, SegmentStatus.kRV, SegmentStatus.kRW};
        }

        private SegmentStatus(String s, int v) {
            super(s, v);
        }

        public static SegmentStatus valueOf(String s) {
            return (SegmentStatus)Enum.valueOf(SegmentStatus.class, s);
        }

        public static SegmentStatus[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class State extends Enum {
        public static final enum State AllFileDownloaded;
        public static final enum State Error;
        public static final enum State SentGetFileParams;
        public static final enum State SentGetOriginalMode;
        public static final enum State SentQueryTranscodeStatus;
        public static final enum State SentRequestTranscoding;
        public static final enum State SentSwitchBack;
        public static final enum State SentSwithToTranscode;
        public static final enum State Started;
        public static final enum State Success;
        public static final enum State Uninitialized;
        public static final enum State WaitForDownloading;
        private static final State[] kRY;

        static {
        }

        private State(String s, int v) {
        }

        public static State valueOf(String s) {
        }

        public static State[] values() {
        }
    }

    private static final boolean DEBUG;
    private static final String TAG;
    DJIClipFile kQH;
    int kQK;
    private static final long kQZ;
    CallBackGetHD kRa;
    Vector kRb;
    DataCameraGetFileParams kRc;
    DataCameraControlTransCode kRd;
    DJIClipInfoList kRe;
    DJIClipInfoListLoader kRf;
    DJIClipFileLoader kRg;
    MODE kRh;
    int kRi;
    private Controller kRj;
    private State kRk;
    private SegmentStatus[] kRl;
    private long[] kRm;
    private long[] kRn;
    int kRo;
    int kRp;
    int kRq;
    long kRr;
    int kRs;
    private static HDConversion kRt;
    String targetDirectory;
    private HandlerThread thread;

    static {
    }

    private void QX(int v) {

        class dji.midware.media.HD.HDConversion.8 implements DJIAlbumPullListener {
            final HDConversion kRu;
            final VideoRecordInfo kRv;
            final int kRw;

            dji.midware.media.HD.HDConversion.8(HDConversion hDConversion0, VideoRecordInfo videoRecordInfo0, int v) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIClipFile dJIClipFile0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onStart() {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onSuccess(Object object0) {
            }
        }

    }

    static long[] Wwwwwwwwwwwwwwwwwww(HDConversion hDConversion0) {
    }

    static long[] Wwwwwwwwwwwwwwwwwwww(HDConversion hDConversion0) {
    }

    static SegmentStatus[] Wwwwwwwwwwwwwwwwwwwww(HDConversion hDConversion0) {
    }

    static HandlerThread Wwwwwwwwwwwwwwwwwwwwww(HDConversion hDConversion0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Vector vector0, String s, CallBackGetHD hDConversion$CallBackGetHD0) throws Exception {
    }

    private void aAY() {
    }

    private void cYw() {
    }

    private void dAH() {

        class dji.midware.media.HD.HDConversion.1 implements DJIDataCallBack {
            final HDConversion kRu;

            dji.midware.media.HD.HDConversion.1(HDConversion hDConversion0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void dAI() {

        class dji.midware.media.HD.HDConversion.2 implements DJIAlbumPullListener {
            final HDConversion kRu;

            dji.midware.media.HD.HDConversion.2(HDConversion hDConversion0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
                MediaLogger.i("HDConversion", "clipListLoader: onFailure");
                this.kRu.kRj.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(8, 0L, dJIAlbumPullErrorType0);
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIClipInfoList dJIClipInfoList0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onStart() {
                MediaLogger.i("HDConversion", "clipListLoader onStart");
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onSuccess(Object object0) {
            }
        }

    }

    private void dAJ() {
    }

    private boolean dAK() {
    }

    private void dAL() {
        int v1 = ((VideoRecordInfo)this.kRb.get(0)).dCk();
        int v2 = ((VideoRecordInfo)this.kRb.get(0)).dCj();
        int v3 = (int)((VideoRecordInfo)this.kRb.get(0)).dCi();
        MediaLogger.i("HDConversion", "foldId=" + v1 + " fileId=" + v2 + " uuid=" + v3);
        this.kRd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlType.START);
        this.kRd.Jd(v1);
        this.kRd.Je(v2);
        this.kRd.Jf(v3);
        this.kRd.Jg(this.kQK);
        this.kRd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ToResolution.R1280_720_16_9);
        this.kRd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ToFps.fps30);
        this.kRd.Ji(60);
        this.kRd.Jh(0);
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < this.kRb.size(); ++v) {
            DataCameraControlTransCode dataCameraControlTransCode0 = this.kRd;
            dataCameraControlTransCode0.getClass();
            DJIFragmentModel dataCameraControlTransCode$DJIFragmentModel0 = new DJIFragmentModel(dataCameraControlTransCode0);
            dataCameraControlTransCode$DJIFragmentModel0.kiY = ((VideoRecordInfo)this.kRb.get(v)).dCn();
            dataCameraControlTransCode$DJIFragmentModel0.kiZ = ((VideoRecordInfo)this.kRb.get(v)).dCm();
            MediaLogger.i("HDConversion", "making request to convert segment from " + dataCameraControlTransCode$DJIFragmentModel0.kiY + " to " + dataCameraControlTransCode$DJIFragmentModel0.kiZ);
            arrayList0.add(dataCameraControlTransCode$DJIFragmentModel0);
        }
        this.kRd.Wwwwwwww(arrayList0);
        this.kRd.start(new DJIDataCallBack() {
            final HDConversion kRu;

            {
                HDConversion.this = hDConversion0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                HDConversion.this.kRj.QY(5);
            }
        });
        this.kRk = State.SentRequestTranscoding;
        MediaLogger.i("HDConversion", "have sent RequestTranscoding. start to query state");
    }

    private void dAM() {

        class dji.midware.media.HD.HDConversion.4 implements DJIDataCallBack {
            final HDConversion kRu;

            dji.midware.media.HD.HDConversion.4(HDConversion hDConversion0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void dAN() {

        class dji.midware.media.HD.HDConversion.5 implements DJIDataCallBack {
            final HDConversion kRu;

            dji.midware.media.HD.HDConversion.5(HDConversion hDConversion0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                MediaLogger.yQ(("have switched to MODE: " + MODE.TRANSCODE));
                this.kRu.kRj.QY(3);
            }
        }

    }

    private void dAO() {

        class dji.midware.media.HD.HDConversion.6 implements DJIDataCallBack {
            final HDConversion kRu;

            dji.midware.media.HD.HDConversion.6(HDConversion hDConversion0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void dAP() {
        CallBackGetHD hDConversion$CallBackGetHD0 = this.kRa;
        if(hDConversion$CallBackGetHD0 != null) {
            hDConversion$CallBackGetHD0.onProgress(100);
            this.kRa.onSuccess();
        }
        DJILogHelper.getInstance().LOGD("", "done", false, true);
        this.kRj.release();
    }

    private void dAQ() {
    }

    private void fc(Object object0) {

        class dji.midware.media.HD.HDConversion.7 implements DJIDataCallBack {
            final HDConversion kRu;

            dji.midware.media.HD.HDConversion.7() {
                HDConversion.this = hDConversion0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                MediaLogger.i("HDConversion", "failed to switch to MODE: " + HDConversion.this.kRh + " ccode=" + ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public static HDConversion getInstance() {
    }

    class dji.midware.media.HD.HDConversion.9 {
        static final int[] kRx;

        static {
        }
    }

}

