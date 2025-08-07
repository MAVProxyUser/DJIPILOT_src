package com.dji.industry.pilot.tracking.pinpoint.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.LensIndex;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcGimbalStateListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.tracking.TrackingLiveStreamModel.CameraListener;
import com.dji.industry.pilot.tracking.TrackingLiveStreamModel;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import io.reactivex.disposables.CompositeDisposable;

public class PinPointMapBtn extends AppCompatImageView {
    class ViewModel {
        private CompositeDisposable cCd;
        private TrackingLiveStreamModel dyf;
        private MultiRcGimbalStateListener gpW;
        final PinPointMapBtn gqH;

        private ViewModel(PinPointMapBtn pinPointMapBtn0) {
        }

        ViewModel(com.dji.industry.pilot.tracking.pinpoint.view.PinPointMapBtn.1 pinPointMapBtn$10) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcAuthority multiRcAuthority0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinPointMapBtn$ViewModel0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinPointMapBtn$ViewModel0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinPointMapBtn$ViewModel0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointMapBtn pinPointMapBtn0) {
            PinPointMapBtn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pinPointMapBtn0);
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinPointMapBtn$ViewModel0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel pinPointMapBtn$ViewModel0, CameraIndex cameraIndex0) {
        }

        private void aa(CameraIndex cameraIndex0) {
        }

        private boolean bEj() {
        }

        private void bEm() {
        }

        public static void lambda$12ieUrFvyXE7zUvc8nxxdfqQw8A(ViewModel pinPointMapBtn$ViewModel0, MultiRcAuthority multiRcAuthority0) {
        }

        public static void lambda$6oSvfaGxPsPouxhfojx7r8c_qxw(PinPointMapBtn pinPointMapBtn0) {
            ViewModel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pinPointMapBtn0);
        }

        private void onStart() {

            class com.dji.industry.pilot.tracking.pinpoint.view.PinPointMapBtn.ViewModel.1 implements CameraListener {
                final ViewModel gqI;

                com.dji.industry.pilot.tracking.pinpoint.view.PinPointMapBtn.ViewModel.1(ViewModel pinPointMapBtn$ViewModel0) {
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
    }

    private static final String TAG;
    private ViewModel gqF;
    private ViewState gqG;

    public PinPointMapBtn(Context context0) {
    }

    public PinPointMapBtn(Context context0, AttributeSet attributeSet0) {
    }

    public PinPointMapBtn(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointMapBtn pinPointMapBtn0) {
    }

    private void aCU() {
    }

    private void aa(View view0) {
    }

    private void init() {
    }

    public static void lambda$a9GN2_tIVxJA1r5dxJmDVtv2Rgw(PinPointMapBtn pinPointMapBtn0, View view0) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewModel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gqF);
    }

    private void vU(int v) {
    }

    class com.dji.industry.pilot.tracking.pinpoint.view.PinPointMapBtn.1 {
    }

}

