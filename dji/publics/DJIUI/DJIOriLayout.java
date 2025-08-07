package dji.publics.DJIUI;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import dji.frame.widget.R.styleable;

public class DJIOriLayout extends DJIRelativeLayout {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIDeviceType extends Enum {
        private static final DJIDeviceType[] $VALUES;
        public static final enum DJIDeviceType DJI5_5;
        public static final enum DJIDeviceType Pad;
        public static final enum DJIDeviceType Phone;

        static {
            DJIDeviceType.Phone = new DJIDeviceType("Phone", 0);
            DJIDeviceType.Pad = new DJIDeviceType("Pad", 1);
            DJIDeviceType.DJI5_5 = new DJIDeviceType("DJI5_5", 2);
            DJIDeviceType.$VALUES = new DJIDeviceType[]{DJIDeviceType.Phone, DJIDeviceType.Pad, DJIDeviceType.DJI5_5};
        }

        private DJIDeviceType(String s, int v) {
        }

        public static DJIDeviceType valueOf(String s) {
        }

        public static DJIDeviceType[] values() {
        }
    }

    private static boolean isAllowSetTypeByLayout;
    private static DJIDeviceType mdeviceType;

    static {
    }

    public DJIOriLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        if(this.isInEditMode()) {
            return;
        }
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.DJIDeviceType);
        int v = typedArray0.getInt(styleable.DJIDeviceType_djiDeviceType, 0);
        typedArray0.recycle();
        if(!DJIOriLayout.isAllowSetTypeByLayout) {
            return;
        }
        if(v == 0) {
            DJIOriLayout.mdeviceType = DJIDeviceType.Phone;
            return;
        }
        DJIOriLayout.mdeviceType = DJIDeviceType.Pad;
    }

    public static DJIDeviceType getDeviceType() {
    }

    public static void setDeviceType(DJIDeviceType dJIOriLayout$DJIDeviceType0) {
    }

    public static void setOrientation(Activity activity0, int v) {
        if(activity0.getRequestedOrientation() != v) {
            activity0.setRequestedOrientation(v);
        }
    }

    public static void setOrientationByDevice(Activity activity0) {
    }
}

