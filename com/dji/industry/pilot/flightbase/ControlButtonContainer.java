package com.dji.industry.pilot.flightbase;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcControlFlightListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundStep;
import dji.keysdk.DJIKey;
import dji.ui.widget.ReturnHomeWidget;
import dji.ui.widget.TakeOffWidget;

public class ControlButtonContainer extends ConstraintLayout implements KeyView {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class DisplayState extends Enum {
        public static final enum DisplayState drA;
        public static final enum DisplayState drB;
        public static final enum DisplayState drC;
        public static final enum DisplayState drD;
        public static final enum DisplayState drE;
        public static final enum DisplayState drF;
        public static final enum DisplayState drG;
        public static final enum DisplayState drH;
        public static final enum DisplayState drI;
        public static final enum DisplayState drJ;
        public static final enum DisplayState drK;
        public static final enum DisplayState drL;
        private static final DisplayState[] drM;
        public static final enum DisplayState drt;
        public static final enum DisplayState dru;
        public static final enum DisplayState drv;
        public static final enum DisplayState drw;
        public static final enum DisplayState drx;
        public static final enum DisplayState dry;
        public static final enum DisplayState drz;
        int state;

        static {
        }

        private DisplayState(String s, int v, int[] arr_v) {
        }

        boolean mJ(int v) {
        }

        public static DisplayState valueOf(String s) {
        }

        public static DisplayState[] values() {
        }
    }

    private static final int dqU;
    private static final int dqV;
    private static final int dqW;
    private static final int dqX;
    private static final int dqY;
    private static final int dqZ;
    private static final int dra;
    private static final int drb;
    private static final int drc;
    private static final int drd;
    private static final int dre;
    private static final int drf;
    private KeyPresenter drg;
    private DJIKey drh;
    private DJIKey dri;
    private DJIKey drj;
    private DJIKey drk;
    private boolean drl;
    private boolean drm;
    private boolean drn;
    private MissionWorkMode dro;
    private boolean drp;
    private GoAroundStep drq;
    private MultiRcControlFlightListener drr;
    View mEditBtn;
    View mGoAroundStartBtn;
    View mGoAroundStopBtn;
    private boolean mIsConnected;
    View mPauseBtn;
    View mPreciseNextBtn;
    View mResumeBtn;
    ReturnHomeWidget mReturnHomeBtn;
    View mSaveBtn;
    View mSelectCancelBtn;
    View mStartBtn;
    View mStopBtn;
    TakeOffWidget mTakeOffBtn;

    public ControlButtonContainer(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, -1);
    }

    public ControlButtonContainer(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, DisplayState controlButtonContainer$DisplayState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcAuthority multiRcAuthority0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayState controlButtonContainer$DisplayState0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionWorkMode missionWorkMode0, boolean z) {
    }

    public void asa() {
    }

    private void initialize(Context context0) {
    }

    public static void lambda$LjEktUQlqzGsOc5BBBAlJnyoiJQ(ControlButtonContainer controlButtonContainer0, MultiRcAuthority multiRcAuthority0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        this.drg.onStop();
        super.onDetachedFromWindow();
        MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.drr);
        this.drr = null;
    }

    private void setButtonConnectionState(boolean z) {
    }

    public void setGoAroundStep(GoAroundStep goAroundStep0) {
        this.drq = goAroundStep0;
        this.update();
    }

    public void setWorkMode(MissionWorkMode missionWorkMode0) {
        LogUtil.saveLog("ControlButtonContainer", "set work mode " + missionWorkMode0);
        this.dro = missionWorkMode0;
        this.update();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    private void update() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.ControlButtonContainer.1 {
        static final int[] drs;

        static {
        }
    }

}

