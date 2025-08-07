package com.dji.industry.pilot.flightbase.checklist.takeoff;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetFileDescriptor;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer.OnBufferingUpdateListener;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer.OnErrorListener;
import android.media.MediaPlayer.OnInfoListener;
import android.media.MediaPlayer.OnPreparedListener;
import android.media.MediaPlayer.OnSeekCompleteListener;
import android.media.MediaPlayer.OnVideoSizeChangedListener;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView.SurfaceTextureListener;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.MutableLiveData;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

public final class VideoPlayView extends FrameLayout implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener, TextureView.SurfaceTextureListener, LifecycleObserver {
    private final String TAG;
    private HashMap dwb;
    private View dxA;
    private MediaPlayer dxo;
    private TextureView dxx;
    private SurfaceTexture dxy;
    private final MutableLiveData dxz;
    private Surface surface;

    public VideoPlayView(Context context0) {
    }

    public VideoPlayView(Context context0, AttributeSet attributeSet0) {
    }

    public VideoPlayView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public final Activity Ooooooooo(Context context0) {
        if(context0 == null) {
            return null;
        }
        if((context0 instanceof Activity)) {
            return (Activity)context0;
        }
        return (context0 instanceof ContextWrapper) ? this.Ooooooooo(((ContextWrapper)context0).getBaseContext()) : null;
    }

    public void asT() {
        HashMap hashMap0 = this.dwb;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    public final Boolean atk() {
    }

    private final void atl() {
    }

    public final View getCover() {
    }

    public final MediaPlayer getMediaPlayer() {
    }

    public final PlayerState getPlayerState() {
    }

    public final MutableLiveData getPlayerStateLD() {
    }

    public final void hj() {
        this.log("attach() called");
        SurfaceTexture surfaceTexture0 = this.dxy;
        if(surfaceTexture0 != null) {
            Surface surface0 = this.surface;
            if(surface0 != null) {
                surface0.release();
            }
            this.surface = new Surface(surfaceTexture0);
            MediaPlayer mediaPlayer0 = this.dxo;
            if(mediaPlayer0 != null) {
                mediaPlayer0.setSurface(this.surface);
            }
        }
    }

    public final void log(String s) {
    }

    public View nc(int v) {
    }

    public final void onActivityDestroy() {
    }

    @Override  // android.media.MediaPlayer$OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer0, int v) {
        this.log("onBufferingUpdate , percent " + v);
    }

    @Override  // android.media.MediaPlayer$OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer0) {
    }

    @Override  // android.media.MediaPlayer$OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer0, int v, int v1) {
        this.log("onError:" + v + ",extra : " + v1);
        this.dxz.setValue(ERROR.dxe);
        return false;
    }

    @Override  // android.media.MediaPlayer$OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer0, int v, int v1) {
    }

    @Override  // android.media.MediaPlayer$OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer0) {
    }

    @Override  // android.media.MediaPlayer$OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer0) {
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture0, int v, int v1) {
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(surfaceTexture0, "surfaceTexture");
        this.log("onSurfaceTextureDestroyed() called with: surfaceTexture = " + surfaceTexture0);
        this.dxy = (SurfaceTexture)0;
        return true;
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture0, int v, int v1) {
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture0) {
    }

    @Override  // android.media.MediaPlayer$OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer0, int v, int v1) {
    }

    public final void pause() {
        try {
            MediaPlayer mediaPlayer0 = this.dxo;
            if(mediaPlayer0 != null) {
                mediaPlayer0.pause();
            }
            this.dxz.setValue(PAUSED.dxh);
        }
        catch(IllegalStateException illegalStateException0) {
            illegalStateException0.printStackTrace();
        }
    }

    public final void prepare() {
    }

    public final void release() {
    }

    public final void replay() {
    }

    public final void setCover(View view0) {
    }

    public final void setDataSource(AssetFileDescriptor assetFileDescriptor0) throws IOException, IllegalArgumentException, IllegalStateException {
    }

    public final void setMediaPlayer(MediaPlayer mediaPlayer0) {
        this.dxo = mediaPlayer0;
        MediaPlayer mediaPlayer1 = this.dxo;
        if(mediaPlayer1 != null) {
            mediaPlayer1.setOnPreparedListener(this);
        }
        MediaPlayer mediaPlayer2 = this.dxo;
        if(mediaPlayer2 != null) {
            mediaPlayer2.setScreenOnWhilePlaying(true);
        }
        MediaPlayer mediaPlayer3 = this.dxo;
        if(mediaPlayer3 != null) {
            mediaPlayer3.setOnPreparedListener(this);
        }
        MediaPlayer mediaPlayer4 = this.dxo;
        if(mediaPlayer4 != null) {
            mediaPlayer4.setOnCompletionListener(this);
        }
        MediaPlayer mediaPlayer5 = this.dxo;
        if(mediaPlayer5 != null) {
            mediaPlayer5.setOnBufferingUpdateListener(this);
        }
        MediaPlayer mediaPlayer6 = this.dxo;
        if(mediaPlayer6 != null) {
            mediaPlayer6.setOnSeekCompleteListener(this);
        }
        MediaPlayer mediaPlayer7 = this.dxo;
        if(mediaPlayer7 != null) {
            mediaPlayer7.setOnErrorListener(this);
        }
        MediaPlayer mediaPlayer8 = this.dxo;
        if(mediaPlayer8 != null) {
            mediaPlayer8.setOnInfoListener(this);
        }
        MediaPlayer mediaPlayer9 = this.dxo;
        if(mediaPlayer9 != null) {
            mediaPlayer9.setOnVideoSizeChangedListener(this);
        }
    }

    public final void start() {
    }

    public final void stop() {
        try {
            MediaPlayer mediaPlayer0 = this.dxo;
            if(mediaPlayer0 != null) {
                mediaPlayer0.stop();
            }
            this.dxz.setValue(STOPPED.dxl);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
    }
}

