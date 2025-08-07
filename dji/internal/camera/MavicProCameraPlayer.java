package dji.internal.camera;

import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.callback.CallbackThreadMgr;
import dji.log.DJILog;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushPlayBackParams.MODE;
import dji.midware.data.model.P3.DataCameraGetPushPlayBackParams;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdk.media.MediaFile.MediaType;
import dji.sdk.media.MediaFile.VideoPlaybackStatus;
import dji.sdk.media.MediaFile;
import dji.sdk.media.MediaManager.VideoPlaybackStateListener;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class MavicProCameraPlayer extends Player {
    private static final String TAG;
    private CompletionCallback jrs;
    private static final int jrt;
    private Runnable jru;

    public MavicProCameraPlayer(int v) {
    }

    @Override  // dji.internal.camera.Player
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0) {
        return mediaFile0 != null && (mediaFile0.getMediaType() == MediaType.MP4 || mediaFile0.getMediaType() == MediaType.MOV);
    }

    static CompletionCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MavicProCameraPlayer mavicProCameraPlayer0) {
    }

    @Override  // dji.internal.camera.Player
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlaybackStateListener mediaManager$VideoPlaybackStateListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaManager$VideoPlaybackStateListener0);
        this.onEvent3BackgroundThread(DataCameraGetPushPlayBackParams.getInstance());
    }

    static CompletionCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MavicProCameraPlayer mavicProCameraPlayer0, CompletionCallback commonCallbacks$CompletionCallback0) {
        mavicProCameraPlayer0.jrs = commonCallbacks$CompletionCallback0;
        return commonCallbacks$CompletionCallback0;
    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MavicProCameraPlayer mavicProCameraPlayer0) {
    }

    @Override  // dji.internal.camera.Player
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.MavicProCameraPlayer.5 implements DJIDataCallBack {
            final MavicProCameraPlayer jrv;
            final CompletionCallback val$callback;

            dji.internal.camera.MavicProCameraPlayer.5(CompletionCallback commonCallbacks$CompletionCallback0) {
                MavicProCameraPlayer.this = mavicProCameraPlayer0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, null);
            }
        }

    }

    @Override  // dji.internal.camera.Player
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFile mediaFile0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.MavicProCameraPlayer.1 implements DJIDataCallBack {
            final MavicProCameraPlayer jrv;
            final CompletionCallback val$callback;

            dji.internal.camera.MavicProCameraPlayer.1(MavicProCameraPlayer mavicProCameraPlayer0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.internal.camera.Player
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlaybackStateListener mediaManager$VideoPlaybackStateListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaManager$VideoPlaybackStateListener0);
        this.onEvent3BackgroundThread(DataCameraGetPushPlayBackParams.getInstance());
    }

    private void cYi() {
    }

    @Override  // dji.internal.camera.Player
    public void destroy() {
        DJIEventBusUtil.fj(this);
        this.cYi();
        super.destroy();
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushPlayBackParams dataCameraGetPushPlayBackParams0) {
        VideoPlaybackStatus mediaFile$VideoPlaybackStatus0 = VideoPlaybackStatus.UNKNOWN;
        if(dataCameraGetPushPlayBackParams0.getMode() == MODE.SinglePlay) {
            mediaFile$VideoPlaybackStatus0 = VideoPlaybackStatus.PLAYING;
            this.cYi();
        }
        else if(dataCameraGetPushPlayBackParams0.getMode() == MODE.SinglePause) {
            mediaFile$VideoPlaybackStatus0 = VideoPlaybackStatus.PAUSED;
        }
        else if(dataCameraGetPushPlayBackParams0.getMode() == MODE.SingleOver) {
            mediaFile$VideoPlaybackStatus0 = VideoPlaybackStatus.STOPPED;
        }
        float f = dataCameraGetPushPlayBackParams0.getMode() == MODE.SinglePlay || dataCameraGetPushPlayBackParams0.getMode() == MODE.SinglePause ? ((float)dataCameraGetPushPlayBackParams0.getCurrentForKumquat()) / 1000.0f : 0.0f;
        if(this.jsw != null) {
            this.jsw.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaFile$VideoPlaybackStatus0).ds(f);
            this.cYJ();
        }
    }

    @Override  // dji.internal.camera.Player
    public void pause(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.MavicProCameraPlayer.3 implements DJIDataCallBack {
            final MavicProCameraPlayer jrv;
            final CompletionCallback val$callback;

            dji.internal.camera.MavicProCameraPlayer.3(CompletionCallback commonCallbacks$CompletionCallback0) {
                MavicProCameraPlayer.this = mavicProCameraPlayer0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJILog.d("MavicProCameraPlayer", "MediaPlayer Pause Fail", new Object[0]);
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.internal.camera.Player
    public void resume(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.MavicProCameraPlayer.2 implements DJIDataCallBack {
            final MavicProCameraPlayer jrv;
            final CompletionCallback val$callback;

            dji.internal.camera.MavicProCameraPlayer.2(MavicProCameraPlayer mavicProCameraPlayer0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.internal.camera.Player
    public void stop(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.camera.MavicProCameraPlayer.4 implements DJIDataCallBack {
            final MavicProCameraPlayer jrv;
            final CompletionCallback val$callback;

            dji.internal.camera.MavicProCameraPlayer.4(MavicProCameraPlayer mavicProCameraPlayer0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJILog.d("MavicProCameraPlayer", "MediaPlayer Stop Fail", new Object[0]);
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    class dji.internal.camera.MavicProCameraPlayer.6 implements Runnable {
        final MavicProCameraPlayer jrv;

        dji.internal.camera.MavicProCameraPlayer.6(MavicProCameraPlayer mavicProCameraPlayer0) {
        }

        @Override
        public void run() {
        }
    }

}

