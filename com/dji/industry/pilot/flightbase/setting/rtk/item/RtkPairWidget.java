package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.content.Context;
import android.util.AttributeSet;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.layout.DividerRelativeLayout;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonAlertDialog;
import dji.common.remotecontroller.MultiDeviceAggregationState;
import dji.keysdk.DJIKey;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class RtkPairWidget extends DividerRelativeLayout implements KeyView {
    private static final String TAG;
    private KeyPresenter drg;
    private DJIKey dtR;
    private DJIKey dwe;
    private DJIKey dwf;
    private final int eir;
    private int eis;
    private Disposable eix;
    private boolean evk;
    private boolean evl;
    private OnClickListener evm;
    private OnClickListener evn;
    private CommonAlertDialog evo;
    private DJIKey evp;
    private DJIKey evq;
    private DJIKey evr;
    protected CompositeDisposable mCompositeDisposable;

    static {
    }

    public RtkPairWidget(Context context0) {
        this(context0, null);
    }

    public RtkPairWidget(Context context0, AttributeSet attributeSet0) {
    }

    public RtkPairWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public RtkPairWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private ObservableSource Illlllllllllllllllllllllllll(Long long0) throws Exception {
    }

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPairWidget rtkPairWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPairWidget rtkPairWidget0) {
    }

    static KeyPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPairWidget rtkPairWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPairWidget rtkPairWidget0, CommonAlertDialog commonAlertDialog0) {
        rtkPairWidget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonAlertDialog0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonAlertDialog commonAlertDialog0) {
        if(this.eix != null && !this.eix.isDisposed()) {
            this.eix.dispose();
        }
        if(commonAlertDialog0 != null && (commonAlertDialog0.isShowing())) {
            commonAlertDialog0.dismiss();
        }
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPairWidget rtkPairWidget0, boolean z) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPairWidget rtkPairWidget0, int v) {
    }

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPairWidget rtkPairWidget0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimpleDialog simpleDialog0, Boolean boolean0) throws Exception {

        class com.dji.industry.pilot.flightbase.setting.rtk.item.RtkPairWidget.4 implements Runnable {
            final RtkPairWidget evs;
            final SimpleDialog evt;

            com.dji.industry.pilot.flightbase.setting.rtk.item.RtkPairWidget.4(RtkPairWidget rtkPairWidget0, SimpleDialog simpleDialog0) {
            }

            @Override
            public void run() {
                this.evt.dismiss();
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPairWidget rtkPairWidget0, CommonAlertDialog commonAlertDialog0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonAlertDialog commonAlertDialog0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonAlertDialog commonAlertDialog0, MultiDeviceAggregationState multiDeviceAggregationState0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPairWidget rtkPairWidget0, boolean z) {
    }

    private void aNj() {
    }

    private void aNk() {
    }

    private boolean aNl() {
    }

    private void atd() {
        this.setVisibility((this.aNl() ? 0 : 8));
    }

    private void init(Context context0) {
    }

    private void initListener() {

        class com.dji.industry.pilot.flightbase.setting.rtk.item.RtkPairWidget.1 implements OnClickListener {
            final RtkPairWidget evs;

            com.dji.industry.pilot.flightbase.setting.rtk.item.RtkPairWidget.1(RtkPairWidget rtkPairWidget0) {
            }

            private void Ccccccccccc(Boolean boolean0) throws Exception {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }

            public static void lambda$bBFo0yP_S8SU7O-D-YqHY4-6-sc(com.dji.industry.pilot.flightbase.setting.rtk.item.RtkPairWidget.1 rtkPairWidget$10, Boolean boolean0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.rtk.item.RtkPairWidget.2 implements OnClickListener {
            final RtkPairWidget evs;

            com.dji.industry.pilot.flightbase.setting.rtk.item.RtkPairWidget.2(RtkPairWidget rtkPairWidget0) {
            }

            private void Ccccccccccc(Boolean boolean0) throws Exception {
                if(boolean0.booleanValue()) {
                    RtkPairWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.evs, true);
                    RtkPairWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.evs, false);
                    RtkPairWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.evs, 59);
                    this.evs.evo.setTitle("");
                    this.evs.evo.setContent(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F110354, new Object[]{RtkPairWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.evs)}));  // string:dialog_message_rc_repairing_time_count_down "Remote controller is linking. 
                                                                                                                                                                        // Linking will timeout after %1$d seconds."
                    this.evs.evo.show();
                    RtkPairWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.evs, this.evs.evo);
                    return;
                }
                ToastBox.iT(0x7F110351);  // string:dialog_message_rc_pairing_fail "Linking failed."
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }

            public static void lambda$jDM3765HB_sBf_6YPxyTG_-IorA(com.dji.industry.pilot.flightbase.setting.rtk.item.RtkPairWidget.2 rtkPairWidget$20, Boolean boolean0) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.rtk.item.RtkPairWidget.3 implements OnClickListener {
            final RtkPairWidget evs;

            com.dji.industry.pilot.flightbase.setting.rtk.item.RtkPairWidget.3(RtkPairWidget rtkPairWidget0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    public static void lambda$4MOazqf7N7-NS5rq9O3UCodAigQ(RtkPairWidget rtkPairWidget0, SimpleDialog simpleDialog0, Boolean boolean0) {
    }

    public static ObservableSource lambda$_udS0RUaaGupqcJ_EVUHVD-mxdI(RtkPairWidget rtkPairWidget0, Long long0) {
        return rtkPairWidget0.Illlllllllllllllllllllllllll(long0);
    }

    public static void lambda$sxoi3ecIjKLMl_OIip68ka75gw0(RtkPairWidget rtkPairWidget0, CommonAlertDialog commonAlertDialog0, MultiDeviceAggregationState multiDeviceAggregationState0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @OnClick({0x7F0A0D64})  // id:setting_menu_rtk_check_frequency
    public void showPairingConfirmDlg() {
        CommonAlertDialog commonAlertDialog0 = new CommonAlertDialog(this.getContext());
        commonAlertDialog0.setContent(AndUtil.iY(0x7F110350));  // string:dialog_message_rc_pairing_confirm "Are you sure you want to link?"
        commonAlertDialog0.Wwwwwwwwwwww(false, null);
        commonAlertDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.evm);
        commonAlertDialog0.show();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

