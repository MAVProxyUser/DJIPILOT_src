package com.dji.industry.pilot.tracking.smarttrack.view;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.RelativeLayout;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.LensIndex;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcGimbalStateListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.tracking.TrackingLiveStreamModel.CameraListener;
import com.dji.industry.pilot.tracking.TrackingLiveStreamModel;
import com.dji.industry.pilot.tracking.smarttrack.SmartTrackCommands.SelectManualTarget;
import com.dji.industry.pilot.tracking.smarttrack.SmartTrackService;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import dji.common.flightcontroller.flightassistant.SmartTrackInfo;
import dji.common.flightcontroller.flightassistant.SmartTrackState;
import dji.common.flightcontroller.flightassistant.SmartTrackSubMode;
import dji.common.flightcontroller.flightassistant.SmartTrackTargetMode;
import dji.common.flightcontroller.flightassistant.SmartTrackTrackInfo;
import dji.keysdk.DJIKey;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;

public class SmartTrackView extends RelativeLayout implements KeyView {
    class ViewModel {
        private CompositeDisposable cCd;
        private TrackingLiveStreamModel dyf;
        private MultiRcGimbalStateListener gpW;
        final SmartTrackView grH;
        private ViewState grI;

        private ViewModel(SmartTrackView smartTrackView0) {
        }

        ViewModel(SmartTrackView smartTrackView0, com.dji.industry.pilot.tracking.smarttrack.view.SmartTrackView.1 smartTrackView$10) {
        }

        private static void E(Throwable throwable0) throws Exception {
        }

        private static void F(Throwable throwable0) throws Exception {
        }

        private static void G(Throwable throwable0) throws Exception {
            LogUtil.saveLog("SmartTrack", "confirm target fail " + throwable0.getMessage());
        }

        private static void H(Throwable throwable0) throws Exception {
            LogUtil.saveLog("SmartTrack", "track auto target fail " + throwable0.getMessage());
        }

