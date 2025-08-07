package com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;
import com.dji.industry.pandora.uikit.widget.TabModeWidget.OnTabChangeListener;
import com.dji.industry.pandora.uikit.widget.TabModeWidget;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import dji.common.remotecontroller.AircraftMappingStyle;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class RcStickModeView extends DividerLinearLayout implements OnTabChangeListener, KeyView {
    private KeyPresenter dtQ;
    private DJIKey ekY;
    private AircraftMappingStyle enA;
    private final int enu;
    private final int env;
    private final int enw;
    private final int enx;
    private final int[][] eny;
    private final int[][] enz;
    private CompositeDisposable mCompositeDisposable;
    RcModeItemListView mLeftStickHorizontalView;
    RcModeItemListView mLeftStickVerticalView;
    LinearLayout mMappingRectangle;
    TabModeWidget mRcTabModeWidget;
    RcModeItemListView mRightStickHorizontalView;
    RcModeItemListView mRightStickVerticalView;

    public RcStickModeView(Context context0) {
    }

    public RcStickModeView(Context context0, AttributeSet attributeSet0) {
    }

    public RcStickModeView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public RcStickModeView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcStickModeView rcStickModeView0) {
    }

    static KeyPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcStickModeView rcStickModeView0) {
        return rcStickModeView0.dtQ;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftMappingStyle aircraftMappingStyle0) {
    }

    static AircraftMappingStyle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcStickModeView rcStickModeView0, int v) {
    }

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcStickModeView rcStickModeView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcStickModeView rcStickModeView0, AircraftMappingStyle aircraftMappingStyle0) {
    }

    static AircraftMappingStyle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcStickModeView rcStickModeView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcStickModeView rcStickModeView0, int v) {
    }

    private void init() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.TabModeWidget$OnTabChangeListener
    public void onTabChanged(int v, int v1) {

        class com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget.RcStickModeView.1 implements OnClickListener {
            final int enB;
            final RcStickModeView enC;

            com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget.RcStickModeView.1(RcStickModeView rcStickModeView0, int v) {
            }

            private void Ccccccccccc(Boolean boolean0) throws Exception {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }

            public static void lambda$nk81D-Bpb_Kt4LznLk_VOf59d90(com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget.RcStickModeView.1 rcStickModeView$10, Boolean boolean0) {
                rcStickModeView$10.Ccccccccccc(boolean0);
            }
        }

    }

    private AircraftMappingStyle pn(int v) {
        switch(v) {
            case 0: {
                return AircraftMappingStyle.STYLE_1;
            }
            case 1: {
                return AircraftMappingStyle.STYLE_2;
            }
            case 2: {
                return AircraftMappingStyle.STYLE_3;
            }
            default: {
                return AircraftMappingStyle.UNKNOWN;
            }
        }
    }

    private void po(int v) {
    }

    protected void pp(int v) {
        this.mLeftStickVerticalView.setActionImgRes(this.eny[v][0]);
        this.mLeftStickHorizontalView.setActionImgRes(this.eny[v][1]);
        this.mRightStickVerticalView.setActionImgRes(this.eny[v][2]);
        this.mRightStickHorizontalView.setActionImgRes(this.eny[v][3]);
        this.mLeftStickVerticalView.setActionImgVisibility(0);
        this.mLeftStickHorizontalView.setActionImgVisibility(0);
        this.mRightStickVerticalView.setActionImgVisibility(0);
        this.mRightStickHorizontalView.setActionImgVisibility(0);
        this.mLeftStickVerticalView.setTextRes(this.enz[v][0]);
        this.mLeftStickHorizontalView.setTextRes(this.enz[v][1]);
        this.mRightStickVerticalView.setTextRes(this.enz[v][2]);
        this.mRightStickHorizontalView.setTextRes(this.enz[v][3]);
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget.RcStickModeView.2 {
        static final int[] ekZ;

        static {
            com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget.RcStickModeView.2.ekZ = new int[AircraftMappingStyle.values().length];
            try {
                com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget.RcStickModeView.2.ekZ[AircraftMappingStyle.STYLE_1.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget.RcStickModeView.2.ekZ[AircraftMappingStyle.STYLE_2.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget.RcStickModeView.2.ekZ[AircraftMappingStyle.STYLE_3.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget.RcStickModeView.2.ekZ[AircraftMappingStyle.STYLE_CUSTOM.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

