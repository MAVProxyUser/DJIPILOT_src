package com.dji.industry.pilot.flightbase.setting.common.widget;

import com.dji.industry.pandora.uikit.dialog.AlertDialog.DialogAction;
import com.dji.industry.pandora.uikit.dialog.AlertDialog;
import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic;
import dji.common.camera.LogExportState;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import io.reactivex.disposables.CompositeDisposable;

public class GD610LogLogic extends BaseLazyWidgetKeyLogic {
    private static String TAG;
    private CompositeDisposable cCd;
    private boolean dSA;
    private boolean dSB;
    private DJIKey dSu;
    private DJIKey dSv;
    private DJIKey dSw;
    private DJIKey dSx;
    private DJIKey dSy;
    private LogExportState dSz;
    private DJIKey dtW;
    private int dwT;

    static {
    }

    public GD610LogLogic(GD610LogWidget gD610LogWidget0) {
    }

    private static void Illlllllllllllllllllllllll(Throwable throwable0) throws Exception {
    }

    private static void Illllllllllllllllllllllllll(Throwable throwable0) throws Exception {
    }

    private static void QQOO(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            DJILog.d("GD610LogLogic", "startLog success", new Object[0]);
        }
    }

    private void QQOOO(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
        this.aDa();
        alertDialog0.dismiss();
    }

    public void aCY() {
    }

    public void aCZ() {
    }

    private void aDa() {
    }

    private void aDb() {
        ((GD610LogWidget)this.flb).aDe();
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void asD() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void dispose() {
    }

    public static void lambda$7TMSDeXeVYpVO0LJo8p_2Ez5mus(GD610LogLogic gD610LogLogic0) {
    }

    public static void lambda$B0awdojhjr1eMyhU27iziokaKZk(GD610LogLogic gD610LogLogic0, AlertDialog alertDialog0, DialogAction alertDialog$DialogAction0) {
        gD610LogLogic0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(alertDialog0, alertDialog$DialogAction0);
    }

    public static void lambda$P6U5bBnZyW0TlD84XGLwBimvcqs(Throwable throwable0) {
    }

    public static void lambda$PODY6lfNAiY3Q4My8YZRCAEJ7sE(Boolean boolean0) {
        GD610LogLogic.QQOO(boolean0);
    }

    public static void lambda$mMPUJtXO4RJDGnOIXTIUO43x8oE(GD610LogLogic gD610LogLogic0, Boolean boolean0) {
    }

    public static void lambda$q9io1w472_j_CbnRvF6eQW3U3Q8(Throwable throwable0) {
        GD610LogLogic.Illllllllllllllllllllllllll(throwable0);
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void setCameraKeyIndex(int v) {
        this.dwT = v;
        this.biD();
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void transformValue(DJIKey dJIKey0, Object object0) {
        DJILog.d(GD610LogLogic.TAG, "transformValue", new Object[0]);
        if(dJIKey0.equals(this.dSw)) {
            this.dSz = (LogExportState)object0;
            DJILog.d(GD610LogLogic.TAG, "transformValue   logStateKey:" + this.dSz.toString(), new Object[0]);
            return;
        }
        if(dJIKey0.equals(this.dSu)) {
            DJILog.d(GD610LogLogic.TAG, "transformValue   startLogKey", new Object[0]);
            return;
        }
        if(dJIKey0.equals(this.dtW)) {
            this.dSA = ((Boolean)object0).booleanValue();
            DJILog.d(GD610LogLogic.TAG, "transformValue   mProductConnectionKey:" + this.dSA, new Object[0]);
            return;
        }
        if(dJIKey0.equals(this.dSx)) {
            this.dSB = ((Boolean)object0).booleanValue();
            DJILog.d(GD610LogLogic.TAG, "transformValue   mCameraConnectionKey:" + this.dSB, new Object[0]);
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

