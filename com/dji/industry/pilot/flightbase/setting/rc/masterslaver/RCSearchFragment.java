package com.dji.industry.pilot.flightbase.setting.rc.masterslaver;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.StringUtil;
import com.dji.industry.pilot.domain.model.RcMasterSlaverState;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import dji.common.remotecontroller.Information;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Locale;

public class RCSearchFragment extends MenuFragment implements View {
    class MasterLvAdapter extends BaseAdapter {
        class ViewHolder {
            TextView eod;
            TextView eoe;
            TextView eog;
            final MasterLvAdapter eoh;

            ViewHolder(MasterLvAdapter rCSearchFragment$MasterLvAdapter0) {
            }
        }

        private LayoutInflater QQOOOOOOOOO;
        final RCSearchFragment eoa;
        private List eob;
        private View.OnClickListener eoc;

        MasterLvAdapter(RCSearchFragment rCSearchFragment0, Context context0, List list0) {
        }

        void Zzzzzz(List list0) {
        }

        private void am(android.view.View view0) {
        }

        @Override  // android.widget.Adapter
        public int getCount() {
        }

        @Override  // android.widget.Adapter
        public Object getItem(int v) {
            return this.eob.get(v);
        }

        @Override  // android.widget.Adapter
        public long getItemId(int v) {
        }

        @Override  // android.widget.Adapter
        public android.view.View getView(int v, android.view.View view0, ViewGroup viewGroup0) {
        }

        public static void lambda$9nqp39MszzY_9LXnPVvCu_7ycZY(MasterLvAdapter rCSearchFragment$MasterLvAdapter0, android.view.View view0) {
        }
    }

    static class MasterSimpleInfo {
        boolean eoi;
        String eoj;
        String id;
        boolean isConnected;
        String name;

        private MasterSimpleInfo() {
        }

        MasterSimpleInfo(com.dji.industry.pilot.flightbase.setting.rc.masterslaver.RCSearchFragment.1 rCSearchFragment$10) {
        }
    }

    private CompositeDisposable dTP;
    RCSearchPresenter enN;
    private MasterLvAdapter enO;
    private final int enP;
    private final int enQ;
    private final int enR;
    private final int enS;
    private final int enT;
    private int enU;
    private static final int enV;
    private static final int enW;
    private SimpleDialog enX;
    private RcMasterSlaverState enY;
    private List enZ;
    private final Handler mHandler;
    ProgressBar mProgressBar;
    ListView mRcListView;
    TextView mScanTv;

    private void Cccccccccc(Boolean boolean0) throws Exception {
        this.hideLoadingDialog();
        ToastBox.iT((boolean0.booleanValue() ? 0x7F111718 : 0x7F111717));  // string:rc_connected_to_master_success "Connection successful."
    }

    private void IIllllllll(Throwable throwable0) throws Exception {
    }

    private void Illllllllllllllllllll(Throwable throwable0) throws Exception {
        this.mHandler.sendEmptyMessage(0x7D);
        ToastBox.iT(0x7F111717);  // string:rc_connected_to_master_failure "Failed to connect."
    }

    private static void Kkkkkkkkkkkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Kkkkkkkkkkkkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void O0000000(Boolean boolean0) throws Exception {
    }

