package com.wx.wheelview.graphics;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.wx.wheelview.common.WheelConstants;
import com.wx.wheelview.widget.WheelView.WheelViewStyle;

public class HoloDrawable extends WheelDrawable {
    private int iLU;
    private Paint iLV;
    private Paint iLW;
    private int iLs;

    public HoloDrawable(int v, int v1, WheelViewStyle wheelView$WheelViewStyle0, int v2, int v3) {
    }

    @Override  // com.wx.wheelview.graphics.WheelDrawable
    public void draw(Canvas canvas0) {
    }

    private void init() {
        this.iLV = new Paint();
        this.iLV.setColor((this.iLX.backgroundColor == -1 ? -1 : this.iLX.backgroundColor));
        this.iLW = new Paint();
        this.iLW.setStrokeWidth((this.iLX.iMu == -1 ? 3.0f : ((float)this.iLX.iMu)));
        this.iLW.setColor((this.iLX.iMt == -1 ? WheelConstants.iLC : this.iLX.iMt));
    }
}

