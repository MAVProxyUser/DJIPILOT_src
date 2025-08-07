package com.dji.industry.pilot.flightbase.checklist.takeoff;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.dji.industry.pilot.R.id;
import com.dji.industry.pilot.playback.ThemedActivity;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TakeOffCheckPm430Activity extends ThemedActivity {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }

        public final Intent QQOOOO(Context context0) {
        }
    }

    private HashMap dwb;
    private MediaPlayer dxo;
    private final String dxp;
    public static final Companion dxq;

    static {
    }

    public static final MediaPlayer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TakeOffCheckPm430Activity takeOffCheckPm430Activity0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TakeOffCheckPm430Activity takeOffCheckPm430Activity0, MediaPlayer mediaPlayer0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TakeOffCheckPm430Activity takeOffCheckPm430Activity0, String s) {
    }

    public void asT() {
    }

    private final void gO(String s) {
        MediaPlayer mediaPlayer0 = ((VideoPlayView)this.nc(id.videoPlayView)).getMediaPlayer();
        if(mediaPlayer0 != null) {
            mediaPlayer0.release();
        }
        ((VideoPlayView)this.nc(id.videoPlayView)).setMediaPlayer(new MediaPlayer());
        AssetManager assetManager0 = this.getAssets();
        try {
            AssetFileDescriptor assetFileDescriptor0 = assetManager0.openFd(s);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(assetFileDescriptor0, "am.openFd(path)");
            ((VideoPlayView)this.nc(id.videoPlayView)).setDataSource(assetFileDescriptor0);
        }
        catch(IOException iOException0) {
            iOException0.printStackTrace();
        }
        ((VideoPlayView)this.nc(id.videoPlayView)).prepare();
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    public View nc(int v) {
        if(this.dwb == null) {
            this.dwb = new HashMap();
        }
        View view0 = (View)this.dwb.get(Integer.valueOf(v));
        if(view0 == null) {
            view0 = this.findViewById(v);
            this.dwb.put(Integer.valueOf(v), view0);
        }
        return view0;
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(this.isNeedStop) {
            return;
        }
        this.gO(this.dxp);
        ((VideoPlayView)this.nc(id.videoPlayView)).setCover(((RelativeLayout)this.nc(id.view_play_cover)));
        ((TextView)this.nc(id.view_play_cover_text)).setOnClickListener(new TakeOffCheckPm430Activity.onCreate.1(this));
        ((TextView)this.nc(id.takeOffCheckDone)).setOnClickListener(new TakeOffCheckPm430Activity.onCreate.2(this));
        ((ImageView)this.nc(id.take_off_tip_icon)).setOnClickListener(new TakeOffCheckPm430Activity.onCreate.3(this));
        ((CheckBox)this.nc(id.common_alert_checkbox)).setOnCheckedChangeListener(new TakeOffCheckPm430Activity.onCreate.4(this));
    }
}

