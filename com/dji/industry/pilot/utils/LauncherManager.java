package com.dji.industry.pilot.utils;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.dji.active.ActiveInjectManager;
import com.dji.active.controller.DJIActiveLauncher;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.utils.PreferencesUtil;
import com.dji.industry.pilot.common.Constant;
import com.dji.industry.pilot.data.service.config.ServiceConfig;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.datareporter.reporter.DeviceInfoReporter;
import com.dji.industry.pilot.flightbase.ActiveProvider;
import com.dji.industry.pilot.flightbase.toobar.ReporterProvider;
import com.dji.industry.reporter.ReporterInjectManager;
import com.tbruyelle.rxpermissions2.RxPermissions;
import dji.log.DJILog;
import dji.ui.utils.UILibSharedPreferences;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.SingleSource;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import org.greenrobot.eventbus.EventBusBuilder;

public class LauncherManager {
    private static final String TAG;
    private static final String gEB;
    private static final String gEC;
    public static boolean gED;
    public static boolean gEE;
    private static Thread.UncaughtExceptionHandler gEF;

    static {
    }

    public static boolean Kkkkkkkkkkkkkkkk(Activity activity0) {
        RxPermissions rxPermissions0 = new RxPermissions(activity0);
        rxPermissions0.oQ(false);
        String[] arr_s = Constant.cwe;
        for(int v = 0; v < arr_s.length; ++v) {
            if(!rxPermissions0.sN(arr_s[v])) {
                return false;
            }
        }
        return true;
    }

