package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseActivity.RefreshEvent;
import com.dji.industry.pilot.utils.MultiRcManager;
import com.dji.industry.pilot.view.CommonLoadingDialog;
import dji.common.error.DJIError;
import dji.common.flightcontroller.rtk.ReferenceStationSource;
import dji.common.product.Model;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.rtk.rtkutil.DGenSettingManager;
import dji.keysdk.DJIKey;
import dji.sdk.network.RTKNetworkServiceProvider;
import io.reactivex.disposables.CompositeDisposable;

public class RtkTypeSwitchWidget extends LinearLayout implements AdapterView.OnItemSelectedListener, KeyView, OnEditTextEmptyChangedListener {
    private final String TAG;
    private Model dNB;
    private DJIKey dND;
    private String dZD;
    private DJIKey dZx;
    private KeyPresenter drg;
    private DJIKey eqA;
    private DJIKey etx;
    private DJIKey evr;
    private ReferenceStationSource ewh;
    private ReferenceStationSource ewi;
    private ReferenceStationSource[] ewj;
    private String[] ewk;
    private DJIKey ewl;
    private RtkSettingWatcher ewm;
    private int ewn;
    private CompositeDisposable mCompositeDisposable;
    View mCustomDetailView;
    Button mDpsStartBtn;
    private CommonLoadingDialog mLoadingDialog;
    TextView mNRTKActiveTimeTv;
    Button mNRTKBuyBtn;
    EditText mNtripHost;
    EditText mNtripMountPoint;
    EditText mNtripPort;
    EditText mNtripPwd;
    EditText mNtripUser;
    DescSpinnerCell mRTKTypeSpinnerCell;
    EditText mRcSn;
    Button mRcSnSetBtn;
    View mRcSnView;
    RtkCoordinateSpinnerWidget mRtkCoordinateSpinner;
    Button mRtkSetInfoBtn;

    public RtkTypeSwitchWidget(Context context0) {
    }

    public RtkTypeSwitchWidget(Context context0, AttributeSet attributeSet0) {
    }

    public RtkTypeSwitchWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public RtkTypeSwitchWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void IIlllllll(Boolean boolean0) throws Exception {
    }

    private void Mmmmmmmm(Boolean boolean0) throws Exception {
    }

    private static void O0000000(Boolean boolean0) throws Exception {
    }

