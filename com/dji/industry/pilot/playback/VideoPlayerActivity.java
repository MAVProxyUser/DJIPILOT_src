package com.dji.industry.pilot.playback;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SurfaceHolder.Callback;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View.OnClickListener;
import android.view.View.OnKeyListener;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.MediaController.MediaPlayerControl;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import com.dji.industry.pandora.utils.StringUtil;
import com.dji.industry.pilot.playback.util.Measure;
import com.dji.industry.pilot.playback.util.player.DemoPlayer.Id3MetadataListener;
import com.dji.industry.pilot.playback.util.player.DemoPlayer.Listener;
import com.dji.industry.pilot.playback.util.player.DemoPlayer.RendererBuilder;
import com.dji.industry.pilot.playback.util.player.DemoPlayer;
import com.dji.industry.pilot.playback.util.player.ExtractorRendererBuilder;
import com.dji.industry.pilot.playback.util.player.HlsRendererBuilder;
import com.dji.industry.pilot.playback.view.VideoControllerView;
import com.google.android.exoplayer.AspectRatioFrameLayout;
import com.google.android.exoplayer.audio.AudioCapabilities;
import com.google.android.exoplayer.audio.AudioCapabilitiesReceiver;
import com.google.android.exoplayer.metadata.id3.GeobFrame;
import com.google.android.exoplayer.metadata.id3.Id3Frame;
import com.google.android.exoplayer.metadata.id3.PrivFrame;
import com.google.android.exoplayer.metadata.id3.TxxxFrame;
import com.google.android.exoplayer.util.Util;
import com.mikepenz.iconics.typeface.library.googlematerial.GoogleMaterial.Icon;
import io.reactivex.disposables.Disposable;
import java.net.CookieManager;
import java.util.List;
import java.util.Locale;

public class VideoPlayerActivity extends ThemedActivity implements SurfaceHolder.Callback, Id3MetadataListener, Listener, com.google.android.exoplayer.audio.AudioCapabilitiesReceiver.Listener {
    final class CustomMediaController extends VideoControllerView {
        private MediaController.MediaPlayerControl gcN;
        final VideoPlayerActivity gds;
        private VideoPlayerActivity gdt;

        CustomMediaController(VideoPlayerActivity videoPlayerActivity0, Context context0, VideoPlayerActivity videoPlayerActivity1) {
        }

        @Override  // com.dji.industry.pilot.playback.view.VideoControllerView
        public void byV() {
            this.gds.finish();
            super.byV();
        }

        public void destroy() {
        }

        @Override  // com.dji.industry.pilot.playback.view.VideoControllerView
        public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        }

        @Override  // com.dji.industry.pilot.playback.view.VideoControllerView
        public void hide() {
        }

        @Override  // com.dji.industry.pilot.playback.view.VideoControllerView
        public void setMediaPlayer(MediaController.MediaPlayerControl mediaController$MediaPlayerControl0) {
        }

        @Override  // com.dji.industry.pilot.playback.view.VideoControllerView
        public void show() {
        }

