package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.NumberUtils;
import dji.common.util.LocationUtils;

public class MissionEditCoordinateView extends FrameLayout {
    public interface OnValueChangedListener {
        void onValueChanged(double arg1, double arg2);
    }

    private static final double fWY;
    private OnValueChangedListener fWZ;
    private String fXa;
    private String fXb;
    LongClickButton mArrowDown;
    LongClickButton mArrowLeft;
    LongClickButton mArrowRight;
    LongClickButton mArrowUp;
    private double mLat;
    EditText mLatEdit;
    private double mLng;
    EditText mLngEdit;

    public MissionEditCoordinateView(Context context0) {
        this(context0, null);
    }

    public MissionEditCoordinateView(Context context0, AttributeSet attributeSet0) {
    }

    public MissionEditCoordinateView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwww(View view0, boolean z) {
    }

    private void Wwwwww(View view0, boolean z) {
    }

    public void Wwwwww(double f, double f1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mLngEdit)) {
            return false;
        }
        double f = NumberUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mLatEdit.getText().toString(), this.mLat);
        double f1 = NumberUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mLngEdit.getText().toString(), this.mLng);
        if(this.fWZ != null && (LocationUtils.checkValidGPSCoordinate(f, f1))) {
            this.fWZ.onValueChanged(f, f1);
            this.fXb = null;
            return false;
        }
        String s = this.fXb;
        if(s != null) {
            this.mLngEdit.setText(s);
            this.fXb = null;
        }
        return false;
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionEditCoordinateView missionEditCoordinateView0, String s) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionEditCoordinateView missionEditCoordinateView0, double f) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionEditCoordinateView missionEditCoordinateView0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionEditCoordinateView missionEditCoordinateView0, String s) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionEditCoordinateView missionEditCoordinateView0, double f) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionEditCoordinateView missionEditCoordinateView0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionEditCoordinateView missionEditCoordinateView0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText editText0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditText editText0) {
    }

    private void bwh() {

        class com.dji.industry.pilot.missionflight.waypoint.widget.MissionEditCoordinateView.1 implements TextWatcher {
            final MissionEditCoordinateView fXc;

            com.dji.industry.pilot.missionflight.waypoint.widget.MissionEditCoordinateView.1(MissionEditCoordinateView missionEditCoordinateView0) {
            }

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
                if(MissionEditCoordinateView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fXc) == null) {
                    MissionEditCoordinateView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fXc, MissionEditCoordinateView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fXc, charSequence0.toString()));
                }
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }
        }


        class com.dji.industry.pilot.missionflight.waypoint.widget.MissionEditCoordinateView.2 implements TextWatcher {
            final MissionEditCoordinateView fXc;

            com.dji.industry.pilot.missionflight.waypoint.widget.MissionEditCoordinateView.2(MissionEditCoordinateView missionEditCoordinateView0) {
            }

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }
        }

    }

    private void bwi() {
    }

    private void bwj() {
    }

    private void bwk() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mLngEdit, false);
    }

    private void bwl() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mLatEdit, false);
    }

    private void bwm() {
    }

    private void jV(boolean z) {
    }

    private String kw(String s) {
    }

    public static void lambda$3VcGSVLtbdk-YkvpHHA_OCXyFSM(MissionEditCoordinateView missionEditCoordinateView0) {
        missionEditCoordinateView0.bwj();
    }

    public static boolean lambda$8se9AdOhlbRxJNIKmPIEP0zgfmM(MissionEditCoordinateView missionEditCoordinateView0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    public static void lambda$KGQsaW9gqI1KG4nn0qGLVaVcsZ4(MissionEditCoordinateView missionEditCoordinateView0) {
    }

    public static void lambda$KoslFXfwfIS2AOysPH2iQPO_eNA(MissionEditCoordinateView missionEditCoordinateView0, View view0, boolean z) {
    }

    public static void lambda$Q1AdiWr2UKg5VoaW0XhcOqrpSNo(MissionEditCoordinateView missionEditCoordinateView0) {
    }

    public static void lambda$UjuwmVKUIhVLkTRfXeC4ZbdZ7hc(MissionEditCoordinateView missionEditCoordinateView0, View view0, boolean z) {
    }

    public static void lambda$ZnIG-vWoN3J2O_ZGYEUy5Xk6iVw(MissionEditCoordinateView missionEditCoordinateView0) {
    }

    public static boolean lambda$yFZbvLK-z6Z5Tb7YnKoWcKPX1f8(MissionEditCoordinateView missionEditCoordinateView0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    void onArrowDownClick() {
    }

    void onArrowLeftClick() {
    }

    @OnClick({0x7F0A02E2})  // id:coordinate_adjust_view_arrow_right
    void onArrowRightClick() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mLngEdit, true);
    }

    @OnClick({0x7F0A02E3})  // id:coordinate_adjust_view_arrow_up
    void onArrowUpClick() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mLatEdit, true);
    }

    public void setEnable(boolean z) {
    }

    public void setLatitude(double f) {
    }

    public void setLongitude(double f) {
        if(LocationUtils.validateLongitude(f)) {
            ToastBox.dh("Invalid Longitude");
            return;
        }
        this.mLng = f;
        this.jV(false);
        this.fXb = null;
    }

    public void setOnValueChangedListener(OnValueChangedListener missionEditCoordinateView$OnValueChangedListener0) {
    }
}

