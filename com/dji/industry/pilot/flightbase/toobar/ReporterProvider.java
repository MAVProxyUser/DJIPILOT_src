package com.dji.industry.pilot.flightbase.toobar;

import android.content.Context;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.diagnostic.hms.model.HMSDiagnostics;
import com.dji.industry.pilot.utils.RxBusUtil;
import com.dji.industry.reporter.IReporterInject;
import com.dji.industry.reporter.model.HealthManagerSystemReport;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.sdk.sdkmanager.DJISDKManager;
import dji.upgrade.UpgradeManager;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import java.util.HashMap;
import java.util.List;

public class ReporterProvider implements IReporterInject {
    private String exc;
    private final HashMap exd;
    private final List exe;
    private final List exf;

    @Override  // com.dji.industry.reporter.IReporterInject
    public int GN() {
        return SharedPreferencesUtil.getInt("pref_key_industry_info_type", 0, true);
    }

    @Override  // com.dji.industry.reporter.IReporterInject
    public int GO() {
        return SharedPreferencesUtil.getInt("pref_key_industry_info_sub_type", 0, true);
    }

    @Override  // com.dji.industry.reporter.IReporterInject
    public String GP() {
    }

    private void OO000000000(ObservableEmitter observableEmitter0) throws Exception {
        com.dji.industry.pilot.flightbase.toobar.ReporterProvider.1 reporterProvider$10 = new Object(observableEmitter0) {
            final ObservableEmitter dcB;
            final ReporterProvider exg;

            @Subscribe(tags = {@Tag("tag_on_upgrade_check_finish")}, thread = EventThread.MAIN_THREAD)
            public void onEvent(Boolean boolean0) {
                if(this.dcB.isDisposed()) {
                    RxBusUtil.unregister(this);
                    return;
                }
                this.dcB.onNext(boolean0);
                this.dcB.onComplete();
            }
        };
        observableEmitter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.ReporterProvider.VOzxwju0Wp3Ih7ll0X9briwO9bU(reporterProvider$10));
        RxBusUtil.register(reporterProvider$10);
    }

    private static HealthManagerSystemReport Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HMSDiagnostics hMSDiagnostics0) throws Exception {
    }

    private List Zzz(List list0) throws Exception {
    }

    @Override  // com.dji.industry.reporter.IReporterInject
    public boolean aOo() {
    }

    @Override  // com.dji.industry.reporter.IReporterInject
    public Observable aOp() {
        return Observable.create(new -..Lambda.ReporterProvider.apxyyF480s-GKh78D89AYEy5dJM(this));
    }

    @Override  // com.dji.industry.reporter.IReporterInject
    public Observable aOq() {
    }

    @Override  // com.dji.industry.reporter.IReporterInject
    public String aOr() {
    }

    @Override  // com.dji.industry.reporter.IReporterInject
    public String aOs() {
        return "release";
    }

    private static void ba(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.reporter.IReporterInject
    public Context getContext() {
        return DJISDKManager.getInstance().getContext();
    }

    @Override  // com.dji.industry.reporter.IReporterInject
    public UpgradeManager getUpgradeManager() {
    }

    @Override  // com.dji.industry.reporter.IReporterInject
    public String in(String s) {
    }

    private String io(String s) {
    }

    public static List lambda$RjCMfwD4B1n0sf5O_CmVLNZjajE(ReporterProvider reporterProvider0, List list0) {
    }

    public static void lambda$VOzxwju0Wp3Ih7ll0X9briwO9bU(Object object0) {
        ReporterProvider.ba(object0);
    }

    public static void lambda$apxyyF480s-GKh78D89AYEy5dJM(ReporterProvider reporterProvider0, ObservableEmitter observableEmitter0) {
        reporterProvider0.OO000000000(observableEmitter0);
    }

    public static HealthManagerSystemReport lambda$bmDFoo7eVgS1zUqXJjIBn-SDU9Y(HMSDiagnostics hMSDiagnostics0) {
    }
}

