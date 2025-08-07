package dji.sdksharedlib.demo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.SeekBar;
import dji.common.camera.SettingsDefinitions.ISO;
import dji.sdksharedlib.extension.TrackKeyModel;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class EasyTrackKeyDemoView extends View implements DJIParamAccessListener {
    private TrackKeyModel lLR;
    private SeekBar mSeekBar;

    public EasyTrackKeyDemoView(Context context0, AttributeSet attributeSet0) {

        class dji.sdksharedlib.demo.EasyTrackKeyDemoView.1 extends TrackKeyModel {
            final EasyTrackKeyDemoView lLS;

            dji.sdksharedlib.demo.EasyTrackKeyDemoView.1(EasyTrackKeyDemoView easyTrackKeyDemoView0, DJISDKCacheKey dJISDKCacheKey0, DJIParamAccessListener dJIParamAccessListener0) {
            }

            public ISO dRc() {
            }

            @Override  // dji.sdksharedlib.extension.TrackKeyModel
            public Object getValue() {
                return this.dRc();
            }
        }

    }

    static TrackKeyModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EasyTrackKeyDemoView easyTrackKeyDemoView0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ISO settingsDefinitions$ISO0) {
        if(ISO.ISO_100 == settingsDefinitions$ISO0) {
            return 0;
        }
        return ISO.ISO_200 == settingsDefinitions$ISO0 ? 1 : 0;
    }

    static ISO Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EasyTrackKeyDemoView easyTrackKeyDemoView0) {
    }

    private ISO dRb() {
        switch(this.mSeekBar.getProgress()) {
            case 0: {
                return ISO.ISO_100;
            }
            case 1: {
                return ISO.ISO_200;
            }
            default: {
                return ISO.ISO_100;
            }
        }
    }

    @Override  // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.lLR.bindData();
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {

        class dji.sdksharedlib.demo.EasyTrackKeyDemoView.2 implements SeekBar.OnSeekBarChangeListener {
            final EasyTrackKeyDemoView lLS;

            dji.sdksharedlib.demo.EasyTrackKeyDemoView.2() {
                EasyTrackKeyDemoView.this = easyTrackKeyDemoView0;
                super();
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar0, int v, boolean z) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar0) {
            }

            @Override  // android.widget.SeekBar$OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }
}