        private void Wwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackView$ViewModel0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackInfo smartTrackInfo0) throws Exception {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackView$ViewModel0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackView$ViewModel0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackView$ViewModel0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackView$ViewModel0) {
            smartTrackView$ViewModel0.bFb();
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackView$ViewModel0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackView$ViewModel0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcAuthority multiRcAuthority0) {
            LogUtil.saveLog("SmartTrack", "MultiRcGimbalStateChange hasControl " + MultiRcManager.getInstance().Mm(this.dyf.getCameraIndex()));
            AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.SmartTrackView.ViewModel.QLBwHU-YI00XipVfjcRm4Ktzy2g(this));
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackView$ViewModel0, int v) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackView$ViewModel0, CameraIndex cameraIndex0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackView$ViewModel0, ViewState swappableLayout$ViewState0) {
        }

        private void aa(CameraIndex cameraIndex0) {
        }

        private boolean bDH() {
        }

        private boolean bEW() {
        }

        private boolean bEX() {
        }

        private void bEY() {
        }

        private void bEZ() {
            if((SmartTrackView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.grH).bEW()) && (SmartTrackService.getInstance().bEN())) {
                SmartTrackView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.grH);
                return;
            }
            SmartTrackView.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.grH);
        }

        private void bFa() {
        }

        private void bFb() {
            Scheduler scheduler0 = AndroidSchedulers.eiu();
            -..Lambda.SmartTrackView.ViewModel.pNQn2Aok_8SBUZrxpfnDK_tgY6c -$$Lambda$SmartTrackView$ViewModel$pNQn2Aok_8SBUZrxpfnDK_tgY6c0 = new -..Lambda.SmartTrackView.ViewModel.pNQn2Aok_8SBUZrxpfnDK_tgY6c(this);
            this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(SmartTrackService.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SelectManualTarget(this.bFe())).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(scheduler0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(-$$Lambda$SmartTrackView$ViewModel$pNQn2Aok_8SBUZrxpfnDK_tgY6c0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.SmartTrackView.ViewModel.8TNc_qmiliiwgWNsSlS37w0ZSQU.INSTANCE, -..Lambda.SmartTrackView.ViewModel.90lMW15McQELJNdIx3qgeMUlh3o.INSTANCE));
        }

        private void bFc() {
        }

        private SmartTrackSubMode bFd() {
        }

        private RectF bFe() {
        }

        private static void bFf() throws Exception {
        }

        private static void bFg() throws Exception {
        }

        private void bFh() throws Exception {
        }

        private void bFi() throws Exception {
        }

        private void bFj() throws Exception {
            LogUtil.saveLog("SmartTrack", "track auto target success ");
            this.vX(0);
        }

        private List cC(List list0) {
            if(list0 != null) {
                List list1 = new ArrayList(list0.size());
                for(Object object0: list0) {
                    SmartTrackTrackInfo smartTrackTrackInfo0 = (SmartTrackTrackInfo)object0;
                    AutoTrackObject smartTrackObjectView$AutoTrackObject0 = new AutoTrackObject();
                    if(smartTrackTrackInfo0.getBoundInfo() == null) {
                        continue;
                    }
                    smartTrackObjectView$AutoTrackObject0.gqN = smartTrackTrackInfo0.getBoundInfo().toRect();
                    smartTrackObjectView$AutoTrackObject0.index = smartTrackTrackInfo0.getId();
                    list1.add(smartTrackObjectView$AutoTrackObject0);
                }
                return list1;
            }
            return null;
        }

        private void cD(List list0) throws Exception {
        }

        private void cE(List list0) throws Exception {
        }

        public static List lambda$4EBk-fqNLFAsJEBZgNYmJ1lvvwc(ViewModel smartTrackView$ViewModel0, List list0) {
        }

        public static void lambda$8TNc_qmiliiwgWNsSlS37w0ZSQU() {
        }

        public static void lambda$90lMW15McQELJNdIx3qgeMUlh3o(Throwable throwable0) {
            ViewModel.F(throwable0);
        }

        public static void lambda$AubAjJCX9MsJc3Z67VJm5lklyKs(ViewModel smartTrackView$ViewModel0, List list0) {
        }

        public static void lambda$BYfscoHkDWdaYj3Q6cakOVc0PjY(ViewModel smartTrackView$ViewModel0) {
        }

        public static void lambda$EtT5xIEbzr2fZ_NWqrU1bnHGgXE() {
        }

        public static void lambda$QLBwHU-YI00XipVfjcRm4Ktzy2g(ViewModel smartTrackView$ViewModel0) {
            smartTrackView$ViewModel0.bEZ();
        }

        public static void lambda$V0mNZ9L415XKilunmNk2QySRpI8(Throwable throwable0) {
            ViewModel.E(throwable0);
        }

        public static void lambda$YV0_hXXmTHofZDeNAIgbVacUbqA(ViewModel smartTrackView$ViewModel0) {
            smartTrackView$ViewModel0.bFj();
        }

        public static void lambda$bBYa-ySSUrrk7xwaCP0DDMPRwWI(ViewModel smartTrackView$ViewModel0, SmartTrackInfo smartTrackInfo0) {
        }

        public static void lambda$pNQn2Aok_8SBUZrxpfnDK_tgY6c(ViewModel smartTrackView$ViewModel0) {
            smartTrackView$ViewModel0.bFh();
        }

        public static void lambda$q2fIKy74BsvnLhv2ZQyopI0rGPc(ViewModel smartTrackView$ViewModel0, List list0) {
        }

        public static void lambda$qKOcIEBqwU39d8FZMPeb9H5Ta30(ViewModel smartTrackView$ViewModel0, MultiRcAuthority multiRcAuthority0) {
        }

        public static void lambda$rAUJNfmRzlgWl8Ft9T_2iJGn_Lw(Throwable throwable0) {
        }

        private void onStart() {
            this.cCd = new CompositeDisposable();
            this.dyf.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CameraListener() {
                final ViewModel grJ;

                @Override  // com.dji.industry.pilot.tracking.TrackingLiveStreamModel$CameraListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LensIndex lensIndex0) {
                    this.grJ.grH.bDC();
                }

                @Override  // com.dji.industry.pilot.tracking.TrackingLiveStreamModel$CameraListener
                public void tooSimple(CameraIndex cameraIndex0) {
                }
            });
            this.bEY();
            MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gpW);
        }

        private void onStop() {
        }

        private void vW(int v) {
        }

        private void vX(int v) {
        }
    }

    private static final String TAG;
    private GestureDetector dDe;
    private boolean eRz;
    private RectF grA;
    private View grB;
    private SmartTrackObjectView grC;
    private RectF grD;
    private View grE;
    private View grF;
    private ViewModel grG;

    public SmartTrackView(Context context0) {
    }

    public SmartTrackView(Context context0, AttributeSet attributeSet0) {
    }

    public SmartTrackView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illllllllllllllllllllll(float f, float f1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    static SmartTrackObjectView Wwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackView smartTrackView0) {
    }

    static RectF Wwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackView smartTrackView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackView smartTrackView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackView smartTrackView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackView smartTrackView0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackView smartTrackView0) {
    }

    static RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackView smartTrackView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, int v) {
        if(rectF0 == null) {
            this.grC.setTrackingRect(null);
            if(this.grB.getVisibility() != 8) {
                this.grB.setVisibility(8);
            }
        }
        else {
            TrackingObject trackingObject0 = new TrackingObject();
            trackingObject0.gqN = rectF0;
            trackingObject0.type = v;
            this.grC.setTrackingRect(trackingObject0);
            if(v == 2 && (this.grG.bEW())) {
                RectF rectF1 = this.grC.getTrackingViewRect();
                this.grB.setX(rectF1.right);
                this.grB.setY(rectF1.centerY() - ((float)this.grB.getHeight()) / 2.0f);
                if(this.grB.getVisibility() != 0) {
                    this.grB.setVisibility(0);
                }
            }
            else if(this.grB.getVisibility() != 8) {
                this.grB.setVisibility(8);
            }
        }
        if(v == 3) {
            if(this.grF.getVisibility() != 0) {
                this.grF.setVisibility(0);
                return;
            }
        }
        else if(this.grF.getVisibility() != 8) {
            this.grF.setVisibility(8);
        }
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackView smartTrackView0, SmartTrackTargetMode smartTrackTargetMode0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackTargetMode smartTrackTargetMode0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackView smartTrackView0, View view0) {
        smartTrackView0.grE = view0;
        return view0;
    }

    static ViewModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackView smartTrackView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackView smartTrackView0, float f, float f1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackView smartTrackView0, RectF rectF0, int v) {
    }

    private void bDC() {
    }

    private void bF(View view0) {
    }

    private void bfH() {
    }

    private void bfI() {
    }

    private void initView() {

        class com.dji.industry.pilot.tracking.smarttrack.view.SmartTrackView.1 extends GestureDetector.SimpleOnGestureListener {
            final SmartTrackView grH;

            com.dji.industry.pilot.tracking.smarttrack.view.SmartTrackView.1(SmartTrackView smartTrackView0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onDown(MotionEvent motionEvent0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent0) {
                if(SmartTrackService.getInstance().getCurrentState() == SmartTrackState.WAIT_TO_CONFIRM) {
                    ViewModel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.grH));
                    return true;
                }
                return super.onSingleTapUp(motionEvent0);
            }
        }


        class com.dji.industry.pilot.tracking.smarttrack.view.SmartTrackView.2 implements ViewTreeObserver.OnGlobalLayoutListener {
            final SmartTrackView grH;

            com.dji.industry.pilot.tracking.smarttrack.view.SmartTrackView.2(SmartTrackView smartTrackView0) {
            }

            private void bG(View view0) {
            }

            public static void lambda$0Fo8hfMqZGOTib_8ztKDR00Phkw(com.dji.industry.pilot.tracking.smarttrack.view.SmartTrackView.2 smartTrackView$20, View view0) {
            }

            @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
            public void onGlobalLayout() {
            }
        }

    }

    public void is(boolean z) {
    }

    public static void lambda$XFSWNB9Gt106cLkeBT1V77j0EQ0(SmartTrackView smartTrackView0, int v) {
    }

    public static void lambda$r6UudMZTRBbWkz7frqPpd8B2ftc(SmartTrackView smartTrackView0, View view0) {
        smartTrackView0.bF(view0);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    private void vV(int v) {
    }
}

