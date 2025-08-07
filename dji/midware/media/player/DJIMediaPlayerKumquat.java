package dji.midware.media.player;

import android.content.Context;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushPlayBackParams.MODE;
import dji.midware.data.model.P3.DataCameraGetPushPlayBackParams;
import dji.midware.data.model.P3.DataCameraVideoControl;
import dji.midware.interfaces.DJIDataCallBack;
import java.lang.ref.WeakReference;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIMediaPlayerKumquat implements DJIMediaPlayerInterface {
    public interface DJIMediaPlayKumquatListener {
        void Uuuuuuuuu(int arg1, int arg2);

        void dDO();

        void onPause();

        void onStart();

        void onStop();
    }

    static class StaticCallBack implements DJIDataCallBack {
        private WeakReference lbT;
        private int lbU;

        public StaticCallBack(DJIMediaPlayerKumquat dJIMediaPlayerKumquat0, int v) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onFailure(Ccode ccode0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onSuccess(Object object0) {
        }
    }

    private static final String TAG;
    private int aBW;
    private int duration;
    private int index;
    private boolean isOver;
    private boolean isPaused;
    private boolean jWB;
    private volatile STATE lbN;
    private MODE lbO;
    private DJIMediaPlayKumquatListener lbP;
    int lbQ;
    private DataCameraVideoControl lbR;
    private Context mContext;

    public void RB(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJIDataCallBack dJIDataCallBack0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, DJIDataCallBack dJIDataCallBack0) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCompletionListener dJIMediaPlayerInterface$OnCompletionListener0) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSeekCompleteListener dJIMediaPlayerInterface$OnSeekCompleteListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayKumquatListener dJIMediaPlayerKumquat$DJIMediaPlayKumquatListener0) {
    }

    public void cX(int v, int v1) {
    }

    public void dDN() {
    }

    public void destroy() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public void fi(Object object0) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public int getCurrentPosition() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public int getDuration() {
    }

    public boolean isOver() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public boolean isPaused() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public boolean isPlaying() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushPlayBackParams dataCameraGetPushPlayBackParams0) {
        if(this.lbP == null) {
            return;
        }
        this.index = dataCameraGetPushPlayBackParams0.getIndex();
        if(this.lbO != dataCameraGetPushPlayBackParams0.getMode()) {
            this.lbO = dataCameraGetPushPlayBackParams0.getMode();
            if(this.lbO == MODE.SinglePlay) {
                this.jWB = true;
                this.isPaused = false;
                this.isOver = false;
                this.lbP.onStart();
            }
            else if(this.lbO == MODE.SinglePause) {
                this.jWB = false;
                this.isPaused = true;
                this.isOver = false;
                this.lbP.onPause();
            }
            else if(this.lbO == MODE.SingleOver && this.lbN == STATE.STOP) {
                this.jWB = false;
                this.isPaused = false;
                this.isOver = true;
                this.lbP.dDO();
            }
            else if(this.lbO == MODE.SingleOver && this.lbN == STATE.PLAY) {
                this.lbN = STATE.STOP;
                this.jWB = false;
                this.isPaused = false;
                this.isOver = true;
                this.lbP.dDO();
            }
        }
        if(this.lbO != MODE.SingleOver) {
            this.duration = dataCameraGetPushPlayBackParams0.getTotalTimeForKumquat();
        }
        if(this.lbO == MODE.SinglePlay && this.lbN == STATE.PLAY) {
            this.aBW = dataCameraGetPushPlayBackParams0.getCurrentForKumquat();
            this.lbP.Uuuuuuuuu(this.aBW, this.duration);
            return;
        }
        if(this.aBW - this.lbQ > 2000) {
            DJILog.logWriteD("playback", "play from origin currentPos=" + this.aBW + ", duration=" + this.duration + ", curMode=" + this.lbO + ", state=" + this.lbN, "playback");
            this.lbQ = this.aBW;
        }
    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public void pause() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public void prepare() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public void release() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public void reset() {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public void seekTo(long v) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public void setAudioStreamType(int v) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public void setDataSource(String s) {
    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public void start() {

        class dji.midware.media.player.DJIMediaPlayerKumquat.1 implements DJIDataCallBack {
            final DJIMediaPlayerKumquat lbS;

            dji.midware.media.player.DJIMediaPlayerKumquat.1(DJIMediaPlayerKumquat dJIMediaPlayerKumquat0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.midware.media.player.DJIMediaPlayerInterface
    public void stop() {

        class dji.midware.media.player.DJIMediaPlayerKumquat.2 implements DJIDataCallBack {
            final DJIMediaPlayerKumquat lbS;

            dji.midware.media.player.DJIMediaPlayerKumquat.2() {
                DJIMediaPlayerKumquat.this = dJIMediaPlayerKumquat0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJILog.d("playback-video-play", "MediaPlayer stop failure", new Object[0]);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                DJILog.d("playback-video-play", "MediaPlayer stop success", new Object[0]);
            }
        }

    }

    @Override
    public String toString() {
    }
}

