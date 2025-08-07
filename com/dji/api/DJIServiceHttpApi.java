package com.dji.api;

import android.text.TextUtils;
import com.dji.api.protocol.IDJIServiceHttpApi.IDJIGOApi;
import com.dji.api.protocol.IDJIServiceHttpApi.IDeviceStore;
import com.dji.api.protocol.IDJIServiceHttpApi.IFAQ;
import com.dji.api.protocol.IDJIServiceHttpApi.IGeo;
import com.dji.api.protocol.IDJIServiceHttpApi.IPush;
import com.dji.api.protocol.IDJIServiceHttpApi;
import com.dji.config.ApiConfig;
import com.dji.util.Util;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.ParseException;

public class DJIServiceHttpApi implements IDJIServiceHttpApi {
    public static class DJIGOApi implements IDJIGOApi {
        public static String KU() {
        }

        public static String KV() {
        }

        public static String KW() {
            return "https://djigoapi.djiservice.org/academy/search";
        }

        public static String Kkkkkkk(String s, String s1) {
        }

        public static String Kkkkkkkk(String s, String s1) {
        }

        private static String Wwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
        }

        public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) {
        }

        public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1) {
        }

        public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1) {
        }

        // String Decryptor: 1 succeeded, 0 failed
        private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object[] arr_object) {
        }

        public static String aL(String s) {
        }

        public static String getDomain() {
        }
    }

    public static class DeviceStore implements IDeviceStore {
        public static String KX() {
        }

        private static String Wwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
        }

        private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object[] arr_object) {
        }

        public static String aM(String s) {
            return DeviceStore.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("api/components/djigo-device-%1$s.json", new Object[]{s});
        }

        public static String getDomain() {
            return Util.Zzzzzzzzzzz("https://s.detcms.com", "https://s.detcms.com");
        }
    }

    public static class FAQ implements IFAQ {
        public static String Kkkkkk(String s, String s1) {
        }

        private static String Wwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
        }

        public static String getDomain() {
        }
    }

    public static class Geo implements IGeo {
        public static String KY() {
        }

        public static String KZ() {
        }

        public static String La() {
        }
    }

    public static class KongDjiService {
        private static String bQf;

        static {
        }

        public static String Lb() {
        }

        private static String Wwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
            return Util.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("https://apigateway.djiservice.org", KongDjiService.bQf, arr_s);
        }

        public static void aN(String s) {
        }

        public static String getDomain() {
        }
    }

    public static class Push implements IPush {
        private static String bQf;
        private static String bQk;
        private static String bQl;
        private static String bQm;
        private static String bQn;

        static {
        }

        public static String Lc() {
        }

        public static String Ld() {
        }

        public static String Le() {
        }

        public static String Lf() {
            return !ApiConfig.Nb().isDebug() || (TextUtils.isEmpty(Push.bQn)) ? "K2QD7GcVXlrOFTeT" : Push.bQn;
        }

        public static String Lg() {
        }

        private static String Wwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
            return Util.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("https://push.djiservice.org", "", arr_s);
        }

        public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, String s4) {
        }

        public static String getDomain() {
        }
    }

    private static final String TAG;
    private static String bQf;
    private static String bQj;

    static {
    }

    public static String KG() {
    }

    public static String KH() {
        return "https://apigateway.djiservice.org/api/v1/sn/status";
    }

    public static String KI() {
        return DJIServiceHttpApi.Wwwwwwwwwwwwwwwwwwwwwwwww(new String[]{"api/v1/ab_funcs/query"});
    }

    public static String KJ() {
    }

    public static String KK() {
    }

    public static String KL() {
    }

    public static String KM() {
        return DJIServiceHttpApi.Wwwwwwwwwwwwwwwwwwwwwwwww(new String[]{"api/v1/djicare/result"});
    }

    public static String KN() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static String KO() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static String KP() {
        return DJIServiceHttpApi.Wwwwwwwwwwwwwwwwwwwwwwwww(new String[]{"api/v1/geocoder/reverse_online"});
    }

    public static Header[] KQ() {

        final class com.dji.api.DJIServiceHttpApi.3 implements Header {
            com.dji.api.DJIServiceHttpApi.3() {
                super();
            }

            public HeaderElement[] getElements() throws ParseException {
            }

            public String getName() {
            }

            public String getValue() {
            }
        }

    }

    public static String KR() {
    }

    public static String KS() {
    }

    public static String KT() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    private static String Wwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
    }

    public static void aI(String s) {
    }

    public static void aK(String s) {
    }

    public static String getDomain() {
    }

    public static Header[] getFinalHttpHeader() {

        final class com.dji.api.DJIServiceHttpApi.1 implements Header {
            com.dji.api.DJIServiceHttpApi.1() {
                super();
            }

            public HeaderElement[] getElements() throws ParseException {
            }

            public String getName() {
            }

            public String getValue() {
            }
        }


        final class com.dji.api.DJIServiceHttpApi.2 implements Header {
            com.dji.api.DJIServiceHttpApi.2() {
                super();
            }

            public HeaderElement[] getElements() throws ParseException {
            }

            public String getName() {
            }

            public String getValue() {
            }
        }

    }

    public static String getHost() {
    }
}

