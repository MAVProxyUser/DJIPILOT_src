package com.dji.industry.pilot.playback.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.MediaController.MediaPlayerControl;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;
import android.widget.TextView;
import com.dji.industry.pilot.playback.util.ThemeHelper;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.iconics.typeface.library.googlematerial.GoogleMaterial.Icon;
import com.mikepenz.iconics.view.IconicsImageView;
import java.lang.ref.WeakReference;

public class VideoControllerView extends FrameLayout {
    public interface MediaPlayerControl {
        void bCG();

        boolean canPause();

        boolean canSeekBackward();

        boolean canSeekForward();

        int getBufferPercentage();

        int getCurrentPosition();

        int getDuration();

        boolean isFullScreen();

        boolean isPlaying();

        void pause();

        void seekTo(int arg1);

        void start();
    }

    static class MessageHandler extends Handler {
        private final WeakReference YL;

        MessageHandler(VideoControllerView videoControllerView0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static final String TAG;
    private boolean Xc;
    private boolean cng;
    private ThemeHelper gde;
    private MediaController.MediaPlayerControl gmV;
    private ViewGroup gmW;
    private View gmX;
    private SeekBar gmY;
    private TextView gmZ;
    private TextView gna;
    private static final int gnb;
    private static final int gnc;
    private static final int gnd;
    private boolean gne;
    private boolean gnf;
    private boolean gng;
    private View.OnClickListener gnh;
    private View.OnClickListener gni;
    private StringBuilder gnj;
    private IconicsImageView gnk;
    private IconicsImageView gnl;
    private IconicsImageView gnm;
    private IconicsImageView gnn;
    private IconicsImageView gno;
    private View.OnClickListener gnp;
    private SeekBar.OnSeekBarChangeListener gnq;
    private View.OnClickListener gnr;
    private View.OnClickListener gns;
    private Context mContext;
    private Handler mHandler;

    public VideoControllerView(Context context0) {
    }

    public VideoControllerView(Context context0, AttributeSet attributeSet0) {
    }

    private VideoControllerView(Context context0, boolean z) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoControllerView videoControllerView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoControllerView videoControllerView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoControllerView videoControllerView0) {
    }

    static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoControllerView videoControllerView0) {
    }

