package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;
import com.dji.industry.pandora.R.styleable;
import com.dji.industry.pandora.uikit.layout.DividerConstraintLayout;

public class BatteryWarningSeekBar extends DividerConstraintLayout implements SeekBar.OnSeekBarChangeListener {
    public interface OnSeekBarChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryWarningSeekBar arg1, int arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryWarningSeekBar arg1, int arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryWarningSeekBar arg1, int arg2, boolean arg3);
    }

    private static final String FORMAT;
    protected TextView cpF;
    protected TextView cpG;
    protected TextView cpH;
    protected TextView cpI;
    protected Drawable cpO;
    protected Drawable cpP;
    private int dPb;
    private OnSeekBarChangeListener dPc;
    protected SeekBar mSeekBar;
    protected TextView mTitle;
    private int wb;

    public BatteryWarningSeekBar(Context context0) {
        this(context0, null);
    }

    public BatteryWarningSeekBar(Context context0, AttributeSet attributeSet0) {
    }

    public BatteryWarningSeekBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Ccccccc(int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
        LayoutInflater.from(context0).inflate(0x7F0D009F, this, true);  // layout:cell_seekbar_layout
        TypedArray typedArray0 = this.getContext().getTheme().obtainStyledAttributes(attributeSet0, styleable.SeekBarCell, v, 0);
        this.mSeekBar = (SeekBar)this.findViewById(0x7F0A0C47);  // id:seekBar
        this.mTitle = (TextView)this.findViewById(0x7F0A0F84);  // id:title
        this.cpF = (TextView)this.findViewById(0x7F0A0EE3);  // id:summary_left
        this.cpG = (TextView)this.findViewById(0x7F0A0EE4);  // id:summary_right
        this.cpH = (TextView)this.findViewById(0x7F0A067A);  // id:left_progress
        this.cpI = (TextView)this.findViewById(0x7F0A0B85);  // id:right_progress
        if(typedArray0.hasValue(9)) {
            this.mTitle.setText(typedArray0.getString(9));
        }
        else {
            this.mTitle.setVisibility(8);
        }
        if(typedArray0.hasValue(6)) {
            this.cpF.setText(typedArray0.getString(6));
        }
        if(typedArray0.hasValue(7)) {
            this.cpF.setTextSize(0, typedArray0.getDimension(7, this.getResources().getDimension(0x7F0703A1)));  // dimen:dic_text_size_18sp
        }
        if(typedArray0.hasValue(8)) {
            this.cpG.setText(typedArray0.getString(8));
        }
        typedArray0.recycle();
        this.mSeekBar.setOnSeekBarChangeListener(this);
        this.mSeekBar.setOnTouchListener(new View.OnTouchListener() {
            final BatteryWarningSeekBar dPd;

            {
                BatteryWarningSeekBar.this = batteryWarningSeekBar0;
                super();
            }

            @Override  // android.view.View$OnTouchListener
            public boolean onTouch(View view0, MotionEvent motionEvent0) {
            }
        });
        this.cpO = context0.getResources().getDrawable(0x7F0807DB);  // drawable:seekbar_thumb_white_big
        this.cpP = context0.getResources().getDrawable(0x7F0807DE);  // drawable:seekbar_thumb_white_pressed
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, Drawable drawable1, Drawable drawable2) {
    }

    public void Xxx(int v, int v1) {
        ((LayoutParams)this.mSeekBar.getLayoutParams()).width = v;
        ((LayoutParams)this.cpF.getLayoutParams()).width = v1;
        this.requestLayout();
    }

    public int getProgress() {
        return this.mSeekBar.getProgress();
    }

    @Override  // android.widget.SeekBar$OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
        this.setRightValue(v);
        OnSeekBarChangeListener batteryWarningSeekBar$OnSeekBarChangeListener0 = this.dPc;
        if(batteryWarningSeekBar$OnSeekBarChangeListener0 != null) {
            batteryWarningSeekBar$OnSeekBarChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.getProgress(), z);
        }
    }

    @Override  // android.widget.SeekBar$OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar0) {
        OnSeekBarChangeListener batteryWarningSeekBar$OnSeekBarChangeListener0 = this.dPc;
        if(batteryWarningSeekBar$OnSeekBarChangeListener0 != null) {
            batteryWarningSeekBar$OnSeekBarChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.getProgress());
        }
    }

    @Override  // android.widget.SeekBar$OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar0) {
        OnSeekBarChangeListener batteryWarningSeekBar$OnSeekBarChangeListener0 = this.dPc;
        if(batteryWarningSeekBar$OnSeekBarChangeListener0 != null) {
            batteryWarningSeekBar$OnSeekBarChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.getProgress());
        }
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public void setMax(int v) {
    }

    public void setOnSeekBarChangeListener(OnSeekBarChangeListener batteryWarningSeekBar$OnSeekBarChangeListener0) {
    }

    public void setProgress(int v) {
    }

    private void setRightValue(int v) {
        int v1 = this.wb;
        if(v + v1 < 0) {
            v = -v1;
        }
        this.cpI.setText("" + (v + this.wb) + "%");
    }
}

