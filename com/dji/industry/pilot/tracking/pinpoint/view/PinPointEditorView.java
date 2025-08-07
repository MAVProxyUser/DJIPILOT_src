package com.dji.industry.pilot.tracking.pinpoint.view;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import butterknife.ButterKnife;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.TabGroupWidget;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionEditCoordinateView;
import com.dji.industry.pilot.missionflight.waypoint.widget.SimpleTimeFormatGPSEditView2;
import com.dji.industry.pilot.missionflight.waypoint.widget.SimpleTimeFormatGPSEditView;

public class PinPointEditorView extends Dialog {
    public class EditPanelView extends RelativeLayout {
        TextView add100Btn;
        TextView add10Btn;
        TextView add1Btn;
        TextView del100Btn;
        TextView del10Btn;
        TextView del1Btn;
        EditText editText;
        MissionEditCoordinateView gpsEditView10Format;
        SimpleTimeFormatGPSEditView gpsEditViewTimeFormat;
        SimpleTimeFormatGPSEditView2 gpsEditViewTimeFormat2;
        private static final int gqi;
        private static final int gqj;
        final PinPointEditorView gqk;
        TabGroupWidget heightModeTab;
        private boolean isAbsolute;
        ImageView ivPanelClose;
        TextView tvPanelTitle;
        TextView unitText;

        public EditPanelView(Context context0) {
            super(context0);
            int v = AndUtil.OO0000(context0);
            RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(((int)AndUtil.getDimension(0x7F070867)), v);  // dimen:pin_point_edit_panel_width
            relativeLayout$LayoutParams0.addRule(21);
            View view0 = LayoutInflater.from(context0).inflate(0x7F0D036A, this, false);  // layout:view_pin_point_edit_panal_vertical
            this.addView(view0, relativeLayout$LayoutParams0);
            ButterKnife.bind(this);
            view0.setOnClickListener(-..Lambda.PinPointEditorView.EditPanelView.6FGPsrRDRVxTuJ4ctsnR7y4TYBI.INSTANCE);
            this.ivPanelClose.setOnClickListener(new -..Lambda.PinPointEditorView.EditPanelView.TRXLEJ0gKDcHJhbSTPw9G3YQHqk(this));
            this.gpsEditViewTimeFormat.setOnValueChangedListener(new -..Lambda.PinPointEditorView.EditPanelView.ROTRKI7739CKsvyrRrD8sByYIpU(this));
            this.gpsEditViewTimeFormat2.setOnValueChangedListener(new -..Lambda.PinPointEditorView.EditPanelView.jRFp-Q-mltWz3EKAOUtf7wa8p3w(this));
            this.gpsEditView10Format.setOnValueChangedListener(new -..Lambda.PinPointEditorView.EditPanelView.pxM3z_6omjsiIIoNq-ctIzTI79Y(this));
            this.heightModeTab.setOnTabChangeListener(new -..Lambda.PinPointEditorView.EditPanelView.AHSZDeT9fV4mUDFkZng3aJPkLQc(this));
        }

        private void Kkkkkkkkkkkkkkkkkkkkkkkk(double f, double f1) {
        }

        private void Kkkkkkkkkkkkkkkkkkkkkkkkk(double f, double f1) {
        }

        private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(double f, double f1) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditPanelView pinPointEditorView$EditPanelView0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditPanelView pinPointEditorView$EditPanelView0) {
        }

        private void al(int v, int v1) {
        }

        private static void am(View view0) {
        }

        private void bE(View view0) {
            PinPointEditorView.this.dismiss();
        }

        private void bEA() {
        }

