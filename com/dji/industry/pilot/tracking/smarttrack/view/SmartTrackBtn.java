package com.dji.industry.pilot.tracking.smarttrack.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.LensIndex;
import com.dji.industry.pilot.missionflight.common.operator.OnMissionStateChangedListener;
import com.dji.industry.pilot.missionflight.common.operator.PilotWaypointMissionOperator;
import com.dji.industry.pilot.tracking.TrackingLiveStreamModel.CameraListener;
import com.dji.industry.pilot.tracking.TrackingLiveStreamModel;
import com.dji.industry.pilot.utils.CameraUtils;
import dji.common.flightcontroller.flightassistant.SmartTrackState;
import dji.common.mission.waypoint.WaypointMissionState;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class SmartTrackBtn extends AppCompatImageView {
    class ViewModel {
        private CompositeDisposable cCd;
        private TrackingLiveStreamModel dyf;
        private OnMissionStateChangedListener fxy;
        private Disposable gri;
        private List grj;
        final SmartTrackBtn grk;

        private ViewModel(SmartTrackBtn smartTrackBtn0) {
        }

        ViewModel(SmartTrackBtn smartTrackBtn0, com.dji.industry.pilot.tracking.smarttrack.view.SmartTrackBtn.1 smartTrackBtn$10) {
        }

        private static void C(Throwable throwable0) throws Exception {
        }

        private static void D(Throwable throwable0) throws Exception {
            LogUtil.saveLog("SmartTrack", "start smartTrack fail " + throwable0.getMessage());
        }

        private void Illll(Long long0) throws Exception {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionState waypointMissionState0) {
            this.grk.aCU();
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackBtn$ViewModel0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackState smartTrackState0) throws Exception {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackBtn$ViewModel0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackBtn$ViewModel0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackBtn$ViewModel0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackBtn$ViewModel0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackBtn$ViewModel0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel smartTrackBtn$ViewModel0, CameraIndex cameraIndex0) {
        }

        private void aa(CameraIndex cameraIndex0) {
        }

        private boolean bEM() {
        }

        private void bER() {
        }

        private void bES() {
        }

        private void bET() {
        }

        private static void bEU() throws Exception {
        }

        private void bEV() throws Exception {
        }

        private boolean bEj() {
            CameraIndex cameraIndex0 = this.dyf.getCameraIndex();
            return cameraIndex0 != null && (CameraUtils.wS(cameraIndex0.value())) && !PilotWaypointMissionOperator.getInstance().bkY();
        }

        public static void lambda$H_6X2BjTDc0oy9CzdmLZVWNwKus() {
        }

        public static void lambda$N3nZ9sBuVT-FfL6jOo8yoyNzESk(Throwable throwable0) {
        }

        public static void lambda$OmsBbBjw3gINcfXpE5Jdb1-4sAY(ViewModel smartTrackBtn$ViewModel0, Long long0) {
        }

        public static void lambda$Wilf6Ov64ArEZR_IOeE73b8_dW8(ViewModel smartTrackBtn$ViewModel0, SmartTrackState smartTrackState0) {
        }

        public static void lambda$chU61LaXGNx2dxHMEgVWhdZAa50(ViewModel smartTrackBtn$ViewModel0) {
        }

        public static void lambda$umQ3CDj71X87Lozz7WkoL_mp-hQ(ViewModel smartTrackBtn$ViewModel0, WaypointMissionState waypointMissionState0) {
        }

        public static void lambda$yhbXfIMPwJrPfn8lcpgariuyNsw(Throwable throwable0) {
        }

        public static void lambda$z27vmf2v-q_ySR0zAhxxwSRydO8(ViewModel smartTrackBtn$ViewModel0, List list0) {
        }

        private void onStart() {

            class com.dji.industry.pilot.tracking.smarttrack.view.SmartTrackBtn.ViewModel.1 implements CameraListener {
                final ViewModel grl;

                com.dji.industry.pilot.tracking.smarttrack.view.SmartTrackBtn.ViewModel.1(ViewModel smartTrackBtn$ViewModel0) {
                }

                @Override  // com.dji.industry.pilot.tracking.TrackingLiveStreamModel$CameraListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LensIndex lensIndex0) {
                }

                @Override  // com.dji.industry.pilot.tracking.TrackingLiveStreamModel$CameraListener
                public void tooSimple(CameraIndex cameraIndex0) {
                    ViewModel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.grl, cameraIndex0);
                }
            }

        }

        private void onStop() {
            this.dyf.onStop();
            this.cCd.dispose();
            Disposable disposable0 = this.gri;
            if(disposable0 != null) {
                disposable0.dispose();
                this.gri = null;
            }
            PilotWaypointMissionOperator.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxy);
        }

        private void v(List list0) throws Exception {
        }
    }

    private static final String TAG;
    private ViewModel grh;

    public SmartTrackBtn(Context context0) {
        super(context0);
        this.init();
    }

    public SmartTrackBtn(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.init();
    }

    public SmartTrackBtn(Context context0, AttributeSet attributeSet0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackBtn smartTrackBtn0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DiagnosticsType diagnostics$DiagnosticsType0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackBtn smartTrackBtn0, DiagnosticsType diagnostics$DiagnosticsType0, String s) {
        smartTrackBtn0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(diagnostics$DiagnosticsType0, s);
    }

    private void aCU() {
    }

    private void aHF() {
    }

    private void aa(View view0) {
    }

    private void init() {
    }

    public static void lambda$lb2pskTU2yMXcH21-r0pRiaY8TU(SmartTrackBtn smartTrackBtn0, View view0) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    class com.dji.industry.pilot.tracking.smarttrack.view.SmartTrackBtn.1 {
    }

}

