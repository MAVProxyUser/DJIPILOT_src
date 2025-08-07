package com.dji.industry.pilot.view.thermal.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.view.RangeSeekBar;

public class IsothermSeekBar extends RangeSeekBar {
    public interface TextFormatCallback {
        String format(int arg1);
    }

    private Paint dXb;
    private Paint eBB;
    private Rect gLa;
    private TextFormatCallback gLb;

    public IsothermSeekBar(Context context0) {
    }

    public IsothermSeekBar(Context context0, AttributeSet attributeSet0) {
    }

    public IsothermSeekBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pilot.view.RangeSeekBar
    public void Kkkkkkkkkkkkkkkkkkkkk(Canvas canvas0) {
    }

    @Override  // com.dji.industry.pilot.view.RangeSeekBar
    public void Kkkkkkkkkkkkkkkkkkkkkk(Canvas canvas0) {
        int v = this.gIR + this.Dv;
        int v1 = this.xH(this.gIU);
        this.gIO.setBounds(v1 - this.gIR / 2, v, v1 + this.gIR / 2, this.gIR + v);
        canvas0.drawLine(((float)this.gIO.getBounds().centerX()), ((float)this.gIO.getBounds().centerY()), ((float)this.gIO.getBounds().centerX()), ((float)(this.getHeight() / 2 - this.cgi.getBounds().height() / 2)), this.dXb);
        this.gIO.draw(canvas0);
        String s = this.gLb == null ? String.valueOf(this.gIU) : this.gLb.format(this.gIU);
        this.eBB.getTextBounds(s, 0, s.length(), this.gLa);
        if((((float)(this.gIO.getBounds().right + AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 8.0f) + this.gLa.width())) > ((float)this.getWidth()))) {
            canvas0.drawText(s, ((float)(this.gIO.getBounds().left - AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 8.0f) - this.gLa.width())), ((float)(this.gLa.height() / 2 + this.gIO.getBounds().centerY())), this.eBB);
            return;
        }
        canvas0.drawText(s, ((float)(this.gIO.getBounds().right + AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 8.0f))), ((float)(this.gLa.height() / 2 + this.gIO.getBounds().centerY())), this.eBB);
    }

    public TextFormatCallback getTextFormatCallback() {
    }

    @Override  // com.dji.industry.pilot.view.RangeSeekBar
    public void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
    }

    @Override  // com.dji.industry.pilot.view.RangeSeekBar
    public void onMeasure(int v, int v1) {
    }

    public void setTextFormatCallback(TextFormatCallback isothermSeekBar$TextFormatCallback0) {
    }
}