    private void Oooooooooo(String s, String s1) throws Exception {
        int v = TextUtils.isEmpty(s1) ? this.enU : Integer.parseInt(s1);
        Builder simpleDialog$Builder0 = new Builder(this.UI()).gQ(this.getResources().getColor(0x7F0600DA));  // color:dic_color_c25_black
        Locale locale0 = Locale.US;
        String s2 = this.getString(0x7F111725);  // string:rc_input_auth_code "Please enter master (%s) authorization code."
        String s3 = StringUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwww(0, 6, true);
        String s4 = StringUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwww(v, 6, true);
        int v1 = this.getResources().getColor(0x7F060389);  // color:white
        int v2 = this.getResources().getColor(0x7F0600B5);  // color:dialog_btn_blue
        int v3 = this.getResources().getColor(0x7F060389);  // color:white
        -..Lambda.RCSearchFragment.tYY4_lcllbG8OQaNApu94KlkjTc -$$Lambda$RCSearchFragment$tYY4_lcllbG8OQaNApu94KlkjTc0 = new -..Lambda.RCSearchFragment.tYY4_lcllbG8OQaNApu94KlkjTc(this, s);
        this.enX = simpleDialog$Builder0.Kkkkkkkkkk(String.format(locale0, s2, s)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s3, s4, false, -..Lambda.RCSearchFragment.2P7rxcpxkomzXNxtm9YDLa4SPVg.INSTANCE).Uuuuuu(0, 6).ge(v1).gt(v2).Kkkkkk("Cancel").gx(v3).gV(2).ae(true).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.RCSearchFragment.J4_j0uswgYCcoEdn9DHlgDAg5Tw.INSTANCE).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-$$Lambda$RCSearchFragment$tYY4_lcllbG8OQaNApu94KlkjTc0).QY();
        if(this.enX != null && !this.enX.isShowing()) {
            this.enX.show();
        }
    }

    private void Wwwwwwwwww(String s, String s1, String s2) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.masterslaver.RCSearchContract$View
    public void Wwwwwwwwwwwwwwwwww(Object[] arr_object) {
        this.enZ.clear();
        if(arr_object != null && arr_object.length > 0) {
            if((arr_object instanceof String[])) {
                for(int v = 0; v < ((String[])arr_object).length; ++v) {
                    String s = ((String[])arr_object)[v];
                    MasterSimpleInfo rCSearchFragment$MasterSimpleInfo0 = new MasterSimpleInfo(null);
                    rCSearchFragment$MasterSimpleInfo0.id = s;
                    rCSearchFragment$MasterSimpleInfo0.eoi = true;
                    rCSearchFragment$MasterSimpleInfo0.isConnected = this.enY != null && (s.equalsIgnoreCase(this.enY.getMasterId())) ? this.enY.isConnected() : false;
                    this.enZ.add(rCSearchFragment$MasterSimpleInfo0);
                }
            }
            else if((arr_object instanceof Information[])) {
                for(int v1 = 0; v1 < ((Information[])arr_object).length; ++v1) {
                    Information information0 = ((Information[])arr_object)[v1];
                    MasterSimpleInfo rCSearchFragment$MasterSimpleInfo1 = new MasterSimpleInfo(null);
                    rCSearchFragment$MasterSimpleInfo1.id = String.valueOf(information0.getId());
                    rCSearchFragment$MasterSimpleInfo1.eoi = false;
                    rCSearchFragment$MasterSimpleInfo1.name = information0.getName();
                    rCSearchFragment$MasterSimpleInfo1.eoj = information0.getPassword();
                    this.enZ.add(rCSearchFragment$MasterSimpleInfo1);
                }
            }
        }
        MasterLvAdapter rCSearchFragment$MasterLvAdapter0 = this.enO;
        if(rCSearchFragment$MasterLvAdapter0 == null) {
            this.enO = new MasterLvAdapter(this, this.getContext(), this.enZ);
            this.mRcListView.setAdapter(this.enO);
            return;
        }
        rCSearchFragment$MasterLvAdapter0.Zzzzzz(this.enZ);
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RCSearchFragment rCSearchFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcMasterSlaverState rcMasterSlaverState0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCSearchFragment rCSearchFragment0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCSearchFragment rCSearchFragment0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.masterslaver.RCSearchContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcMasterSlaverState rcMasterSlaverState0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCSearchFragment rCSearchFragment0) {
        rCSearchFragment0.hideLoadingDialog();
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, CharSequence charSequence0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCSearchFragment rCSearchFragment0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MaterialDialog materialDialog0, CharSequence charSequence0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCSearchFragment rCSearchFragment0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCSearchFragment rCSearchFragment0, String s, String s1, String s2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void aKO() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.masterslaver.RCSearchContract$View
    public void fE(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void hZ(String s) {
    }

    public static void lambda$1hDCpD_o6wwBVtK5gyoRW1SZTZI(RCSearchFragment rCSearchFragment0, Boolean boolean0) {
    }

    public static void lambda$2P7rxcpxkomzXNxtm9YDLa4SPVg(MaterialDialog materialDialog0, CharSequence charSequence0) {
    }

    public static void lambda$49B7lqa0cJ-rmsa2bOel2tk-RB8(RCSearchFragment rCSearchFragment0, String s, String s1) {
    }

    public static void lambda$6iSfUpTeB-51kacvrjuvlCVFlDw(RCSearchFragment rCSearchFragment0, RcMasterSlaverState rcMasterSlaverState0) {
    }

    public static void lambda$7SBiceav3eWxilijoj3ms5swLdw(RCSearchFragment rCSearchFragment0, String s, String s1, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$8UODyXSOlL9Y2DtFTWFaw4nROZI(RCSearchFragment rCSearchFragment0, Boolean boolean0) {
    }

    public static void lambda$BkHy51_syFB8v_H9iJA2U_40gnw(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$G8KYya8Rdbd5zLj18pwO0fAEFuA(MaterialDialog materialDialog0, CharSequence charSequence0) {
    }

    public static void lambda$J4_j0uswgYCcoEdn9DHlgDAg5Tw(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$dcVnHUsrw2ycz5OjYUaFxGjrARs(RCSearchFragment rCSearchFragment0, Throwable throwable0) {
    }

    public static void lambda$m3uzH8D5roM1xl2E-rBbvVau6R8(RCSearchFragment rCSearchFragment0, Throwable throwable0) {
    }

    public static void lambda$tYY4_lcllbG8OQaNApu94KlkjTc(RCSearchFragment rCSearchFragment0, String s, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public void onBtnClick(android.view.View view0) {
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
        this.enN.onStop();
        if(this.dTP != null && !this.dTP.isDisposed()) {
            this.dTP.dispose();
        }
        this.mHandler.removeCallbacksAndMessages(null);
        super.onDestroyView();
    }

    class com.dji.industry.pilot.flightbase.setting.rc.masterslaver.RCSearchFragment.1 extends Handler {
        final RCSearchFragment eoa;

        com.dji.industry.pilot.flightbase.setting.rc.masterslaver.RCSearchFragment.1(RCSearchFragment rCSearchFragment0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

}