        @Override  // com.dji.industry.pilot.playback.view.VideoControllerView
        public void uM(int v) {
        }
    }

    private static final String TAG;
    private int contentType;
    private Uri contentUri;
    private boolean gcG;
    private static final String gdi;
    private static final String gdj;
    private static final CookieManager gdk;
    private boolean gdl;
    private long gdm;
    private DemoPlayer gdn;
    private CustomMediaController gdo;
    private AudioCapabilitiesReceiver gdp;
    private int gdq;
    private Disposable gdr;
    View mediController_anchor;
    View shutterView;
    SurfaceView surfaceView;
    Toolbar toolbar;
    AspectRatioFrameLayout videoFrame;

    static {
    }

    private void EC() {
        this.setSupportActionBar(this.toolbar);
        this.toolbar.setBackgroundColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.getApplicationContext(), 0x7F060355));  // color:transparent_black
        this.toolbar.setNavigationIcon(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Icon.gmd_arrow_back));
        this.toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            final VideoPlayerActivity gds;

            {
                VideoPlayerActivity.this = videoPlayerActivity0;
                super();
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        });
        this.getSupportActionBar().setDisplayShowTitleEnabled(false);
        this.getWindow().getDecorView().setSystemUiVisibility(0xF04);
        this.toolbar.animate().translationY(((float)(-this.toolbar.getHeight()))).setInterpolator(new AccelerateInterpolator()).setDuration(0L).start();
        this.mediController_anchor.setPadding(0, 0, 0, Measure.Zzzzzzzzz(this));
        this.gdo.setBackgroundColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.getApplicationContext(), 0x7F060355));  // color:transparent_black
        this.bxW();
        this.bxV();
        this.kF("DJI Pilot");
        this.byR();
    }

    private boolean Wwww(Uri uri0) {
    }

    @Override  // com.dji.industry.pilot.playback.util.player.DemoPlayer$Listener
    public void Wwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v) {
    }

    static DemoPlayer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayerActivity videoPlayerActivity0) {
        return videoPlayerActivity0.gdn;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayerActivity videoPlayerActivity0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Uri uri0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayerActivity videoPlayerActivity0) {
    }

    static CustomMediaController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayerActivity videoPlayerActivity0) {
        return videoPlayerActivity0.gdo;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPlayerActivity videoPlayerActivity0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.playback.util.player.DemoPlayer$Id3MetadataListener
    public void bA(List list0) {
        for(Object object0: list0) {
            Id3Frame id3Frame0 = (Id3Frame)object0;
            if((id3Frame0 instanceof TxxxFrame)) {
                Log.i("PlayerActivity", String.format(Locale.US, "ID3 TimedMetadata %s: description=%s, value=%s", ((TxxxFrame)id3Frame0).id, ((TxxxFrame)id3Frame0).description, ((TxxxFrame)id3Frame0).value));
                continue;
            }
            if((id3Frame0 instanceof PrivFrame)) {
                Log.i("PlayerActivity", String.format(Locale.US, "ID3 TimedMetadata %s: owner=%s", ((PrivFrame)id3Frame0).id, ((PrivFrame)id3Frame0).owner));
                continue;
            }
            if((id3Frame0 instanceof GeobFrame)) {
                Log.i("PlayerActivity", String.format(Locale.US, "ID3 TimedMetadata %s: mimeType=%s, filename=%s, description=%s", ((GeobFrame)id3Frame0).id, ((GeobFrame)id3Frame0).mimeType, ((GeobFrame)id3Frame0).filename, ((GeobFrame)id3Frame0).description));
                continue;
            }
            Log.i("PlayerActivity", String.format(Locale.US, "ID3 TimedMetadata %s", id3Frame0.id));
        }
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void bxV() {
        if(Build.VERSION.SDK_INT >= 21) {
            this.getWindow().setNavigationBarColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.getApplicationContext(), 0x7F060355));  // color:transparent_black
        }
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    protected void bxW() {
        if(Build.VERSION.SDK_INT >= 21) {
            this.getWindow().setStatusBarColor(ContextCompat.Wwwwwwwwwwwwwwwww(this.getApplicationContext(), 0x7F060355));  // color:transparent_black
        }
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

    private void bya() {
    }

    private boolean bzx() {
    }

    private RendererBuilder bzy() {
        String s = Util.getUserAgent(this, "ExoPlayerDemo");
        switch(this.contentType) {
            case 2: {
                return new HlsRendererBuilder(this, s, this.contentUri.toString());
            }
            case 3: {
                return new ExtractorRendererBuilder(this, s, this.contentUri);
            }
            default: {
                throw new IllegalStateException("Unsupported type: " + this.contentType);
            }
        }
    }

    private void cs(Boolean boolean0) throws Exception {
        if(this.gdn != null && this.gdq == 3) {
            this.gdn.bCl().pause();
            this.gdn.bCl().start();
        }
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    private void kk(boolean z) {
    }

    public static void lambda$YVuZexv6JbqvdHHgFLDb8pG4sq4(VideoPlayerActivity videoPlayerActivity0, Boolean boolean0) {
    }

    @Override  // com.google.android.exoplayer.audio.AudioCapabilitiesReceiver$Listener
    public void onAudioCapabilitiesChanged(AudioCapabilities audioCapabilities0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    public void onClickVideoFrame() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {

        class com.dji.industry.pilot.playback.VideoPlayerActivity.1 implements View.OnKeyListener {
            final VideoPlayerActivity gds;

            com.dji.industry.pilot.playback.VideoPlayerActivity.1(VideoPlayerActivity videoPlayerActivity0) {
            }

            @Override  // android.view.View$OnKeyListener
            public boolean onKey(View view0, int v, KeyEvent keyEvent0) {
            }
        }

    }

    @Override  // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.playback.util.player.DemoPlayer$Listener
    public void onError(Exception exception0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onNewIntent(Intent intent0) {
    }

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
        if(menuItem0.getItemId() != 0x7F0A0075) {  // id:action_share
            return super.onOptionsItemSelected(menuItem0);
        }
        Intent intent0 = new Intent("android.intent.action.SEND");
        intent0.setType(StringUtil.ec(this.getIntent().getData().toString()));
        intent0.putExtra("android.intent.extra.STREAM", this.getIntent().getData());
        this.startActivity(Intent.createChooser(intent0, "Send to"));
        return true;
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onPause() {
        super.onPause();
        if(this.isNeedStop) {
            return;
        }
        this.byP();
        this.shutterView.setVisibility(0);
        if(this.gdr != null && !this.gdr.isDisposed()) {
            this.gdr.dispose();
        }
    }

    @Override  // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu0) {
        return super.onPrepareOptionsMenu(menu0);
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        if(arr_v.length > 0 && arr_v[0] == 0) {
            this.kk(true);
            return;
        }
        Toast.makeText(this.getApplicationContext(), 0x7F111DD9, 1).show();  // string:storage_permission_denied "Storage access permission denied.\nCannot read 
                                                                             // your image files."
        this.finish();
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onRestartFlight() {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onResume() {
    }

    @Override  // com.dji.industry.pilot.playback.util.player.DemoPlayer$Listener
    public void onVideoSizeChanged(int v, int v1, int v2, float f) {
        this.shutterView.setVisibility(8);
        this.videoFrame.setAspectRatio((v1 == 0 ? 1.0f : ((float)v) * f / ((float)v1)));
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder0, int v, int v1, int v2) {
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder0) {
        DemoPlayer demoPlayer0 = this.gdn;
        if(demoPlayer0 != null) {
            demoPlayer0.setSurface(surfaceHolder0.getSurface());
        }
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder0) {
    }
}

