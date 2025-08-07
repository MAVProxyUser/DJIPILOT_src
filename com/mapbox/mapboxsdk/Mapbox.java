package com.mapbox.mapboxsdk;

import android.content.Context;
import android.content.res.AssetManager;
import com.mapbox.mapboxsdk.exceptions.MapboxConfigurationException;

public final class Mapbox {
    private static Mapbox INSTANCE;
    private static final String TAG;
    private String accessToken;
    private AccountsManager accounts;
    private Context context;
    private static ModuleProvider moduleProvider;

    Mapbox(Context context0, String s) {
        this.context = context0;
        this.accessToken = s;
    }

    public static String getAccessToken() {
        Mapbox.validateMapbox();
        return Mapbox.INSTANCE.accessToken;
    }

    public static Context getApplicationContext() {
    }

    private static AssetManager getAssetManager() {
        return Mapbox.getApplicationContext().getResources().getAssets();
    }

    public static Mapbox getInstance(Context context0, String s) {
    }

    public static ModuleProvider getModuleProvider() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static boolean hasInstance() {
    }

    static boolean isAccessTokenValid(String s) {
    }

    public static Boolean isConnected() {
    }

    public static void setAccessToken(String s) {
    }

    public static void setConnected(Boolean boolean0) {
    }

    public static void throwIfAccessTokenInvalid(String s) {
        if(Mapbox.isAccessTokenValid(s)) {
            return;
        }
        throw new MapboxConfigurationException("A valid access token parameter is required when using a Mapbox service.\nPlease see https://www.mapbox.com/help/create-api-access-token/ to learn how to create one.\nMore information in this guide https://www.mapbox.com/help/first-steps-android-sdk/#access-tokens.Currently provided token is: " + s);
    }

    private static void validateMapbox() {
    }
}

