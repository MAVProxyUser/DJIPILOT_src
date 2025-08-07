package dji.ui.base;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.TextView;
import dji.keysdk.DJIKey;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.utils.DJIUnitUtil.UnitType;
import java.text.DecimalFormat;

public abstract class DULMetricWidget extends DULFrameLayoutWidget {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class UIStyle extends Enum {
        public static final enum UIStyle ANIMATED;
        public static final enum UIStyle PLAIN;
        private static final UIStyle[] msY;

        static {
        }

        private UIStyle(String s, int v) {
        }

        public static UIStyle valueOf(String s) {
            return (UIStyle)Enum.valueOf(UIStyle.class, s);
        }

        public static UIStyle[] values() {
        }
    }

    static final String TAG;
    protected TextView cfh;
    protected TextView mrE;
    protected static UnitType msF;
    static final String msO;
    protected UIStyle msP;
    protected BaseWidgetAppearances msQ;
    protected TextView msR;
    protected float msS;
    protected float msT;
    protected float msU;
    private DecimalFormat msV;
    private static String msW;
    private static String msX;

    static {
    }

    public DULMetricWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(this.mrE != null) {
            if(this.getValue().equals("NaN")) {
                this.mrE.setText("0.0");
                return;
            }
            this.mrE.setText(this.getValue());
        }
    }

    protected String getTitle() {
    }

    protected String getUnitString() {
    }

    protected String getValue() {
    }

    protected double getValueFromMetricValue() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    protected BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
        if((parcelable0 instanceof Bundle)) {
            super.onRestoreInstanceState(((Bundle)parcelable0).getParcelable(DULMetricWidget.msX));
            this.msU = ((Bundle)parcelable0).getFloat(DULMetricWidget.msW);
            return;
        }
        super.onRestoreInstanceState(parcelable0);
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    public void setDecimalFormat(String s) {
    }

    public void setMetricMaxValue(float f) {
    }

    public void setMetricMinValue(float f) {
    }

    public void setWidgetStyle(UIStyle dULMetricWidget$UIStyle0) {
    }

    public static void setWidgetUnitType(UnitType dJIUnitUtil$UnitType0) {
    }
}

