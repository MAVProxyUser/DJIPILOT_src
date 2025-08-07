package com.dji.industry.pilot.view;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pandora.utils.PreferencesUtil;
import com.dji.industry.pilot.PilotApplication;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.injection.components.DaggerViewComponent;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;

public class GPSInfoDialog extends BaseDialog {
    View bOP;
    Disposable csu;
    FlightControllerRepository diO;
    TextView mContentTv;

    public GPSInfoDialog(Context context0) {
    }

    public GPSInfoDialog(Context context0, int v) {
    }

    private void Wwwwwwwwwww(Location2D location2D0) throws Exception {
        Disposable disposable0 = this.csu;
        if(disposable0 != null) {
            disposable0.dispose();
        }
        if(!Double.isNaN(location2D0.getLatitude()) && !Double.isNaN(location2D0.getLongitude())) {
            int v = PreferencesUtil.getInt("pref_key_gps_format_pattern", 0);
            if(v == 0) {
                v = 4;
            }
            this.mContentTv.setText(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(location2D0.getLatitude(), location2D0.getLongitude(), v));
        }
    }

    private void bd(Context context0) {
        PilotApplication pilotApplication0 = (PilotApplication)context0.getApplicationContext();
        DaggerViewComponent.aVD().Kkk(pilotApplication0.getAppComponent()).aVE().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    public static void be(Context context0) {
    }

    public void initialize(Context context0) {
    }

    public static void lambda$FPoPnN43MT1PbQeFyq4jxPgRXDc(GPSInfoDialog gPSInfoDialog0, Location2D location2D0) {
    }

    @Override  // android.app.Dialog
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.csu = this.diO.adF().observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(new Location2D(NaN, NaN)).subscribe(new -..Lambda.GPSInfoDialog.FPoPnN43MT1PbQeFyq4jxPgRXDc(this));
    }

    public void onCloseBtnClick() {
    }

    public void onCopyBtnClick() {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }

    public void setInfo(String s) {
        this.mContentTv.setText(s);
    }
}

