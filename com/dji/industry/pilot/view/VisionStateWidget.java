package com.dji.industry.pilot.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.model.Diagnostics.Action;
import com.dji.industry.pilot.domain.model.Diagnostics.Builder;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.Diagnostics.Level;
import com.dji.industry.pilot.domain.model.Diagnostics;
import com.dji.industry.pilot.domain.model.DiagnosticsError;
import com.dji.industry.pilot.utils.VisionUtils;
import com.hwangjr.rxbus.RxBus;
import dji.common.flightcontroller.FlightMode;
import dji.common.flightcontroller.VisionDetectionState;
import dji.common.flightcontroller.VisionSensorPosition;
import dji.common.flightcontroller.flightassistant.ObstacleAvoidanceSensorState;
import dji.common.mission.activetrack.ActiveTrackMode;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;

public class VisionStateWidget extends RelativeLayout implements KeyView {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class AvoidState extends Enum {
        public static final enum AvoidState gKm;
        public static final enum AvoidState gKn;
        public static final enum AvoidState gKo;
        private static final AvoidState[] gKp;

        static {
        }

        private AvoidState(String s, int v) {
            super(s, v);
        }

        public static AvoidState valueOf(String s) {
        }

        public static AvoidState[] values() {
        }
    }

    private static final boolean DEBUG;
    private static final String TAG;
    FlightControllerInteractor csP;
    private Model dFC;
    private DJIKey dTY;
    private KeyPresenter drg;
    private DJIKey eSO;
    private FlightMode eTH;
    KeyManagerDataRepository edR;
    private DJIKey ehT;
    private boolean fbH;
    private DJIKey gJM;
    private DJIKey gJN;
    private DJIKey gJO;
    private DJIKey gJP;
    private DJIKey gJQ;
    private DJIKey gJR;
    private DJIKey gJS;
    private DJIKey gJT;
    private DJIKey gJU;
    private DJIKey gJV;
    private boolean gJW;
    private boolean gJX;
    private boolean gJY;
    private boolean gJZ;
    private boolean gKa;
    private boolean gKb;
    private boolean gKc;
    private AvoidState gKd;
    private ActiveTrackMode gKe;
    private Map gKf;
    private Map gKg;
    private final int gKh;
    private final int gKi;
    private int gKj;
    private ObstacleAvoidanceSensorState gKk;
    protected CompositeDisposable mCompositeDisposable;
    ImageView mVisionIcon;
    TextView mVisionTv;

    static {
    }

    public VisionStateWidget(Context context0) {
    }

    public VisionStateWidget(Context context0, AttributeSet attributeSet0) {
    }

    public VisionStateWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void O00(Long long0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        Action diagnostics$Action1;
        int v;
        String s;
        Action diagnostics$Action0 = Action.Remove;
        if(dJIKey0.equals(this.gJS)) {
            s = "Obstacle Avoidance Disabled. Fly with caution.";
            v = DiagnosticsError.VISION_AVOID.value();
            diagnostics$Action1 = this.gKc ? Action.Remove : Action.Insert;
        }
        else {
            s = null;
            diagnostics$Action1 = diagnostics$Action0;
            v = 0;
        }
        if(s != null) {
            Diagnostics diagnostics0 = new Builder(DiagnosticsType.VISION).ma(-1).mb(v).gv(s).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.ABNORMAL).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diagnostics$Action1).apo();
            RxBus.aWN().post(diagnostics0);
        }
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionSensorPosition visionSensorPosition0) {
        if(visionSensorPosition0 == VisionSensorPosition.NOSE) {
            return VisionUtils.Illllllllllllll(this.dFC).hasAss();
        }
        if(visionSensorPosition0 == VisionSensorPosition.TAIL) {
            return VisionUtils.Illlllllllllll(this.dFC).hasAss();
        }
        if(visionSensorPosition0 == VisionSensorPosition.LEFT) {
            return VisionUtils.Illllllllllll(this.dFC).hasAss();
        }
        return visionSensorPosition0 == VisionSensorPosition.RIGHT ? VisionUtils.Illlllllllll(this.dFC).hasAss() : false;
    }

    private AvoidState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionSensorPosition visionSensorPosition0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionDetectionState visionDetectionState0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMode activeTrackMode0) {
        return activeTrackMode0 == ActiveTrackMode.TRACE || activeTrackMode0 == ActiveTrackMode.SPOTLIGHT || activeTrackMode0 == ActiveTrackMode.SPOTLIGHT_PRO;
    }

    private void aGF() {
    }

    public void ajs() {
    }

    private void atQ() {
    }

    private void bPT() {
    }

    private void bPU() {
    }

    private void bPV() {
    }

    private void bPW() {
    }

    private void bPX() {
    }

    private void bPY() {
        String s = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionSensorPosition.NOSE) == null ? "" : "NOSE state :" + this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionSensorPosition.NOSE).name();
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionSensorPosition.TAIL) != null) {
            s = s + "TAIL state :" + this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionSensorPosition.TAIL).name();
        }
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionSensorPosition.RIGHT) != null) {
            s = s + "RIGHT state :" + this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionSensorPosition.RIGHT).name();
        }
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionSensorPosition.LEFT) != null) {
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append(s);
            stringBuilder0.append("LEFT state :");
            stringBuilder0.append(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionSensorPosition.LEFT).name());
        }
    }

    private boolean checkIsAttiMode(FlightMode flightMode0) {
    }

    private void initView() {
    }

    public static void lambda$JkvS7x99poH4Hsyej5IvNy1j5Hc(VisionStateWidget visionStateWidget0, Long long0) {
    }

    private void mw(String s) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.drg != null) {
            this.aGF();
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onIsVisionUsedChange() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.gJS)) {
            this.gKc = ((Boolean)object0).booleanValue();
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("mAvoidanceEnabled :");
            stringBuilder0.append(this.gKc);
            return;
        }
        if(dJIKey0.equals(this.eSO)) {
            this.eTH = (FlightMode)object0;
            StringBuilder stringBuilder1 = new StringBuilder();
            stringBuilder1.append("FlightMode is :");
            stringBuilder1.append(this.eTH.name());
            return;
        }
        if(dJIKey0.equals(this.gJN)) {
            this.gKe = (ActiveTrackMode)object0;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("mTrackMode is :");
            stringBuilder2.append(this.gKe.name());
            return;
        }
        if(dJIKey0.equals(this.dTY)) {
            this.dFC = (Model)object0;
            return;
        }
        if(dJIKey0.equals(this.gJO)) {
            this.gJY = ((Boolean)object0).booleanValue();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("mFrontOpen :");
            stringBuilder3.append(this.gJY);
            return;
        }
        if(dJIKey0.equals(this.gJP)) {
            this.gJZ = ((Boolean)object0).booleanValue();
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("mBackOpen :");
            stringBuilder4.append(this.gJZ);
            return;
        }
        if(dJIKey0.equals(this.gJQ)) {
            this.gKa = ((Boolean)object0).booleanValue();
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("mLeftOpen :");
            stringBuilder5.append(this.gKa);
            return;
        }
        if(dJIKey0.equals(this.gJR)) {
            this.gKb = ((Boolean)object0).booleanValue();
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append("mRightOpen :");
            stringBuilder6.append(this.gKb);
            return;
        }
        if(dJIKey0.equals(this.gJS)) {
            this.gKc = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.gJU)) {
            this.gJW = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.gJV)) {
            this.gJX = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.ehT)) {
            this.gKk = (ObstacleAvoidanceSensorState)object0;
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.view.VisionStateWidget.1 {
        static final int[] gKl;

        static {
        }
    }

}

