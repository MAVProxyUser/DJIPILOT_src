package com.dji.industry.pilot.datareporter;

import android.content.Context;
import com.dji.analytics.DJIA;
import com.dji.industry.pilot.data.repository.UserDataRepository;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.gdpr.PrivacyAuthManager;
import dji.keysdk.BatteryKey;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.KeyListener;
import dji.midware.data.config.P3.ProductType;
import java.util.HashMap;

public class ReportUtils {
    static class LazyHolder {
        private static ReportUtils cUV;

        static {
        }

        static ReportUtils ajO() {
        }
    }

    private static final String TAG;
    private static final String cTK;
    private static String cUE;
    private static String cUF;
    private static String cUG;
    private String cUH;
    private static DJIKey cUI;
    private static KeyListener cUJ;
    private static DJIKey cUK;
    private static KeyListener cUL;
    private static DJIKey cUM;
    private static KeyListener cUN;
    private static UserDataRepository cUO;
    private static KeyManager cUP;
    private boolean cUQ;
    private ProductType cUR;
    private String cUS;
    private int cUT;
    private String cUU;
    private static String sn;

    static {
    }

    private ReportUtils() {
    }

    ReportUtils(com.dji.industry.pilot.datareporter.ReportUtils.1 reportUtils$10) {
    }

    public String HH() {
        if(KeyManager.getInstance() == null) {
            return null;
        }
        FlightControllerKey flightControllerKey0 = FlightControllerKey.create("SerialNumber");
        return (String)KeyManager.getInstance().getValue(flightControllerKey0);
    }

    public String JE() {
    }

    private static void Wwwwwwwwwwwwwwwww(Object object0, Object object1) {
    }

    private static void Wwwwwwwwwwwwwwwwww(Object object0, Object object1) {
    }

    private static void Wwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
    }

    public String Wwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    private String Wwwwwwwwwwwwwwwwwwww(ProductType productType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, HashMap hashMap0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, HashMap hashMap0) {
    }

    public void aG(String s) {
    }

    private String ajA() {
        return "" + MultiRcAuthority.getInstance().aqf();
    }

    public HashMap ajB() {
    }

    public HashMap ajC() {
    }

    public HashMap ajD() {
        return this.ajz();
    }

    public HashMap ajE() {
    }

    public HashMap ajF() {
    }

    public String ajG() {
    }

    public String ajH() {
        if(KeyManager.getInstance() == null) {
            return null;
        }
        BatteryKey batteryKey0 = BatteryKey.create("FirmwareVersion");
        return (String)KeyManager.getInstance().getValue(batteryKey0);
    }

    public String ajI() {
    }

    public String ajJ() {
    }

    public String ajK() {
        return ReportUtils.cUF;
    }

    public String ajL() {
        return "";
    }

    public String ajM() {
    }

    public String ajN() {
    }

    public void ajs() {
    }

    public void ajt() {
        synchronized(this) {
            if(this.cUQ) {
                DJIA.G(false);
                DJIA.E(true);
            }
        }
    }

    public void aju() {
        synchronized(this) {
            if(this.cUQ) {
                DJIA.G(true);
                DJIA.E(false);
            }
        }
    }

    public boolean ajv() {
        return PrivacyAuthManager.getInstance().aQJ();
    }

    public boolean ajw() {
    }

    private void ajx() {
    }

    public boolean ajy() {
    }

    public HashMap ajz() {
    }

    private String fB(String s) {
    }

    public static String fC(String s) {
    }

    public String fD(String s) {
    }

    public String fE(String s) {
    }

    public String getCountryCode() {
    }

    public static ReportUtils getInstance() {
        return LazyHolder.ajO();
    }

    public static void lambda$-aI1N9ayFjiwkHOCKzWgIDj0FOo(Object object0, Object object1) {
        ReportUtils.Wwwwwwwwwwwwwwwwwww(object0, object1);
    }

    public static void lambda$ipx8PeBD1JnCLec21FzxCCjNFM0(Object object0, Object object1) {
        ReportUtils.Wwwwwwwwwwwwwwwww(object0, object1);
    }

    public static void lambda$tBThIjv4CjtPOkg2IdSATIyDcLM(Object object0, Object object1) {
        ReportUtils.Wwwwwwwwwwwwwwwwww(object0, object1);
    }

    private String lh(int v) {
    }

    private static String li(int v) {
    }

    public void onDestroy() {
        this.ajx();
    }

    class com.dji.industry.pilot.datareporter.ReportUtils.1 {
    }

}

