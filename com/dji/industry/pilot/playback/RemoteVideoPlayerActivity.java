package com.dji.industry.pilot.playback;

import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View.OnClickListener;
import android.view.View.OnKeyListener;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.animation.DecelerateInterpolator;
import android.widget.MediaController.MediaPlayerControl;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.RemoteVideoPlayState.RemoteVideoPlayStatus;
import com.dji.industry.pilot.domain.model.RemoteVideoPlayState;
import com.dji.industry.pilot.domain.model.media.Media;
import com.dji.industry.pilot.flightbase.livevideo.AutoVideoSizeCalculator;
import com.dji.industry.pilot.flightbase.livevideo.LiveVideoStream;
import com.dji.industry.pilot.flightbase.livevideo.VideoProxyView.VideoProxySurfaceListener;
import com.dji.industry.pilot.flightbase.livevideo.VideoProxyView;
import com.dji.industry.pilot.playback.util.ColorPalette;
import com.dji.industry.pilot.playback.view.VideoControllerView;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

public class RemoteVideoPlayerActivity extends ThemedActivity implements VideoProxySurfaceListener, View {
    final class CustomMediaController extends VideoControllerView {
        private CompositeDisposable cCd;
        final RemoteVideoPlayerActivity gcL;
        private RemoteVideoPlayerActivity gcM;
        private MediaController.MediaPlayerControl gcN;

        CustomMediaController(RemoteVideoPlayerActivity remoteVideoPlayerActivity0, Context context0, RemoteVideoPlayerActivity remoteVideoPlayerActivity1) {
        }

        @Override  // com.dji.industry.pilot.playback.view.VideoControllerView
        public void byV() {
        }

        public void destroy() {
            this.onDestroy();
        }

        @Override  // com.dji.industry.pilot.playback.view.VideoControllerView
        public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        }

        @Override  // com.dji.industry.pilot.playback.view.VideoControllerView
        public void hide() {
        }

        @Override  // com.dji.industry.pilot.playback.view.VideoControllerView
        public void onDestroy() {
        }

        @Override  // com.dji.industry.pilot.playback.view.VideoControllerView
        public void setMediaPlayer(MediaController.MediaPlayerControl mediaController$MediaPlayerControl0) {
        }

        @Override  // com.dji.industry.pilot.playback.view.VideoControllerView
        public void show() {
        }

