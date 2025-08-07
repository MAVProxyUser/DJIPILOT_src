package com.dji.api;

import com.dji.api.protocol.IFlightHttpApi;
import java.util.Locale;

public class FlightHttpApi implements IFlightHttpApi {
    private static final String TAG;
    private static String bQf;
    private static String bQo;

    static {
        FlightHttpApi.TAG = FlightHttpApi.class.getSimpleName();
        FlightHttpApi.bQf = "";
        FlightHttpApi.bQo = "";
    }

    public static String Kkk(String s, String s1) {
    }

    public static String Kkkk(String s, String s1) {
    }

    public static String Kkkkk(String s, String s1) {
    }

    public static String Lj() {
    }

    public static String Lk() {
    }

    public static String Lm() {
        return FlightHttpApi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("api/v2/firmware/upgrade_log", new Object[0]);
    }

    public static String Ln() {
    }

    public static String Lo() {
    }

    public static String Lp() {
    }

    public static String Lq() {
    }

    public static String Lr() {
    }

    public static String Ls() {
        return FlightHttpApi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("api/v2/geocoder_service/geoip", new Object[0]);
    }

    public static String Lt() {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwww(int v, String s) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwww(int v, String s) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object[] arr_object) {
        return arr_object == null || arr_object.length <= 0 ? FlightHttpApi.Wwwwwwwwwwwwwwwwwwwwwwwww(new String[]{s}) : String.format(Locale.US, FlightHttpApi.Wwwwwwwwwwwwwwwwwwwwwwwww(new String[]{s}), arr_object);
    }

    public static void aI(String s) {
    }

    public static void aO(String s) {
        FlightHttpApi.bQo = s;
    }

    public static String aP(String s) {
    }

    public static String aQ(String s) {
        return FlightHttpApi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("flight/overview?token=%1$s", new Object[]{s});
    }

    public static String aR(String s) {
    }

    public static String aS(String s) {
    }

    public static String getDomain() {
    }
}

