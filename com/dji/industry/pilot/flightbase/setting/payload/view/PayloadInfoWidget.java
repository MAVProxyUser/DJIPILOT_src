package com.dji.industry.pilot.flightbase.setting.payload.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import com.mikepenz.iconics.view.IconicsImageView;
import dji.keysdk.DJIKey;
import dji.log.DJILog;

public class PayloadInfoWidget extends LinearLayout implements View.OnClickListener, View.OnTouchListener, KeyView {
    private static final String TAG;
    private int aMF;
    private ViewState dDf;
    private PayloadDataRepository dLW;
    private DJIKey dLy;
    private String dQw;
    private KeyPresenter dtQ;
    private int dwT;
    private DJIKey ehc;
    private TextView ehd;
    private TextView ehe;
    private IconicsImageView ehf;
    private static final boolean ehg;
    private float ehh;
    private float ehi;
    private float ehj;
    private float ehk;
    private static boolean isVisible;
    private boolean mIsDragging;
    private int pX;

    static {
    }

    public PayloadInfoWidget(Context context0) {
    }

    public PayloadInfoWidget(Context context0, AttributeSet attributeSet0) {
    }

    public PayloadInfoWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
        DJILog.d("PayLoadInfoWidget", "onViewState: " + swappableLayout$ViewState0.name(), new Object[0]);
        this.dDf = swappableLayout$ViewState0;
        this.aCU();
    }

    private void aCU() {
    }

    public static boolean aIK() {
    }

    private void asD() {
    }

    private void initView() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventUpdateWidget(Boolean boolean0) {
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
        switch(motionEvent0.getAction()) {
            case 0: {
                this.pX = (int)this.getX();
                this.aMF = (int)this.getY();
                this.ehj = motionEvent0.getRawX();
                this.ehk = motionEvent0.getRawY();
                this.mIsDragging = true;
                this.getParent().requestDisallowInterceptTouchEvent(true);
                this.ehe.setTextColor(AndUtil.jb(0x7F060389));  // color:white
                this.ehe.setBackgroundColor(AndUtil.jb(0x7F060055));  // color:black_transparent
                return true;
            }
            case 2: {
                break;
            }
            case 1: 
            case 3: {
                if(this.mIsDragging) {
                    this.mIsDragging = false;
                }
                this.ehe.setBackgroundColor(AndUtil.jb(0x7F0600DB));  // color:dic_color_c26_black_transparent2
                this.ehe.setTextColor(AndUtil.jb(0x7F060388));  // color:while_60
                return true;
            }
            default: {
                return true;
            }
        }
        this.ehh = motionEvent0.getRawX() - this.ehj;
        this.ehi = motionEvent0.getRawY() - this.ehk;
        if(this.mIsDragging) {
            this.setX(((float)this.pX) + this.ehh);
            this.setY(((float)this.aMF) + this.ehi);
            return true;
        }
        return true;
    }

    public void setKeyIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.ehc)) {
            this.ehe.setText(String.valueOf(object0));
            return;
        }
        if(dJIKey0.equals(this.dLy)) {
            this.dQw = (String)object0;
            this.ehd.setText(this.dQw);
        }
    }
}

