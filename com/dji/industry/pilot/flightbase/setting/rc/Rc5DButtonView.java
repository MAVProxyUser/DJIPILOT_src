package com.dji.industry.pilot.flightbase.setting.rc;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import butterknife.ButterKnife;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.RemoteControllerKey;
import java.util.Arrays;

public class Rc5DButtonView extends DividerLinearLayout implements OnItemSelectedListener, KeyView {
    static class DefaultActionConfig {
        private int ejx;
        private int ejy;
        private int leftIndex;
        private int rightIndex;

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultActionConfig rc5DButtonView$DefaultActionConfig0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultActionConfig rc5DButtonView$DefaultActionConfig0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultActionConfig rc5DButtonView$DefaultActionConfig0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DefaultActionConfig rc5DButtonView$DefaultActionConfig0) {
            return rc5DButtonView$DefaultActionConfig0.ejx;
        }

        public static DefaultActionConfig aJL() {
            DefaultActionConfig rc5DButtonView$DefaultActionConfig0 = new DefaultActionConfig();
            if(!Arrays.equals(Rc5DButtonView.ejv, Rc5DButtonView.ejp) && !Arrays.equals(Rc5DButtonView.ejv, Rc5DButtonView.ejo)) {
                if(Arrays.equals(Rc5DButtonView.ejv, Rc5DButtonView.ejq)) {
                    rc5DButtonView$DefaultActionConfig0.ejx = Rc5dCustomizationAction.GIMBAL_FORWARDS_DOWN.value();
                    rc5DButtonView$DefaultActionConfig0.ejy = Rc5dCustomizationAction.GIMBAL_FORWARDS_DOWN.value();
                    rc5DButtonView$DefaultActionConfig0.leftIndex = Rc5dCustomizationAction.GIMBAL_FORWARDS_DOWN.value();
                    rc5DButtonView$DefaultActionConfig0.rightIndex = Rc5dCustomizationAction.GIMBAL_FORWARDS_DOWN.value();
                    return rc5DButtonView$DefaultActionConfig0;
                }
                if(Arrays.equals(Rc5DButtonView.ejv, Rc5DButtonView.ejr)) {
                    rc5DButtonView$DefaultActionConfig0.ejx = Rc5dCustomizationAction.GIMBAL_CENTER.value();
                    rc5DButtonView$DefaultActionConfig0.ejy = Rc5dCustomizationAction.GIMBAL_DOWN.value();
                    rc5DButtonView$DefaultActionConfig0.leftIndex = Rc5dCustomizationAction.EV_MINUS.value();
                    rc5DButtonView$DefaultActionConfig0.rightIndex = Rc5dCustomizationAction.EV_ADD.value();
                    return rc5DButtonView$DefaultActionConfig0;
                }
                rc5DButtonView$DefaultActionConfig0.ejx = Rc5dCustomizationAction.GIMBAL_FORWARDS_DOWN.value();
                rc5DButtonView$DefaultActionConfig0.ejy = Rc5dCustomizationAction.GIMBAL_FORWARDS_DOWN.value();
                rc5DButtonView$DefaultActionConfig0.leftIndex = Rc5dCustomizationAction.ZOOM_IN.value();
                rc5DButtonView$DefaultActionConfig0.rightIndex = Rc5dCustomizationAction.ZOOM_OUT.value();
                return rc5DButtonView$DefaultActionConfig0;
            }
            rc5DButtonView$DefaultActionConfig0.ejx = Rc5dCustomizationAction.GIMBAL_FORWARDS_DOWN.value();
            rc5DButtonView$DefaultActionConfig0.ejy = Rc5dCustomizationAction.GIMBAL_FORWARDS_DOWN.value();
            rc5DButtonView$DefaultActionConfig0.leftIndex = Rc5dCustomizationAction.EV_MINUS.value();
            rc5DButtonView$DefaultActionConfig0.rightIndex = Rc5dCustomizationAction.EV_ADD.value();
            return rc5DButtonView$DefaultActionConfig0;
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Rc5dCustomizationAction extends Enum {
        public static final enum Rc5dCustomizationAction AE_LOCK;
        public static final enum Rc5dCustomizationAction APERTURE_ADD;
        public static final enum Rc5dCustomizationAction APERTURE_MINUS;
        public static final enum Rc5dCustomizationAction EV_ADD;
        public static final enum Rc5dCustomizationAction EV_MINUS;
        public static final enum Rc5dCustomizationAction FFC_CALIBRATION;
        public static final enum Rc5dCustomizationAction GIMBAL_CENTER;
        public static final enum Rc5dCustomizationAction GIMBAL_DOWN;
        public static final enum Rc5dCustomizationAction GIMBAL_FORWARDS_DOWN;
        public static final enum Rc5dCustomizationAction GIMBAL_YAW_CENTER;
        public static final enum Rc5dCustomizationAction NAVIGATION;
        public static final enum Rc5dCustomizationAction POINT_FOCUS;
        public static final enum Rc5dCustomizationAction PORTRAIT;
        public static final enum Rc5dCustomizationAction SWITCH_PALETTE;
        public static final enum Rc5dCustomizationAction SWITCH_THERMOMETRIC;
        public static final enum Rc5dCustomizationAction TEMP_ALERT;
        public static final enum Rc5dCustomizationAction UNKNOWN;
        public static final enum Rc5dCustomizationAction ZOOM_IN;
        public static final enum Rc5dCustomizationAction ZOOM_OUT;
        private static final Rc5dCustomizationAction[] ejz;
        private int strId;
        private int value;

        static {
        }

        private Rc5dCustomizationAction(String s, int v, int v1, int v2) {
        }

        public static Rc5dCustomizationAction find(int v) {
        }

        public int resValue() {
        }

        public int value() {
        }

        public static Rc5dCustomizationAction valueOf(String s) {
        }

        public static Rc5dCustomizationAction[] values() {
        }
    }

    private static final String TAG;
    private View bOP;
    SpinnerCell downSpinnerButton;
    private KeyPresenter dtQ;
    private DJIKey egy;
    public static final int eji;
    public static final int ejj;
    public static final int ejk;
    public static final int ejl;
    public static final int ejm;
    public static final String[] ejn;
    public static final String[] ejo;
    public static final String[] ejp;
    public static final String[] ejq;
    public static final String[] ejr;
    private DJIKey ejs;
    private String ejt;
    private String eju;
    private static String[] ejv;
    private static Rc5dCustomizationAction[] ejw;
    SpinnerCell leftSpinnerButton;
    ImageView mRCImageView;
    SpinnerCell rightSpinnerButton;
    SpinnerCell upSpinnerButton;

    static {
    }

    public Rc5DButtonView(Context context0) {
        this(context0, null);
    }

    public Rc5DButtonView(Context context0, AttributeSet attributeSet0) {
    }

    public Rc5DButtonView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public Rc5DButtonView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rc5dCustomizationAction[] arr_rc5DButtonView$Rc5dCustomizationAction, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int[] arr_v, SpinnerCell spinnerCell0) {
        if(v > arr_v.length) {
            v = arr_v.length - 1;
        }
        spinnerCell0.iL(v);
        spinnerCell0.setOnItemSelectedListener(this);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, SpinnerCell spinnerCell0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rc5dCustomizationAction[] arr_rc5DButtonView$Rc5dCustomizationAction, String[] arr_s) {
    }

