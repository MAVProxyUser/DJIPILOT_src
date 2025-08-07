package com.dji.industry.pilot.flightbase.setting.rc.masterslaver;

import android.content.Context;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.RcAuthorizationInfo;
import dji.common.remotecontroller.Information;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;

public class RCSearchPresenter implements Presenter {
    private Disposable csu;
    private boolean eoi;
    View eop;
    Context mContext;
    RemoteControllerInteractor mRcInteractor;

    private void IIllllll(Throwable throwable0) throws Exception {
    }

    private void O0000(Throwable throwable0) throws Exception {
    }

    private static Information[] Wwwwwwwwwwwwwwwww(Object[] arr_object) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwww(String[] arr_s) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Information[] arr_information) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.masterslaver.RCSearchContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcAuthorizationInfo rcAuthorizationInfo0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.masterslaver.RCSearchContract$Presenter
    public Observable Zs() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.masterslaver.RCSearchContract$Presenter
    public Observable agI() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.masterslaver.RCSearchContract$Presenter
    public Observable agJ() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.masterslaver.RCSearchContract$Presenter
    public Observable agK() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.masterslaver.RCSearchContract$Presenter
    public Observable fc(String s) {
    }

    public static void lambda$7BcHMEAINOfLEjCI2OqYupj41q0(RCSearchPresenter rCSearchPresenter0, Throwable throwable0) {
    }

    public static Information[] lambda$FLd_WmkICzBfpUkyc18duJiRvE0(Object[] arr_object) {
        return (Information[])arr_object;
    }

    public static void lambda$J-yFZCE3i5jlZhgN8p_oBWEDpKQ(RCSearchPresenter rCSearchPresenter0, String[] arr_s) {
    }

    public static void lambda$Zumw6_OA8adKkS-vkZ0FxY0kaSI(RCSearchPresenter rCSearchPresenter0, Throwable throwable0) {
    }

    public static void lambda$kvjB4FkAo30Yo2bPb8oaN1GbZzY(RCSearchPresenter rCSearchPresenter0, Information[] arr_information) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
        this.eop.fE(true);
        String s = this.mRcInteractor.getDisplayName();
        if(!"Inspire2 Remote Controller".equalsIgnoreCase(s) && !"Cendence Remote Controller".equalsIgnoreCase(s)) {
            this.eoi = false;
            this.csu = this.agI().subscribe(new -..Lambda.RCSearchPresenter.kvjB4FkAo30Yo2bPb8oaN1GbZzY(this), new -..Lambda.RCSearchPresenter.Zumw6_OA8adKkS-vkZ0FxY0kaSI(this));
            return;
        }
        this.eoi = true;
        this.csu = this.agK().subscribe(new -..Lambda.RCSearchPresenter.J-yFZCE3i5jlZhgN8p_oBWEDpKQ(this), new -..Lambda.RCSearchPresenter.7BcHMEAINOfLEjCI2OqYupj41q0(this));
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
        this.eop.fE(false);
        if(this.csu != null && !this.csu.isDisposed()) {
            this.csu.dispose();
        }
        this.csu = null;
        if(!this.eoi) {
            this.agJ().subscribe();
        }
    }
}

