package com.dji.industry.pilot.playback.ui.video.model;

import android.content.Context;
import android.graphics.SurfaceTexture;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.utils.PlaybackUtils;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.error.DJIError;
import dji.midware.data.manager.P3.PM430PayloadDataManager;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import dji.sdk.codec.DJICodecManager;
import dji.sdk.media.MediaFile.VideoPlaybackStatus;
import dji.sdk.media.MediaFile;
import dji.sdk.media.MediaManager.VideoPlaybackState;
import dji.sdk.media.MediaManager.VideoPlaybackStateListener;
import dji.sdk.media.MediaManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.Subject;

public class DroneVideoPlayer implements VideoPlayer {
    private DJICodecManager dDL;
    private VideoStreamSource dEk;
    private CameraType dwG;
    private int eZB;
    private int eZC;
    private int fcY;
    private int gat;
    private int gau;
    private Disposable gcS;
    private OnCachedPositionChangedListener gkA;
    private MediaManager gkB;
    private SurfaceTexture gkC;
    private VideoPlaybackState gkD;
    private Subject gkE;
    private PlayState gkF;
    private VideoPlaybackStateListener gkG;
    private Media gkm;
    private OnSeekCompleteListener gkt;
    private OnPreparedListener gku;
    private OnCompletionListener gkv;
    private OnCurrentPositionChangedListener gkw;
    private OnVideoSizeChangedListener gkx;
    private OnPlayStateChangedListener gky;
    private OnBufferingListener gkz;
    private CompositeDisposable mCompositeDisposable;
    private Context mContext;
    private MediaFile mMediaFile;

    public DroneVideoPlayer(Context context0, MediaManager mediaManager0, CameraType settingsDefinitions$CameraType0) {
    }

    public DroneVideoPlayer(Context context0, MediaManager mediaManager0, CameraType settingsDefinitions$CameraType0, VideoStreamSource usbAccessoryService$VideoStreamSource0, int v) {
    }

    private static void Wwwww(DJIError dJIError0) {
        if(dJIError0 != null) {
            PlaybackUtils.LOGD(("resume error = " + dJIError0));
        }
    }

