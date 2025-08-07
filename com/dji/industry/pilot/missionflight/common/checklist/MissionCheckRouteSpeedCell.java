package com.dji.industry.pilot.missionflight.common.checklist;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;
import com.dji.industry.pilot.missionflight.waypoint.widget.LongClickButton;

public class MissionCheckRouteSpeedCell extends DividerLinearLayout {
    public interface OnValueChangedListener {
        void onValueChange(float arg1, boolean arg2);
    }

    private int cpL;
    private int djg;
    private boolean dtA;
    private int eBI;
    private OnValueChangedListener fvV;
    private final int fvW;
    LongClickButton mDecreaseBtn;
    LongClickButton mIncreaseBtn;
    SeekBar mSeekBar;
    TextView mSpeedValue;

    public MissionCheckRouteSpeedCell(Context context0) {
    }

    public MissionCheckRouteSpeedCell(Context context0, AttributeSet attributeSet0) {
    }

    public MissionCheckRouteSpeedCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    static OnValueChangedListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionCheckRouteSpeedCell missionCheckRouteSpeedCell0) {
        return missionCheckRouteSpeedCell0.fvV;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionCheckRouteSpeedCell missionCheckRouteSpeedCell0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionCheckRouteSpeedCell missionCheckRouteSpeedCell0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionCheckRouteSpeedCell missionCheckRouteSpeedCell0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionCheckRouteSpeedCell missionCheckRouteSpeedCell0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionCheckRouteSpeedCell missionCheckRouteSpeedCell0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LongClickButton longClickButton0) {
    }

    private void bks() {
    }

    private void bkt() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mDecreaseBtn);
    }

    private void bku() {
    }

    private void initialize() {

        class com.dji.industry.pilot.missionflight.common.checklist.MissionCheckRouteSpeedCell.1 implements SeekBar.OnSeekBarChangeListener {
            final MissionCheckRouteSpeedCell fvX;

            com.dji.industry.pilot.missionflight.common.checklist.MissionCheckRouteSpeedCell.1(MissionCheckRouteSpeedCell missionCheckRouteSpeedCell0) {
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

    public static void lambda$LCHr54efpLrvWr6nP5wM8x2uk70(MissionCheckRouteSpeedCell missionCheckRouteSpeedCell0) {
    }

    public static void lambda$fcrkryXNxRpkQwBlNYn7mbjedq8(MissionCheckRouteSpeedCell missionCheckRouteSpeedCell0) {
    }

    void onDecreaseBtnClick() {
    }

    void onIncreaseBtnClick() {
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
    }

    public void setMaxValue(int v) {
    }

    public void setMinValue(int v) {
    }

    public void setProgress(int v) {
    }

    public void setValueChangedListener(OnValueChangedListener missionCheckRouteSpeedCell$OnValueChangedListener0) {
    }
}

