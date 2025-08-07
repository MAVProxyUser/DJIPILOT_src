package com.dji.industry.pilot.tracking.pinpoint.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.Diagnostics.Action;
import com.dji.industry.pilot.domain.model.Diagnostics.Builder;
import com.dji.industry.pilot.domain.model.Diagnostics.DiagnosticsType;
import com.dji.industry.pilot.domain.model.Diagnostics.Level;
import com.dji.industry.pilot.domain.model.LensIndex;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcGimbalStateListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.tracking.TrackingLiveStreamModel.CameraListener;
import com.dji.industry.pilot.tracking.TrackingLiveStreamModel;
import com.dji.industry.pilot.tracking.pinpoint.PinPointException;
import com.dji.industry.pilot.tracking.pinpoint.PinPointService;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.hwangjr.rxbus.RxBus;
import dji.internal.logics.CommonUtil;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeoutException;

public class PinPointBtn extends AppCompatImageView {
    class ViewModel {
        private CompositeDisposable cCd;
        private TrackingLiveStreamModel dyf;
        private MultiRcGimbalStateListener gpW;
        final PinPointBtn gqb;

        private ViewModel(PinPointBtn pinPointBtn0) {
        }

        ViewModel(PinPointBtn pinPointBtn0, com.dji.industry.pilot.tracking.pinpoint.view.PinPointBtn.1 pinPointBtn$10) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcAuthority multiRcAuthority0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinPointBtn$ViewModel0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinPointBtn$ViewModel0) {
            return pinPointBtn$ViewModel0.bEj();
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinPointBtn$ViewModel0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointBtn pinPointBtn0) {
            PinPointBtn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pinPointBtn0);
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinPointBtn$ViewModel0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinPointBtn$ViewModel0, CameraIndex cameraIndex0) {
        }

        private void aa(CameraIndex cameraIndex0) {
            PinPointBtn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gqb);
            PinPointService.getInstance().setCameraIndex(cameraIndex0);
        }

        private void bEc() throws Exception {
        }

        private boolean bEj() {
            CameraIndex cameraIndex0 = this.dyf.getCameraIndex();
            return cameraIndex0 != null && (CommonUtil.isGD610Camera(cameraIndex0.value())) && (MultiRcManager.getInstance().Mm(cameraIndex0));
        }

        private void bEm() {
        }

        public static void lambda$5ZDrbsJ_BG-1BetSRUiopkIUiIA(ViewModel pinPointBtn$ViewModel0) {
        }

        public static void lambda$I5mmeGqMX3DDWO5ntPr6Y_aNfs4(ViewModel pinPointBtn$ViewModel0, MultiRcAuthority multiRcAuthority0) {
        }

        public static void lambda$QXDyUdDAWtC3-gmEj-zSyC8KXuQ(PinPointBtn pinPointBtn0) {
        }

        public static void lambda$YIJ0eUGfQwGGnIsZBmrxv1JeepM(ViewModel pinPointBtn$ViewModel0, Throwable throwable0) {
        }

        private void onStart() {
            this.dyf.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CameraListener() {
                final ViewModel gqc;

                @Override  // com.dji.industry.pilot.tracking.TrackingLiveStreamModel$CameraListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LensIndex lensIndex0) {
                }

                @Override  // com.dji.industry.pilot.tracking.TrackingLiveStreamModel$CameraListener
                public void tooSimple(CameraIndex cameraIndex0) {
                    ViewModel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gqc, cameraIndex0);
                }
            });
            this.cCd = new CompositeDisposable();
            MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gpW);
        }

        private void onStop() {
            MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gpW);
            this.dyf.onStop();
            this.cCd.dispose();
        }

        private void z(Throwable throwable0) throws Exception {
            Builder diagnostics$Builder0;
            LogUtil.saveLog("PinPoint", "start pin point fail " + throwable0.getMessage());
            if((throwable0 instanceof PinPointException)) {
                diagnostics$Builder0 = new Builder(DiagnosticsType.VISION).gv("Unable to get laser rangefinder data. Recording location failed").Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.WARNING);
                RxBus.aWN().post(diagnostics$Builder0.apo());
            }
            else if((throwable0 instanceof TimeoutException)) {
                diagnostics$Builder0 = new Builder(DiagnosticsType.FLIGHT_CONTROLLER).gv("Insufficient satellites available. Recording location failed").Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Level.WARNING);
                RxBus.aWN().post(diagnostics$Builder0.apo());
            }
            else {
                diagnostics$Builder0 = null;
            }
            if(diagnostics$Builder0 != null) {
                diagnostics$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action.Remove);
                RxBus.aWN().post(diagnostics$Builder0.apo());
            }
        }
    }

    private static final String TAG;
    private ViewModel gqa;

    public PinPointBtn(Context context0) {
    }

    public PinPointBtn(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.init();
    }

    public PinPointBtn(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.init();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointBtn pinPointBtn0) {
    }

    private void aCU() {
    }

    private void aa(View view0) {
    }

    private void init() {
        this.gqa = new ViewModel(this, null);
        this.setOnClickListener(new -..Lambda.PinPointBtn.snFzK9bki-DCZjvwU0kA5SdoV7M(this));
    }

    public static void lambda$snFzK9bki-DCZjvwU0kA5SdoV7M(PinPointBtn pinPointBtn0, View view0) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    class com.dji.industry.pilot.tracking.pinpoint.view.PinPointBtn.1 {
    }

}

