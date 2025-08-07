package com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget;

import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;

public abstract class BaseLazyWidgetKeyLogic implements KeyView {
    protected KeyPresenter drg;
    protected BaseLazyWidget flb;

    public BaseLazyWidgetKeyLogic(BaseLazyWidget baseLazyWidget0) {
        this.flb = baseLazyWidget0;
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
    }

    public abstract void asD();

    public void biD() {
    }

    public void biE() {
    }

    public void dispose() {
    }

    public abstract void setCameraKeyIndex(int arg1);

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public abstract void transformValue(DJIKey arg1, Object arg2);

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public abstract void updateWidget(DJIKey arg1, Object arg2);
}

