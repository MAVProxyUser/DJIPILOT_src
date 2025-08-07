package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.layout.DividerRelativeLayout;
import io.reactivex.Observable;

public class AdjustableSeekbarCell extends DividerRelativeLayout {
    protected int accuracy;
    TextView cellTitle;
    protected float curValue;
    SeekbarEditorView editorView;
    protected float fUv;
    protected float fUw;
    protected boolean fVt;
    protected String fVu;
    protected float fVv;
    protected String title;

    public AdjustableSeekbarCell(Context context0) {
    }

    public AdjustableSeekbarCell(Context context0, AttributeSet attributeSet0) {
    }

    public AdjustableSeekbarCell(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, int v) {
        this.editorView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, f2, v, true);
    }

    public float getCurValue() {
        return this.curValue;
    }

    public float getMaxValue() {
    }

    public float getMinValue() {
    }

    public Observable getValueObservable() {
        return this.editorView.getValueObservable();
    }

    public void setEditable(boolean z) {
    }

    public void setShowSeekbar(boolean z) {
    }

    public void setTitle(String s) {
    }

    public void setValue(float f) {
    }
}

