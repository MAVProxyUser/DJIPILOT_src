package com.dji.industry.pandora.uikit.widget.cell;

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
import com.dji.industry.pandora.R.drawable;
import com.dji.industry.pandora.R.id;
import com.dji.industry.pandora.R.layout;
import com.dji.industry.pandora.R.styleable;
import com.dji.industry.pandora.uikit.layout.DividerConstraintLayout;

public class SeekBarCell extends DividerConstraintLayout implements SeekBar.OnSeekBarChangeListener {
    public interface OnSeekBarChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell arg1, int arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell arg1, int arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell arg1, int arg2, boolean arg3);
    }

    private static final String cpD;
    private static final String cpE;
    protected TextView cpF;
    protected TextView cpG;
    protected TextView cpH;
    protected TextView cpI;
    protected TextView cpJ;
    private boolean cpK;
    private int cpL;
    private String cpM;
    private OnSeekBarChangeListener cpN;
    private Drawable cpO;
    private Drawable cpP;
    private float cpQ;
    private float cpR;
    protected SeekBar mSeekBar;
    protected TextView mTitle;

    public SeekBarCell(Context context0) {
    }

    public SeekBarCell(Context context0, AttributeSet attributeSet0) {
    }

    public SeekBarCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, float f) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0) {
        return seekBarCell0.cpQ;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
        LayoutInflater.from(context0).inflate(layout.cell_seekbar_layout, this, true);
        TypedArray typedArray0 = this.getContext().getTheme().obtainStyledAttributes(attributeSet0, styleable.SeekBarCell, v, 0);
        this.mSeekBar = (SeekBar)this.findViewById(id.seekBar);
        this.mTitle = (TextView)this.findViewById(id.title);
        this.cpF = (TextView)this.findViewById(id.summary_left);
        this.cpG = (TextView)this.findViewById(id.summary_right);
        this.cpH = (TextView)this.findViewById(id.left_progress);
        this.cpI = (TextView)this.findViewById(id.right_progress);
        this.cpJ = (TextView)this.findViewById(id.desc);
        if(typedArray0.hasValue(styleable.SeekBarCell_title)) {
            this.mTitle.setText(typedArray0.getString(styleable.SeekBarCell_title));
        }
        else {
            this.mTitle.setVisibility(8);
        }
        if(typedArray0.hasValue(styleable.SeekBarCell_summaryLeft)) {
            this.cpF.setText(typedArray0.getString(styleable.SeekBarCell_summaryLeft));
        }
        if(typedArray0.hasValue(styleable.SeekBarCell_minValue)) {
            this.cpL = typedArray0.getInt(styleable.SeekBarCell_minValue, 0);
        }
        if(typedArray0.hasValue(styleable.SeekBarCell_maxValue)) {
            int v1 = typedArray0.getInt(styleable.SeekBarCell_maxValue, 100) - this.cpL;
            if(v1 > 0) {
                this.mSeekBar.setMax(v1);
                goto label_23;
            }
            throw new IllegalArgumentException("Max value must greater than min value.");
        }
    label_23:
        if(typedArray0.hasValue(styleable.SeekBarCell_summaryRight)) {
            this.cpG.setText(typedArray0.getString(styleable.SeekBarCell_summaryRight));
        }
        if(typedArray0.hasValue(styleable.SeekBarCell_desc)) {
            this.cpJ.setText(typedArray0.getString(styleable.SeekBarCell_desc));
            this.cpJ.setVisibility(0);
        }
        if(typedArray0.hasValue(styleable.SeekBarCell_percentageFormat)) {
            this.cpM = typedArray0.getBoolean(styleable.SeekBarCell_percentageFormat, true) ? "%d%%" : "%d";
        }
        int v2 = typedArray0.getInt(styleable.SeekBarCell_progress, 0);
        this.mSeekBar.setProgress(v2 - this.cpL);
        this.cpK = typedArray0.getBoolean(styleable.SeekBarCell_isDual, false);
        this.setProgressTips(v2);
        typedArray0.recycle();
        this.mSeekBar.setOnSeekBarChangeListener(this);
        this.mSeekBar.setOnTouchListener(new View.OnTouchListener() {
            final SeekBarCell cpS;

            @Override  // android.view.View$OnTouchListener
            public boolean onTouch(View view0, MotionEvent motionEvent0) {
                switch(motionEvent0.getAction()) {
                    case 0: {
                        float f = motionEvent0.getX();
                        SeekBarCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cpS, f);
                        float f1 = motionEvent0.getY();
                        SeekBarCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cpS, f1);
                        return false;
                    }
                    case 2: {
                        break;
                    }
                    case 1: 
                    case 3: {
                        SeekBarCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cpS, -1.0f);
                        SeekBarCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cpS, -1.0f);
                        return false;
                    }
                    default: {
                        return false;
                    }
                }
                if((Math.abs(motionEvent0.getX() - SeekBarCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cpS)) - Math.abs(motionEvent0.getY() - SeekBarCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cpS)) > 0.0f)) {
                    view0.getParent().requestDisallowInterceptTouchEvent(true);
                    return false;
                }
                return false;
            }
        });
        this.cpO = context0.getResources().getDrawable(drawable.seekbar_thumb_white_big);
        this.cpP = context0.getResources().getDrawable(drawable.seekbar_thumb_white_pressed);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, Drawable drawable1, Drawable drawable2) {
        if(drawable0 != null) {
            this.mSeekBar.setProgressDrawable(drawable0);
        }
        if(drawable1 != null) {
            this.cpO = drawable1;
        }
        if(drawable2 != null) {
            this.cpP = drawable2;
        }
    }

    public void Xxx(int v, int v1) {
    }

    public void dl(String s) {
    }

    public int getProgress() {
        return this.mSeekBar.getProgress() + this.cpL;
    }

    @Override  // android.widget.SeekBar$OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
    }

    @Override  // android.widget.SeekBar$OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar0) {
    }

    @Override  // android.widget.SeekBar$OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar0) {
        OnSeekBarChangeListener seekBarCell$OnSeekBarChangeListener0 = this.cpN;
        if(seekBarCell$OnSeekBarChangeListener0 != null) {
            seekBarCell$OnSeekBarChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.getProgress());
        }
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        return true;
    }

    public void setMax(int v) {
    }

    public void setOnSeekBarChangeListener(OnSeekBarChangeListener seekBarCell$OnSeekBarChangeListener0) {
        this.cpN = seekBarCell$OnSeekBarChangeListener0;
    }

    public void setProgress(int v) {
    }

    private void setProgressTips(int v) {
    }

    public void setSummaryLeft(String s) {
    }

    public void setSummaryRight(String s) {
    }
}

