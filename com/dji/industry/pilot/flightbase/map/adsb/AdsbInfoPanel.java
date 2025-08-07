package com.dji.industry.pilot.flightbase.map.adsb;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.flightcontroller.adsb.AirSenseAirplaneState;
import dji.keysdk.DJIKey;

public class AdsbInfoPanel extends ImageView implements KeyView, OnHideListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AdsbMarginTopMode extends Enum {
        public static final enum AdsbMarginTopMode MAX;
        public static final enum AdsbMarginTopMode MINI;
        public static final enum AdsbMarginTopMode NO;
        private static final AdsbMarginTopMode[] dHm;

        static {
        }

        private AdsbMarginTopMode(String s, int v) {
        }

        public static AdsbMarginTopMode valueOf(String s) {
        }

        public static AdsbMarginTopMode[] values() {
        }
    }

    private static final String TAG;
    private AirSenseAirplaneState[] cKT;
    private AdsbListView dHh;
    private DJIKey dHi;
    private DJIKey dHj;
    private boolean dHk;
    private AdsbMarginTopMode dHl;
    private KeyPresenter drg;
    private boolean duD;
    private boolean mShow;

    public AdsbInfoPanel(Context context0) {
        this(context0, null);
    }

    public AdsbInfoPanel(Context context0, AttributeSet attributeSet0) {
    }

    public AdsbInfoPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void ad(View view0) {
    }

    private void atd() {
    }

    private void ayi() {
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(-2, -2);
        int[] arr_v = this.getLocationOnScreen();
        relativeLayout$LayoutParams0.setMargins(arr_v[0], arr_v[1], 0, 0);
        this.setLayoutParams(relativeLayout$LayoutParams0);
    }

    private void ayj() {
    }

    private int[] getLocationOnScreen() {
    }

    private void initialize() {
    }

    public static void lambda$rOMWtdcyN10Mft5MEdUt67HX0OE(AdsbInfoPanel adsbInfoPanel0, View view0) {
    }

    public void onActionBarButtonChecked(Boolean boolean0) {
    }

    public void onAirplaneMarkerClick(String s) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    public void onEventUnitChanged(Integer integer0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.adsb.AdsbListView$OnHideListener
    public void onHide() {
    }

    public void setFullScreen(boolean z) {
    }

    public void setPaddingMode(AdsbMarginTopMode adsbInfoPanel$AdsbMarginTopMode0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

