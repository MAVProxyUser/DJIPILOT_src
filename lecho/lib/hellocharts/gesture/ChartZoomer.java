package lecho.lib.hellocharts.gesture;

import android.content.Context;
import android.graphics.PointF;
import android.view.MotionEvent;
import lecho.lib.hellocharts.computator.ChartComputator;
import lecho.lib.hellocharts.model.Viewport;

public class ChartZoomer {
    public static final float nEQ;
    private ZoomerCompat nER;
    private ZoomType nES;
    private PointF nET;
    private PointF nEU;
    private Viewport nEv;

    public ChartZoomer(Context context0, ZoomType zoomType0) {
        this.nET = new PointF();
        this.nEU = new PointF();
        this.nEv = new Viewport();
        this.nER = new ZoomerCompat(context0);
        this.nES = zoomType0;
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartComputator chartComputator0) {
        if(this.nER.euQ()) {
            float f = (1.0f - this.nER.euR()) * this.nEv.width();
            float f1 = (1.0f - this.nER.euR()) * this.nEv.height();
            float f2 = (this.nET.x - this.nEv.left) / this.nEv.width();
            float f3 = (this.nET.y - this.nEv.bottom) / this.nEv.height();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(chartComputator0, this.nET.x - f * f2, this.nET.y + (1.0f - f3) * f1, this.nET.x + f * (1.0f - f2), this.nET.y - f1 * f3);
            return true;
        }
        return false;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartComputator chartComputator0, float f, float f1, float f2, float f3) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, ChartComputator chartComputator0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChartComputator chartComputator0, float f, float f1, float f2) {
        float f3 = chartComputator0.getCurrentViewport().width() * f2;
        float f4 = f2 * chartComputator0.getCurrentViewport().height();
        if(!chartComputator0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, this.nEU)) {
            return false;
        }
        float f5 = this.nEU.x - (f - ((float)chartComputator0.eux().left)) * (f3 / ((float)chartComputator0.eux().width()));
        float f6 = this.nEU.y + (f1 - ((float)chartComputator0.eux().top)) * (f4 / ((float)chartComputator0.eux().height()));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(chartComputator0, f5, f6, f5 + f3, f6 - f4);
        return true;
    }

    public ZoomType getZoomType() {
    }

    public void setZoomType(ZoomType zoomType0) {
    }
}

