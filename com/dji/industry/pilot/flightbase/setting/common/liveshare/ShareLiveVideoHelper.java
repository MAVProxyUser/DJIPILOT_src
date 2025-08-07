package com.dji.industry.pilot.flightbase.setting.common.liveshare;

import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.data.service.config.ServiceConfig;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.utils.Navigator;
import com.tbruyelle.rxpermissions2.RxPermissions;
import io.reactivex.disposables.CompositeDisposable;

public class ShareLiveVideoHelper implements View {
    LiveMenuPresenter dSg;
    private CompositeDisposable mCompositeDisposable;

    public ShareLiveVideoHelper(AppActivity appActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivity appActivity0) {
        DaggerLiveMenuComponent.aCq().Wwwwwwwwwwww(appActivity0.getAppComponent()).Wwwwwwwwwwwwwwwwwwwwwwww(appActivity0.getActivityModule()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LiveMenuModule(this)).aCs().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, LiveShareType liveMenuPresenter$LiveShareType0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, LiveShareType liveMenuPresenter$LiveShareType0) {
    }

    public boolean aCK() {
    }

    public void aCL() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$View
    public void aCx() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$View
    public void eg(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$View
    public void eh(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.liveshare.LiveMenuContract$View
    public void ei(boolean z) {
    }

    public void k(CameraIndex cameraIndex0) {
        if(ServiceConfig.isLDMEnabled()) {
            ToastBox.iT(0x7F111527);  // string:nfz_ldm_message "Network connection required, please turn off local data 
                                      // mode first."
            return;
        }
        RxPermissions rxPermissions0 = new RxPermissions(Navigator.getCurrentActivity());
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(rxPermissions0.Kkkkkkkkkkkkkkkkkkk(new String[]{"android.permission.RECORD_AUDIO"}).subscribe(new -..Lambda.ShareLiveVideoHelper.CT75tMf7mF8kHIAjDxUmMUyhXa8(this, cameraIndex0)));
    }

    public void release() {
    }
}

