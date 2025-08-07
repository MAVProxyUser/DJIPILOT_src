package dji.midware.usb.P3;

import android.os.Handler;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.model.P3.DataDm368GetParams;
import dji.midware.data.model.P3.DataDm368GetPushStatus;
import dji.midware.data.model.extension.DataOsdConfigEx;
import dji.midware.interfaces.DJIDataCallBack;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class LB2VideoController {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DualType extends Enum {
        public static final enum DualType AV;
        public static final enum DualType HDMI;
        public static final enum DualType MIX;
        private static final DualType[] lnY;

        static {
            DualType.HDMI = new DualType("HDMI", 0);
            DualType.AV = new DualType("AV", 1);
            DualType.MIX = new DualType("MIX", 2);
            DualType.lnY = new DualType[]{DualType.HDMI, DualType.AV, DualType.MIX};
        }

        private DualType(String s, int v) {
        }

        public static DualType valueOf(String s) {
            return (DualType)Enum.valueOf(DualType.class, s);
        }

        public static DualType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class EncodeMode extends Enum {
        public static final enum EncodeMode DEFAULT;
        public static final enum EncodeMode DUAL;
        public static final enum EncodeMode NONE;
        public static final enum EncodeMode SINGLE;
        private static final EncodeMode[] lnZ;

        static {
            EncodeMode.DEFAULT = new EncodeMode("DEFAULT", 0);
            EncodeMode.SINGLE = new EncodeMode("SINGLE", 1);
            EncodeMode.DUAL = new EncodeMode("DUAL", 2);
            EncodeMode.NONE = new EncodeMode("NONE", 3);
            EncodeMode.lnZ = new EncodeMode[]{EncodeMode.DEFAULT, EncodeMode.SINGLE, EncodeMode.DUAL, EncodeMode.NONE};
        }

        private EncodeMode(String s, int v) {
        }

        public static EncodeMode valueOf(String s) {
        }

        public static EncodeMode[] values() {
            return (EncodeMode[])EncodeMode.lnZ.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SingleType extends Enum {
        public static final enum SingleType EXT;
        public static final enum SingleType LB;
        public static final enum SingleType MIX;
        private static final SingleType[] loa;

        static {
        }

        private SingleType(String s, int v) {
        }

        public static SingleType valueOf(String s) {
        }

        public static SingleType[] values() {
        }
    }

    private static final String TAG;
    private Handler handler;
    private DJIDataCallBack lnP;
    DataDm368GetParams lnQ;
    private static LB2VideoController lnR;
    private EncodeMode lnS;
    private SingleType lnT;
    private DualType lnU;
    private int lnV;
    private int lnW;
    private Runnable runnable;

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LB2VideoController lB2VideoController0) {
    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LB2VideoController lB2VideoController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LB2VideoController lB2VideoController0) {
    }

    private boolean dIa() {
    }

    private boolean dIb() {
    }

    private void dIc() {
    }

    private void dId() {
    }

    public void dIe() {
    }

    public SingleType dIf() {
    }

    public DualType dIg() {
    }

    public EncodeMode dIh() {
    }

    public int dIi() {
    }

    public int dIj() {
    }

    public static LB2VideoController getInstance() {
    }

    private void init() {
    }

    public static void log(String s) {
    }

    public void onEvent3BackgroundThread(ProductType productType0) {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {

        class dji.midware.usb.P3.LB2VideoController.3 implements DJIDataCallBack {
            final LB2VideoController lnX;

            dji.midware.usb.P3.LB2VideoController.3(LB2VideoController lB2VideoController0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void onEvent3BackgroundThread(DataDm368GetPushStatus dataDm368GetPushStatus0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataOsdConfigEx dataOsdConfigEx0) {
        this.updateValue();
    }

    private void updateValue() {
    }

    class dji.midware.usb.P3.LB2VideoController.2 implements Runnable {
        final LB2VideoController lnX;

        dji.midware.usb.P3.LB2VideoController.2(LB2VideoController lB2VideoController0) {
        }

        @Override
        public void run() {
        }
    }


    class dji.midware.usb.P3.LB2VideoController.1 implements DJIDataCallBack {
        final LB2VideoController lnX;

        dji.midware.usb.P3.LB2VideoController.1(LB2VideoController lB2VideoController0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onFailure(Ccode ccode0) {
        }

        @Override  // dji.midware.interfaces.DJIDataCallBack
        public void onSuccess(Object object0) {
        }
    }

}

