package com.dji.frame.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import java.util.List;

public class V_JsonUtil {
    public static Gson gson;

    public static String Illlll(Object object0) {
    }

    public static void Illlllllll(String s, String s1) {
    }

    public static String Kkkkkkk(List list0) {
    }

    public static Gson PE() {
    }

    public static String PF() {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Class class0) {
    }

    @Deprecated
    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Class class0) {
        return V_JsonUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, class0);
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, TypeToken typeToken0) {
    }

    public static String cA(String s) {
        return new GsonBuilder().setPrettyPrinting().create().toJson(new JsonParser().parse(s));
    }

    public static void e(String s, String s1) {
    }

    public static String toJson(Object object0) {
        return V_JsonUtil.PE().toJson(object0);
    }
}

