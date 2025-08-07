package dji.logic.album.manager.litchis;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import dji.logic.album.manager.DJIAlbumCacheManager;
import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.config.litchis.DataConfig.SubType;
import dji.midware.data.model.litchis.DataCameraFileSystemAbort;
import dji.midware.util.DJIEventBusUtil;
import java.util.Timer;
import java.util.TimerTask;

public abstract class DJILoader {
    protected static final String LOG_TAG;
    protected final int MSG_RATE;
    protected final String TAG;
    protected DeviceType deviceType;
    protected Handler handler;
    protected volatile boolean iVi;
    protected static final String jQU;
    protected int jQV;
    protected int jQW;
    protected volatile int jQX;
    protected volatile boolean jQY;
    protected boolean jQZ;
    protected SubType jQe;
    protected volatile int jRa;
    protected int jRb;
    protected long jRc;
    protected int jRd;
    protected DJIAlbumCacheManager jRe;
    protected DJIAlbumPullListener jRf;
    private HandlerThread jRg;
    protected Handler jRh;
    private HandlerThread jRi;
    protected final int jRj;
    protected final int jRk;
    protected final int jRl;
    protected final int jRm;
    protected final int jRn;
    protected final int jRo;
    protected static final int jRp;
    protected static final int jRq;
    protected static final int jRr;
    protected int jsx;
    protected volatile int offset;
    protected Timer progTimer;

    static {
    }

    public void HL(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubType dataConfig$SubType0) {
    }

    protected void clearTimeout() {
    }

    public abstract void destroy();

    protected abstract void dhS();

    protected abstract void dhT();

    protected abstract void dhU();

    protected void dhV() {
    }

    protected abstract void dhW();

    protected void dib() {
    }

    public int dir() {
    }

    protected void dis() {

        class dji.logic.album.manager.litchis.DJILoader.1 extends TimerTask {
            final DJILoader jRs;

            dji.logic.album.manager.litchis.DJILoader.1(DJILoader dJILoader0) {
            }

            @Override
            public void run() {
                this.jRs.handler.sendEmptyMessage(5);
            }
        }

    }

    protected void dit() {
    }

    protected void diu() {
        DJIEventBusUtil.fj(this);
        this.jRg.quit();
    }

    protected void div() {
    }

    protected void diw() {
    }

    protected void dix() {
        this.handler.removeMessages(8);
        this.jQX = 0;
    }

    private void diy() {

        class dji.logic.album.manager.litchis.DJILoader.2 implements Handler.Callback {
            final DJILoader jRs;

            dji.logic.album.manager.litchis.DJILoader.2() {
                DJILoader.this = dJILoader0;
                super();
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        }

    }

    private void diz() {

        class dji.logic.album.manager.litchis.DJILoader.3 extends Handler {
            final DJILoader jRs;

            dji.logic.album.manager.litchis.DJILoader.3(DJILoader dJILoader0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
                switch(message0.what) {
                    case 6: {
                        this.jRs.dhW();
                        return;
                    }
                    case 9: {
                        this.jRs.flushBuffer();
                        return;
                    }
                    default: {
                        return;
                    }
                }
            }
        }

    }

    protected void flushBuffer() {
    }

    public DeviceType getDeviceType() {
    }

    public void onEvent3BackgroundThread(DataCameraFileSystemAbort dataCameraFileSystemAbort0) {
    }

    public abstract void qn(boolean arg1);

    public void start() {
    }

    public abstract void stop();
}

