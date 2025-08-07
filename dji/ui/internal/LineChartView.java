package dji.ui.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;

public class LineChartView extends View {
    static class CPoint {
        float mwU;
        float mwV;
        float x;
        float y;

        private CPoint(float f, float f1) {
        }

        CPoint(float f, float f1, dji.ui.internal.LineChartView.1 lineChartView$10) {
        }
    }

    public static final float MAX_VALUE;
    protected int bgColor;
    protected int borderColor;
    protected int fillColor;
    protected float[] mwJ;
    protected boolean mwK;
    protected float mwL;
    protected boolean mwM;
    protected int mwN;
    protected int mwO;
    protected ArrayList mwP;
    protected float mwQ;
    protected float mwR;
    protected float mwS;
    public static final float mwT;
    protected Paint paint;
    protected Path path;

    public LineChartView(Context context0) {
    }

    public LineChartView(Context context0, AttributeSet attributeSet0) {
    }

    public LineChartView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkkkkkkkk(Canvas canvas0) {
    }

    private void Up(int v) {
        if(this.mwK) {
            this.Ur(v);
            return;
        }
        this.Uq(v);
    }

    private void Uq(int v) {
        this.path.reset();
        if(!this.mwP.isEmpty()) {
            this.path.moveTo(((CPoint)this.mwP.get(0)).x, ((CPoint)this.mwP.get(0)).y);
            int v1 = this.mwP.size();
            for(int v2 = 1; v2 < v1; ++v2) {
                CPoint lineChartView$CPoint0 = (CPoint)this.mwP.get(v2);
                this.path.lineTo(lineChartView$CPoint0.x, lineChartView$CPoint0.y);
            }
            this.path.lineTo(((CPoint)this.mwP.get(v1 - 1)).x, ((float)v));
            this.path.lineTo(0.0f, ((float)v));
        }
        this.path.close();
    }

    private void Ur(int v) {
    }

    private void dq(int v, int v1) {
        this.mwS = 20.0f;
        this.mwQ = ((float)v) / 57.0f;
        this.mwR = (((float)v1) - this.mwS) / 256.0f;
    }

    private void dr(int v, int v1) {
        int v3;
        this.mwP.clear();
        float[] arr_f = this.mwJ;
        if(arr_f != null && arr_f.length > 1) {
            this.mwP.add(new CPoint(0.0f, ((float)v1) - arr_f[0] * this.mwR, null));
            for(int v2 = 1; true; ++v2) {
                v3 = this.mwJ.length - 1;
                if(v2 >= v3) {
                    break;
                }
                this.mwP.add(new CPoint(((float)v2) * this.mwQ, ((float)v1) - this.mwJ[v2] * this.mwR, null));
            }
            this.mwP.add(new CPoint(((float)v), ((float)v1) - this.mwJ[v3] * this.mwR, null));
        }
    }

    public void hide() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    public void setData(float[] arr_f) {
        this.mwJ = arr_f;
        if(this.mwQ != 0.0f) {
            int v = this.getWidth();
            int v1 = this.getHeight();
            this.dr(v, v1);
            this.Up(v1);
            this.postInvalidate();
        }
    }

    public void show() {
    }

    class dji.ui.internal.LineChartView.1 {
    }

}

