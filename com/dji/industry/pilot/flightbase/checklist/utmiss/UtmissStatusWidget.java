package com.dji.industry.pilot.flightbase.checklist.utmiss;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout;
import com.dji.industry.pilot.flightbase.checklist.ChecklistUtil.Type;
import com.dji.industry.pilot.flightbase.checklist.ChecklistUtil;
import com.dji.industry.pilot.homepage.utmiss.PilotUtmisssManager;
import com.dji.industry.pilot.utils.RxBusUtil;
import com.dji.service.areacode.DJIAreaCodeManger;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import dji.sdk.utmiss.UTMISSFlightDataUploadStatus;
import dji.sdk.utmiss.UTMISSManager;

public class UtmissStatusWidget extends BaseCheckListItemLayout implements KeyView {
    private static final String TAG;
    private KeyPresenter drg;
    private DJIKey dtW;
    private boolean dvR;
    private UTMISSFlightDataUploadStatus dxC;
    private boolean dxD;

    static {
    }

    public UtmissStatusWidget(Context context0) {
        this(context0, null);
    }

    public UtmissStatusWidget(Context context0, AttributeSet attributeSet0) {
    }

    public UtmissStatusWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.dxC = UTMISSFlightDataUploadStatus.UNKNOWN;
        this.init();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UTMISSFlightDataUploadStatus uTMISSFlightDataUploadStatus0) {
        this.dxC = uTMISSFlightDataUploadStatus0;
        this.atn();
        DJILog.logWriteD("UtmissStatusWidget", "UTMISS Status: " + this.dxC, "PilotUtmisssManager");
    }

    private void atm() {
        PilotUtmisssManager.getInstance().start();
        UTMISSManager.getInstance().setUTMISSFlightDataUpdatedUploadStatusCallback(new -..Lambda.UtmissStatusWidget.1Q-FmEHdIoPuH_S3MiVa895Zv4Q(this));
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dtW);
        this.drg.onStart();
        RxBusUtil.register(this);
    }

    private void atn() {
    }

    private void ato() {
    }

    private void init() {
    }

    private void initView() {
        if(DJIAreaCodeManger.INSTANCE.isChina()) {
            this.dxD = SharedPreferencesUtil.getBoolean("pref_key_gdpr_utmiss_information", false, true);
            if(this.dxD) {
                this.dxC = UTMISSManager.getInstance().getUploadStatus();
                this.atm();
                return;
            }
            ChecklistUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mStatusTv, 0x7F1100E2, Type.DEFAULT);  // string:app_close "Disable"
            return;
        }
        this.setVisibility(8);
    }

    public static void lambda$1Q-FmEHdIoPuH_S3MiVa895Zv4Q(UtmissStatusWidget utmissStatusWidget0, UTMISSFlightDataUploadStatus uTMISSFlightDataUploadStatus0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onDetachedFromWindow() {
    }

    public void onEventNetChanged(Integer integer0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.checklist.utmiss.UtmissStatusWidget.1 {
        static final int[] dxE;

        static {
            com.dji.industry.pilot.flightbase.checklist.utmiss.UtmissStatusWidget.1.dxE = new int[UTMISSFlightDataUploadStatus.values().length];
            try {
                com.dji.industry.pilot.flightbase.checklist.utmiss.UtmissStatusWidget.1.dxE[UTMISSFlightDataUploadStatus.IDLE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.checklist.utmiss.UtmissStatusWidget.1.dxE[UTMISSFlightDataUploadStatus.UPLOADING.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.checklist.utmiss.UtmissStatusWidget.1.dxE[UTMISSFlightDataUploadStatus.CACHING.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.checklist.utmiss.UtmissStatusWidget.1.dxE[UTMISSFlightDataUploadStatus.OUT_OF_DATA_STORAGE_SPACE.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

