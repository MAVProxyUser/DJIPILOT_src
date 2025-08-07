package com.dji.industry.pilot.manualflight.livevideo.widgets.accessory;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import com.dji.industry.pilot.domain.event.RCButtonEvent;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class SearchlightLEDButton extends AccessoryButton implements View.OnClickListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class TemperatureState extends Enum {
        public static final enum TemperatureState fhV;
        public static final enum TemperatureState fhW;
        public static final enum TemperatureState fhX;
        private static final TemperatureState[] fhY;

        static {
            TemperatureState.fhV = new TemperatureState("NORMAL", 0);
            TemperatureState.fhW = new TemperatureState("HIGH", 1);
            TemperatureState.fhX = new TemperatureState("TOO_HIGH", 2);
            TemperatureState.fhY = new TemperatureState[]{TemperatureState.fhV, TemperatureState.fhW, TemperatureState.fhX};
        }

        private TemperatureState(String s, int v) {
        }

        public static TemperatureState valueOf(String s) {
        }

        public static TemperatureState[] values() {
            return (TemperatureState[])TemperatureState.fhY.clone();
        }
    }

    private DJIKey dUO;
    private boolean duD;
    private static final int fhG;
    private static final int fhH;
    private static final int fhI;
    private static final int fhJ;
    private DJIKey fhK;
    private DJIKey fhL;
    private TemperatureState fhM;
    private float fhN;
    private float fhO;
    private int fhP;
    private boolean fhQ;
    private boolean fhR;
    private boolean fhS;
    private Disposable fhT;
    private Disposable fhU;
    private DJIKey fhy;
    private CompositeDisposable mCompositeDisposable;

    public SearchlightLEDButton(Context context0) {
    }

    public SearchlightLEDButton(Context context0, AttributeSet attributeSet0) {
    }

    public SearchlightLEDButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void QQO(Boolean boolean0) throws Exception {
        this.setEnabled(true);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TemperatureState searchlightLEDButton$TemperatureState0) {
    }

    private void Xxxxxxxxxxx(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.AccessoryButton
    protected void ajs() {
    }

    private void bhK() {
    }

    private void bhL() {
    }

    private void bhM() {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.AccessoryButton
    protected void initView() {
    }

    public static void lambda$J-LvT5mPKy5_h7eLBei5qTJNrsw(SearchlightLEDButton searchlightLEDButton0) {
    }

    public static void lambda$_V052naqc_EctpD_KaP010BwZN0(SearchlightLEDButton searchlightLEDButton0) {
    }

    public static void lambda$go_gMF9ep07EEH1V4pZvvWZ0Jno(SearchlightLEDButton searchlightLEDButton0, Boolean boolean0) {
    }

    public static void lambda$j7zibR6N3TMc_NKwERwaw3BroMw(SearchlightLEDButton searchlightLEDButton0, Throwable throwable0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.AccessoryButton
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.AccessoryButton
    protected void onDetachedFromWindow() {
    }

    public void onEventSearchLightRCButton(RCButtonEvent rCButtonEvent0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.AccessoryButton
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.AccessoryButton
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