        @Override  // com.dji.industry.pilot.playback.view.VideoControllerView
        public void uM(int v) {

            class com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.CustomMediaController.1 implements Consumer {
                final CustomMediaController gcO;

                com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.CustomMediaController.1(CustomMediaController remoteVideoPlayerActivity$CustomMediaController0) {
                }

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                }

                @Override  // io.reactivex.functions.Consumer
                public void accept(Object object0) throws Exception {
                }
            }

        }
    }

    class RemoteVideoPlayer implements MediaController.MediaPlayerControl {
        CompositeDisposable cCd;
        final RemoteVideoPlayerActivity gcL;
        boolean gcP;
        RemoteVideoPlayState gcQ;
        boolean gcR;
        Disposable gcS;
        int wb;

        private RemoteVideoPlayer(RemoteVideoPlayerActivity remoteVideoPlayerActivity0) {
        }

        RemoteVideoPlayer(com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.1 remoteVideoPlayerActivity$10) {
        }

        @Override  // android.widget.MediaController$MediaPlayerControl
        public boolean canPause() {
        }

        @Override  // android.widget.MediaController$MediaPlayerControl
        public boolean canSeekBackward() {
        }

        @Override  // android.widget.MediaController$MediaPlayerControl
        public boolean canSeekForward() {
        }

        private void cr(Boolean boolean0) throws Exception {
        }

        public boolean eE() {
            return this.gcQ == null || this.gcQ.aqJ() == RemoteVideoPlayStatus.STOPPED;
        }

        @Override  // android.widget.MediaController$MediaPlayerControl
        public int getAudioSessionId() {
        }

        @Override  // android.widget.MediaController$MediaPlayerControl
        public int getBufferPercentage() {
        }

        @Override  // android.widget.MediaController$MediaPlayerControl
        public int getCurrentPosition() {
        }

        @Override  // android.widget.MediaController$MediaPlayerControl
        public int getDuration() {
        }

        @Override  // android.widget.MediaController$MediaPlayerControl
        public boolean isPlaying() {
        }

        public static void lambda$q0QbREK8ASGcSn-3X33lZBF7Z_M(RemoteVideoPlayer remoteVideoPlayerActivity$RemoteVideoPlayer0, Boolean boolean0) {
        }

        @Override  // android.widget.MediaController$MediaPlayerControl
        public void pause() {

            class com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.RemoteVideoPlayer.4 implements Consumer {
                final RemoteVideoPlayer gcT;

                com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.RemoteVideoPlayer.4(RemoteVideoPlayer remoteVideoPlayerActivity$RemoteVideoPlayer0) {
                }

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                    LogUtil.e(("pauseVideo: " + boolean0), new Object[0]);
                }

                @Override  // io.reactivex.functions.Consumer
                public void accept(Object object0) throws Exception {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean)object0));
                }
            }

        }

        public void prepare() {

            class com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.RemoteVideoPlayer.1 implements Consumer {
                final RemoteVideoPlayer gcT;

                com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.RemoteVideoPlayer.1(RemoteVideoPlayer remoteVideoPlayerActivity$RemoteVideoPlayer0) {
                }

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayState remoteVideoPlayState0) throws Exception {
                }

                @Override  // io.reactivex.functions.Consumer
                public void accept(Object object0) throws Exception {
                }
            }

        }

        public void release() {

            class com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.RemoteVideoPlayer.5 implements Consumer {
                final RemoteVideoPlayer gcT;

                com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.RemoteVideoPlayer.5(RemoteVideoPlayer remoteVideoPlayerActivity$RemoteVideoPlayer0) {
                }

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                }

                @Override  // io.reactivex.functions.Consumer
                public void accept(Object object0) throws Exception {
                }
            }

        }

        @Override  // android.widget.MediaController$MediaPlayerControl
        public void seekTo(int v) {

            class com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.RemoteVideoPlayer.6 implements Consumer {
                final RemoteVideoPlayer gcT;

                com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.RemoteVideoPlayer.6(RemoteVideoPlayer remoteVideoPlayerActivity$RemoteVideoPlayer0) {
                }

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                }

                @Override  // io.reactivex.functions.Consumer
                public void accept(Object object0) throws Exception {
                }
            }

        }

        @Override  // android.widget.MediaController$MediaPlayerControl
        public void start() {

            class com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.RemoteVideoPlayer.2 implements Consumer {
                final RemoteVideoPlayer gcT;

                com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.RemoteVideoPlayer.2(RemoteVideoPlayer remoteVideoPlayerActivity$RemoteVideoPlayer0) {
                }

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                }

                @Override  // io.reactivex.functions.Consumer
                public void accept(Object object0) throws Exception {
                }
            }


            class com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.RemoteVideoPlayer.3 implements Consumer {
                final RemoteVideoPlayer gcT;

                com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.RemoteVideoPlayer.3(RemoteVideoPlayer remoteVideoPlayerActivity$RemoteVideoPlayer0) {
                }

                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                    LogUtil.e(("playVideo: " + boolean0), new Object[0]);
                }

                @Override  // io.reactivex.functions.Consumer
                public void accept(Object object0) throws Exception {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean)object0));
                }
            }

        }
    }

    private Media gcE;
    private int gcF;
    private boolean gcG;
    private AutoVideoSizeCalculator gcH;
    private RemoteVideoPlayer gcI;
    private CustomMediaController gcJ;
    Presenter gcK;
    TextView mCacheTv;
    private int mScreenHeight;
    private int mScreenWidth;
    VideoProxyView mVideoView;
    android.view.View mediaControllerAnchor;
    Toolbar toolbar;

    private void EC() {

        class com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.3 implements View.OnClickListener {
            final RemoteVideoPlayerActivity gcL;

            com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.3() {
                RemoteVideoPlayerActivity.this = remoteVideoPlayerActivity0;
                super();
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(android.view.View view0) {
            }
        }

    }

    private void Wwwwww(int v, int v1, int v2, int v3) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.VideoProxyView$VideoProxySurfaceListener
    public void Wwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
        this.gcK.Wwwwwwwwwwwwwwwwwwwwwwww(object0, v, v1);
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.VideoProxyView$VideoProxySurfaceListener
    public void Wwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
        this.gcK.Wwwwwwwwwwwwwwwwwwwwwwwww(object0, v, v1);
        if(this.gcI == null) {
            this.kk(true);
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerActivity remoteVideoPlayerActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerActivity remoteVideoPlayerActivity0) {
    }

    static Media Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerActivity remoteVideoPlayerActivity0) {
    }

    static RemoteVideoPlayer Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerActivity remoteVideoPlayerActivity0) {
        return remoteVideoPlayerActivity0.gcI;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerActivity remoteVideoPlayerActivity0) {
        remoteVideoPlayerActivity0.bya();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerActivity remoteVideoPlayerActivity0) {
    }

    static CustomMediaController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerActivity remoteVideoPlayerActivity0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerActivity remoteVideoPlayerActivity0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerActivity remoteVideoPlayerActivity0, boolean z) {
        remoteVideoPlayerActivity0.gcG = z;
        return z;
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.VideoProxyView$VideoProxySurfaceListener
    public void as(Object object0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public boolean avT() {
        return true;
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public boolean avU() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void bxV() {
        int v;
        if(Build.VERSION.SDK_INT >= 21) {
            if(!this.bzj()) {
                v = ColorPalette.ah(ContextCompat.Wwwwwwwwwwwwwwwww(this.getApplicationContext(), 0x7F0601B9), 0xAF);  // color:md_black_1000
            }
            else if(this.bzh()) {
                v = ColorPalette.ah(this.getPrimaryColor(), this.bzl());
            }
            else {
                v = ColorPalette.ah(ContextCompat.Wwwwwwwwwwwwwwwww(this.getApplicationContext(), 0x7F0601B9), this.bzl());  // color:md_black_1000
            }
            this.getWindow().setNavigationBarColor(v);
        }
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    protected void bxW() {
    }

    private void byP() {
    }

    private void byQ() {
    }

    private void byR() {
    }

    private void byS() {
    }

    private void byT() {
    }

    private void byU() {
    }

    private void bya() {
        this.toolbar.animate().translationY(0.0f).setInterpolator(new DecelerateInterpolator()).setDuration(0xF0L).start();
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void dv(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void dw(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public CameraIndex getCameraIndex() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
        return 0x7F0D0266;  // layout:remote_video_player_activity
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public VideoStreamSource getVideoStreamSource() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    private void kk(boolean z) {
    }

    public static void lambda$KzRYdZ0Bsh7b51p8yJrX14snsOY(RemoteVideoPlayerActivity remoteVideoPlayerActivity0, int v, int v1, int v2, int v3) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    public void onClickVideoFrame() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {

        class com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.1 implements View.OnKeyListener {
            final RemoteVideoPlayerActivity gcL;

            com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.1(RemoteVideoPlayerActivity remoteVideoPlayerActivity0) {
            }

            @Override  // android.view.View$OnKeyListener
            public boolean onKey(android.view.View view0, int v, KeyEvent keyEvent0) {
            }
        }


        class com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.2 implements ViewTreeObserver.OnGlobalLayoutListener {
            final RemoteVideoPlayerActivity gcL;

            com.dji.industry.pilot.playback.RemoteVideoPlayerActivity.2() {
                RemoteVideoPlayerActivity.this = remoteVideoPlayerActivity0;
                super();
            }

            @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
            public void onGlobalLayout() {
            }
        }

    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity, com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void onDestroy() {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onNewIntent(Intent intent0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity, com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void onPause() {
        RemoteVideoPlayer remoteVideoPlayerActivity$RemoteVideoPlayer0 = this.gcI;
        if(remoteVideoPlayerActivity$RemoteVideoPlayer0 != null) {
            remoteVideoPlayerActivity$RemoteVideoPlayer0.pause();
        }
        super.onPause();
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onRestartFlight() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity, com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void onResume() {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void onVideoSizeChanged(int v, int v1, int v2, int v3) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract$View
    public void setLiveVideoStream(LiveVideoStream liveVideoStream0) {
    }

    private void uL(int v) {
    }
}

