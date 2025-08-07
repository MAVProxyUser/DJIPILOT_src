package com.dji.industry.pilot.playback.ui.video;

import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.TextureView.SurfaceTextureListener;
import android.view.TextureView;
import android.widget.ImageView;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.transition.ChangeBounds;
import com.dji.industry.pandora.uikit.toolbar.Toolbar;
import com.dji.industry.pilot.playback.R.drawable;
import com.dji.industry.pilot.playback.R.id;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.data.model.album.Album;
import com.dji.industry.pilot.playback.di.Injection;
import com.dji.industry.pilot.playback.ui.BaseMediaActivity;
import com.dji.industry.pilot.playback.ui.video.model.PlayState;
import com.dji.industry.pilot.playback.ui.video.model.VideoPlayer;
import com.dji.industry.pilot.playback.ui.widget.LoadingStateView;
import com.dji.industry.pilot.playback.ui.widget.PlayerControlView;
import com.dji.industry.pilot.playback.utils.PlaybackUtils;
import io.reactivex.disposables.Disposable;

public class VideoPlayActivity extends BaseMediaActivity implements View {
    private boolean dHk;
    private Disposable eJk;
    private ChangeBounds fGb;
    private boolean gcR;
    private static final String ggM;
    private static final String ggN;
    private LoadingStateView ggW;
    private ConstraintSet ggY;
    private int ghb;
    private int ghc;
    private Album ghd;
    private Disposable ghj;
    private static final int gke;
    private static final int gkf;
    private static final int gkg;
    private static final int gkh;
    private static final int gki;
    private TextureView gkj;
    private ImageView gkk;
    private PlayerControlView gkl;
    private Media gkm;
    private Presenter gkn;
    private VideoPlayer gko;
    private boolean gkp;
    private ConstraintLayout mRootView;
    private Toolbar mToolbar;

    private void Illlllllll(Long long0) throws Exception {
    }

    private void Vm() {
        this.mToolbar.setOnMenuItemListener(new -..Lambda.VideoPlayActivity.LEKmFzFDTAzDWfzsDaLFMpds6a4(this));
    }

    private boolean Wwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
        if(menuItem0.getItemId() == 0x102002C) {
            this.onBackPressed();
        }
        return true;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {

        class com.dji.industry.pilot.playback.ui.video.VideoPlayActivity.1 implements TextureView.SurfaceTextureListener {
            final VideoPlayActivity gkq;

            com.dji.industry.pilot.playback.ui.video.VideoPlayActivity.1(VideoPlayActivity videoPlayActivity0) {
            }

            private void bC(android.view.View view0) {
            }

            public static void lambda$zilxu4FJRGau6cLLHdBulKZ2S-E(com.dji.industry.pilot.playback.ui.video.VideoPlayActivity.1 videoPlayActivity$10, android.view.View view0) {
            }

            @Override  // android.view.TextureView$SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture0, int v, int v1) {
            }

            @Override  // android.view.TextureView$SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture0) {
            }

