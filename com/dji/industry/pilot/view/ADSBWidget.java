package com.dji.industry.pilot.view;

import android.content.Context;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import dji.common.flightcontroller.adsb.AirSenseWarningLevel;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;

public class ADSBWidget extends RelativeLayout {
    class AdsbTermDialog extends CommonAlertDialog {
        final ADSBWidget gGl;

        public AdsbTermDialog(ADSBWidget aDSBWidget0, Context context0) {
        }

        private void am(View view0) {
        }

        public static void lambda$yTCUa5cpCGNnAGw6V2gt_Rljqz4(AdsbTermDialog aDSBWidget$AdsbTermDialog0, View view0) {
        }
    }

    FlightControllerRepository dGo;
    private AdsbTermDialog gGk;
    private CompositeDisposable mCompositeDisposable;
    ImageView mImageView;

    public ADSBWidget(Context context0) {
    }

    public ADSBWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ADSBWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public ADSBWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ADSBWidget aDSBWidget0) {
        aDSBWidget0.showTerms();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirSenseWarningLevel airSenseWarningLevel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ADSBWidget aDSBWidget0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirSenseWarningLevel airSenseWarningLevel0) {
    }

    static AdsbTermDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ADSBWidget aDSBWidget0, AdsbTermDialog aDSBWidget$AdsbTermDialog0) {
        aDSBWidget0.gGk = aDSBWidget$AdsbTermDialog0;
        return aDSBWidget$AdsbTermDialog0;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ADSBWidget aDSBWidget0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirSenseWarningLevel airSenseWarningLevel0) {
    }

    public void atQ() {
    }

    protected FlightControllerDataRepository axV() {
    }

    private void bPb() {

        class com.dji.industry.pilot.view.ADSBWidget.4 implements DialogInterface.OnDismissListener {
            final ADSBWidget gGl;

            com.dji.industry.pilot.view.ADSBWidget.4(ADSBWidget aDSBWidget0) {
            }

            @Override  // android.content.DialogInterface$OnDismissListener
            public void onDismiss(DialogInterface dialogInterface0) {
            }
        }


        class com.dji.industry.pilot.view.ADSBWidget.3 implements OnClickListener {
            final ADSBWidget gGl;

            com.dji.industry.pilot.view.ADSBWidget.3() {
                ADSBWidget.this = aDSBWidget0;
                super();
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    public void init(Context context0) {
    }

    private void lr(boolean z) {
    }

    private void ls(boolean z) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {

        class com.dji.industry.pilot.view.ADSBWidget.1 implements Consumer {
            final ADSBWidget gGl;

            com.dji.industry.pilot.view.ADSBWidget.1() {
                ADSBWidget.this = aDSBWidget0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.view.ADSBWidget.2 implements Consumer {
            final ADSBWidget gGl;

            com.dji.industry.pilot.view.ADSBWidget.2(ADSBWidget aDSBWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirSenseWarningLevel airSenseWarningLevel0) throws Exception {
                this.gGl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(airSenseWarningLevel0);
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AirSenseWarningLevel)object0));
            }
        }

    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    private void showTerms() {
    }

    class com.dji.industry.pilot.view.ADSBWidget.5 {
        static final int[] dGu;

        static {
        }
    }

}