    private int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rc5dCustomizationAction[] arr_rc5DButtonView$Rc5dCustomizationAction) {
        int[] arr_v = new int[arr_rc5DButtonView$Rc5dCustomizationAction.length];
        for(int v = 0; v < arr_rc5DButtonView$Rc5dCustomizationAction.length; ++v) {
            arr_v[v] = arr_rc5DButtonView$Rc5dCustomizationAction[v].resValue();
        }
        return arr_v;
    }

    private void aJI() {
    }

    private void aJJ() {
    }

    private static Rc5dCustomizationAction[] getDefaultActionList() {
    }

    private static Rc5dCustomizationAction[] getWm220Action() {
    }

    private static Rc5dCustomizationAction[] getWm240Action() {
    }

    private static Rc5dCustomizationAction[] getWm240_1Action() {
    }

    private static Rc5dCustomizationAction[] getWm245DualAction() {
    }

    private static Rc5dCustomizationAction[] getWm245ZoomAction() {
    }

    private static Rc5dCustomizationAction[] getWm247Action() {
    }

    public static void hS(String s) {
    }

    public static void hT(String s) {
        LogUtil.d("Rc5DButtonView", "cameraName:" + s);
        if(s.equalsIgnoreCase(CameraType.DJICameraTypeWM247.name())) {
            Rc5DButtonView.ejw = Rc5DButtonView.getWm247Action();
            Rc5DButtonView.ejv = Rc5DButtonView.ejr;
            return;
        }
        if(s.equalsIgnoreCase(CameraType.DJICameraTypeFC2403.name())) {
            Rc5DButtonView.ejw = Rc5DButtonView.getWm245DualAction();
            Rc5DButtonView.ejv = Rc5DButtonView.ejq;
            return;
        }
        if(s.equalsIgnoreCase(CameraType.DJICameraTypeFC245_IMX477.name())) {
            Rc5DButtonView.ejw = Rc5DButtonView.getWm245ZoomAction();
            Rc5DButtonView.ejv = Rc5DButtonView.ejp;
            return;
        }
        if(s.equalsIgnoreCase(CameraType.DJICameraTypeFC240.name())) {
            Rc5DButtonView.ejw = Rc5DButtonView.getWm240Action();
            Rc5DButtonView.ejv = Rc5DButtonView.ejo;
            return;
        }
        if(s.equalsIgnoreCase(CameraType.DJICameraTypeFC240_1.name())) {
            Rc5DButtonView.ejw = Rc5DButtonView.getWm240_1Action();
            Rc5DButtonView.ejv = Rc5DButtonView.ejo;
            return;
        }
        Rc5DButtonView.ejw = Rc5DButtonView.getWm220Action();
        Rc5DButtonView.ejv = Rc5DButtonView.ejn;
    }

    public boolean hU(String s) {
    }

    private void hV(String s) {
    }

    private void init() {
        if(this.isInEditMode()) {
            return;
        }
        this.setVisibility(8);
        this.bOP = LayoutInflater.from(this.getContext()).inflate(0x7F0D02B9, this, true);  // layout:setting_ui_rc_5d_button
        ButterKnife.bind(this);
        this.dtQ = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.egy = RemoteControllerKey.create("DisplayName");
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.egy);
        this.ejs = CameraKey.create("CameraType");
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ejs);
    }

    public static void lambda$FDf7aQLdoPyqECS1rEpH-j-EkQQ(Rc5DButtonView rc5DButtonView0, int v, int[] arr_v, SpinnerCell spinnerCell0) {
        rc5DButtonView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, arr_v, spinnerCell0);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
        if(v == v1) {
            return;
        }
        CharSequence charSequence0 = null;
        if(Rc5DButtonView.ejv != null && Rc5DButtonView.ejv.length > 0) {
            if(spinnerCell0.equals(this.upSpinnerButton)) {
                charSequence0 = Rc5DButtonView.ejv[0];
            }
            else if(spinnerCell0.equals(this.downSpinnerButton)) {
                charSequence0 = Rc5DButtonView.ejv[1];
            }
            else if(spinnerCell0.equals(this.leftSpinnerButton)) {
                charSequence0 = Rc5DButtonView.ejv[2];
            }
            else if(spinnerCell0.equals(this.rightSpinnerButton)) {
                charSequence0 = Rc5DButtonView.ejv[3];
            }
        }
        if(!TextUtils.isEmpty(charSequence0)) {
            Rc5dCustomizationAction[] arr_rc5DButtonView$Rc5dCustomizationAction = Rc5DButtonView.ejw;
            if(arr_rc5DButtonView$Rc5dCustomizationAction != null && v1 < arr_rc5DButtonView$Rc5dCustomizationAction.length) {
                SharedPreferencesUtil.putInt(((String)charSequence0), arr_rc5DButtonView$Rc5dCustomizationAction[v1].value(), true);
            }
        }
    }

    public static Rc5dCustomizationAction pe(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

