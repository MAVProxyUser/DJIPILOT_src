package dji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import dji.common.flightcontroller.FlightMode;
import dji.common.flightcontroller.VisionDetectionState.Callback;
import dji.common.flightcontroller.VisionDetectionState;
import dji.common.flightcontroller.VisionSensorPosition;
import dji.common.mission.activetrack.ActiveTrackMode;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.ProductKey;
import dji.thirdparty.rx.Single.OnSubscribe;
import dji.thirdparty.rx.Single;
import dji.thirdparty.rx.SingleSubscriber;
import dji.thirdparty.rx.android.schedulers.AndroidSchedulers;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.schedulers.Schedulers;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.model.base.BaseWidgetAppearances;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class VisionWidget extends DULFrameLayoutWidget implements Callback {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class AvoidState extends Enum {
        public static final enum AvoidState mXW;
        public static final enum AvoidState mXX;
        public static final enum AvoidState mXY;
        private static final AvoidState[] mXZ;

        static {
        }

        private AvoidState(String s, int v) {
            super(s, v);
        }

        public static AvoidState valueOf(String s) {
        }

        public static AvoidState[] values() {
            return (AvoidState[])AvoidState.mXZ.clone();
        }
    }

    private FlightMode flightMode;
    private ImageView mXI;
    private DJIKey mXJ;
    private DJIKey mXK;
    private DJIKey mXL;
    private DJIKey mXM;
    private DJIKey mXN;
    private boolean mXO;
    private AvoidState mXP;
    private ActiveTrackMode mXQ;
    private Map mXR;
    private Map mXS;
    private BaseWidgetAppearances msQ;
    private Model productModel;

    public VisionWidget(Context context0, AttributeSet attributeSet0) {
    }

    private boolean Illl(Model model0) {
    }

    private boolean Illll(Model model0) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionWidget visionWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionWidget visionWidget0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionSensorPosition visionSensorPosition0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionDetectionState visionDetectionState0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionWidget visionWidget0, VisionDetectionState visionDetectionState0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMode activeTrackMode0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionWidget visionWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionWidget visionWidget0, boolean z) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    private void aBb() {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mXK = FlightControllerKey.createFlightAssistantKey("VisionSystemWarning");
        this.Wwwwwwwwwwwwwwwwwww(this.mXK);
        this.mXL = FlightControllerKey.createFlightAssistantKey("CollisionAvoidanceEnabled");
        this.Wwwwwwwwwwwwwwwwwww(this.mXL);
        this.mXM = FlightControllerKey.create("FlightMode");
        this.Wwwwwwwwwwwwwwwwwww(this.mXM);
        this.mXN = FlightControllerKey.createFlightAssistantKey("ActiveTrackMode");
        this.Wwwwwwwwwwwwwwwwwww(this.mXN);
        this.mXJ = ProductKey.create("ModelName");
        this.Wwwwwwwwwwwwwwwwwww(this.mXJ);
        Single.create(new OnSubscribe() {
            final VisionWidget mXT;

            public void call(SingleSubscriber singleSubscriber0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }).delay(1L, TimeUnit.SECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Action1() {
            final VisionWidget mXT;

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        });
    }

    private void bPV() {
    }

    private void bPX() {
    }

    private boolean checkIsAttiMode(FlightMode flightMode0) {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void onIsVisionUsedChange() {
    }

    @Override  // dji.common.flightcontroller.VisionDetectionState$Callback
    public void onUpdate(VisionDetectionState visionDetectionState0) {

        class dji.ui.widget.VisionWidget.3 implements Runnable {
            final VisionWidget mXT;
            final VisionDetectionState mXU;

            dji.ui.widget.VisionWidget.3(VisionWidget visionWidget0, VisionDetectionState visionDetectionState0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void wN(boolean z) {
    }

    class dji.ui.widget.VisionWidget.4 {
        static final int[] mXV;

        static {
        }
    }

}

