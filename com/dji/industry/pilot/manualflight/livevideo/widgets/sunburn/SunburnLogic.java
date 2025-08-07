package com.dji.industry.pilot.manualflight.livevideo.widgets.sunburn;

import com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.ActionCallback;
import dji.log.DJILog;
import io.reactivex.disposables.CompositeDisposable;

public class SunburnLogic extends BaseLazyWidgetKeyLogic {
    private static final String TAG;
    private int dwT;
    private DJIKey frW;
    private DJIKey frX;
    private Boolean frY;
    private boolean frZ;
    private boolean fsa;
    private CompositeDisposable mCompositeDisposable;

    public SunburnLogic(SunburnLazyWidget sunburnLazyWidget0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void asD() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void biD() {
    }

    public void bjw() {
        DJILog.d("SunburnLogic", "openShutter:", new Object[0]);
        if(KeyManager.getInstance() != null) {
            KeyManager.getInstance().performAction(this.frW, new ActionCallback() {
                final SunburnLogic fsb;

                @Override  // dji.keysdk.callback.ActionCallback
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.keysdk.callback.ActionCallback
                public void onSuccess() {
                }
            }, new Object[0]);
        }
    }

    public void bjx() {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.sunburn.SunburnLogic.2 implements ActionCallback {
            final SunburnLogic fsb;

            com.dji.industry.pilot.manualflight.livevideo.widgets.sunburn.SunburnLogic.2(SunburnLogic sunburnLogic0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void dispose() {
        super.dispose();
        CompositeDisposable compositeDisposable0 = this.mCompositeDisposable;
        if(compositeDisposable0 != null) {
            compositeDisposable0.clear();
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void setCameraKeyIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.framework.lazywidget.BaseLazyWidgetKeyLogic
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

