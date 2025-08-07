package com.dji.industry.pilot.flightbase.setting.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.ItemViewLoadingBtnText;
import com.dji.industry.pandora.utils.RxUtils;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcControlFlightListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;

public abstract class MultiRcItemViewLoadingBtnText extends ItemViewLoadingBtnText implements MultiRcControlFlightListener {
    private Disposable csu;

    public MultiRcItemViewLoadingBtnText(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.ItemViewLoadingBtnText
    public boolean Ta() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        RxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.csu);
        super.onDetachedFromWindow();
    }

    @Override  // com.dji.industry.pilot.domain.model.MultiRcAuthority$MultiRcControlFlightListener
    public void onMultiRcControlFlightStateChanged(MultiRcAuthority multiRcAuthority0) {
        this.csu = AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.h7U-ukBIzj8brdgF2VBwomvetdc(this));
    }
}