    public static Observable Kkkkkkkkkkkkkkkkk(Activity activity0) {

        final class com.dji.industry.pilot.utils.LauncherManager.7 implements Function {
            final Activity val$activity;

            com.dji.industry.pilot.utils.LauncherManager.7(Activity activity0) {
            }

            public ObservableSource Kkkkkkkkkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        final class com.dji.industry.pilot.utils.LauncherManager.8 implements ObservableOnSubscribe {
            final Activity val$activity;

            com.dji.industry.pilot.utils.LauncherManager.8(Activity activity0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
                observableEmitter0.onNext(Boolean.valueOf(LauncherManager.Kkkkkkkkkkkkkkkk(this.val$activity)));
                observableEmitter0.onComplete();
            }
        }

    }

    public static Single Q(Context context0) {

        final class com.dji.industry.pilot.utils.LauncherManager.1 implements Function {
            final Context val$context;

            com.dji.industry.pilot.utils.LauncherManager.1(Context context0) {
            }

            public SingleSource Kkkk(Boolean boolean0) throws Exception {
                ReporterProvider reporterProvider0 = new ReporterProvider();
                ReporterInjectManager.INSTANCE.setReporterInject(reporterProvider0);
                LauncherManager.ae(this.val$context);
                MultiRcManager.getInstance().onStart();
                DJILog.controller().print(false).encrypt(((boolean)1));
                LauncherManager.access$000(this.val$context);
                DeviceInfoReporter.ajS();
                LauncherManager.access$100(this.val$context);
                LauncherManager.gED = true;
                return Single.fE(boolean0);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        final class com.dji.industry.pilot.utils.LauncherManager.2 implements Function {
            public SingleSource Kkkk(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        final class com.dji.industry.pilot.utils.LauncherManager.3 implements SingleOnSubscribe {
            final Context val$context;

            com.dji.industry.pilot.utils.LauncherManager.3(Context context0) {
            }

            @Override  // io.reactivex.SingleOnSubscribe
            public void subscribe(SingleEmitter singleEmitter0) throws Exception {
            }
        }

    }

    public static void R(Context context0) {
        FactoryConfig.tooYoung(context0);
        ServiceConfig.bM(FactoryConfig.bNm());
        boolean z = PreferencesUtil.getBoolean("pref_key_silent_mode", false);
        ServiceConfig.bN(z);
        LogUtil.i("initLDM", String.valueOf(z));
        Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.LauncherManager.rPPxypV5VX4LswkPVAZlmUAfSpQ(context0)).fF(Boolean.valueOf(false)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL()).subscribe();
    }

    private static void R(Throwable throwable0) throws Exception {
        LogUtil.saveLog("RxJavaError", Log.getStackTraceString(throwable0));
    }

    private static void S(Context context0) {
    }

    private static void S(Throwable throwable0) throws Exception {
    }

    private static void T(Context context0) {

        final class com.dji.industry.pilot.utils.LauncherManager.4 implements Thread.UncaughtExceptionHandler {
            final Context val$context;

            com.dji.industry.pilot.utils.LauncherManager.4(Context context0) {
            }

            @Override
            public void uncaughtException(Thread thread0, Throwable throwable0) {
            }
        }

    }

    static void T(Throwable throwable0) {
    }

    public static void U(Context context0) {
        Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletableOnSubscribe(context0) {
            final Context val$context;

            {
                this.val$context = context0;
                super();
            }

            @Override  // io.reactivex.CompletableOnSubscribe
            public void subscribe(CompletableEmitter completableEmitter0) throws Exception {
            }
        }).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Schedulers.ekK()).subscribe();
    }

    private static void V(Context context0) {
    }

    private static void W(Context context0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, SingleEmitter singleEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EventBusBuilder eventBusBuilder0, String s) {
    }

    private static void X(Context context0) {
    }

    private static void Y(Context context0) {
        int v = UILibSharedPreferences.dp(context0);
        int v1 = SharedPreferencesUtil.getInt("pref_key_unit", 3, false);
        if(v != v1) {
            UILibSharedPreferences.Illllll(context0, v1);
        }
    }

    private static void Z(Context context0) {
        DJIProductConfigManager.Mm(context0);
        ActiveProvider activeProvider0 = new ActiveProvider();
        ActiveInjectManager.getInstance.setActiveInject(activeProvider0);
        DJIActiveLauncher.getInstance().init(context0);
    }

    private static void aa(Context context0) {
    }

    private static void ab(Context context0) {
    }

    public static boolean ac(Context context0) {
    }

    static void access$000(Context context0) {
    }

    static void access$100(Context context0) {
    }

    public static void ad(Context context0) {
    }

    public static void ae(Context context0) {
    }

    private static void af(Context context0) {
    }

    private static void ag(Context context0) {
    }

    private static void ah(Context context0) {
    }

    public static void ai(Context context0) {
        PilotCloudControl.bOM().init(context0);
    }

    private static void aj(Context context0) {
    }

    private static void ak(Context context0) {
    }

    static void al(Context context0) {
    }

    static void am(Context context0) {
        LauncherManager.X(context0);
    }

    static void an(Context context0) {
    }

    static void ao(Context context0) {
    }

    static void ap(Context context0) {
    }

    static void aq(Context context0) {
    }

    private static void bNV() {
    }

    private static void bNW() {
    }

    public static void bNX() {
    }

    public static void bNY() {
    }

    public static void bNZ() {
    }

    public static void bOa() {
    }

    public static void bOb() {
    }

    public static void bOc() {
    }

    static void bOd() {
    }

    static Thread.UncaughtExceptionHandler bOe() {
    }

    private static void handleException(Throwable throwable0) {

        final class com.dji.industry.pilot.utils.LauncherManager.5 implements Consumer {
            com.dji.industry.pilot.utils.LauncherManager.5() {
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                Navigator.aR(Pandora.getContext());
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private static void initData(Context context0) {
    }

    private static void initLog(Context context0) {
    }

    public static void lZ(String s) {
    }

    public static void lambda$V71bRafPQYPnn1Jy5gKWfqkx6tY(Throwable throwable0) {
        LauncherManager.S(throwable0);
    }

    public static boolean lambda$_nzFaADfVD3QQ9QzOhaF4hpA3RA(boolean z) {
    }

    public static void lambda$gGQhzVrjlHUSN6WuqPjerU2vi6M(Throwable throwable0) {
    }

    public static void lambda$rPPxypV5VX4LswkPVAZlmUAfSpQ(Context context0, SingleEmitter singleEmitter0) {
    }

    private static boolean lo(boolean z) {
        return (ServiceConfig.isLDMEnabled()) || !z;
    }

    private static void sometimesNaive(Context context0) {
    }

    public static void tooSimple(Context context0) {
    }
}

