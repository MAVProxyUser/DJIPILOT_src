package com.dji.industry.pilot.flightbase.setting.flyc.items;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.flightcontroller.CompassState;
import dji.common.flightcontroller.RedundancySensorUsedState;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class CompassStatusWidget extends ConstraintLayout implements KeyView {
    private static final int dUa;
    private static final int dUb;
    private static final int dUc;
    private int[] dUd;
    private int[] dUe;
    private DJIKey dUf;
    private DJIKey dUg;
    private DJIKey dUh;
    private int dUi;
    private CompassState dUj;
    private RedundancySensorUsedState dUk;
    private KeyPresenter dtQ;
    private DJIKey dtR;
    private DJIKey dzJ;
    private boolean dzK;
    private CompositeDisposable mCompositeDisposable;
    List mSettingUiFlyDescs;
    List mSettingUiFlyValues;
    Group mSettingUiFlycCompassLy2;
    Group mSettingUiFlycCompassLy3;
    List mSettingUiFlycTitles;

    public CompassStatusWidget(Context context0) {
        this(context0, null);
    }

    public CompassStatusWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CompassStatusWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private static Boolean Illllllllllllllllll(Throwable throwable0) throws Exception {
    }

    private void Sss(Boolean boolean0) throws Exception {
    }

    private void aDN() {
    }

    private void aDO() {
    }

    private void aDP() {
    }

    private void initialize(Context context0) {
    }

    public static Boolean lambda$JmVmGBOPd-H6G-uKV9E3bDz3gJo(Throwable throwable0) {
    }

    public static void lambda$WJmUa_98Sa0XcOdyF136QxT01V8(CompassStatusWidget compassStatusWidget0, Boolean boolean0) {
    }

    private void oe(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.isInEditMode()) {
            return;
        }
        this.dtQ.onStart();
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    protected void startCompassCalibrating() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

