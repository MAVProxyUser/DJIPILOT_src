package dji.internal.camera;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DJIVideoPackManager;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataCameraAckReceiveFiles.AckCcode;
import dji.midware.data.model.P3.DataCameraAckReceiveFiles;
import dji.midware.data.model.P3.DataCameraGetPushFiles;
import dji.midware.data.model.P3.DataCameraGetPushPlayBackParams;
import dji.midware.data.model.P3.DataCameraRequestSendFiles.FILE_SELECT_MODE;
import dji.midware.data.model.P3.DataCameraRequestSendFiles;
import dji.midware.data.model.P3.DataRcGetMaster;
import dji.midware.data.model.P3.DataRcSetMaster.MODE;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdk.camera.PlaybackManager.FileDownloadCallback;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class PlaybackDownloader {
    private static final String TAG;
    private String fileName;
    private long fileSize;
    private Handler handler;
    private DataCameraRequestSendFiles jrR;
    private DataCameraGetPushPlayBackParams jrS;
    private int jrT;
    private int jrU;
    private long jrV;
    private File jrW;
    private File jrX;
    private volatile boolean jrY;
    private File jrZ;
    private static final String jsa;
    private byte[] jsb;
    private int jsc;
    private static final int jsd;
    private static final int jse;
    private long jsf;
    private FileDownloadCallback jsg;
    private boolean jsh;
    private int jsi;
    private boolean jsj;
    private boolean jsk;
    private DJIAlbumFileInfo jsl;
    private boolean jsm;
    private boolean jsn;
    private float jso;
    private int jsp;
    private FileOutputStream stream;
    private int total;

    private void Gq(int v) {

        class dji.internal.camera.PlaybackDownloader.4 implements DJIDataCallBack {
            final PlaybackDownloader jsq;

            dji.internal.camera.PlaybackDownloader.4(PlaybackDownloader playbackDownloader0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Illllllllllllllllll(File file0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PlaybackDownloader playbackDownloader0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlaybackDownloader playbackDownloader0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlaybackDownloader playbackDownloader0) {
    }

    static FileDownloadCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlaybackDownloader playbackDownloader0) {
        return playbackDownloader0.jsg;
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlaybackDownloader playbackDownloader0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlaybackDownloader playbackDownloader0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlaybackDownloader playbackDownloader0) {
        playbackDownloader0.cYz();
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlaybackDownloader playbackDownloader0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FILE_SELECT_MODE dataCameraRequestSendFiles$FILE_SELECT_MODE0) {

        class dji.internal.camera.PlaybackDownloader.6 implements DJIDataCallBack {
            final PlaybackDownloader jsq;

            dji.internal.camera.PlaybackDownloader.6(PlaybackDownloader playbackDownloader0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlaybackDownloader playbackDownloader0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlaybackDownloader playbackDownloader0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileDownloadCallback playbackManager$FileDownloadCallback0) {
    }

    private void cYA() {
    }

    private void cYB() {
    }

    private void cYC() {
    }

    private void cYD() {
        try {
            this.stream.write(this.jsb, 0, this.jsc);
            this.stream.flush();
        }
        catch(IOException iOException0) {
            iOException0.printStackTrace();
            this.jsg.onError(iOException0);
        }
        this.jsc = 0;
    }

    private void cYv() {
    }

    private void cYw() {

        class dji.internal.camera.PlaybackDownloader.2 implements DJIDataCallBack {
            final PlaybackDownloader jsq;

            dji.internal.camera.PlaybackDownloader.2(PlaybackDownloader playbackDownloader0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private String cYx() {
    }

    private String cYy() {
    }

    private void cYz() {
    }

    private int getIndex(String s) {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void onEvent3BackgroundThread(DataCameraAckReceiveFiles dataCameraAckReceiveFiles0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushFiles dataCameraGetPushFiles0) {
        this.handler.removeMessages(1);
        this.handler.removeMessages(3);
        if(DataRcGetMaster.getInstance().getMode() != MODE.Master) {
            return;
        }
        this.jsn = true;
        int v = dataCameraGetPushFiles0.getIndex();
        if(this.jrT + 1 == v) {
            if(this.handler.hasMessages(0)) {
                this.handler.removeMessages(0);
            }
            this.jsm = false;
            if(v == 0) {
                this.jsf = System.currentTimeMillis();
            }
            this.jrT = v;
            byte[] arr_b = dataCameraGetPushFiles0.getData();
            if(this.jsc + arr_b.length > 0x400000) {
                this.cYD();
            }
            System.arraycopy(arr_b, 0, this.jsb, this.jsc, arr_b.length);
            this.jsc += arr_b.length;
            this.jrV += (long)arr_b.length;
            float f = ((float)this.jrV) * 1.0f / ((float)this.fileSize);
            if(this.jso != f) {
                if(((int)(100.0f * f)) > 100) {
                    this.jsg.onProgressUpdate(100);
                    this.jsp = -1;
                }
                else if(((int)(100.0f * f)) != this.jsp) {
                    this.jsg.onProgressUpdate(((int)(100.0f * f)));
                    this.jsp = (int)(100.0f * f);
                }
                this.jso = f;
            }
            long v1 = this.fileSize;
            long v2 = this.jrV;
            if(v1 <= v2) {
                this.jsc -= (int)(v2 - v1);
                this.cYB();
                this.jsn = false;
            }
        }
        else if(!this.jsm) {
            this.cYz();
        }
        if((this.jsn) && !this.handler.hasMessages(1)) {
            this.handler.sendEmptyMessageDelayed(1, 200L);
        }
    }

    private void pL(boolean z) {
    }

    private void pM(boolean z) {

        class dji.internal.camera.PlaybackDownloader.3 implements DJIDataCallBack {
            final PlaybackDownloader jsq;
            final boolean jsr;

            dji.internal.camera.PlaybackDownloader.3(PlaybackDownloader playbackDownloader0, boolean z) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                PlaybackDownloader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jsq, true);
                if(!this.jsr) {
                    this.jsq.Gq(2);
                }
            }
        }

    }

    public void start() {
        DJIVideoPackManager.getInstance();
        DataCameraAckReceiveFiles.getInstance().clear();
        DJIEventBusUtil.register(this);
        this.cYv();
        this.jsj = false;
        this.jsk = false;
        this.pL(false);
    }

    private void stop() {

        class dji.internal.camera.PlaybackDownloader.5 implements DJIDataCallBack {
            final PlaybackDownloader jsq;

            dji.internal.camera.PlaybackDownloader.5() {
                PlaybackDownloader.this = playbackDownloader0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    class dji.internal.camera.PlaybackDownloader.1 implements Handler.Callback {
        final PlaybackDownloader jsq;

        dji.internal.camera.PlaybackDownloader.1(PlaybackDownloader playbackDownloader0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
            switch(message0.what) {
                case 0: {
                    PlaybackDownloader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jsq, false);
                    return false;
                }
                case 1: {
                    if(!PlaybackDownloader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jsq)) {
                        PlaybackDownloader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jsq);
                    }
                    PlaybackDownloader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jsq).removeMessages(3);
                    PlaybackDownloader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jsq).sendEmptyMessageDelayed(3, 5000L);
                    return false;
                }
                case 3: {
                    ServiceManager.getInstance().dpM().resumeStatusCheck();
                    PlaybackDownloader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jsq).onEnd();
                    DataCameraAckReceiveFiles.getInstance().setAckCcode(AckCcode.UnableReceive).start();
                    DJIVideoPackManager.getInstance().stop();
                    PlaybackDownloader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jsq);
                    return false;
                }
                default: {
                    return false;
                }
            }
        }
    }


    class dji.internal.camera.PlaybackDownloader.7 {
        static final int[] bHJ;

        static {
        }
    }

}

