package com.dji.industry.pilot.flightbase.setting.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyXMLWidget;
import dji.common.camera.LogExportState;
import dji.common.camera.SettingsDefinitions.LogExportError;
import dji.common.camera.SettingsDefinitions.LogExportStatus;
import dji.log.DJILog;

public class GD610LogWidget extends BaseLazyXMLWidget {
    private static final String TAG;
    private TextView cpw;
    private View dSC;
    private View dSD;
    private TextView dSE;
    private TextView dSF;
    private long dSG;
    private long dSH;
    private int dwT;
    private ProgressBar mProgressBar;
    private TextView mTitle;

    public GD610LogWidget(Context context0) {
        this(context0, null);
    }

    public GD610LogWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public GD610LogWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.dwT = -1;
        this.init();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogExportState logExportState0) {
    }

    protected GD610LogLogic aDc() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidget
    public void aDd() {
        this.mTitle = (TextView)this.findViewById(0x7F0A0F84);  // id:title
        this.dSC = this.findViewById(0x7F0A03AA);  // id:export_btn
        this.dSD = this.findViewById(0x7F0A0228);  // id:cancel_btn
        this.dSE = (TextView)this.findViewById(0x7F0A074E);  // id:log_size_percentage_desc
        this.mProgressBar = (ProgressBar)this.findViewById(0x7F0A0AAF);  // id:progress
        this.dSF = (TextView)this.findViewById(0x7F0A038D);  // id:error_desc
        this.cpw = (TextView)this.findViewById(0x7F0A0F7F);  // id:tips_desc
        this.dSC.setOnClickListener(new -..Lambda.GD610LogWidget._kSOhJbR2HkTX-FcCrCAwhuc0D4(this));
        this.dSD.setOnClickListener(new -..Lambda.GD610LogWidget.CojTFQLA61zjCX-htn6CMr8IJ3c(this));
    }

    public void aDe() {
        DJILog.d("GD610LogWidget", "onStartLog", new Object[0]);
        this.mProgressBar.setVisibility(8);
        this.dSE.setVisibility(8);
        this.dSF.setVisibility(8);
        this.dSC.setVisibility(0);
        this.dSD.setVisibility(8);
        this.cpw.setVisibility(8);
    }

    public void aDf() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidget
    public BaseLazyWidgetKeyLogic aDg() {
    }

    private void ak(View view0) {
    }

    private void al(View view0) {
    }

    public void ek(boolean z) {
    }

    public void el(boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyXMLWidget
    public int getLazyXMLWidgetResID() {
        return 0x7F0D03BB;  // layout:widget_gd610_log
    }

    public void hv(String s) {
    }

    private void init() {
    }

    public static void lambda$CojTFQLA61zjCX-htn6CMr8IJ3c(GD610LogWidget gD610LogWidget0, View view0) {
    }

    public static void lambda$_kSOhJbR2HkTX-FcCrCAwhuc0D4(GD610LogWidget gD610LogWidget0, View view0) {
    }

    public void nO(int v) {
    }

    private void setCameraIndex(CameraIndex cameraIndex0) {
    }

    class com.dji.industry.pilot.flightbase.setting.common.widget.GD610LogWidget.1 {
        static final int[] dSI;
        static final int[] dSJ;

        static {
            com.dji.industry.pilot.flightbase.setting.common.widget.GD610LogWidget.1.dSJ = new int[LogExportStatus.values().length];
            try {
                com.dji.industry.pilot.flightbase.setting.common.widget.GD610LogWidget.1.dSJ[LogExportStatus.IN_PROGRESS.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.common.widget.GD610LogWidget.1.dSJ[LogExportStatus.FAILED.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.common.widget.GD610LogWidget.1.dSJ[LogExportStatus.SUCCESSFUL.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.dji.industry.pilot.flightbase.setting.common.widget.GD610LogWidget.1.dSI = new int[LogExportError.values().length];
            try {
                com.dji.industry.pilot.flightbase.setting.common.widget.GD610LogWidget.1.dSI[LogExportError.SDCARD_NOT_INSERT.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.common.widget.GD610LogWidget.1.dSI[LogExportError.SDCARD_NOT_AVAILABLE.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.common.widget.GD610LogWidget.1.dSI[LogExportError.UNKNOWN.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

