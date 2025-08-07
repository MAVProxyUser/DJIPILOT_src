package com.dji.industry.reporter.customized;

import android.text.TextUtils;
import com.dji.industry.reporter.Reporter;
import com.dji.industry.reporter.internal.BaseReporter;
import dji.common.error.DJIError;
import dji.common.flightcontroller.FlightAction;
import dji.common.flightcontroller.GPSSignalLevel;
import dji.common.flightcontroller.rtk.ReferenceStationSource;
import dji.common.mobilenetwork.MobileNetworkConnectionState;
import dji.internal.PackInfo.PackType;
import dji.internal.PackInfo.UserFlightInfoPack;
import dji.internal.mobilenetwork.MobileNetworkLinkType;
import dji.log.DJILog;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.listener.DJIActionCallback;
import io.reactivex.SingleSource;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class FlightReporter extends BaseReporter {
    private static final String TAG;
    private float[] cUq;
    private static final float cUr;
    private static final float gQZ;
    private boolean gRa;
    private float gRb;
    private float gRc;
    private float gRd;
    private float gRe;
    private String gRf;
    private AtomicInteger gRg;
    private AtomicInteger gRh;
    private long mStartTime;

    private void Kk(Float float0) throws Exception {
    }

    private static Boolean Kkkkkkkkkkkkkkkkkkkkkkkk(Object object0, Object object1) throws Exception {
    }

    private static Boolean Wwwwwwwwww(Object[] arr_object) throws Exception {
    }

    private static Boolean Wwwwwwwwwww(Object[] arr_object) throws Exception {
        return Boolean.TRUE;
    }

    private void Wwwwwwwwwwwwwwwwwww(HashMap hashMap0) {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Integer integer0) throws Exception {
        hashMap0.put("action", String.valueOf(integer0));
        return Boolean.valueOf(true);
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Integer integer0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Integer integer0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Integer integer0) throws Exception {
        hashMap0.put("obstacle", String.valueOf(integer0));
        return Boolean.valueOf(true);
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Integer integer0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Boolean boolean0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Integer integer0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Boolean boolean0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Integer integer0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Boolean boolean0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Integer integer0) throws Exception {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Integer integer0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Boolean boolean0) throws Exception {
        Reporter.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("DPilot_drone_takeoff_PM430", hashMap0);
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Integer integer0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Boolean boolean0) throws Exception {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightReporter flightReporter0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightReporter flightReporter0, float f) {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Integer integer0) throws Exception {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightAction flightAction0) throws Exception {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightReporter flightReporter0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightReporter flightReporter0, float f) {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkConnectionState mobileNetworkConnectionState0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Float float0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, byte[] arr_b) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightAction flightAction0) throws Exception {
        int v = flightAction0.value();
        this.gRg.set(v);
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightReporter flightReporter0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightReporter flightReporter0, float f) {
        flightReporter0.gRe = f;
        return f;
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkConnectionState mobileNetworkConnectionState0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, UserFlightInfoPack packInfo$UserFlightInfoPack0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, Float float0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0, byte[] arr_b) throws Exception {
    }

    public float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
    }

    private void bQH() {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, "SubscribePack", new DJIActionCallback() {
            final FlightReporter gRi;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                DJILog.logWriteD("FlightReporter", "subscribe user_flight_info failed, error = " + dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[]{PackType.USER_FLIGHT_INFO});
    }

    private void bQI() {

        class com.dji.industry.reporter.customized.FlightReporter.2 implements DJIActionCallback {
            final FlightReporter gRi;

            com.dji.industry.reporter.customized.FlightReporter.2() {
                FlightReporter.this = flightReporter0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                DJILog.logWriteD("FlightReporter", "unsubscribe user_flight_info failed, error = " + dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private void bQJ() {
    }

    private void bQK() {
    }

    private void bQL() {
    }

    private void bQM() {
    }

    private void bQN() {
    }

    private void bQO() {
    }

    private void bQP() {

        class com.dji.industry.reporter.customized.FlightReporter.3 implements Consumer {
            final FlightReporter gRi;

            com.dji.industry.reporter.customized.FlightReporter.3(FlightReporter flightReporter0) {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.reporter.customized.FlightReporter.4 implements Consumer {
            final FlightReporter gRi;

            com.dji.industry.reporter.customized.FlightReporter.4(FlightReporter flightReporter0) {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.reporter.customized.FlightReporter.5 implements Consumer {
            final FlightReporter gRi;

            com.dji.industry.reporter.customized.FlightReporter.5(FlightReporter flightReporter0) {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    private void bQQ() {

        class com.dji.industry.reporter.customized.FlightReporter.6 implements Consumer {
            final FlightReporter gRi;

            com.dji.industry.reporter.customized.FlightReporter.6(FlightReporter flightReporter0) {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                if(object0 != null && ((((float)(((Float)object0))) > FlightReporter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gRi)))) {
                    FlightReporter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gRi, ((Float)object0).floatValue());
                }
            }
        }

    }

    private void bQR() {
    }

    private Predicate bQS() {

        class com.dji.industry.reporter.customized.FlightReporter.7 implements Predicate {
            final FlightReporter gRi;
            private Double gRj;

            com.dji.industry.reporter.customized.FlightReporter.7(FlightReporter flightReporter0) {
            }

            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Double double0) throws Exception {
            }

            @Override  // io.reactivex.functions.Predicate
            public boolean test(Object object0) throws Exception {
            }
        }

    }

    private String bQT() {
    }

    private String bQU() {
    }

    private String bQV() {
        return String.valueOf(((Integer)FlightReporter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getFlightControllerKey("GoHomeAltitude"))));
    }

    private String bQW() {
    }

    private static Integer dA(Object object0) throws Exception {
    }

    private static Integer dB(Object object0) throws Exception {
    }

    private static Integer dC(Object object0) throws Exception {
    }

    private static Integer dD(Object object0) throws Exception {
    }

    private static Integer dE(Object object0) throws Exception {
    }

    private static Integer dF(Object object0) throws Exception {
        GPSSignalLevel gPSSignalLevel0 = (GPSSignalLevel)object0;
        if(gPSSignalLevel0 == GPSSignalLevel.NONE) {
            gPSSignalLevel0 = GPSSignalLevel.LEVEL_0;
        }
        return gPSSignalLevel0.value();
    }

    private static Integer dG(Object object0) throws Exception {
    }

    private static Integer dH(Object object0) throws Exception {
        return ((FlightAction)object0).value();
    }

    private void dI(Object object0) throws Exception {
    }

    private String dJ(Object object0) throws Exception {
    }

    private static FlightAction dK(Object object0) throws Exception {
    }

    private static MobileNetworkConnectionState dL(Object object0) throws Exception {
    }

    private static Double dk(Object object0) throws Exception {
    }

    private static Double dl(Object object0) throws Exception {
    }

    private static Double dm(Object object0) throws Exception {
    }

    private static Double dn(Object object0) throws Exception {
    }

    private static UserFlightInfoPack do(Object object0) throws Exception {
        return (UserFlightInfoPack)object0;
    }

    private static byte[] dp(Object object0) throws Exception {
    }

    private static byte[] dq(Object object0) throws Exception {
    }

    private static Float dr(Object object0) throws Exception {
    }

    private static Float ds(Object object0) throws Exception {
        return (float)(((Float)object0));
    }

    private void ds(Boolean boolean0) throws Exception {
    }

    private static Boolean dt(Object object0) throws Exception {
        return Boolean.valueOf(((Boolean)object0).booleanValue());
    }

    private static Boolean du(Object object0) throws Exception {
    }

    private static Boolean dv(Object object0) throws Exception {
    }

    private static Integer dw(Object object0) throws Exception {
        if(((MobileNetworkLinkType)object0) == MobileNetworkLinkType.LINK_AUTO) {
            return (int)1;
        }
        return ((MobileNetworkLinkType)object0) == MobileNetworkLinkType.LINK_LTE ? ((int)0) : ((int)2);
    }

    private static MobileNetworkConnectionState dx(Object object0) throws Exception {
        return (MobileNetworkConnectionState)object0;
    }

    private static Integer dy(Object object0) throws Exception {
    }

    private static Integer dz(Object object0) throws Exception {
        return (object0 instanceof ReferenceStationSource) ? ((int)((ReferenceStationSource)object0).value) : ((int)0);
    }

    private int getGpsLevel() {
    }

    public static MobileNetworkConnectionState lambda$-5hKZZD3KBsGiF-i42_P6WnokY8(Object object0) {
    }

    public static Double lambda$-PRpCmo0lAT0KWkXdev3K4lsQ-U(Object object0) {
        return FlightReporter.dl(object0);
    }

    public static Integer lambda$1BtaoZNZJYVfrKt4rDyg_6qrWo4(Object object0) {
    }

    public static Boolean lambda$1xTBTd7JAEvRnsl4a-bn1_qDoz8(HashMap hashMap0, Integer integer0) {
    }

    public static UserFlightInfoPack lambda$2cWxMn2rKOGy9shq_lVhHpZ07S8(Object object0) {
        return (UserFlightInfoPack)object0;
    }

    public static Integer lambda$34lOtcTqPRQ0JMUG5mCdrdQEUTM(Object object0) {
    }

    public static Boolean lambda$5V5vOB7ullaUL9DJ4tsj6TBYNuA(HashMap hashMap0, Integer integer0) {
    }

    public static byte[] lambda$5iviMIuc-GXPH0K0mP2MeLr84QY(Object object0) {
    }

    public static Boolean lambda$5ybTHX5G-SIGvcD5UZ6p_FETbyI(HashMap hashMap0, Integer integer0) {
        return FlightReporter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hashMap0, integer0);
    }

    public static void lambda$6SrOP-isgwiHtufpG-1XjV-a4l0(FlightReporter flightReporter0, FlightAction flightAction0) {
    }

    public static Boolean lambda$6g86VguCzDk2cfBohzpUkMvaKvQ(HashMap hashMap0, Float float0) {
    }

    public static Boolean lambda$6iZBII91ty7tDfBLmbUfyFCtT84(HashMap hashMap0, Boolean boolean0) {
    }

    public static Boolean lambda$6mVCMydGjhQf10OLlhP9EAXPs-s(HashMap hashMap0, Integer integer0) {
    }

    public static void lambda$7WWcKbb73M9AeRAM_iPzK0Zz53w(FlightReporter flightReporter0, Float float0) {
    }

    public static boolean lambda$7pUfxTc8KpgzLQtQbEi0T4e_7Ow(String s) {
    }

    public static Boolean lambda$8zsfo6AvpTaYKmWL8rd7RxfAfXs(FlightReporter flightReporter0, HashMap hashMap0, Integer integer0) {
    }

    public static void lambda$99TR8hiqXFmFG4SVW17GAzit7UY(HashMap hashMap0, Boolean boolean0) {
    }

    public static Double lambda$A5E2GIbyU1w5S3Bm5rTnH_jVDPw(Object object0) {
    }

    public static Integer lambda$CmUEO9PjidbR95htp9bCO90c8Hs(Object object0) {
    }

    public static FlightAction lambda$FD8c7iuGkyWwtqSdzqznAmChLAs(Object object0) {
    }

    public static Boolean lambda$GMOG4V9srSCklQz7yfQCvmeb1rY(HashMap hashMap0, Integer integer0) {
    }

    public static Integer lambda$HmiXbAnqOnSkTIbFmkivqZw_Vj0(Object object0) {
    }

    public static Boolean lambda$Hui9hFUa1OfRS3kgf2ZP4O2Mnrk(HashMap hashMap0, Boolean boolean0) {
    }

    public static Boolean lambda$I9FUJhdsGgFzEwDeKN20cejlsmw(Object object0) {
    }

    public static Float lambda$Je3sLRvWedaopmA4ckq9nbAqsXU(Object object0) {
    }

    public static Boolean lambda$JtJJXDzVaL_LuihFFOQWzdz18wA(Object[] arr_object) {
    }

    public static Boolean lambda$KZq4zSE41qa61IEh9Dip7IGpTmA(HashMap hashMap0, Integer integer0) {
    }

    public static boolean lambda$LupMtYVTXBOLUAZMA8ZF2-5DIxo(FlightAction flightAction0) {
    }

    public static Boolean lambda$M8oZPeaCtbjLSXS9oATsg5kzAtQ(MobileNetworkConnectionState mobileNetworkConnectionState0) {
    }

    public static Boolean lambda$N81JOS0ph1M6EN52T9Zes6nm5E0(Object object0) {
        return FlightReporter.dt(object0);
    }

    public static Boolean lambda$OkLQpqnmik5hd3qDSarLQHadfYM(HashMap hashMap0, Float float0) {
    }

    public static Boolean lambda$OzrzSP2eq7m7JPwx0kyeFRkwwUM(HashMap hashMap0, Integer integer0) {
    }

    public static Integer lambda$PFtdJOxqCIKXo_Jb7yQlgZw3VB8(Object object0) {
    }

    public static Boolean lambda$PUUKHrDZjg_OjIXceXyLeXBNOtc(HashMap hashMap0, Boolean boolean0) {
    }

    public static Boolean lambda$RVM53dpYPxGehp-PAjGH3ty0WXI(HashMap hashMap0, Integer integer0) {
    }

    public static Integer lambda$SmsCDMIDn9B-7t7jY_PbOErwoEk(Object object0) {
    }

    public static void lambda$Umg4UtpyS-JpQ-btPiWvxT0RtEk(FlightReporter flightReporter0, String s) {
    }

    public static MobileNetworkConnectionState lambda$Ur2yAhbHAJxReiRkPKuVzRx_t10(Object object0) {
    }

    public static Double lambda$Xwdd2daHvOKhmOSDAMQqqvnEVGM(Object object0) {
    }

    public static Double lambda$aXid03fS9zbA-6pkHB3ds7cKnkU(Object object0) {
    }

    public static SingleSource lambda$aj16Aa9U90ZI4ehiJsTF5t7mI_8(MobileNetworkConnectionState mobileNetworkConnectionState0) {
    }

    public static Boolean lambda$bicEhfKJU-2dT-3PkkXvBNLu9Xc(Object[] arr_object) {
    }

    public static Integer lambda$egn0r635J27gkfaFnWvzrtXAmsU(Object object0) {
    }

    public static byte[] lambda$ghvdvyRWlZ55s0GtRFX95KLJ5V4(Object object0) {
    }

    public static Boolean lambda$hAFVqxMjwrA3I6zfynofRWO-Ggw(HashMap hashMap0, UserFlightInfoPack packInfo$UserFlightInfoPack0) {
    }

    public static Boolean lambda$ixBpqn8OBOeL7vEIsUxrUqCiTA0(Object object0) {
    }

    public static Boolean lambda$kSe9WDPxFzosb3aRv5ktigODwi4(HashMap hashMap0, byte[] arr_b) {
    }

    public static Integer lambda$ksu1-3Iafy5wiwCHHLZnuQQicE0(Object object0) {
    }

    public static String lambda$m9I07VGjKCqG-VIQ03fYWN--f4g(FlightReporter flightReporter0, Object object0) {
    }

    public static Integer lambda$mNPTS0zXLELH-aKQN3z-7hKiEa0(Object object0) {
    }

    public static Integer lambda$niOwpFNIJeDDPnxsmwtUSYLA6u8(Object object0) {
    }

    public static void lambda$of2i1c-P5XSMZtaFBo_R8d524lo(FlightReporter flightReporter0, Boolean boolean0) {
        flightReporter0.ds(boolean0);
    }

    public static Boolean lambda$qoePSIYtqOUFBaEXW80utZrsHrM(HashMap hashMap0, byte[] arr_b) {
        return FlightReporter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hashMap0, arr_b);
    }

    public static void lambda$rL7y6ZusO98EWKpSdW-mPciskcc(FlightReporter flightReporter0, Object object0) {
    }

    public static Boolean lambda$ra0pVEfzDpmih_GIux7IJsHbLMQ(HashMap hashMap0, Integer integer0) {
    }

    public static Boolean lambda$tQj68_hCUAnYHA5lKPIwmUPUf0M(HashMap hashMap0, Integer integer0) {
    }

    public static void lambda$tt4kXb2G-RCXRkJeyerwMtDuqkM(HashMap hashMap0, Boolean boolean0) {
    }

    public static Float lambda$v3ml-1SkD3jN_5KtvIepsTeNk_A(Object object0) {
    }

    public static Boolean lambda$wTyBiM5Lg2jLWeblKiwwx5wY8u8(Object object0, Object object1) {
    }

    public static Integer lambda$yxj2ScayBkj98EY_uHWvYXNkAzQ(Object object0) {
        return (Integer)object0;
    }

    private int mD(String s) {
    }

    private String mE(String s) {
    }

    private void mF(String s) throws Exception {
    }

    private static boolean mG(String s) throws Exception {
        return TextUtils.isEmpty(s) ^ 1;
    }

    @Override  // com.dji.industry.reporter.internal.BaseReporter
    public void onStart() {
    }

    @Override  // com.dji.industry.reporter.internal.BaseReporter
    public void onStop() {
    }

    private String xV(int v) {
    }

    class com.dji.industry.reporter.customized.FlightReporter.8 {
        static final int[] gRk;

        static {
        }
    }

}

