package com.amap.api.maps;

import android.content.Context;
import android.os.RemoteException;

public final class MapsInitializer {
    public static final int HTTP;
    public static final int HTTPS;
    private static boolean a;
    private static boolean b;
    private static boolean c;
    private static boolean d;
    private static boolean e;
    private static boolean f;
    private static boolean g;
    private static ExceptionLogger h;
    private static int i;
    public static String sdcardDir;

    static {
    }

    public static ExceptionLogger getExceptionLogger() {
    }

    public static boolean getNetWorkEnable() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static int getProtocol() {
    }

    public static boolean getTextureDestroyRender() {
        return MapsInitializer.f;
    }

    public static boolean getTextureSizeChangedInvoked() {
    }

    public static boolean getTextureViewDestorySync() {
    }

    public static String getVersion() {
    }

    public static void initialize(Context context0) throws RemoteException {
    }

    public static boolean isDownloadCoordinateConvertLibrary() {
        return MapsInitializer.b;
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static boolean isLoadWorldGridMap() {
    }

    public static void loadWorldGridMap(boolean z) {
        MapsInitializer.c = z;
    }

    public static void setApiKey(String s) {
    }

    public static void setBuildingHeight(int v) {
    }

    public static void setDownloadCoordinateConvertLibrary(boolean z) {
    }

    public static void setExceptionLogger(ExceptionLogger exceptionLogger0) {
    }

    public static void setHost(String s) {
    }

    public static void setNetWorkEnable(boolean z) {
        MapsInitializer.a = z;
    }

    public static void setProtocol(int v) {
    }

    public static void setTextureDestroyedRender(boolean z) {
    }

    public static void setTextureSizeChangedInvoked(boolean z) {
    }

    public static void setTextureViewDestorySync(boolean z) {
    }
}

