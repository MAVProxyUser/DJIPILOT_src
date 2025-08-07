package com.dji.industry.pilot.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region.Op;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.repository.AirLinkRepository;
import dji.common.mobilenetwork.MobileNetworkConnectionState;
import dji.common.mobilenetwork.MobileNetworkState;
import dji.keysdk.DJIKey;

public class LteSignalWidget extends View implements KeyView {
    private KeyPresenter drg;
    AirLinkRepository flq;
    private MobileNetworkState gIA;
    private MobileNetworkConnectionState gIB;
    private Paint gIn;
    private Paint gIo;
    private Paint gIp;
    private Paint gIq;
    private float gIr;
    private int gIs;
    private boolean gIt;
    private boolean gIu;
    private String gIv;
    private DJIKey gIw;
    private DJIKey gIx;
    private DJIKey gIy;
    private MobileNetworkState gIz;

    public LteSignalWidget(Context context0) {
    }

    public LteSignalWidget(Context context0, AttributeSet attributeSet0) {
    }

    public LteSignalWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(Canvas canvas0) {
        int v = (int)(((float)this.getMeasuredHeight()) * 0.5f);
        int v1 = this.getMeasuredWidth();
        int v2 = v1 - v;
        int v3 = (int)(((float)this.getMeasuredHeight()) * (1.0f - this.gIr));
        int v4 = v3 - v;
        canvas0.drawCircle(((float)((v2 + v1) / 2)), ((float)((v4 + v3) / 2)), ((float)(v / 2 - 3)), this.gIq);
        canvas0.drawLine(((float)(v2 + 3)), ((float)(v4 + 3)), ((float)(v1 - 3)), ((float)(v3 - 3)), this.gIq);
        canvas0.clipRect(0, 0, this.getMeasuredWidth(), this.getMeasuredHeight());
        canvas0.clipRect(new Rect(v2, v4, v1, v3), Region.Op.DIFFERENCE);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkState mobileNetworkState0) {
    }

    private MobileNetworkState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkState mobileNetworkState0, MobileNetworkState mobileNetworkState1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, boolean z) {
        Paint paint0 = z ? this.gIn : this.gIo;
        int v = ((int)(((float)this.getMeasuredWidth()) * 0.23f)) / 3;
        int v1 = (int)(((float)this.getMeasuredHeight()) * 0.12f);
        int v2 = (int)(((float)this.getMeasuredWidth()) * 0.05f);
        int v3 = v2 + v;
        int v4 = this.getMeasuredHeight() - v1;
        int v5 = this.getMeasuredHeight() / 5;
        int v6 = v * 2 / 3;
        Path path0 = new Path();
        path0.moveTo(((float)v2), ((float)v1));
        path0.lineTo(((float)v3), ((float)v1));
        path0.lineTo(((float)v3), ((float)v4));
        float f = (float)(v4 - v5);
        path0.lineTo(((float)(v2 - v6)), f);
        path0.lineTo(((float)v2), f);
        path0.close();
        canvas0.drawPath(path0, paint0);
        Path path1 = new Path();
        int v7 = v3 + v;
        path1.moveTo(((float)v7), ((float)v1));
        int v8 = v7 + v;
        float f1 = (float)(v1 + v5);
        path1.lineTo(((float)(v6 + v8)), f1);
        path1.lineTo(((float)v8), f1);
        path1.lineTo(((float)v8), ((float)v4));
        path1.lineTo(((float)v7), ((float)v4));
        path1.close();
        canvas0.drawPath(path1, paint0);
    }

    private void aGF() {
    }

    private void asD() {
    }

    public void atQ() {
    }

    private void bPz() {
    }

    private void init() {
    }

    @Override  // android.view.View
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
        int v2 = View.MeasureSpec.getMode(v);
        int v3 = View.MeasureSpec.getMode(v1);
        int v4 = View.MeasureSpec.getSize(v);
        int v5 = View.MeasureSpec.getSize(v1);
        int v6 = (int)AndUtil.getDimension(0x7F070C98);  // dimen:toolbar_lte_width
        int v7 = (int)AndUtil.getDimension(0x7F070C97);  // dimen:toolbar_lte_height
        if(v2 == 0x80000000 && v4 > v6 || v2 == 0) {
            v = View.MeasureSpec.makeMeasureSpec(v6, 0x40000000);
        }
        if(v3 == 0x80000000 && v5 > v7 || v3 == 0) {
            v1 = View.MeasureSpec.makeMeasureSpec(v7, 0x40000000);
        }
        super.onMeasure(v, v1);
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if((this.gIx.equals(dJIKey0)) || (this.gIw.equals(dJIKey0))) {
            if(((this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gIA)) || (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gIz))) && (this.flq.abU().booleanValue())) {
                this.setVisibility(0);
            }
            else {
                this.setVisibility(8);
            }
        }
        this.invalidate();
    }

    private int xG(int v) {
    }
}

