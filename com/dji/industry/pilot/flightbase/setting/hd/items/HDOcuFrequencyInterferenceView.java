package com.dji.industry.pilot.flightbase.setting.hd.items;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.domain.model.HDInterference;

public class HDOcuFrequencyInterferenceView extends View {
    private Paint dXb;
    private Paint dZO;
    private Paint dZP;
    private static final int dZT;
    private static final int dZU;
    private static final int dZV;
    private static final int dZX;
    private static final int dZY;
    private int eaa;
    private int eab;
    private long eac;
    private Paint ear;
    private int eas;
    private int eat;
    private Path fr;

    public HDOcuFrequencyInterferenceView(Context context0) {
    }

    public HDOcuFrequencyInterferenceView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public HDOcuFrequencyInterferenceView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void aGy() {
    }

    private float oI(int v) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        canvas0.drawText("dBm/MHz", 15.0f, ((float)AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 30.0f)), this.dZP);
        int v = (this.eab - AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 40.0f)) / 5;
        for(int v1 = 60; v1 <= 110; v1 += 10) {
            float f = (float)((v1 - 60) / 10 * v + AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 40.0f));
            switch(v1) {
                case 60: 
                case 110: {
                    canvas0.drawLine(((float)this.eaa), f, ((float)(this.eaa + AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 400.0f))), f, this.dXb);
                    break;
                }
                default: {
                    canvas0.drawLine(((float)this.eaa), f, ((float)(this.eaa + AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 10.0f))), f, this.dXb);
                }
            }
            if(v1 / 10 % 2 == 1) {
                float f1 = this.dZO.measureText("-" + v1);
                canvas0.drawText("-" + v1, ((float)this.eaa) - f1 - 20.0f, f + 10.0f, this.dZO);
            }
        }
        canvas0.drawLine(((float)this.eaa), ((float)AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 40.0f)), ((float)this.eaa), ((float)(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 40.0f) + v * 5)), this.dXb);
        canvas0.drawLine(((float)(this.eaa + AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 400.0f))), ((float)AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 40.0f)), ((float)(this.eaa + AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 400.0f))), ((float)(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 40.0f) + v * 5)), this.dXb);
        canvas0.drawText("MHz", ((float)(this.eaa + AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 400.0f) + 40)), ((float)(this.eab + 10)), this.dZP);
        Path path0 = this.fr;
        if(path0 != null) {
            canvas0.drawPath(path0, this.ear);
        }
        int v2 = this.eas;
        if(v2 != 0 && this.eat != 0) {
            canvas0.drawText(String.valueOf(v2), ((float)this.eaa) - this.dZO.measureText(String.valueOf(this.eas)) / 2.0f, ((float)(this.eab + 40)), this.dZO);
            canvas0.drawText(String.valueOf(this.eat), ((float)(this.eaa + AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 400.0f))) - this.dZO.measureText(String.valueOf(this.eas)) / 2.0f, ((float)(this.eab + 40)), this.dZO);
        }
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    public void setChannels(HDInterference[] arr_hDInterference) {
        if(System.currentTimeMillis() - this.eac > 800L) {
            this.fr = new Path();
            this.eas = (int)arr_hDInterference[0].apP();
            this.eat = (int)arr_hDInterference[arr_hDInterference.length - 1].apQ();
            float f = (float)(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 400.0f) / (arr_hDInterference.length - 1));
            this.fr.moveTo(((float)this.eaa), this.oI(arr_hDInterference[0].apR()));
            for(int v = 1; v < arr_hDInterference.length; ++v) {
                this.fr.lineTo(((float)this.eaa) + ((float)v) * f, this.oI(arr_hDInterference[v].apR()));
            }
            this.eac = System.currentTimeMillis();
            this.postInvalidate();
        }
    }

    public void setFrequencyBrand(Integer[] arr_integer) {
        if(arr_integer.length >= 2) {
            this.eas = (int)arr_integer[0];
            this.eat = (int)arr_integer[arr_integer.length - 1];
        }
        this.postInvalidate();
    }
}

