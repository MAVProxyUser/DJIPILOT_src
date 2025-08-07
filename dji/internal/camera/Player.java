package dji.internal.camera;

import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.midware.media.player.DJIMediaPlayer.OnBufferingUpdateListener;
import dji.midware.media.player.DJIMediaPlayer.OnIframeRecvListener;
import dji.midware.media.player.DJIMediaPlayer.OnTimeUpdateListener;
import dji.midware.media.player.DJIMediaPlayer;
import dji.sdk.media.MediaFile.VideoPlaybackStatus;
import dji.sdk.media.MediaFile;
import dji.sdk.media.MediaManager.VideoPlaybackState.Builder;
import dji.sdk.media.MediaManager.VideoPlaybackStateListener;
import java.util.List;

public abstract class Player {
    private static final String TAG;
    protected DJIMediaPlayer jss;
    protected OnIframeRecvListener jst;
    protected OnBufferingUpdateListener jsu;
    protected OnTimeUpdateListener jsv;
    protected Builder jsw;
    protected int jsx;
    protected volatile List jsy;

    public Player(int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0) {
    }

    public abstract boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile arg1);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlaybackStateListener mediaManager$VideoPlaybackStateListener0) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float arg1, CompletionCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile arg1, CompletionCallback arg2);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlaybackStateListener mediaManager$VideoPlaybackStateListener0) {
    }

    protected DJIError cYE() {
        return this.jsw.dOW() == VideoPlaybackStatus.PLAYING || this.jsw.dOW() == VideoPlaybackStatus.PAUSED ? DJICameraError.COMMON_EXECUTION_FAILED : null;
    }

    protected DJIError cYF() {
    }

    protected DJIError cYG() {
        return this.jsw.dOW() == VideoPlaybackStatus.PLAYING ? null : DJICameraError.COMMON_EXECUTION_FAILED;
    }

    protected DJIError cYH() {
    }

    protected void cYI() {
    }

    protected void cYJ() {

        class dji.internal.camera.Player.4 implements Runnable {
            final Player jsz;

            dji.internal.camera.Player.4() {
                Player.this = player0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    protected void cYK() {
        Builder mediaManager$VideoPlaybackState$Builder0 = this.jsw;
        if(mediaManager$VideoPlaybackState$Builder0 != null) {
            mediaManager$VideoPlaybackState$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlaybackStatus.PAUSED);
            this.cYJ();
        }
    }

    protected void cYL() {
    }

    protected void cYM() {
    }

    protected DJIError cs(float f) {
    }

    public void destroy() {
    }

    protected void init() {
    }

    protected void initListeners() {

        class dji.internal.camera.Player.1 implements OnBufferingUpdateListener {
            final Player jsz;

            dji.internal.camera.Player.1(Player player0) {
            }

            @Override  // dji.midware.media.player.DJIMediaPlayer$OnBufferingUpdateListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayer dJIMediaPlayer0, int v) {
            }
        }


        class dji.internal.camera.Player.2 implements OnTimeUpdateListener {
            final Player jsz;

            dji.internal.camera.Player.2(Player player0) {
            }

            @Override  // dji.midware.media.player.DJIMediaPlayer$OnTimeUpdateListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayer dJIMediaPlayer0, int v, int v1) {
            }
        }


        class dji.internal.camera.Player.3 implements OnIframeRecvListener {
            final Player jsz;

            dji.internal.camera.Player.3(Player player0) {
            }

            @Override  // dji.midware.media.player.DJIMediaPlayer$OnIframeRecvListener
            public void cYN() {
            }
        }

    }

    public abstract void pause(CompletionCallback arg1);

    public abstract void resume(CompletionCallback arg1);

    public abstract void stop(CompletionCallback arg1);
}

