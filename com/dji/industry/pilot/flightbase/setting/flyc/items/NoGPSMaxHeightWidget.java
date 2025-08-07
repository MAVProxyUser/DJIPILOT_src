package com.dji.industry.pilot.flightbase.setting.flyc.items;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.cell.TabSelectCell.OnTabChangeListener;
import com.dji.industry.pandora.uikit.widget.cell.TabSelectCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.hwangjr.rxbus.RxBus;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class NoGPSMaxHeightWidget extends TabSelectCell implements OnTabChangeListener, KeyView {
    private DJIKey dUE;
    private DJIKey dUF;
    private SimpleDialog dUG;
    private List dUH;
    private int[] dUI;
    private KeyPresenter drg;
    private CompositeDisposable mCompositeDisposable;

    public NoGPSMaxHeightWidget(Context context0) {
    }

    public NoGPSMaxHeightWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public NoGPSMaxHeightWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            this.updateWidget(this.dUE, Integer.valueOf(this.dUI[v]));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.TabSelectCell$OnTabChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TabSelectCell tabSelectCell0, int v, int v1) {
    }

    private void aDR() {
    }

    private void init() {
    }

    public static void lambda$-Yqj5d82nifLQBPoBc8e2Z4CMJU(NoGPSMaxHeightWidget noGPSMaxHeightWidget0, int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$4TjepbabBmU_0UXGCO_RJc3QQes(NoGPSMaxHeightWidget noGPSMaxHeightWidget0, int v, Boolean boolean0) {
    }

    public static void lambda$Eoj4419Rsk5A6S7SMI8Q9kA3e30(NoGPSMaxHeightWidget noGPSMaxHeightWidget0, int v, Boolean boolean0) {
        noGPSMaxHeightWidget0.Wwwwwwwwwwwwwwwwwwww(v, boolean0);
    }

    public static void lambda$m2xFJv2WJuOEP9k9YP-zapGPTrw(NoGPSMaxHeightWidget noGPSMaxHeightWidget0, DialogInterface dialogInterface0) {
    }

    public static void lambda$s71NhC25LtkCOJ1CGruWNguifo8(NoGPSMaxHeightWidget noGPSMaxHeightWidget0, int v, int v1, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private int og(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
        RxBus.aWN().unregister(this);
        super.onDetachedFromWindow();
    }

    public void onEventUnitChanged(Integer integer0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

