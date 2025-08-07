package com.dji.industry.pilot.playback.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

public class PlayerControlView extends ConstraintLayout {
    private TextView gla;
    private TextView glb;
    private int glc;
    private boolean gld;
    private SeekBar.OnSeekBarChangeListener gle;
    private int mDuration;
    private SeekBar mSeekBar;

    public PlayerControlView(Context context0) {
    }

    public PlayerControlView(Context context0, AttributeSet attributeSet0) {
    }

    public PlayerControlView(Context context0, AttributeSet attributeSet0, int v) {

        class com.dji.industry.pilot.playback.ui.widget.PlayerControlView.1 implements SeekBar.OnSeekBarChangeListener {
            final PlayerControlView glf;

            com.dji.industry.pilot.playback.ui.widget.PlayerControlView.1(PlayerControlView playerControlView0) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar0) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar0) {
            }
        }

    }

    static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayerControlView playerControlView0) {
        return playerControlView0.gla;
    }

    static SeekBar.OnSeekBarChangeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayerControlView playerControlView0) {
        return playerControlView0.gle;
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayerControlView playerControlView0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayerControlView playerControlView0, boolean z) {
        playerControlView0.gld = z;
        return z;
    }

    public void setCachedPosition(int v) {
    }

    public void setCurrent(int v) {
        this.glc = v;
        if(!this.gld) {
            this.mSeekBar.setProgress(v);
            this.gla.setText(this.vD(v));
        }
    }

    public void setDuration(int v) {
    }

    public void setOnSeekListener(SeekBar.OnSeekBarChangeListener seekBar$OnSeekBarChangeListener0) {
    }

    private String vD(int v) {
        int v1 = v / 1000 % 60;
        int v2 = v / 1000 / 60 % 60;
        int v3 = v / 1000 / 3600;
        return v3 <= 0 ? String.format("%02d:%02d", v2, v1) : String.format("%d:%02d:%02d", v3, v2, v1);
    }
}

