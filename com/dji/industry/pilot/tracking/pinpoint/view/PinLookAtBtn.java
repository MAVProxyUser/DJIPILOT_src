package com.dji.industry.pilot.tracking.pinpoint.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout.LayoutParams;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.LensIndex;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcGimbalStateListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.tracking.TrackingLiveStreamModel.CameraListener;
import com.dji.industry.pilot.tracking.TrackingLiveStreamModel;
import com.dji.industry.pilot.utils.MultiRcManager;
import dji.common.camera.SuperResolutionState;
import dji.common.flightcontroller.flightassistant.SmartTrackState;
import dji.common.flightcontroller.flightassistant.SmartTrackSubMode;
import dji.common.gimbal.GimbalMode;
import dji.keysdk.GimbalKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.KeyListener;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class PinLookAtBtn extends AppCompatImageView {
    class ViewModel {
        private CompositeDisposable cCd;
        private TrackingLiveStreamModel dyf;
        private SuperResolutionState gpV;
        private MultiRcGimbalStateListener gpW;
        private KeyListener gpX;
        final PinLookAtBtn gpY;

        private ViewModel(PinLookAtBtn pinLookAtBtn0) {
        }

        ViewModel(PinLookAtBtn pinLookAtBtn0, com.dji.industry.pilot.tracking.pinpoint.view.PinLookAtBtn.1 pinLookAtBtn$10) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcAuthority multiRcAuthority0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackState smartTrackState0) throws Exception {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinLookAtBtn$ViewModel0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinLookAtBtn$ViewModel0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinLookAtBtn$ViewModel0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinLookAtBtn pinLookAtBtn0) {
        }

        static SuperResolutionState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinLookAtBtn$ViewModel0, SuperResolutionState superResolutionState0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinLookAtBtn$ViewModel0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinLookAtBtn$ViewModel0, CameraIndex cameraIndex0) {
        }

        private void aa(CameraIndex cameraIndex0) {
        }

        private SmartTrackSubMode avb() {
            GimbalKey gimbalKey0 = GimbalKey.create("Mode");
            return ((GimbalMode)KeyManager.getInstance().getValue(gimbalKey0)) == GimbalMode.FREE || !MultiRcManager.getInstance().Gz() ? SmartTrackSubMode.SMART_TRACK_MODE_LOOK_AT : SmartTrackSubMode.SMART_TRACK_MODE_LOOK_AT_LOCK_YAW;
        }

        private void bEi() {
        }

        private boolean bEj() {
        }

        private boolean bEk() {
        }

        private static void bEl() throws Exception {
        }

        public static void lambda$25XE5ZauNMsdi31yvCwar6pJDWg() {
            ViewModel.bEl();
        }

        public static void lambda$HeWEbrMlvkXz8E0DgvVuAi3dAQ8(PinLookAtBtn pinLookAtBtn0) {
        }

        public static void lambda$JCK2YhOl6MhdGOTIymckgG-N_Fc(ViewModel pinLookAtBtn$ViewModel0, SmartTrackState smartTrackState0) {
        }

        public static void lambda$REKOjqOGkRgMYgn_1u0amTk6Fic(ViewModel pinLookAtBtn$ViewModel0, List list0) {
        }

        public static void lambda$afUU8bF2dcstiy82dKjCoWn5AcQ(ViewModel pinLookAtBtn$ViewModel0, MultiRcAuthority multiRcAuthority0) {
        }

        public static void lambda$qrcPj6oKFgWalwV7_GlQi685xdE(Throwable throwable0) {
        }

        private void onStart() {

            class com.dji.industry.pilot.tracking.pinpoint.view.PinLookAtBtn.ViewModel.2 implements CameraListener {
                final ViewModel gpZ;

                com.dji.industry.pilot.tracking.pinpoint.view.PinLookAtBtn.ViewModel.2(ViewModel pinLookAtBtn$ViewModel0) {
                }

                @Override  // com.dji.industry.pilot.tracking.TrackingLiveStreamModel$CameraListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LensIndex lensIndex0) {
                }

                @Override  // com.dji.industry.pilot.tracking.TrackingLiveStreamModel$CameraListener
                public void tooSimple(CameraIndex cameraIndex0) {
                }
            }

        }

        private void onStop() {
        }

        private void v(List list0) throws Exception {
        }

        private static void y(Throwable throwable0) throws Exception {
            LogUtil.saveLog("PinPoint", "Look At Pin fail:" + throwable0.getMessage());
        }

        class com.dji.industry.pilot.tracking.pinpoint.view.PinLookAtBtn.ViewModel.1 implements KeyListener {
            final ViewModel gpZ;

            com.dji.industry.pilot.tracking.pinpoint.view.PinLookAtBtn.ViewModel.1(ViewModel pinLookAtBtn$ViewModel0) {
            }

            private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinLookAtBtn pinLookAtBtn0) {
            }

            public static void lambda$Mid8WdDm8MeJ-NLU1Yy0CulpMsI(PinLookAtBtn pinLookAtBtn0) {
                com.dji.industry.pilot.tracking.pinpoint.view.PinLookAtBtn.ViewModel.1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pinLookAtBtn0);
            }

            @Override  // dji.keysdk.callback.KeyListener
            public void onValueChange(Object object0, Object object1) {
            }
        }

    }

    private static final String TAG;
    private int fji;
    private ViewModel gpU;

    public PinLookAtBtn(Context context0) {
    }

    public PinLookAtBtn(Context context0, AttributeSet attributeSet0) {
    }

    public PinLookAtBtn(Context context0, AttributeSet attributeSet0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinLookAtBtn pinLookAtBtn0) {
        pinLookAtBtn0.aCU();
    }

    private void aCU() {
    }

    private void aa(View view0) {
    }

    private void bfH() {
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = (RelativeLayout.LayoutParams)this.getLayoutParams();
        if(relativeLayout$LayoutParams0.leftMargin == 0) {
            return;
        }
        this.setVisibility(0);
        relativeLayout$LayoutParams0.leftMargin = 0;
        ChangeBounds changeBounds0 = new ChangeBounds();
        TransitionManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ViewGroup)this.getParent()), changeBounds0);
        this.setLayoutParams(relativeLayout$LayoutParams0);
    }

    private void bfI() {
    }

    private void init() {
    }

    public static void lambda$eLJifqdd4JYUfRk3VD47tpV3EVg(PinLookAtBtn pinLookAtBtn0, View view0) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    @Override  // android.widget.ImageView
    protected void onMeasure(int v, int v1) {
    }

    class com.dji.industry.pilot.tracking.pinpoint.view.PinLookAtBtn.1 {
    }

}

