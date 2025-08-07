package com.dji.industry.pilot.flightbase.setting.payload;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.model.PayloadWidgetModel;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import dji.common.payload.PayloadTextParam;
import dji.common.payload.PayloadWidgetJson.TextInputBox;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class PayloadFragment extends MenuFragment implements OnCheckedChangedListener, KeyView, View {
    private static final String TAG;
    private KeyPresenter drg;
    private static final int egM;
    PayloadPresenter egN;
    private Disposable egO;
    private DJIKey egP;
    private DJIKey egQ;
    Button mPayLoadDataSendBtn;
    SwitcherCell mPayLoadDataSwitchCell;
    TextView mPayLoadDataTv;
    TextView mPayLoadInputDesc;
    android.view.View mPayLoadInputLayout;
    TextView mPayLoadInputTitle;
    LinearLayout mPayLoadLayout;

    private static void IIllll(Throwable throwable0) throws Exception {
        if(throwable0 != null) {
            LogUtil.saveLog("PayloadFragment", "sendDataToPayload err: " + throwable0.getMessage());
        }
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetModel payloadWidgetModel0, PayloadWidgetModel payloadWidgetModel1) {
        if(payloadWidgetModel0 == null) {
            return 1;
        }
        return payloadWidgetModel1 == null ? -1 : payloadWidgetModel0.getIndex() - payloadWidgetModel1.getIndex();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextInputBox payloadWidgetJson$TextInputBox0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.payload.PayloadContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadTextParam payloadTextParam0) {
    }

    private static void Xxxxxx(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.payload.PayloadContract$View
    public void Zzzzzzzz(List list0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.payload.PayloadContract$View
    public void aIF() {
    }

    private List aN(Object object0) {
    }

    private void ajs() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
        return "Payload Settings";
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void initView() {
        this.mPayLoadDataSwitchCell.setChecked(SharedPreferencesUtil.getBoolean("tag_show_pay_load_info_widget", false, true));
        this.mPayLoadDataSwitchCell.setOnCheckedChangedListener(this);
    }

    public static int lambda$-Luq5XbvEQHjbUiNibeUnLPYltc(PayloadWidgetModel payloadWidgetModel0, PayloadWidgetModel payloadWidgetModel1) {
    }

    public static void lambda$gDdsTCNdE6jHg1__8buMF908faY(Boolean boolean0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    public void sendDataToPayload() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.setting.payload.PayloadFragment.1 {
        static final int[] egR;

        static {
        }
    }

}

