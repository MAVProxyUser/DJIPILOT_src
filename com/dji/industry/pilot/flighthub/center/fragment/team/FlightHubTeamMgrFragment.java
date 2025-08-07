package com.dji.industry.pilot.flighthub.center.fragment.team;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubWebFragment;
import com.dji.industry.pilot.flighthub.center.fragment.team.model.JsTeamModel;
import com.dji.industry.pilot.flighthub.center.fragment.team.model.TeamMgrJsModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;

public class FlightHubTeamMgrFragment extends BaseFlightHubWebFragment implements View {
    private static final String TAG;
    Presenter eyt;
    private TeamMgrJsModel eyu;

    public FlightHubTeamMgrFragment(String s, String s1) {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubWebFragment
    public void IM() {
    }

    private static boolean Mmmmmm(Boolean boolean0) throws Exception {
    }

    private void Mmmmmmm(Boolean boolean0) throws Exception {
        this.showLoadingDialog();
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        observableEmitter0.onNext(Boolean.valueOf(true));
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsTeamModel jsTeamModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsTeamModel jsTeamModel0, Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.team.FlightHubTeamMgrContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsTeamModel jsTeamModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsTeamModel jsTeamModel0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsTeamModel jsTeamModel0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsTeamModel jsTeamModel0, Throwable throwable0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DialogInterface dialogInterface0) {
        observableEmitter0.onComplete();
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.team.FlightHubTeamMgrContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsTeamModel jsTeamModel0) {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.team.FlightHubTeamMgrContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsTeamModel jsTeamModel0, String s) {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubFragment
    public void aOL() {
    }

    private void aOV() {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.team.FlightHubTeamMgrContract$View
    public void aPf() {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.team.FlightHubTeamMgrContract$View, com.dji.industry.pilot.common.AppFragment
    public void hideLoadingDialog() {
        if(this.getActivity() != null) {
            AppActivity appActivity0 = (AppActivity)this.getActivity();
            if(appActivity0 != null) {
                appActivity0.hideLoadingDialog();
            }
        }
    }

    public static void lambda$TKuzPM84E7efhU32u08C3ePlPKU(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        FlightHubTeamMgrFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, materialDialog0, dialogAction0);
    }

    public static void lambda$ZPBk1DTgCpYkTd7R7OAboJX6V0c(ObservableEmitter observableEmitter0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static ObservableSource lambda$csmmcMSVLvax_deZ9t5ODTiqZh4(FlightHubTeamMgrFragment flightHubTeamMgrFragment0, JsTeamModel jsTeamModel0, Boolean boolean0) {
    }

    public static void lambda$gvycknFECbuzw2Cp0zvUTWmIXvQ(ObservableEmitter observableEmitter0, DialogInterface dialogInterface0) {
        FlightHubTeamMgrFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0, dialogInterface0);
    }

    public static void lambda$hXY7NSGXfm9_rO3d6VjhgJYXfcs(FlightHubTeamMgrFragment flightHubTeamMgrFragment0, JsTeamModel jsTeamModel0, Throwable throwable0) {
    }

    public static void lambda$jERgEzMZBMnt-KvIg3l6AijaTDQ(FlightHubTeamMgrFragment flightHubTeamMgrFragment0, JsTeamModel jsTeamModel0, Boolean boolean0) {
    }

    public static void lambda$lgKE_tf1YzkjBR7WsEPhamXjWJo(FlightHubTeamMgrFragment flightHubTeamMgrFragment0, JsTeamModel jsTeamModel0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$r1sWCavMmlJbLzC2-ZwRndPzcf4(FlightHubTeamMgrFragment flightHubTeamMgrFragment0, Boolean boolean0) {
        flightHubTeamMgrFragment0.Mmmmmmm(boolean0);
    }

    public static boolean lambda$u6lMmPBANjZlFmMNUx643ooUCdQ(Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubWebFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        this.ceR = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.eyt.onStart();
        return this.ceR;
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.BaseFlightHubFragment
    public void onDestroyView() {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.team.FlightHubTeamMgrContract$View, com.dji.industry.pilot.common.AppFragment
    public void showLoadingDialog() {
    }
}

