package com.dji.active;

import dji.midware.data.config.P3.ProductType;
import dji.thirdparty.afinal.http.AjaxCallBack;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.ParseException;

public class DeviceCheckManager {
    public static DeviceCheckStatus bGn;
    private static String bGo;

    static {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0, String s, String s1, DeviceCheckViewInterface deviceCheckViewInterface0) {

        final class com.dji.active.DeviceCheckManager.1 extends AjaxCallBack {
            final DeviceCheckViewInterface bGp;

            com.dji.active.DeviceCheckManager.1(DeviceCheckViewInterface deviceCheckViewInterface0) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onLoading(long v, long v1) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onStart(boolean z) {
            }

            @Override  // dji.thirdparty.afinal.http.AjaxCallBack
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
            }
        }

    }

    static String access$000() {
    }

    public static Header[] getFinalHttpHeader() {

        final class com.dji.active.DeviceCheckManager.2 implements Header {
            com.dji.active.DeviceCheckManager.2() {
                super();
            }

            public HeaderElement[] getElements() throws ParseException {
            }

            public String getName() {
                return "apikey";
            }

            public String getValue() {
            }
        }


        final class com.dji.active.DeviceCheckManager.3 implements Header {
            public HeaderElement[] getElements() throws ParseException {
            }

            public String getName() {
            }

            public String getValue() {
            }
        }

    }

    public static void log(String s, Object[] arr_object) {
    }
}

