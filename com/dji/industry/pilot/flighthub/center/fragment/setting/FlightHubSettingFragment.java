package com.dji.industry.pilot.flighthub.center.fragment.setting;

import android.app.AlertDialog.Builder;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.materialdialogs.internal.MDButton;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pilot.common.BaseObserver;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.model.Team;
import com.dji.industry.pilot.domain.model.User;
import com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubFragment;
import com.dji.industry.pilot.view.CommonAlertDialog;
import com.hwangjr.rxbus.RxBus;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class FlightHubSettingFragment extends BaseFlightHubFragment implements OnCheckedChangedListener, View {
    private static final String TAG;
    private DJIKey dAY;
    private Model dqS;
    Presenter eya;
    private String eyb;
    private List eyc;
    Button mBindBtn;
    TextView mBindTipsTv;
    TextCell mEmailTc;
    SwitcherCell mOpenCloudSc;
    TextCell mPhoneTc;
    ImageView mProductImg;
    TextView mProductTv;
    ImageView mStatusImg;
    TextCell mUserNameTc;

    private static boolean Cccccccc(List list0) throws Exception {
    }

    private void Ccccccccc(List list0) throws Exception {
    }

    private void Cccccccccc(List list0) throws Exception {
    }

    private void Ccccccccccc(List list0) throws Exception {
    }

    private void Kkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Kkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void OO0(Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(Model model0) {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.setting.FlightHubSettingContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwww(User user0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubSettingFragment flightHubSettingFragment0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubSettingFragment flightHubSettingFragment0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubSettingFragment flightHubSettingFragment0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubSettingFragment flightHubSettingFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, AtomicInteger atomicInteger0, DialogInterface dialogInterface0, int v) {
        dialogInterface0.dismiss();
        this.showLoadingDialog();
        this.eya.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Team)list0.get(atomicInteger0.get()))).subscribe(new BaseObserver(list0, atomicInteger0) {
            final List eyd;
            final AtomicInteger eye;
            final FlightHubSettingFragment eyf;

            @Override  // io.reactivex.Observer
            public void onComplete() {
            }

            @Override  // com.dji.industry.pilot.common.BaseObserver
            public void onError(Throwable throwable0) {
            }

            public void onNext(Boolean boolean0) {
                FlightHubSettingFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eyf);
                if(boolean0.booleanValue()) {
                    int v = this.eye.get();
                    String s = ((Team)this.eyd.get(v)).getTeamName();
                    FlightHubSettingFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eyf, s);
                    RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("event_flight_hub_bind_drone", Boolean.valueOf(true));
                    return;
                }
                ToastBox.iT(0x7F11069C);  // string:fh_bind_to_team_error "Failed to pair, please try again."
            }

            @Override  // io.reactivex.Observer
            public void onNext(Object object0) {
            }

            @Override  // io.reactivex.Observer
            public void onSubscribe(Disposable disposable0) {
                FlightHubSettingFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eyf).Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
            }
        });
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicInteger atomicInteger0, DialogInterface dialogInterface0, int v) {
        atomicInteger0.set(v);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubSettingFragment flightHubSettingFragment0, String s) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MDButton[] arr_mDButton, CompoundButton compoundButton0, boolean z) {
    }

    public void Zz(List list0) {
        if(list0 != null && !list0.isEmpty()) {
            String[] arr_s = new String[list0.size()];
            for(int v = 0; v < list0.size(); ++v) {
                arr_s[v] = ((Team)list0.get(v)).getTeamName();
            }
            AlertDialog.Builder alertDialog$Builder0 = new AlertDialog.Builder(this.getContext());
            AtomicInteger atomicInteger0 = new AtomicInteger(0);
            alertDialog$Builder0.setTitle(0x7F11188A).setSingleChoiceItems(arr_s, 0, new -..Lambda.FlightHubSettingFragment.-qm_6H54R-CAhsGpSpRdYFevdg4(atomicInteger0)).setPositiveButton(0x7F1100E4, new -..Lambda.FlightHubSettingFragment.wSc-NFGGfyNw0bHsvvu1SzMH4bU(this, list0, atomicInteger0)).setNegativeButton(0x7F110294, null).show();  // string:setting_menu_common_select_team_tips "Please choose a team to pair your drone 
                                                                                                                                                                                                                                                                                                                                                     // to."
            return;
        }
        CommonAlertDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111883, this.getContext(), null);  // string:setting_menu_common_no_team_tips "No team information found, please join 
                                                                                                    // a team to continue."
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubFragment
    public void aOL() {
    }

    private void aOU() {
    }

    private void aOV() {
    }

    private void aOW() {
    }

    private void aOX() {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubFragment
    public void ajs() {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.setting.FlightHubSettingContract$View
    public void fU(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
        return 0x7F0D0130;  // layout:fragment_fh_setting
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubFragment
    public String getTitle() {
    }

    private void initView() {
    }

    private void iu(String s) {
    }

    public static void lambda$-qm_6H54R-CAhsGpSpRdYFevdg4(AtomicInteger atomicInteger0, DialogInterface dialogInterface0, int v) {
        FlightHubSettingFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(atomicInteger0, dialogInterface0, v);
    }

    public static void lambda$7UpbSjOyaaC12WwvZfKnXsi28_M(FlightHubSettingFragment flightHubSettingFragment0, List list0) {
        flightHubSettingFragment0.Ccccccccc(list0);
    }

    public static void lambda$8qGmpzMoj-OttqRjOXKHOQcoxbg(FlightHubSettingFragment flightHubSettingFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        flightHubSettingFragment0.Kkkkkkk(materialDialog0, dialogAction0);
    }

    public static boolean lambda$Ek0Vm77rM0ocv1dmXrHzgZbYdGI(List list0) {
    }

    public static void lambda$H4NDFjRI52HCMUSkZSbzTr9hxC0(Throwable throwable0) {
    }

    public static void lambda$HEPPl4RZEsjyyIWY2aqyQHIp-8s(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$TAXw-P9AdCgFhbFL-dLj8suS_Zk(MDButton[] arr_mDButton, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$YG5MzomMvHdLY0Bj8kupMx7bGDs(FlightHubSettingFragment flightHubSettingFragment0, List list0) {
    }

    public static void lambda$_2uxdtzlkAUfoN9nVlIUpv2bGd0(FlightHubSettingFragment flightHubSettingFragment0, List list0) {
    }

    public static void lambda$uKe8gmBJ-5aaL9SgYTfe2TQqPqM(FlightHubSettingFragment flightHubSettingFragment0, DialogInterface dialogInterface0) {
    }

    public static void lambda$wSc-NFGGfyNw0bHsvvu1SzMH4bU(FlightHubSettingFragment flightHubSettingFragment0, List list0, AtomicInteger atomicInteger0, DialogInterface dialogInterface0, int v) {
    }

    public void onBtnClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
        if(switcherCell0.getId() == 0x7F0A03D5) {  // id:fh_open_cloud_sc
            if(z) {
                this.aOW();
                return;
            }
            this.eya.fU(false);
            this.fU(false);
        }
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubFragment
    public void onDestroyView() {
        this.eya.onStop();
        RxBus.aWN().unregister(this);
        this.eyb = "";
        super.onDestroyView();
    }

    public void onEventDeviceDisconnected(DroneEvent droneEvent0) {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubFragment
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubFragment
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.duy)) {
            this.dqS = (Model)object0;
            this.Wwwwwwwwwwwwwwwwwwwww(this.dqS);
            return;
        }
        if(dJIKey0.equals(this.dAY)) {
            if(!TextUtils.isEmpty(((String)object0)) && !((String)object0).equals(this.eyb)) {
                this.eyb = (String)object0;
                this.aOU();
                return;
            }
            if(TextUtils.isEmpty(((String)object0))) {
                this.mProductTv.setText("");
                this.mBindTipsTv.setVisibility(8);
                this.mBindBtn.setEnabled(false);
            }
        }
    }
}