    static MediaController.MediaPlayerControl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoControllerView videoControllerView0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoControllerView videoControllerView0) {
        return videoControllerView0.mHandler;
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoControllerView videoControllerView0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoControllerView videoControllerView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoControllerView videoControllerView0, boolean z) {
    }

    protected View bCA() {
    }

    private void bCB() {
    }

    private int bCC() {
    }

    public void bCD() {
        if(this.gmX != null) {
            IconicsImageView iconicsImageView0 = this.gnk;
            if(iconicsImageView0 != null) {
                MediaController.MediaPlayerControl mediaController$MediaPlayerControl0 = this.gmV;
                if(mediaController$MediaPlayerControl0 != null) {
                    iconicsImageView0.setIcon((mediaController$MediaPlayerControl0.isPlaying() ? new IconicsDrawable(this.getContext(), Icon.gmd_pause) : new IconicsDrawable(this.getContext(), Icon.gmd_play_arrow)));
                }
            }
        }
    }

    private void bCE() {
    }

    private void bCF() {
    }

    private void bD(View view0) {
        this.gnk = (IconicsImageView)view0.findViewById(0x7F0A09E4);  // id:pause
        IconicsImageView iconicsImageView0 = this.gnk;
        if(iconicsImageView0 != null) {
            iconicsImageView0.requestFocus();
            this.gnk.setOnClickListener(this.gnp);
        }
        this.gnl = (IconicsImageView)view0.findViewById(0x7F0A03BC);  // id:ffwd
        IconicsImageView iconicsImageView1 = this.gnl;
        int v = 0;
        if(iconicsImageView1 != null) {
            iconicsImageView1.setOnClickListener(this.gns);
            if(!this.gnf) {
                this.gnl.setVisibility((this.gne ? 0 : 8));
            }
        }
        this.gnm = (IconicsImageView)view0.findViewById(0x7F0A0B7B);  // id:rew
        IconicsImageView iconicsImageView2 = this.gnm;
        if(iconicsImageView2 != null) {
            iconicsImageView2.setOnClickListener(this.gnr);
            if(!this.gnf) {
                IconicsImageView iconicsImageView3 = this.gnm;
                if(!this.gne) {
                    v = 8;
                }
                iconicsImageView3.setVisibility(v);
            }
        }
        this.gnn = (IconicsImageView)view0.findViewById(0x7F0A08F1);  // id:next
        IconicsImageView iconicsImageView4 = this.gnn;
        if(iconicsImageView4 != null && !this.gnf && !this.gng) {
            iconicsImageView4.setVisibility(8);
        }
        this.gno = (IconicsImageView)view0.findViewById(0x7F0A0AAB);  // id:prev
        IconicsImageView iconicsImageView5 = this.gno;
        if(iconicsImageView5 != null && !this.gnf && !this.gng) {
            iconicsImageView5.setVisibility(8);
        }
        this.gmY = (SeekBar)view0.findViewById(0x7F0A0842);  // id:mediacontroller_progress
        SeekBar seekBar0 = this.gmY;
        if(seekBar0 != null) {
            seekBar0.setOnSeekBarChangeListener(this.gnq);
            this.gmY.setMax(1000);
            this.gde.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gmY);
        }
        this.gmZ = (TextView)view0.findViewById(0x7F0A0F78);  // id:time
        this.gna = (TextView)view0.findViewById(0x7F0A0F79);  // id:time_current
        this.gnj = new StringBuilder();
        this.bCF();
    }

    protected void byV() {
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
    }

    protected int getSeekUnit() {
    }

    public void hide() {
    }

    public boolean isShowing() {
        return this.cng;
    }

    public void onDestroy() {
    }

    @Override  // android.view.View
    public void onFinishInflate() {
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent0) {
    }

    public void setAnchorView(ViewGroup viewGroup0) {
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
    }

    public void setMediaPlayer(MediaController.MediaPlayerControl mediaController$MediaPlayerControl0) {
    }

    public void setPrevNextListeners(View.OnClickListener view$OnClickListener0, View.OnClickListener view$OnClickListener1) {
        this.gnh = view$OnClickListener0;
        this.gni = view$OnClickListener1;
        this.gng = true;
        if(this.gmX != null) {
            this.bCF();
            IconicsImageView iconicsImageView0 = this.gnn;
            if(iconicsImageView0 != null && !this.gnf) {
                iconicsImageView0.setVisibility(0);
            }
            IconicsImageView iconicsImageView1 = this.gno;
            if(iconicsImageView1 != null && !this.gnf) {
                iconicsImageView1.setVisibility(0);
            }
        }
    }

    public void show() {
    }

    public void show(int v) {
    }

    protected void uM(int v) {
    }

    private String vD(int v) {
    }

    class com.dji.industry.pilot.playback.view.VideoControllerView.1 implements View.OnClickListener {
        final VideoControllerView gnt;

        com.dji.industry.pilot.playback.view.VideoControllerView.1(VideoControllerView videoControllerView0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }
    }


    class com.dji.industry.pilot.playback.view.VideoControllerView.2 implements SeekBar.OnSeekBarChangeListener {
        final VideoControllerView gnt;

        com.dji.industry.pilot.playback.view.VideoControllerView.2() {
            VideoControllerView.this = videoControllerView0;
            super();
        }

        @Override  // android.widget.SeekBar$OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
        }

        @Override  // android.widget.SeekBar$OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar0) {
        }

        @Override  // android.widget.SeekBar$OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar0) {
            if(VideoControllerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoControllerView.this) == null) {
                return;
            }
            VideoControllerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoControllerView.this, false);
            long v = ((long)VideoControllerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoControllerView.this).getDuration()) * ((long)seekBar0.getProgress()) / 1000L;
            VideoControllerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoControllerView.this);
            VideoControllerView.this.bCD();
            VideoControllerView.this.show(5000);
            VideoControllerView.this.uM(((int)v));
            VideoControllerView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoControllerView.this).sendEmptyMessage(2);
        }
    }


    class com.dji.industry.pilot.playback.view.VideoControllerView.3 implements View.OnClickListener {
        final VideoControllerView gnt;

        com.dji.industry.pilot.playback.view.VideoControllerView.3(VideoControllerView videoControllerView0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }
    }


    class com.dji.industry.pilot.playback.view.VideoControllerView.4 implements View.OnClickListener {
        final VideoControllerView gnt;

        com.dji.industry.pilot.playback.view.VideoControllerView.4(VideoControllerView videoControllerView0) {
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
        }
    }

}