    private void O00000000(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStationSource referenceStationSource0) {
        if(referenceStationSource0 == ReferenceStationSource.NONE) {
            this.mRTKTypeSpinnerCell.setSDescText("");
            return;
        }
        if(referenceStationSource0 == ReferenceStationSource.BASE_STATION) {
            this.mRTKTypeSpinnerCell.setSDescText(0x7F11192B);  // string:setting_menu_rtk_base_gps_input_desc "Ensure D-RTK 2 base station is in open 
                                                                // area. Avoid changing its position."
            return;
        }
        this.mRTKTypeSpinnerCell.setSDescText(0x7F111999);  // string:setting_menu_rtk_station_net_rtk_desc "Receiving RTK signal. Ensure network 
                                                            // connection is stable"
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkTypeSwitchWidget rtkTypeSwitchWidget0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStationSource referenceStationSource0, int v, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, String s2, String s3) {

        class com.dji.industry.pilot.flightbase.setting.rtk.item.RtkTypeSwitchWidget.2 implements CompletionCallback {
            final RtkTypeSwitchWidget ewo;

            com.dji.industry.pilot.flightbase.setting.rtk.item.RtkTypeSwitchWidget.2() {
                RtkTypeSwitchWidget.this = rtkTypeSwitchWidget0;
                super();
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
                if(dJIError0 != null) {
                    ToastBox.showToast(RtkTypeSwitchWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkTypeSwitchWidget.this, dJIError0));
                    return;
                }
                ToastBox.iT(0x7F111986);  // string:setting_menu_rtk_setting_success "Set successfully"
            }
        }

    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStationSource[] arr_referenceStationSource, ReferenceStationSource referenceStationSource0) {
        for(int v = 0; v < arr_referenceStationSource.length; ++v) {
            if(arr_referenceStationSource[v] == referenceStationSource0) {
                return true;
            }
        }
        return false;
    }

    private void aNL() {
    }

    private void aNM() {
    }

    private void aNN() {
    }

    private boolean aNO() {
    }

    private void aNP() {
        if(this.ewj != null && this.ewh != null) {
            for(int v = 0; true; ++v) {
                ReferenceStationSource[] arr_referenceStationSource = this.ewj;
                if(v >= arr_referenceStationSource.length) {
                    return;
                }
                if(this.ewh == arr_referenceStationSource[v]) {
                    try {
                        this.ewn = v;
                        this.mRTKTypeSpinnerCell.setOnItemSelectedListener(null);
                        this.mRTKTypeSpinnerCell.iL(v);
                        this.mRTKTypeSpinnerCell.setOnItemSelectedListener(this);
                    }
                    catch(Exception unused_ex) {
                    }
                    this.aNQ();
                    return;
                }
            }
        }
    }

    private void aNQ() {
    }

    private void aNR() {
    }

    private void aNS() {
    }

    private void asD() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.item.RtkSettingWatcher$OnEditTextEmptyChangedListener
    public void fS(boolean z) {
    }

    private void fT(boolean z) {
    }

    private void ig(String s) throws Exception {
    }

    private void init(Context context0) {
    }

    public static void lambda$98II9t5BA3q33wP-FqNjj7nY6xA(RtkTypeSwitchWidget rtkTypeSwitchWidget0, Boolean boolean0) {
    }

    public static void lambda$V_83Zhmy_FVLOiWBA_CugpQk9A0(RtkTypeSwitchWidget rtkTypeSwitchWidget0, ReferenceStationSource referenceStationSource0, int v, Boolean boolean0) {
    }

    public static void lambda$YU1hFSYEozj7NeuxXHeLoCAS11w(RtkTypeSwitchWidget rtkTypeSwitchWidget0, String s) {
    }

    public static void lambda$bmGbx6vSQVdql0WJF59KTdVuGT4(RtkTypeSwitchWidget rtkTypeSwitchWidget0, DJIError dJIError0) {
    }

    public static void lambda$cHAMGOZ9bxuxOqCC7ysOKN0RUvA(RtkTypeSwitchWidget rtkTypeSwitchWidget0, DJIError dJIError0) {
    }

    public static void lambda$pWxjZQRahQ2bs4_csEy_fGmNqN4(RtkTypeSwitchWidget rtkTypeSwitchWidget0, Boolean boolean0) {
    }

    public static void lambda$vk78Z-KDwCvtVwn0djqj-b7GffE(Boolean boolean0) {
    }

    public static void lambda$ybC9_lRPZe7--FKFU9tPNL3Ukmk(RtkTypeSwitchWidget rtkTypeSwitchWidget0, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventMultiRcRtkTypeChanged(ReferenceStationSource referenceStationSource0) {
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView0, View view0, int v, long v1) {
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView0) {
    }

    private void pG(int v) {
    }

    @OnClick({0x7F0A01AD})  // id:btn_set_net_nrtk_rc_sn
    public void setRcSn() {
        String s = this.mRcSn.getText().toString();
        if(!TextUtils.isEmpty(s)) {
            DGenSettingManager.getInstance().wJ(s);
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eqA, ReferenceStationSource.DPS).onErrorReturnItem(Boolean.valueOf(false)).subscribe(new -..Lambda.RtkTypeSwitchWidget.98II9t5BA3q33wP-FqNjj7nY6xA(this)));
        }
    }

    public void setRtkCustomUserInfo() {
    }

    public void showPurchaseAvtivity() {
    }

    @OnClick({0x7F0A01AF})  // id:btn_start_dps_rtk
    public void startDps() {
        RTKNetworkServiceProvider.getInstance().Kkkkkkkkkkkkkkkkkkkkkkk(new -..Lambda.RtkTypeSwitchWidget.bmGbx6vSQVdql0WJF59KTdVuGT4(this));
        RTKNetworkServiceProvider.getInstance().Kkkkkkkkkkkkkkkkkkkkkkkk(null);
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    public void updateNrtkContent(RefreshEvent rtkPurchaseActivity$RefreshEvent0) {

        class com.dji.industry.pilot.flightbase.setting.rtk.item.RtkTypeSwitchWidget.1 implements CompletionCallbackWith {
            final RtkTypeSwitchWidget ewo;

            com.dji.industry.pilot.flightbase.setting.rtk.item.RtkTypeSwitchWidget.1(RtkTypeSwitchWidget rtkTypeSwitchWidget0) {
            }

            private void ih(String s) {
            }

            public static void lambda$pd3kLDpEBs3WJ-0kFl5ye_GlEDM(com.dji.industry.pilot.flightbase.setting.rtk.item.RtkTypeSwitchWidget.1 rtkTypeSwitchWidget$10, String s) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
            }
        }

    }

    private void updateView() {
        this.ewh = ReferenceStationSource.find(DGenSettingManager.getInstance().dgh());
        if(this.drg.getValue(this.eqA) != null) {
            this.ewi = (ReferenceStationSource)this.drg.getValue(this.eqA);
        }
        if(this.drg.getValue(this.dZx) != null) {
            this.dZD = (String)this.drg.getValue(this.dZx);
        }
        if(TextUtils.isEmpty(this.dZD)) {
            this.aNL();
        }
        this.dNB = (Model)this.drg.getValue(this.dND);
        this.mRTKTypeSpinnerCell.setBottomDividerEnable(false);
        this.aNM();
        this.mNtripHost.addTextChangedListener(this.ewm);
        this.mNtripMountPoint.addTextChangedListener(this.ewm);
        this.mNtripPort.addTextChangedListener(this.ewm);
        this.mNtripPwd.addTextChangedListener(this.ewm);
        this.mNtripUser.addTextChangedListener(this.ewm);
        this.mRTKTypeSpinnerCell.setEnabled(((boolean)(MultiRcManager.getInstance().bOv() ^ 1)));
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.setting.rtk.item.RtkTypeSwitchWidget.3 {
        static final int[] dfX;

        static {
        }
    }

}

