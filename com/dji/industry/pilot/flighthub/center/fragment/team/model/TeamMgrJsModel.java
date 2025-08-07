package com.dji.industry.pilot.flighthub.center.fragment.team.model;

import android.content.Context;
import android.webkit.JavascriptInterface;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.model.BaseJsModel;
import com.dji.industry.pilot.flighthub.center.fragment.team.FlightHubTeamMgrContract.Presenter;
import com.dji.industry.pilot.flighthub.center.fragment.team.FlightHubTeamMgrContract.View;
import io.reactivex.disposables.CompositeDisposable;

public class TeamMgrJsModel extends BaseJsModel {
    private Presenter eyt;
    private View eyx;
    private CompositeDisposable mCompositeDisposable;

    public TeamMgrJsModel(Context context0, View flightHubTeamMgrContract$View0, Presenter flightHubTeamMgrContract$Presenter0) {
    }

    @JavascriptInterface
    public void dropFromTeam(String s) {
        LogUtil.w("test", "dropFromTeam:" + s);
        JsTeamModel jsTeamModel0 = JsTeamModel.iv(s);
        this.eyx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(jsTeamModel0);
    }

    @Override  // com.dji.industry.pilot.data.model.BaseJsModel
    public void onDestroy() {
    }
}

