package com.dji.industry.pilot.flightbase.setting.onboard.fragments;

import android.animation.ObjectAnimator;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup.OnCheckedChangeListener;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView.OnEditorActionListener;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.TabModeWidget;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.uikit.widget.cell.EditorCell.OnValueChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.EditorCell;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.data.model.IOStatesOnBoard;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.onboard.IOOnboardManager;
import com.dji.industry.pilot.flightbase.setting.onboard.OnBoardSettingContract.View;
import com.dji.industry.pilot.flightbase.setting.onboard.OnBoardSettingPresenter;
import com.dji.industry.pilot.flightbase.setting.rc.professional.RcProCustomBtnDialog;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import com.dji.industry.pilot.utils.RxBusUtil;
import dji.common.flightcontroller.GPIOWorkModeOnBoard;
import dji.common.flightcontroller.IOMode;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import java.util.Locale;

public class OnBoardSettingFragment extends MenuFragment implements RadioGroup.OnCheckedChangeListener, OnValueChangedListener, OnCheckedChangedListener, View {
    private static final String TAG;
    private boolean cLV;
    private boolean cLW;
    OnBoardSettingPresenter efN;
    private IOStatesOnBoard efO;
    private GPIOWorkModeOnBoard efP;
    private boolean efQ;
    private ButtonAction efR;
    private RcProCustomBtnDialog efS;
    private int efT;
    private int efU;
    private TextWatcher efV;
    private TextWatcher efW;
    private static final int efX;
    private static final int efY;
    private static final int efZ;
    private static final String ega;
    private TextView.OnEditorActionListener egb;
    private TextView.OnEditorActionListener egc;
    private boolean isInHighElectricLevel;
    TabModeWidget mCategoryTabWidget;
    Button mCommitButton;
    TextView mFunctionContentTextView;
    android.view.View mFunctionDividerView;
    RelativeLayout mFunctionRelativeLayout;
    android.view.View mGpioCategoryDividerView;
    RadioGroup mGpioCategoryRadioGroup;
    TabModeWidget mGpioElectricTabWidget;
    TextView mHeadTextView;
    SwitcherCell mPwmDefDutyRangeCell;
    RelativeLayout mPwmDefDutyRangeLayout;
    EditText mPwmDutyMaxEdt;
    EditText mPwmDutyMinEdt;
    EditorCell mPwmDutyRadioEditorCell;
    RelativeLayout mPwmDutyScopeLayout;
    EditorCell mPwmFreqEditorCell;
    SwitcherCell mPwmOpposeCell;

    private void IIlllll(Throwable throwable0) throws Exception {
    }

    public void Mmmmmmmm(int v, int v1) {
    }

    public void Mmmmmmmmm(int v, int v1) {
    }

