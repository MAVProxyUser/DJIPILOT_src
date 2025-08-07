package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.zhy.autolayout.AutoLinearLayout;
import dji.common.battery.BatteryOverview;
import dji.common.battery.ConnectionState;
import dji.common.battery.WarningRecord;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Date;

public class BatteryDetailInfoWidget extends AutoLinearLayout implements KeyView {
    private Model dFC;
    private DJIKey dNO;
    private DJIKey dNP;
    private DJIKey dNQ;
    private DJIKey dNR;
    private DJIKey dNS;
    private DJIKey dNT;
    private int dNU;
    private String dNV;
    private WarningRecord dNW;
    private ConnectionState dNX;
    private Date dNY;
    private int dNZ;
    private DJIKey dNo;
    private BatteryOverview[] dOa;
    private static final String dOb;
    private final int dOc;
    private final int dOd;
    private String dOe;
    private String dOf;
    private String dOg;
    private String dOh;
    private String dOi;
    private String dOj;
    private String dOk;
    private String dOl;
    private String dOm;
    private String dOn;
    private KeyPresenter dtQ;
    private DJIKey duy;
    protected CompositeDisposable mCompositeDisposable;
    TextView mSettingMenuBatteryInfoProductDate;
    TextView mSettingMenuBatteryInfoRcTime;
    TextView mSettingMenuBatteryInfoSn;
    TextView mSettingMenuBatteryInfoStatus;
    TextView mSettingMenuBatteryInfoTitle;

    public BatteryDetailInfoWidget(Context context0) {
    }

    public BatteryDetailInfoWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public BatteryDetailInfoWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public BatteryDetailInfoWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void IN() {
    }

    private void Oooo(Context context0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(Model model0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwww(Model model0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WarningRecord warningRecord0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WarningRecord warningRecord0, ConnectionState connectionState0) throws Exception {
        if(connectionState0 == null) {
            return;
        }
        this.dNX = connectionState0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(warningRecord0);
    }

    private void asD() {
    }

    private void initialize(Context context0) {
    }

    public static void lambda$SSOMRGd27datclUCVL4ktgeCBRQ(BatteryDetailInfoWidget batteryDetailInfoWidget0, WarningRecord warningRecord0, ConnectionState connectionState0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        if(this.isInEditMode()) {
            return;
        }
        this.dtQ.onStart();
        super.onAttachedToWindow();
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    private void setProductText(Date date0) {
    }

    private void setRcTimeText(int v) {
    }

    private void setSnText(String s) {
    }

    private void setStatusText(WarningRecord warningRecord0) {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dNR, ConnectionState.class).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.BatteryDetailInfoWidget.SSOMRGd27datclUCVL4ktgeCBRQ(this, warningRecord0)));
    }

    private void showView() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

