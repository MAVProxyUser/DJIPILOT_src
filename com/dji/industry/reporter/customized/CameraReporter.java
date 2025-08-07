package com.dji.industry.reporter.customized;

import com.dji.industry.reporter.Reporter;
import com.dji.industry.reporter.internal.BaseReporter;
import com.dji.industry.reporter.model.PayloadIndex;
import com.dji.industry.reporter.observer.ConnectionPublisher;
import dji.common.camera.CameraStreamSettings;
import dji.common.camera.CameraVideoStreamSource;
import dji.common.camera.LaserServiceMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.VideoResolution;
import dji.internal.logics.CommonUtil;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;

public class CameraReporter extends BaseReporter {
    private static final int gQT;

    private static void Llll(Boolean boolean0) throws Exception {
    }

    private static Publisher Www(int v, Boolean boolean0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwww(Object[] arr_object) throws Exception {
        return Boolean.TRUE;
    }

    private static Boolean Wwwwwwwwwwwww(Object[] arr_object) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Integer integer0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Boolean boolean1, Boolean boolean2) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Integer integer0) throws Exception {
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Integer integer0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Integer integer0) throws Exception {
        if(((int)integer0) > 0 && this.cCd != null) {
            HashMap hashMap0 = new HashMap();
            hashMap0.put("video_duration", String.valueOf(integer0));
            LinkedList linkedList0 = new LinkedList();
            linkedList0.add(CameraReporter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getCameraKey(v, "ResolutionFrameRate")).Kkkkkkk(-..Lambda.CameraReporter.ZajKiAoMtx3X7cEoPy9iHWsPBeU.INSTANCE).fF(Integer.valueOf(0)).Kkkkkkk(new -..Lambda.CameraReporter.m-XXnfaMx5VMhwOZyep---P-0hw(hashMap0)));
            if(CommonUtil.isGD610Camera(v)) {
                linkedList0.add(CameraReporter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getCameraKey(v, "CaptureCameraStreamSettings")).Kkkkkkk(-..Lambda.CameraReporter.mLiFsW6aSfkuic9uKmi0QsfH3yE.INSTANCE).fF("0").Kkkkkkk(new -..Lambda.CameraReporter.wfp4IpWVp173ovTBvd8CzAdXjG4(hashMap0)));
            }
            this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(linkedList0, -..Lambda.CameraReporter.s7nhXrJVUPHG7DZjDQF9bbP6E1Q.INSTANCE).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL()).subscribe(new -..Lambda.CameraReporter.-jvyK3ptP9Dhvec4ihlJqjaJ9y4(hashMap0)));
        }
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Boolean boolean0) throws Exception {
        hashMap0.put("night_mode", String.valueOf(((int)boolean0.booleanValue())));
        return Boolean.valueOf(true);
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoResolution settingsDefinitions$VideoResolution0) {
        switch(com.dji.industry.reporter.customized.CameraReporter.1.gQU[settingsDefinitions$VideoResolution0.ordinal()]) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: {
                return 0;
            }
            case 8: 
            case 9: 
            case 10: 
            case 11: {
                return 1;
            }
            default: {
                return 2;
            }
        }
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Integer integer0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, String s) throws Exception {
        hashMap0.put("photo_storage", s);
        return Boolean.valueOf(true);
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, Integer integer1, Integer integer2) throws Exception {
        return Math.max(Math.max(integer0.intValue(), integer1.intValue()), integer2.intValue());
    }

    private static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, Throwable throwable0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Boolean boolean0) throws Exception {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LaserServiceMode laserServiceMode0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Integer integer0) throws Exception {
        hashMap0.put("video_size", String.valueOf(integer0));
        return Boolean.valueOf(true);
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, String s) throws Exception {
    }

    private static Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicInteger atomicInteger0, Boolean boolean0, Integer integer0) throws Exception {
    }

    private static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, Throwable throwable0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LaserServiceMode laserServiceMode0) throws Exception {
        Reporter.getInstance().fN("DPilot_tyndall");
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, Object object0, Predicate predicate0, int v1, Consumer consumer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, Object object0, Predicate predicate0, Consumer consumer0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, object0, predicate0, 0, consumer0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, object0, predicate0, 1, consumer0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, object0, predicate0, 2, consumer0);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Boolean boolean0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable[] arr_disposable, int v, int v1, String s, Object object0, Predicate predicate0, Consumer consumer0, Integer integer0) throws Exception {
    }

    private void bQF() {
    }

    private void bQG() {
    }

    private static String cW(Object object0) throws Exception {
        StringBuilder stringBuilder0 = new StringBuilder();
        if(((CameraStreamSettings)object0).isRequestCurrentScreen()) {
            stringBuilder0.append(CameraVideoStreamSource.DEFAULT.value());
        }
        for(Object object1: ((CameraStreamSettings)object0).getCameraVideoStreamSources()) {
            stringBuilder0.append(",");
            stringBuilder0.append(((CameraVideoStreamSource)object1).value());
        }
        return stringBuilder0.toString();
    }

    private static Integer cX(Object object0) throws Exception {
    }

    private static Integer cY(Object object0) throws Exception {
    }

    private static Boolean cZ(Object object0) throws Exception {
    }

    private static Integer da(Object object0) throws Exception {
    }

    private static String db(Object object0) throws Exception {
    }

    private static Boolean dc(Object object0) throws Exception {
    }

    private static Integer dd(Object object0) throws Exception {
    }

    private static Integer de(Object object0) throws Exception {
    }

    private static Integer df(Object object0) throws Exception {
        return ((ShootPhotoMode)object0).value();
    }

    private static Boolean dg(Object object0) throws Exception {
    }

    private static Boolean dh(Object object0) throws Exception {
    }

    private static Boolean di(Object object0) throws Exception {
    }

    private static Object dj(Object object0) throws Exception {
    }

    private static boolean dq(Boolean boolean0) throws Exception {
    }

    private static boolean dr(Boolean boolean0) throws Exception {
    }

    public static void lambda$-hHmzS8ejr8kSlhEfHO50DE7ebk(HashMap hashMap0, Boolean boolean0) {
    }

    public static void lambda$-jvyK3ptP9Dhvec4ihlJqjaJ9y4(HashMap hashMap0, Boolean boolean0) {
    }

    public static boolean lambda$1Zr7cgb4wib1L-ld5gihGHHHLLE(LaserServiceMode laserServiceMode0) {
        return CameraReporter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(laserServiceMode0);
    }

    public static ObservableSource lambda$64sAKJ7O2G3gbZ7ZkQi8S-AsOfw(int v, Integer integer0) {
        return CameraReporter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, integer0);
    }

    public static Boolean lambda$9QdlOFs9AcnIWC9RzM6F21-0vk0(HashMap hashMap0, Integer integer0) {
    }

    public static Boolean lambda$CCCQDpLbxxyVjsDxPPVsZHpWVxM(Object[] arr_object) {
    }

    public static Boolean lambda$CJ3mfuw-5e3YwVZALLtyJ07bk04(Object object0) {
        return (Boolean)object0;
    }

    public static boolean lambda$CpQHQEhK8_ZzpZvHyI29uiaHbtc(Boolean boolean0) {
    }

    public static void lambda$FHRT6Xely6gSDZtf5piA8U2cM_s(CameraReporter cameraReporter0, int v, Integer integer0) {
    }

    public static Boolean lambda$Fnyu3YO2KnM3cDtKkDiqGcEQ6hU(Object object0) {
    }

    public static Publisher lambda$FzZRKNHUEGcfUBJWNZHbWWgPoDI(int v, Boolean boolean0) {
    }

    public static Integer lambda$H6sLcsQaNyBjEhilQlrjBN23KEQ(Object object0) {
        return CameraReporter.df(object0);
    }

    public static Boolean lambda$M9Dqn3b9t72JlTZjjcInluLOzLk(Object object0) {
    }

    public static void lambda$OSXgHD-bDmMa39jTT19r9tR6ZlE(Boolean boolean0) {
    }

    public static Boolean lambda$RTHWuDI7dkbsnyXxXgf4z334C-8(Boolean boolean0, Boolean boolean1, Boolean boolean2) {
    }

    public static Integer lambda$TNWVGtHmHszZwsy8WSWWhe3-J4Y(AtomicInteger atomicInteger0, Boolean boolean0, Integer integer0) {
    }

    public static Boolean lambda$TvK5MTKecu502P_2RfLucryAEak(HashMap hashMap0, Boolean boolean0) {
        return CameraReporter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hashMap0, boolean0);
    }

    public static void lambda$UCBxZmcv3TYM9w_EgpfjhSskjg8(CameraReporter cameraReporter0, int v, Integer integer0) {
    }

    public static Boolean lambda$V2zogIl5xhX4GPzDnclLloVXuEA(HashMap hashMap0, String s) {
        return CameraReporter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hashMap0, s);
    }

    public static String lambda$WoT2IpnVylFNFdbFOF2VAKV8E-A(Object object0) {
    }

    public static void lambda$XPDMTiI99T8vh0Y54KwTWieNcTQ(Disposable[] arr_disposable, int v, int v1, String s, Object object0, Predicate predicate0, Consumer consumer0, Integer integer0) {
    }

    public static Integer lambda$ZajKiAoMtx3X7cEoPy9iHWsPBeU(Object object0) {
    }

    public static void lambda$ZmTYU6N_LfaQEwEOyaCNA5-DY78(LaserServiceMode laserServiceMode0) {
    }

    public static Object lambda$ZvCMGjlPWptTJbWeXkQ4nQddqG8(DJISDKCacheKey dJISDKCacheKey0, Throwable throwable0) {
    }

    public static Integer lambda$bBM7e2aR92N4nxt0M_Dbsxl2Bsw(Object object0) {
    }

    public static boolean lambda$ea0wCnRa4-LgJKu1-sX3UPWNXlU(Boolean boolean0) {
    }

    public static Integer lambda$eemZLeZU2EbMCD7XC7gAZ5UpwRQ(Object object0) {
    }

    public static Object lambda$i9OqbEYmKzQOOTiy59AFzwNuB0o(Object object0) {
    }

    public static Boolean lambda$m-XXnfaMx5VMhwOZyep---P-0hw(HashMap hashMap0, Integer integer0) {
    }

    public static String lambda$mLiFsW6aSfkuic9uKmi0QsfH3yE(Object object0) {
    }

    public static Boolean lambda$oeCUEj405dIcCMjl-h-nPFOprAc(Object object0) {
    }

    public static Object lambda$qkIOiaqG8SQfPDeLieIAlWtSAxU(DJISDKCacheKey dJISDKCacheKey0, Throwable throwable0) {
    }

    public static Integer lambda$rVvGhqV0edILhaL9bBTSAuzpEMU(Object object0) {
    }

    public static Boolean lambda$s7nhXrJVUPHG7DZjDQF9bbP6E1Q(Object[] arr_object) {
        return CameraReporter.Wwwwwwwwwwwww(arr_object);
    }

    public static Boolean lambda$wQKeJ5grlWj_oW3Nqns9CUzCt4o(Object object0) {
    }

    public static Boolean lambda$wfp4IpWVp173ovTBvd8CzAdXjG4(HashMap hashMap0, String s) {
    }

    public static void lambda$yg_cNDhp4GFoKTue33whzIBwHfU(Boolean boolean0) {
    }

    public static Integer lambda$zgjmh4-ECstMSEup0NW5w8hotek(Object object0) {
        return CameraReporter.dd(object0);
    }

    @Override  // com.dji.industry.reporter.internal.BaseReporter
    public void onStart() {
        super.onStart();
        this.bQF();
        this.bQG();
        Boolean boolean0 = Boolean.valueOf(false);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("IRCEnable", 0, boolean0, -..Lambda.CameraReporter.ea0wCnRa4-LgJKu1-sX3UPWNXlU.INSTANCE, -..Lambda.CameraReporter.yg_cNDhp4GFoKTue33whzIBwHfU.INSTANCE);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("InfraredThermalCameraSensorBurningProtectionEnabled", 2, boolean0, -..Lambda.CameraReporter.CpQHQEhK8_ZzpZvHyI29uiaHbtc.INSTANCE, -..Lambda.CameraReporter.OSXgHD-bDmMa39jTT19r9tR6ZlE.INSTANCE);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("LaserCtrlEnabled", -1, LaserServiceMode.UNKNOWN, -..Lambda.CameraReporter.1Zr7cgb4wib1L-ld5gihGHHHLLE.INSTANCE, -..Lambda.CameraReporter.ZmTYU6N_LfaQEwEOyaCNA5-DY78.INSTANCE);
    }

    private void xT(int v) {
        if(this.cCd == null) {
            return;
        }
        int v1 = PayloadIndex.az(1, v);
        CompositeDisposable compositeDisposable0 = this.cCd;
        -..Lambda.CameraReporter.YBRKY2n_AzHjCIZHb3Q9VW0W8NA -$$Lambda$CameraReporter$YBRKY2n_AzHjCIZHb3Q9VW0W8NA0 = new -..Lambda.CameraReporter.YBRKY2n_AzHjCIZHb3Q9VW0W8NA(this, v1);
        -..Lambda.CameraReporter.UCBxZmcv3TYM9w_EgpfjhSskjg8 -$$Lambda$CameraReporter$UCBxZmcv3TYM9w_EgpfjhSskjg80 = new -..Lambda.CameraReporter.UCBxZmcv3TYM9w_EgpfjhSskjg8(this, v1);
        compositeDisposable0.Wwwwwwwwwwwwwwwwwwwwwwww(ConnectionPublisher.getInstance().ya(v).flatMap(-$$Lambda$CameraReporter$YBRKY2n_AzHjCIZHb3Q9VW0W8NA0).distinctUntilChanged().subscribe(-$$Lambda$CameraReporter$UCBxZmcv3TYM9w_EgpfjhSskjg80));
    }

    private void xU(int v) {
    }

    class com.dji.industry.reporter.customized.CameraReporter.1 {
        static final int[] gQU;

        static {
        }
    }

}

