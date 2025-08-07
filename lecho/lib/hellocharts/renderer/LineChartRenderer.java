package lecho.lib.hellocharts.renderer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import java.util.Iterator;
import lecho.lib.hellocharts.model.Line;
import lecho.lib.hellocharts.model.PointValue;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.provider.LineChartDataProvider;
import lecho.lib.hellocharts.util.ChartUtils;
import lecho.lib.hellocharts.view.Chart;

public class LineChartRenderer extends AbstractChartRenderer {
    private float fUz;
    private static final int nFX;
    private Viewport nHE;
    private static final float nHS;
    private static final int nHT;
    private LineChartDataProvider nHU;
    private int nHV;
    private int nHW;
    private Paint nHX;
    private Paint nHY;
    private Bitmap nHZ;
    private static final int nHr;
    private static final int nHs;
    private Canvas nIa;
    private Path path;

    public LineChartRenderer(Context context0, Chart chart0, LineChartDataProvider lineChartDataProvider0) {
    }

    private void Illlllllllllllllllllllllllll(Canvas canvas0) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void Kkkkkkk(Canvas canvas0) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public boolean Ssssssssss(float f, float f1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, float f4) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Line line0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Line line0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Line line0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(line0);
        Iterator iterator0 = line0.getValues().iterator();
        int v = 0;
        for(float f = 0.0f; iterator0.hasNext(); f = f2) {
            Object object0 = iterator0.next();
            float f1 = this.nED.eQ(((PointValue)object0).getX());
            float f2 = this.nED.eR(((PointValue)object0).getY());
            if(v == 0) {
                this.path.moveTo(f1, f2);
            }
            else {
                this.path.lineTo(f1, f);
                this.path.lineTo(f1, f2);
            }
            ++v;
        }
        canvas0.drawPath(this.path, this.nHX);
        if(line0.evG()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, line0);
        }
        this.path.reset();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Line line0, PointValue pointValue0, float f, float f1, float f2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Line line0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Shader shader0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Line line0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Line line0, int v, int v1) {
        this.nHY.setColor(line0.evA());
        Iterator iterator0 = line0.getValues().iterator();
        int v2 = 0;
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            PointValue pointValue0 = (PointValue)object0;
            int v3 = ChartUtils.Wwwwwwwwwwwwwww(this.density, line0.evD());
            float f = this.nED.eQ(pointValue0.getX());
            float f1 = this.nED.eR(pointValue0.getY());
            if(this.nED.Wwwwwwwww(f, f1, ((float)this.nHV))) {
                if(v1 == 0) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, line0, pointValue0, f, f1, ((float)v3));
                    if(line0.evo()) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, line0, pointValue0, f, f1, ((float)(v3 + this.nGQ)));
                    }
                }
                else {
                    if(1 == v1) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, line0, pointValue0, f, f1, v, v2);
                        goto label_19;
                    }
                    throw new IllegalStateException("Cannot process points in mode: " + v1);
                }
            }
        label_19:
            ++v2;
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Line line0, PointValue pointValue0, float f, float f1, float f2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, Line line0, PointValue pointValue0, float f, float f1, int v, int v1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Line line0) {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void draw(Canvas canvas0) {
    }

    @Override  // lecho.lib.hellocharts.renderer.AbstractChartRenderer
    public void ewe() {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void ewi() {
    }

    @Override  // lecho.lib.hellocharts.renderer.ChartRenderer
    public void ewk() {
    }

    private void ewm() {
        this.nHE.set(3.402823E+38f, 1.401298E-45f, 1.401298E-45f, 3.402823E+38f);
        Iterator iterator0 = this.nHU.getLineChartData().evJ().iterator();
    label_2:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Iterator iterator1 = ((Line)object0).getValues().iterator();
            while(true) {
            label_5:
                if(!iterator1.hasNext()) {
                    continue label_2;
                }
                Object object1 = iterator1.next();
                PointValue pointValue0 = (PointValue)object1;
                if((pointValue0.getX() < this.nHE.left)) {
                    this.nHE.left = pointValue0.getX();
                }
                if((pointValue0.getX() > this.nHE.right)) {
                    this.nHE.right = pointValue0.getX();
                }
                if((pointValue0.getY() < this.nHE.bottom)) {
                    this.nHE.bottom = pointValue0.getY();
                }
                if(!(pointValue0.getY() > this.nHE.top)) {
                    goto label_5;
                }
                this.nHE.top = pointValue0.getY();
            }
        }
    }

    private int ewo() {
    }
}