        private void bEw() {
            float f = PinPointEditorView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointEditorView.this).gqy;
            if((PinPointEditorView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointEditorView.this).alt + f > 9999.0f)) {
                PinPointEditorView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointEditorView.this).alt = 9999.0f - PinPointEditorView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointEditorView.this).gqy;
            }
            float f1 = PinPointEditorView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointEditorView.this).gqy;
            if((PinPointEditorView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointEditorView.this).alt + f1 < -200.0f)) {
                PinPointEditorView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointEditorView.this).alt = -200.0f - PinPointEditorView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointEditorView.this).gqy;
            }
        }

        public void bEx() {
            this.isAbsolute = false;
            this.bEz();
            this.bEA();
            this.bEy();
        }

        private void bEy() {
        }

        private void bEz() {
        }

        public static void lambda$6FGPsrRDRVxTuJ4ctsnR7y4TYBI(View view0) {
        }

        public static void lambda$AHSZDeT9fV4mUDFkZng3aJPkLQc(EditPanelView pinPointEditorView$EditPanelView0, int v, int v1) {
        }

        public static void lambda$ROTRKI7739CKsvyrRrD8sByYIpU(EditPanelView pinPointEditorView$EditPanelView0, double f, double f1) {
        }

        public static void lambda$TRXLEJ0gKDcHJhbSTPw9G3YQHqk(EditPanelView pinPointEditorView$EditPanelView0, View view0) {
            pinPointEditorView$EditPanelView0.bE(view0);
        }

        public static void lambda$jRFp-Q-mltWz3EKAOUtf7wa8p3w(EditPanelView pinPointEditorView$EditPanelView0, double f, double f1) {
        }

        public static void lambda$pxM3z_6omjsiIIoNq-ctIzTI79Y(EditPanelView pinPointEditorView$EditPanelView0, double f, double f1) {
        }

        public void onChangeValue(View view0) {
        }

        public boolean onEditDone(TextView textView0, int v, KeyEvent keyEvent0) {
        }
    }

    class HintView extends AppCompatTextView {
        final PinPointEditorView gqk;

        public HintView(PinPointEditorView pinPointEditorView0, Context context0) {
        }
    }

    public static class Model {
        public float alt;
        public float gqA;
        public static final int gqv;
        public static final int gqw;
        public int gqx;
        public float gqy;
        public float gqz;
        public double lat;
        public double lng;

    }

    public interface OnActionListener {
        void V(float arg1);

        void Www(double arg1, double arg2);

        void onDelete();
    }

    class PointInfoView extends RelativeLayout {
        private float gqA;
        private TextView gqB;
        private TextView gqC;
        private View gqD;
        private View gqE;
        final PinPointEditorView gqk;
        private float gqz;

        public PointInfoView(PinPointEditorView pinPointEditorView0, Context context0) {
        }

        public void Illlllllllllllllllllllll(float f, float f1) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, float f2, float f3) {
        }

        private void am(View view0) {
        }

        private void bE(View view0) {
        }

        public static void lambda$HvvNPQHP58gdZV-QlfrTwq5Kprs(PointInfoView pinPointEditorView$PointInfoView0, View view0) {
        }

        public static void lambda$Z9Ic0-_2YGwoJuVN_PRaKQ3wVbs(PointInfoView pinPointEditorView$PointInfoView0, View view0) {
        }

        @Override  // android.widget.RelativeLayout
        protected void onMeasure(int v, int v1) {
            super.onMeasure(v, v1);
            if(this.getMeasuredWidth() > 0) {
                this.setX(this.gqz);
                this.setY(this.gqA - ((float)this.getChildAt(0).getMeasuredHeight()) / 2.0f);
            }
        }
    }

    private OnActionListener gqd;
    private Model gqe;
    private HintView gqf;
    private PointInfoView gqg;
    private EditPanelView gqh;
    private FrameLayout mContainer;

    public PinPointEditorView(Context context0) {
        super(context0, 0x7F1201D0);  // style:WaypointEditBtnDialog
        this.mContainer = new FrameLayout(this.getContext());
        this.mContainer.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.mContainer.setOnClickListener(new -..Lambda.PinPointEditorView.W5LxU63w8WKi_nZstZEXw7KWpCE(this));
    }

    private void O0000000(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void O00000000(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.bEs();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointEditorView pinPointEditorView0) {
    }

    static Model Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointEditorView pinPointEditorView0) {
        return pinPointEditorView0.gqe;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointEditorView pinPointEditorView0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Window window0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PinPointEditorView pinPointEditorView0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Model pinPointEditorView$Model0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnActionListener pinPointEditorView$OnActionListener0) {
    }

    private void am(View view0) {
    }

    private void bEn() {
    }

    private void bEo() {
    }

    private void bEp() {
    }

    private void bEq() {
    }

    private void bEr() {
    }

    private void bEs() {
    }

    private void bEt() {
        this.dismiss();
        OnActionListener pinPointEditorView$OnActionListener0 = this.gqd;
        if(pinPointEditorView$OnActionListener0 != null) {
            pinPointEditorView$OnActionListener0.V(this.gqe.alt);
        }
    }

    private void bEu() {
    }

    private void bEv() {
    }

    @Override  // android.app.Dialog
    public void dismiss() {
    }

    public static void lambda$3wCtJIKI4dp-gsmNmDCooTXv3tw(PinPointEditorView pinPointEditorView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$Rw2c_rl3SrINumgj7N01grc1Mtk(PinPointEditorView pinPointEditorView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$W5LxU63w8WKi_nZstZEXw7KWpCE(PinPointEditorView pinPointEditorView0, View view0) {
        pinPointEditorView0.am(view0);
    }

    @Override  // android.app.Dialog
    public void onBackPressed() {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Dialog
    protected void onStart() {
    }
}

