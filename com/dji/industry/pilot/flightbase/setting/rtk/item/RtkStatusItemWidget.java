package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dji.industry.pandora.utils.AndUtil;

public class RtkStatusItemWidget extends LinearLayout {
    TextView mAlt;
    View mAntenna1;
    View mAntenna2;
    TextView mAntennaName1;
    TextView mAntennaName2;
    TextView mBeidouNum1;
    TextView mBeidouNum2;
    TextView mDeviation;
    TextView mDirection;
    TextView mFixAngle;
    TextView mFixStatus;
    TextView mGalileoNum1;
    TextView mGalileoNum2;
    TextView mGlonassNum1;
    TextView mGlonassNum2;
    TextView mGpsNum1;
    TextView mGpsNum2;
    TextView mLat;
    TextView mLng;
    TextView mName;
    TextView mRtkErrorView;
    ImageView mRtkNetSignalLevel;
    TextView mRtkNetSignalName;

    public RtkStatusItemWidget(Context context0) {
    }

    public RtkStatusItemWidget(Context context0, AttributeSet attributeSet0) {
    }

    public RtkStatusItemWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public RtkStatusItemWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public void aNG() {
    }

    public void aNH() {
    }

    public void aNI() {
    }

    public void aNJ() {
    }

    public void aNK() {
    }

    public void if(String s) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    public void pF(int v) {
    }

    public void setAlt(String s) {
        this.mAlt.setText(s);
    }

    public void setBeidou1(String s) {
    }

    public void setBeidou2(String s) {
    }

    public void setDeviation(String s) {
    }

    public void setDirection(String s) {
    }

    public void setFixAngle(String s) {
    }

    public void setFixStatus(String s) {
        this.mFixStatus.setText(s);
    }

    public void setGalileo1(String s) {
    }

    public void setGalileo2(String s) {
    }

    public void setGlonass1(String s) {
    }

    public void setGlonass2(String s) {
    }

    public void setGps1(String s) {
    }

    public void setGps2(String s) {
    }

    public void setGroundSystemNA(boolean z) {
    }

    public void setLat(String s) {
    }

    public void setLng(String s) {
    }

    public void setLteLevel(int v) {
        this.mRtkNetSignalLevel.setVisibility(0);
        this.mRtkNetSignalLevel.setImageResource(v);
    }

    public void setLteLevelVisibility(int v) {
    }

    public void setLteName(String s) {
    }

    public void setNA(boolean z) {
        String s = AndUtil.iY(0x7F11194D);  // string:setting_menu_rtk_not_a_num "N/A"
        if(!z) {
            this.setFixAngle(s);
        }
        this.setFixStatus(s);
        this.setLat(s);
        this.setLng(s);
        this.setAlt(s);
        if(!z) {
            this.setDirection(s);
        }
        this.setDeviation(s);
        this.setGps1(s);
        this.setBeidou1(s);
        this.setGlonass1(s);
        this.setGalileo1(s);
        this.setGps2(s);
        this.setBeidou2(s);
        this.setGlonass2(s);
        this.setGalileo2(s);
        this.setLteName("");
        this.aNG();
    }

    public void setName(String s) {
        this.mName.setText(s);
    }
}

