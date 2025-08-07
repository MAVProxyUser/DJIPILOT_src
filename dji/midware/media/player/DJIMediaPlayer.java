package dji.midware.media.player;

import android.content.Context;
import android.os.Process;
import dji.log.DJILogHelper;
import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.model.DJIAlbumFile;
import dji.logic.album.model.DJIAlbumFileInfo;
import dji.logic.album.model.DJIAlbumPullErrorType;
import dji.midware.natives.FPVController;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Timer;
import java.util.TimerTask;

public abstract class DJIMediaPlayer {
    public interface OnBufferingUpdateListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayer arg1, int arg2);
    }

    public interface OnCompletionListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayer arg1);
    }

    public interface OnErrorListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayer arg1, DJIAlbumPullErrorType arg2);
    }

    public interface OnIframeRecvListener {
        void cYN();
    }

    public interface OnPreparedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayer arg1);
    }

    public interface OnSeekCompleteListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayer arg1);
    }

    public interface OnTimeUpdateListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayer arg1, int arg2, int arg3);
    }

    class PlayThread extends Thread {
        final DJIMediaPlayer lbG;

        private PlayThread() {
        }

        PlayThread(dji.midware.media.player.DJIMediaPlayer.1 dJIMediaPlayer$10) {
        }

        @Override
        public void run() {
            Process.setThreadPriority(-16);
            while(DJIMediaPlayer.this.lbq != 0) {
                DJIMediaPlayer.this.lby = FPVController.native_getQueueSize();
                if(DJIMediaPlayer.this.lbq == 10 && DJIMediaPlayer.this.lby == 0 && DJIMediaPlayer.this.lbp == DJIMediaPlayer.this.lbo && (DJIMediaPlayer.this.lbt)) {
                    DJIMediaPlayer.this.dDG();
                    if(DJIMediaPlayer.bVd) {
                        DJILogHelper.getInstance().LOGD(this.getName(), "*********localfile stop**********");
                    }
                }
                else if(DJIMediaPlayer.this.lby < 800 && (!DJIMediaPlayer.this.lbs || (DJIMediaPlayer.this.lbt))) {
                    DJIMediaPlayer.this.dDJ();
                }
                try {
                    Thread.sleep(1L);
                }
                catch(InterruptedException interruptedException0) {
                    interruptedException0.printStackTrace();
                }
            }
            FPVController.native_clear();
            if(DJIMediaPlayer.bVd) {
                DJILogHelper.getInstance().LOGD(this.getName(), "*********playthread over**********");
            }
        }
    }

    protected String TAG;
    protected static boolean bVd;
    protected byte[] buffer;
    protected Context context;
    protected int duration;
    protected RandomAccessFile iUf;
    protected DJIAlbumPullListener jRf;
    protected static final int jRw;
    protected DJIAlbumFileInfo jsl;
    protected int jsx;
    private OnCompletionListener lbA;
    protected OnBufferingUpdateListener lbB;
    protected OnIframeRecvListener lbC;
    protected OnSeekCompleteListener lbD;
    private OnErrorListener lbE;
    private OnTimeUpdateListener lbF;
    public static final int lbh;
    public static final int lbi;
    public static final int lbj;
    public static final int lbk;
    public static final int lbl;
    protected int lbm;
    protected long lbn;
    protected long lbo;
    protected long lbp;
    protected volatile int lbq;
    protected boolean lbr;
    protected boolean lbs;
    protected boolean lbt;
    protected Timer lbu;
    protected long lbv;
    protected long lbw;
    protected final Object lbx;
    protected int lby;
    protected OnPreparedListener lbz;
    protected int position;

    static {
    }

    public DJIMediaPlayer(int[] arr_v) {
    }

    protected void Kkkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    protected abstract void RA(int arg1);

    static OnErrorListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayer dJIMediaPlayer0) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long arg1, long arg2, long arg3);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0) {
    }

    static OnTimeUpdateListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayer dJIMediaPlayer0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBufferingUpdateListener dJIMediaPlayer$OnBufferingUpdateListener0) {
        this.lbB = dJIMediaPlayer$OnBufferingUpdateListener0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCompletionListener dJIMediaPlayer$OnCompletionListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnErrorListener dJIMediaPlayer$OnErrorListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnIframeRecvListener dJIMediaPlayer$OnIframeRecvListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPreparedListener dJIMediaPlayer$OnPreparedListener0) {
        this.lbz = dJIMediaPlayer$OnPreparedListener0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSeekCompleteListener dJIMediaPlayer$OnSeekCompleteListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnTimeUpdateListener dJIMediaPlayer$OnTimeUpdateListener0) {
        this.lbF = dJIMediaPlayer$OnTimeUpdateListener0;
    }

    protected abstract String dDB();

    protected abstract void dDC();

    protected void dDD() {
        RandomAccessFile randomAccessFile0 = this.iUf;
        long v = 0L;
        if(randomAccessFile0 != null) {
            try {
                v = randomAccessFile0.getFilePointer();
                this.iUf.close();
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
            }
        }
        String s = this.dDB();
        DJILogHelper.getInstance().LOGD("mediaPlayer", "path=" + s);
        File file0 = new File(s);
        try {
            this.iUf = new RandomAccessFile(file0, "rws");
            this.iUf.seek(v);
        }
        catch(FileNotFoundException fileNotFoundException0) {
            if(DJIMediaPlayer.bVd) {
                DJILogHelper.getInstance().LOGD("mediaPlayer", fileNotFoundException0.getMessage(), true, true);
            }
            fileNotFoundException0.printStackTrace();
        }
        catch(IOException iOException1) {
            iOException1.printStackTrace();
        }
    }

    protected void dDE() {
        Timer timer0 = this.lbu;
        if(timer0 != null) {
            timer0.cancel();
        }
        this.lbu = new Timer();
        this.lbu.schedule(new TimerTask() {
            final DJIMediaPlayer lbG;

            @Override
            public void run() {
                if(this.lbG.lby != 0 && this.lbG.lbq == 10 && !this.lbG.lbs) {
                    ++this.lbG.position;
                    if(DJIMediaPlayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lbG) != null) {
                        DJIMediaPlayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lbG).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lbG, this.lbG.position, this.lbG.lbm);
                    }
                    if(this.lbG.position == this.lbG.duration) {
                        this.lbG.dDG();
                        if(DJIMediaPlayer.bVd) {
                            DJILogHelper.getInstance().LOGD("", "*********play time over**********", true, true);
                        }
                    }
                }
            }
        }, 1000L, 1000L);
    }

    public boolean dDF() {
    }

    protected void dDG() {
    }

    public int dDH() {
        return this.lbq;
    }

    public boolean dDI() {
    }

    protected void dDJ() {
        Object object0;
        synchronized(this) {
            object0 = this.lbx;
            __monitor_enter(object0);
        }
        try {
            if(this.lbq != 0 && ((this.lbt) || this.lbp - this.lbo >= ((long)this.buffer.length)) && this.iUf != null) {
                DJILogHelper.getInstance().LOGD(this.getClass().getSimpleName(), "*******************localfile read start " + this.iUf.length() + " " + this.iUf.getFilePointer());
                int v = this.iUf.read(this.buffer, 0, this.buffer.length);
                if(v > 0) {
                    this.Kkkkkkkkkkkkkk(this.buffer, v);
                    this.lbo += (long)v;
                    if(DJIMediaPlayer.bVd) {
                        DJILogHelper.getInstance().LOGD(this.getClass().getSimpleName(), "*******************localfile read size=" + v + " qsize=" + FPVController.native_getQueueSize() + " fileLen=" + this.lbp + " remain size=" + (this.lbp - this.lbo));
                    }
                }
                else if(DJIMediaPlayer.bVd) {
                    DJILogHelper.getInstance().LOGD(this.getClass().getSimpleName(), "*******************localfile read size error=" + v + " qsize=" + FPVController.native_getQueueSize());
                }
            }
            else if(DJIMediaPlayer.bVd) {
                DJILogHelper.getInstance().LOGD(this.getClass().getSimpleName(), "*******************localfile remain size=" + (this.lbp - this.lbo) + ",isPlaying:" + this.lbq);
            }
            goto label_24;
        }
        catch(IOException iOException0) {
        }
        catch(Throwable throwable1) {
            goto label_28;
        }
        try {
            if(DJIMediaPlayer.bVd) {
                DJILogHelper.getInstance().LOGD(this.getClass().getSimpleName(), iOException0.getMessage(), true, true);
                iOException0.printStackTrace();
            }
        label_24:
            __monitor_exit(object0);
            goto label_33;
        label_28:
            __monitor_exit(object0);
        }
        catch(Throwable throwable1) {
            goto label_28;
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(this);
        throw throwable0;
    label_33:
        __monitor_exit(this);
    }

    protected void dDK() {
    }

    public int getCurrentPosition() {
    }

    public int getDuration() {
    }

    public void onDestroy() {
        Timer timer0 = this.lbu;
        if(timer0 != null) {
            timer0.cancel();
            this.lbu = null;
        }
        this.jsl = null;
    }

    public void pause() {
    }

    protected void reset() {
    }

    public void resume() {
    }

    public void seekTo(int v) {
    }

    public void setContext(Context context0) {
    }

    public void start() {
    }

    protected abstract void startStream();

    public void stop() {
    }

    class dji.midware.media.player.DJIMediaPlayer.2 implements DJIAlbumPullListener {
        final DJIMediaPlayer lbG;

        dji.midware.media.player.DJIMediaPlayer.2(DJIMediaPlayer dJIMediaPlayer0) {
        }

        @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
        }

        @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFile dJIAlbumFile0) {
        }

        @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
        }

        @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
        public void onStart() {
        }

        @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
        public void onSuccess(Object object0) {
        }
    }

}