    private static void Wwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    private void Wwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
        this.efO = iOStatesOnBoard0;
        IOOnboardManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.efO);
    }

    private void Wwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardSettingContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0, Boolean boolean0) throws Exception {
        ToastBox.iT((boolean0.booleanValue() ? 0x7F1115EB : 0x7F1115DA));  // string:onboard_setting_success "Settings changed successfully."
        if(boolean0.booleanValue()) {
            this.Wwwwwwwwwwwwwwwwwwww(iOStatesOnBoard0);
            this.aIv();
        }
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardSettingFragment onBoardSettingFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0, Boolean boolean0) throws Exception {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardSettingFragment onBoardSettingFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOMode iOMode0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardSettingFragment onBoardSettingFragment0, int v) {
        onBoardSettingFragment0.efT = v;
        return v;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardSettingFragment onBoardSettingFragment0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, EditorCell editorCell0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.efN.Wwwwwwwwwwwwwwwwwwwwwwwwwww(iOStatesOnBoard0).onErrorReturnItem(Boolean.valueOf(false)).subscribe(new -..Lambda.OnBoardSettingFragment.UFrVXfF5kVkot2OqmnrKZIM8nCU(this, iOStatesOnBoard0)));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonConfiguration professionalRC$ButtonConfiguration0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, SwitcherCell switcherCell0) {
        if(switcherCell0 == null) {
            return;
        }
        switcherCell0.setOnCheckedChangedListener(null);
        switcherCell0.setChecked(z);
        switcherCell0.setOnCheckedChangedListener(this);
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.EditorCell$OnValueChangedListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EditorCell editorCell0, int v, int v1) {
    }

    private void aIs() {
    }

    private void aIt() {
    }

    private void aIu() {
    }

    private void aIv() {
    }

    private boolean aIw() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @OnClick({0x7F0A0D80})  // id:setting_onboard_commit_bt
    public void btnClick(android.view.View view0) {
        if(0x7F0A0D80 == view0.getId()) {  // id:setting_onboard_commit_bt
            AndUtil.L(view0);
            this.Wwwwwwwwwwwwwwwwwwwww(this.efO);
            return;
        }
        if(0x7F0A0D84 == view0.getId() && (this.aIw())) {  // id:setting_onboard_function_rl
            this.efS = RcProCustomBtnDialog.getInstance(this.getActivity());
            this.efS.show();
            this.efS.setOnDismissListener(new -..Lambda.OnBoardSettingFragment.r1_XdrwaZ6aviMmUgYl0xXr_sWE(this));
        }
    }

    private void fm(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void initView() {
        Bundle bundle0 = this.getArguments();
        if(bundle0 != null) {
            this.efO = (IOStatesOnBoard)bundle0.getParcelable("io_onboard_model_tag");
        }
        IOStatesOnBoard iOStatesOnBoard0 = this.efO;
        if(iOStatesOnBoard0 == null) {
            return;
        }
        int v = iOStatesOnBoard0.getIndex();
        switch(v) {
            case 0: {
                this.efR = ButtonAction.OnBoardInterfaceZero;
                break;
            }
            case 1: {
                this.efR = ButtonAction.OnBoardInterfaceOne;
                break;
            }
            case 2: {
                this.efR = ButtonAction.OnBoardInterfaceTwo;
                break;
            }
            case 3: {
                this.efR = ButtonAction.OnBoardInterfaceThree;
                break;
            }
            case 4: {
                this.efR = ButtonAction.OnBoardInterfaceFour;
            }
        }
        Object[] arr_object = new Object[1];
        int v1 = 0;
        arr_object[0] = (int)(v + 1);
        this.mHeadTextView.setText(String.format(Locale.US, "Port %d", arr_object));
        this.mCategoryTabWidget.setCurrentTab((this.efO.getIoMode() == IOMode.GPIO ? 0 : 1));
        this.mGpioCategoryRadioGroup.setOnCheckedChangeListener(this);
        this.fm(false);
        this.mCategoryTabWidget.setOnTabChangeListener(new -..Lambda.9HC3qdXRxVW-xHyCkkN8XTMNEmo(this));
        this.efW = new TextWatcher() {
            final OnBoardSettingFragment egd;

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }
        };
        this.efV = new TextWatcher() {
            final OnBoardSettingFragment egd;

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }
        };
        this.egc = new TextView.OnEditorActionListener() {
            final OnBoardSettingFragment egd;

            @Override  // android.widget.TextView$OnEditorActionListener
            public boolean onEditorAction(TextView textView0, int v, KeyEvent keyEvent0) {
            }
        };
        this.egb = new TextView.OnEditorActionListener() {
            final OnBoardSettingFragment egd;

            @Override  // android.widget.TextView$OnEditorActionListener
            public boolean onEditorAction(TextView textView0, int v, KeyEvent keyEvent0) {
            }
        };
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.efO);
        this.aIv();
        this.mFunctionRelativeLayout.setOnClickListener(new -..Lambda.k9wKaFdR5ROOV1gxM7KjClrtKds(this));
        this.mPwmDefDutyRangeCell.setOnCheckedChangedListener(this);
        this.mPwmOpposeCell.setOnCheckedChangedListener(this);
        if(ProductTypeUtils.Kkkk(GlobalParamsManager.getInstance().bNK())) {
            this.mGpioCategoryRadioGroup.check(0x7F0A0D7F);  // id:setting_onboard_category_radio_push_pull
            TabModeWidget tabModeWidget0 = this.mGpioElectricTabWidget;
            if(this.efO.getIoMode() != IOMode.GPIO) {
                v1 = 8;
            }
            tabModeWidget0.setVisibility(v1);
            this.mGpioCategoryRadioGroup.getChildAt(1).setVisibility(8);
            this.mGpioCategoryRadioGroup.getChildAt(2).setVisibility(8);
            this.mPwmFreqEditorCell.setTips("50~2kHz");
            this.mPwmFreqEditorCell.setMinValue(50);
        }
    }

    public static void lambda$1At0Fn9gzi6H3X8qR_6KsExq3VE(OnBoardSettingFragment onBoardSettingFragment0, IOStatesOnBoard iOStatesOnBoard0, Boolean boolean0) {
        onBoardSettingFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iOStatesOnBoard0, boolean0);
    }

    public static void lambda$4zxg8BAbl5vPQAmausE2bfTDijU(OnBoardSettingFragment onBoardSettingFragment0, Throwable throwable0) {
    }

    public static void lambda$MJPJc9MPnuYqh_v-ximOClS4zqA(OnBoardSettingFragment onBoardSettingFragment0, ButtonConfiguration professionalRC$ButtonConfiguration0) {
    }

    public static void lambda$UFrVXfF5kVkot2OqmnrKZIM8nCU(OnBoardSettingFragment onBoardSettingFragment0, IOStatesOnBoard iOStatesOnBoard0, Boolean boolean0) {
    }

    public static void lambda$bmd7bRdSCfwb8m71xvCN9EydPGQ(OnBoardSettingFragment onBoardSettingFragment0, IOStatesOnBoard iOStatesOnBoard0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$pB8r8wffup_uFd6-ikkrNXnHrkM(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$r1_XdrwaZ6aviMmUgYl0xXr_sWE(OnBoardSettingFragment onBoardSettingFragment0, DialogInterface dialogInterface0) {
    }

    public static void lambda$xurg1ACTGgXC5XruVr1PVD_-wW8(OnBoardSettingFragment onBoardSettingFragment0, IOStatesOnBoard iOStatesOnBoard0, Boolean boolean0) {
    }

    @Override  // android.widget.RadioGroup$OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
        switch(switcherCell0.getId()) {
            case 0x7F0A09AF: {  // id:onboard_setting_value_scope_oppose
                this.cLV = z;
                return;
            }
            case 0x7F0A09B0: {  // id:onboard_setting_value_scope_self
                break;
            }
            default: {
                return;
            }
        }
        if(!z) {
            if(this.mPwmDefDutyRangeLayout.getVisibility() == 0) {
                ObjectAnimator objectAnimator1 = new ObjectAnimator();
                objectAnimator1.setIntValues(new int[]{8});
                objectAnimator1.setDuration(500L);
                objectAnimator1.setPropertyName("visibility");
                objectAnimator1.setTarget(this.mPwmDefDutyRangeLayout);
                objectAnimator1.start();
            }
        }
        else if(this.mPwmDefDutyRangeLayout.getVisibility() != 0) {
            ObjectAnimator objectAnimator0 = new ObjectAnimator();
            objectAnimator0.setIntValues(new int[]{0});
            objectAnimator0.setDuration(500L);
            objectAnimator0.setPropertyName("visibility");
            objectAnimator0.setTarget(this.mPwmDefDutyRangeLayout);
            objectAnimator0.start();
        }
        this.cLW = z;
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        RxBusUtil.unregister(this);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    public void onEventRcProUserBean(ButtonConfiguration professionalRC$ButtonConfiguration0) {
    }

    class com.dji.industry.pilot.flightbase.setting.onboard.fragments.OnBoardSettingFragment.5 {
        static final int[] ege;

        static {
        }
    }

}