            @Override  // android.view.TextureView$SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture0, int v, int v1) {
                this.gkq.gko.s(v, v1);
            }

            @Override  // android.view.TextureView$SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture0) {
            }
        }

    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, int v1) {
    }

    static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayActivity videoPlayActivity0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.VideoPlayContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayActivity videoPlayActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayer videoPlayer0) {
        videoPlayer0.start();
        this.gkk.setImageResource(drawable.playback_ic_stop);
        this.gkl.setDuration(videoPlayer0.getDuration());
        this.gkl.setCurrent(0);
        this.gkl.setOnSeekListener(new SeekBar.OnSeekBarChangeListener(videoPlayer0) {
            final VideoPlayActivity gkq;
            final VideoPlayer gkr;

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar0) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar0) {
            }
        });
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayActivity videoPlayActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayer videoPlayer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayer videoPlayer0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SurfaceTexture surfaceTexture0, int v, int v1) {
        this.gko.Wwwwwwww(this.gkm);
        this.gko.s(v, v1);
        this.gko.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(surfaceTexture0);
        this.gko.prepare();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayActivity videoPlayActivity0) {
        videoPlayActivity0.cancelTimer();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayActivity videoPlayActivity0, SurfaceTexture surfaceTexture0, int v, int v1) {
        videoPlayActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(surfaceTexture0, v, v1);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayer videoPlayer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayer videoPlayer0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayer videoPlayer0, int v, int v1) {
        PlaybackUtils.LOGD(("video width=" + v + " height=" + v1));
        if(v1 == 0x220) {
            v1 = 540;
        }
        if(v1 == 0x440) {
            v1 = 1080;
        }
        if(v != 16 && v1 != 9) {
            this.ae(v, v1);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayer videoPlayer0, PlayState playState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayer videoPlayer0, boolean z, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayActivity videoPlayActivity0, boolean z) {
    }

    private void ae(int v, int v1) {
    }

    private void bBb() {
    }

    private void bBc() {
    }

    private void bCd() {
    }

    private void bCe() {
    }

    private void bc(android.view.View view0) {
    }

    private void cancelTimer() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaActivity
    public int getLayoutId() {
    }

    private ConstraintSet kn(boolean z) {
    }

    public static void lambda$5xQs_beZg4tFX6T0A5pEg8SlMpo(VideoPlayActivity videoPlayActivity0, VideoPlayer videoPlayer0, int v, int v1) {
    }

    public static void lambda$A2R6L2CS9il5fnacpps0khwcN3s(VideoPlayActivity videoPlayActivity0, VideoPlayer videoPlayer0) {
    }

    public static boolean lambda$LEKmFzFDTAzDWfzsDaLFMpds6a4(VideoPlayActivity videoPlayActivity0, MenuItem menuItem0) {
    }

    public static void lambda$MCKDq7LeFXHFRIgmYp58KFC99g0(VideoPlayActivity videoPlayActivity0, VideoPlayer videoPlayer0, boolean z, int v) {
        videoPlayActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoPlayer0, z, v);
    }

    public static void lambda$VrRlSp9MujvGBb_bpKrMTVXAqVg(VideoPlayActivity videoPlayActivity0, VideoPlayer videoPlayer0) {
        videoPlayActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoPlayer0);
    }

    public static void lambda$cFpiQMULREdwSi9KhS37Nbt6vuQ(VideoPlayActivity videoPlayActivity0, Long long0) {
    }

    public static void lambda$d-XcO8ymRSHpOYzIVG7rXCMExZ0(VideoPlayActivity videoPlayActivity0, VideoPlayer videoPlayer0, int v) {
        videoPlayActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoPlayer0, v);
    }

    public static void lambda$eGmj_N9s7nzS6YNIySJu26UjuLg(Throwable throwable0) {
    }

    public static void lambda$h-EwzhmNZaLQ_dgOU6pOVFc3O4k(VideoPlayActivity videoPlayActivity0, VideoPlayer videoPlayer0, PlayState playState0) {
    }

    public static void lambda$lKtdDgIuCOcAchJRztOb-y4JqrY(VideoPlayActivity videoPlayActivity0, VideoPlayer videoPlayer0, int v) {
    }

    public static void lambda$lWN20XTAMtMHdPnJjNQA2TyG824(VideoPlayActivity videoPlayActivity0, Album album0) {
    }

    public static void lambda$mL-34DYVXI0ylD3HjAfNEwHkgyw(VideoPlayActivity videoPlayActivity0, android.view.View view0) {
        videoPlayActivity0.bc(view0);
    }

    public static void lambda$pM4u5Xm4fBs1d8lDcek93hUq8go(VideoPlayActivity videoPlayActivity0, VideoPlayer videoPlayer0) {
        videoPlayActivity0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoPlayer0);
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onBackPressed() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(this.isNeedStop) {
            return;
        }
        this.mRootView = (ConstraintLayout)this.findViewById(id.root);
        this.mToolbar = (Toolbar)this.findViewById(id.toolbar);
        this.gkj = (TextureView)this.findViewById(id.texture_view);
        this.gkk = (ImageView)this.findViewById(id.play_btn);
        this.gkl = (PlayerControlView)this.findViewById(id.player_control_view);
        this.ggW = (LoadingStateView)this.findViewById(id.loading_state_view);
        this.fGb = new ChangeBounds();
        this.fGb.setDuration(200L).setInterpolator(new FastOutSlowInInterpolator());
        this.Vm();
        Intent intent0 = this.getIntent();
        this.ghb = intent0.getIntExtra("extra_album_index", 0);
        this.ghc = intent0.getIntExtra("extra_media_index", 0);
        this.gkn = Injection.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getApplicationContext(), this);
        this.gkn.onStart();
        this.gkn.uJ(this.ghb);
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaActivity
    public void onDestroy() {
    }

    private static void q(Throwable throwable0) throws Exception {
    }
}

