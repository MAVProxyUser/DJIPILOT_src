package dji.sdksharedlib.demo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class EasyBinderDemoView extends View implements DJIParamAccessListener {
    private volatile boolean lLN;
    private DJISDKCacheKey lLO;

    public EasyBinderDemoView(Context context0, AttributeSet attributeSet0) {
    }

    public void bindData() {
        if(this.lLN) {
            return;
        }
        this.lLN = true;
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.lLO);
    }

    private void dQZ() {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lLO);
    }

    public void dRa() {
        if(!this.lLN) {
            return;
        }
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.lLN = false;
    }

    @Override  // android.view.View
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
        this.dRa();
        super.onDetachedFromWindow();
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }
}