    private void Wwwwww(DJIError dJIError0) {
        if(dJIError0 != null) {
            PlaybackUtils.LOGD(("playVideoMediaFile error = " + dJIError0));
            if(dJIError0.toString().equals(DJIError.COMMON_TIMEOUT.toString())) {
                AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.DroneVideoPlayer.6ZxhZsg26eRXSOB1_tRfQILDt5U(this));
                return;
            }
            AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.DroneVideoPlayer.KK4rb2diBHIHxJtEvQUAKIlUT-4(this));
        }
    }

    private static void Wwwwwww(DJIError dJIError0) {
    }

    private static void Wwwwwwww(DJIError dJIError0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwww(Media media0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlaybackState mediaManager$VideoPlaybackState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlaybackState mediaManager$VideoPlaybackState0) throws Exception {
    }

    private PlayState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlaybackStatus mediaFile$VideoPlaybackStatus0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SurfaceTexture surfaceTexture0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBufferingListener videoPlayer$OnBufferingListener0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCachedPositionChangedListener videoPlayer$OnCachedPositionChangedListener0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCompletionListener videoPlayer$OnCompletionListener0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCurrentPositionChangedListener videoPlayer$OnCurrentPositionChangedListener0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPlayStateChangedListener videoPlayer$OnPlayStateChangedListener0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPreparedListener videoPlayer$OnPreparedListener0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSeekCompleteListener videoPlayer$OnSeekCompleteListener0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnVideoSizeChangedListener videoPlayer$OnVideoSizeChangedListener0) {
    }

    private void af(int v, int v1) {
        AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.DroneVideoPlayer.tmqPqi7eEQzK1kXkIgZnPZU2-Sg(this, v, v1));
    }

    private void ag(int v, int v1) {
    }

    private void ahX() {
    }

    private void bCg() {
        if(this.dEk == VideoStreamSource.SecondaryCamera) {
            int v = this.vC(this.fcY);
            PM430PayloadDataManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, new -..Lambda.DroneVideoPlayer.NbWdm4K1WTxT3z8zPSTHdO10o6c(this));
        }
    }

    private void bCh() {
    }

    private void bCi() {
    }

    private void cC(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public int getDuration() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public boolean isPlaying() {
    }

    public static void lambda$6ZxhZsg26eRXSOB1_tRfQILDt5U(DroneVideoPlayer droneVideoPlayer0) {
    }

    public static void lambda$E-s5WDzQHzTS-QIs0-sUbuWXsqI(DroneVideoPlayer droneVideoPlayer0, Boolean boolean0) {
    }

    public static void lambda$KK4rb2diBHIHxJtEvQUAKIlUT-4(DroneVideoPlayer droneVideoPlayer0) {
    }

    public static void lambda$NbWdm4K1WTxT3z8zPSTHdO10o6c(DroneVideoPlayer droneVideoPlayer0, byte[] arr_b, int v) {
    }

    public static void lambda$Pro8MxQVuFgKVt4VcaBYELl4NRY(DJIError dJIError0) {
    }

    public static void lambda$Y-Fl_UP7YigjD4VkxM0jrIczfc8(DroneVideoPlayer droneVideoPlayer0, VideoPlaybackState mediaManager$VideoPlaybackState0) {
    }

    public static void lambda$_vLID-_2Y1OD9eGCfNKy-HfPtqA(DroneVideoPlayer droneVideoPlayer0, VideoPlaybackState mediaManager$VideoPlaybackState0) {
    }

    public static void lambda$crw14kXDeWHTyxqDAcyLYvnObZw(DroneVideoPlayer droneVideoPlayer0, int v, int v1) {
    }

    public static void lambda$euYags4M4YG3KO6lbmhZtUPWPic(DJIError dJIError0) {
    }

    public static void lambda$fVzJk5bvf_aIomV_FAZhpE306hw(DroneVideoPlayer droneVideoPlayer0, DJIError dJIError0) {
    }

    public static void lambda$oGQtGCue4yOFlB1u2CVseeHIUTM(DJIError dJIError0) {
        DroneVideoPlayer.Wwwww(dJIError0);
    }

    public static void lambda$tmqPqi7eEQzK1kXkIgZnPZU2-Sg(DroneVideoPlayer droneVideoPlayer0, int v, int v1) {
        droneVideoPlayer0.ag(v, v1);
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void pause() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void prepare() {
        this.dDL = new DJICodecManager(this.mContext, this.gkC, this.gat, this.gau, this.dEk);
        this.dDL.setPlaybackMode(true);
        this.dDL.setPlaybackCamera(this.dwG);
        this.dDL.setOnVideoSizeChangedListener(new -..Lambda.DroneVideoPlayer.crw14kXDeWHTyxqDAcyLYvnObZw(this));
        this.bCg();
        OnPreparedListener videoPlayer$OnPreparedListener0 = this.gku;
        if(videoPlayer$OnPreparedListener0 != null) {
            videoPlayer$OnPreparedListener0.onPrepared(this);
        }
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void release() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void s(int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void seekTo(int v) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void start() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void stop() {
    }

    private int vC(int v) {
    }

    class com.dji.industry.pilot.playback.ui.video.model.DroneVideoPlayer.1 {
        static final int[] gkH;

        static {
            com.dji.industry.pilot.playback.ui.video.model.DroneVideoPlayer.1.gkH = new int[VideoPlaybackStatus.values().length];
            try {
                com.dji.industry.pilot.playback.ui.video.model.DroneVideoPlayer.1.gkH[VideoPlaybackStatus.PLAYING.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.ui.video.model.DroneVideoPlayer.1.gkH[VideoPlaybackStatus.PAUSED.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.ui.video.model.DroneVideoPlayer.1.gkH[VideoPlaybackStatus.STOPPED.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.ui.video.model.DroneVideoPlayer.1.gkH[VideoPlaybackStatus.UNKNOWN.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

