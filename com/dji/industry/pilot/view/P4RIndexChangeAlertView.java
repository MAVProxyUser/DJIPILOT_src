package com.dji.industry.pilot.view;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.remotecontroller.MultiDeviceAggregationState;
import dji.keysdk.DJIKey;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class P4RIndexChangeAlertView extends BaseDialog implements View.OnClickListener, KeyView {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Size extends Enum {
        public static final enum Size Big;
        public static final enum Size Small;
        private static final Size[] gIM;

        static {
        }

        private Size(String s, int v) {
            super(s, v);
        }

        public static Size valueOf(String s) {
        }

        public static Size[] values() {
        }
    }

    protected View bOP;
    private int coX;
    private KeyPresenter drg;
    private DJIKey dwe;
    private DJIKey eSZ;
    private int eTu;
    private final int eir;
    private int eis;
    private Disposable eix;
    private DJIKey evp;
    private DJIKey evq;
    private Size gIH;
    private boolean gII;
    private Button[] gIJ;
    private int[][] gIK;
    private CompositeDisposable mCompositeDisposable;
    Button mIndex0;
    Button mIndex1;
    Button mIndex2;
    Button mIndex3;
    Button mIndex4;
    Button mIndex5;
    Button mIndex6;
    Button mIndex7;
    Button mIndex8;
    Button mIndex9;
    Button mIndexChangeAlertCancel;
    Button mIndexChangeAlertLink;

    public P4RIndexChangeAlertView(Context context0) {
    }

    public P4RIndexChangeAlertView(Context context0, int v) {
    }

    protected P4RIndexChangeAlertView(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        super(context0, z, dialogInterface$OnCancelListener0);
        this.eir = 60;
        this.gIH = Size.Small;
        this.gII = false;
        this.eis = 60;
        this.gIK = new int[][]{new int[]{8, 9}, new int[]{5, 7}, new int[]{5, 7}, new int[]{6, 9}, new int[]{6, 8}, new int[]{1, 2}, new int[]{3, 4}, new int[]{1, 2}, new int[]{0, 4}, new int[]{0, 3}};
        this.init(context0);
    }

    private ObservableSource O000(Long long0) throws Exception {
        return this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dwe, MultiDeviceAggregationState.class);
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QE() {
    }

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwww(P4RIndexChangeAlertView p4RIndexChangeAlertView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(P4RIndexChangeAlertView p4RIndexChangeAlertView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P4RIndexChangeAlertView p4RIndexChangeAlertView0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P4RIndexChangeAlertView p4RIndexChangeAlertView0) {
    }

    static KeyPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P4RIndexChangeAlertView p4RIndexChangeAlertView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P4RIndexChangeAlertView p4RIndexChangeAlertView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P4RIndexChangeAlertView p4RIndexChangeAlertView0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonAlertDialog commonAlertDialog0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonAlertDialog commonAlertDialog0, MultiDeviceAggregationState multiDeviceAggregationState0) throws Exception {
    }

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P4RIndexChangeAlertView p4RIndexChangeAlertView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonAlertDialog commonAlertDialog0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P4RIndexChangeAlertView p4RIndexChangeAlertView0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P4RIndexChangeAlertView p4RIndexChangeAlertView0, CommonAlertDialog commonAlertDialog0) {
        p4RIndexChangeAlertView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonAlertDialog0);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(P4RIndexChangeAlertView p4RIndexChangeAlertView0, boolean z) {
    }

    private void Y(Throwable throwable0) throws Exception {
    }

    private void asD() {
    }

    private void bPB() {

        class com.dji.industry.pilot.view.P4RIndexChangeAlertView.1 implements OnClickListener {
            final P4RIndexChangeAlertView gIL;

            com.dji.industry.pilot.view.P4RIndexChangeAlertView.1(P4RIndexChangeAlertView p4RIndexChangeAlertView0) {
            }

            private void Z(Throwable throwable0) throws Exception {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
                this.gIL.dismiss();
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }

            private Boolean aa(Throwable throwable0) throws Exception {
                int v = P4RIndexChangeAlertView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gIL);
                P4RIndexChangeAlertView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gIL, v);
                ToastBox.showToast(throwable0.getMessage());
                P4RIndexChangeAlertView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gIL, true);
                return Boolean.valueOf(false);
            }

            private void di(Boolean boolean0) throws Exception {
            }

            public static Boolean lambda$5hh-0ur1YXbx6Xr_L1mIA2DNoAA(com.dji.industry.pilot.view.P4RIndexChangeAlertView.1 p4RIndexChangeAlertView$10, Throwable throwable0) {
                return p4RIndexChangeAlertView$10.aa(throwable0);
            }

            public static void lambda$IyGfpjS4wwvZMaUKHPMsnmDlcZY(com.dji.industry.pilot.view.P4RIndexChangeAlertView.1 p4RIndexChangeAlertView$10, Throwable throwable0) {
            }
        }

    }

    private void bPC() {
    }

    private void bPD() {
    }

    public boolean bPE() {
    }

    private void dh(Boolean boolean0) throws Exception {

        class com.dji.industry.pilot.view.P4RIndexChangeAlertView.2 implements OnClickListener {
            final CommonAlertDialog eiE;
            final P4RIndexChangeAlertView gIL;

            com.dji.industry.pilot.view.P4RIndexChangeAlertView.2(P4RIndexChangeAlertView p4RIndexChangeAlertView0, CommonAlertDialog commonAlertDialog0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    private void init(Context context0) {
    }

    private void initListeners() {
    }

    private boolean isNumeric(String s) {
    }

    public static void lambda$1RN3S4N23cJMPaxJCZTdcqcecpk(P4RIndexChangeAlertView p4RIndexChangeAlertView0, CommonAlertDialog commonAlertDialog0, MultiDeviceAggregationState multiDeviceAggregationState0) {
        p4RIndexChangeAlertView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonAlertDialog0, multiDeviceAggregationState0);
    }

    public static ObservableSource lambda$LBRKKiQggQy0YQM7BB3YY0PTALw(P4RIndexChangeAlertView p4RIndexChangeAlertView0, Long long0) {
        return p4RIndexChangeAlertView0.O000(long0);
    }

    public static void lambda$OEzSZfwT4ERBwOk51x3LIHxAxPA(P4RIndexChangeAlertView p4RIndexChangeAlertView0, Throwable throwable0) {
    }

    public static void lambda$mUA-rHPmjVGraPznT_Y8-VLcEmY(P4RIndexChangeAlertView p4RIndexChangeAlertView0, Boolean boolean0) {
    }

    @Override  // android.app.Dialog
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }

    private void setCurrentIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

