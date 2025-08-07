package dji.ui.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import dji.ui.base.BaseFrameLayout;
import dji.ui.model.base.BaseWidgetAppearances;
import java.util.List;

public class DULSeekBar extends BaseFrameLayout implements View.OnTouchListener {
    public interface OnSeekBarChangeListener {
        void Kkkkkkkk(int arg1, boolean arg2);

        void Ua(int arg1);

        void Ub(int arg1);
    }

    private static final String TAG;
    private int ckc;
    private BaseWidgetAppearances msQ;
    private ImageView muS;
    private ImageView muT;
    private TextView muU;
    private List muV;
    private int muW;
    private int muX;
    private float muY;
    private float muZ;
    private float mva;
    private float mvb;
    private ImageView mvc;
    private ImageView mvd;
    private boolean mve;

    public DULSeekBar(Context context0) {
        this(context0, null, 0);
    }

    public DULSeekBar(Context context0, AttributeSet attributeSet0) {
    }

    public DULSeekBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Kkkkkk(int v, boolean z) {
    }

    private void Kkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    private void Kkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    private boolean Kkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(float f, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(float f, boolean z) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, boolean z1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSeekBarChangeListener dULSeekBar$OnSeekBarChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSeekBarChangeListener dULSeekBar$OnSeekBarChangeListener0) {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public boolean dXU() {
    }

    public void dYs() {
    }

    private void dYt() {
        if(this.muV != null) {
            for(int v = 0; v < this.muV.size(); ++v) {
                ((OnSeekBarChangeListener)this.muV.get(v)).Ub(this.muW);
            }
        }
    }

    private float getIncreasement() {
    }

    public int getMax() {
    }

    public int getProgress() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    public void ij(boolean z) {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
    }

    public void setMax(int v) {
    }

    public void setProgress(int v) {
        synchronized(this) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, true, false);
        }
    }

    public void setProgress(int v, boolean z) {
    }

    private void setSeekbarTextPostion(float f) {
    }

    private void setSeekbarThumbPostion(float f) {
    }

    public void setText(String s) {
    }
}

