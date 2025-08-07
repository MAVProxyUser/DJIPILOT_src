package dji.ui.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.ImageView;
import dji.ui.R.color;
import dji.ui.base.BaseFrameLayout;
import dji.ui.model.base.BaseWidgetAppearances;

public class DULSwitchButton extends BaseFrameLayout implements View.OnTouchListener {
    public interface OnCheckedChangeListener {
        void wh(boolean arg1);
    }

    private static final int egv;
    private boolean iwy;
    private BaseWidgetAppearances msQ;
    private int muW;
    private static final int mvG;
    private ImageView mvH;
    private OnCheckedChangeListener mvI;
    private ImageView mvJ;
    private float mvK;
    private int mvL;
    private int mvM;
    private float mvN;
    private float mvO;
    private Paint mvP;
    private Paint mvQ;
    private Paint mvR;
    private int stepSize;

    public DULSwitchButton(Context context0) {
    }

    public DULSwitchButton(Context context0, AttributeSet attributeSet0) {
    }

    public DULSwitchButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    private void Kkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ImageView imageView0) {
        int v = context0.getResources().getColor(color.green);
        int v1 = context0.getResources().getColor(color.gray);
        int v2 = context0.getResources().getColor(color.white);
        this.mvP = new Paint(1);
        this.mvP.setColor(v);
        this.mvP.setStyle(Paint.Style.STROKE);
        this.mvP.setStrokeCap(Paint.Cap.ROUND);
        this.mvQ = new Paint(1);
        this.mvQ.setColor(v1);
        this.mvQ.setStyle(Paint.Style.STROKE);
        this.mvQ.setStrokeCap(Paint.Cap.ROUND);
        this.mvR = new Paint(1);
        this.mvR.setColor(v2);
        this.mvR.setStyle(Paint.Style.STROKE);
        this.mvR.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public boolean dXU() {
    }

    private void dYt() {
    }

    private void dv(float f) {
        int v = this.mvL;
        if((f < ((float)v))) {
            f = (float)v;
        }
        else {
            v = this.mvM;
            if(f > ((float)v)) {
                f = (float)v;
            }
        }
        this.mvH.setX(f);
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public boolean isChecked() {
    }

    public void onClick(View view0) {
        if(this.isClickable()) {
            this.setChecked(((boolean)(this.iwy ^ 1)));
            OnCheckedChangeListener dULSwitchButton$OnCheckedChangeListener0 = this.mvI;
            if(dULSwitchButton$OnCheckedChangeListener0 != null) {
                dULSwitchButton$OnCheckedChangeListener0.wh(this.iwy);
            }
        }
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
    }

    public void setChecked(boolean z) {
    }

    public void setOnCheckedListener(OnCheckedChangeListener dULSwitchButton$OnCheckedChangeListener0) {
    }

    void setProgress(int v) {
    }
}

