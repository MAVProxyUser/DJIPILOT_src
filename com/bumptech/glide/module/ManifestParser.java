package com.bumptech.glide.module;

import android.content.Context;
import java.util.List;

public final class ManifestParser {
    private static final String bAt;
    private final Context context;

    public ManifestParser(Context context0) {
    }

    private static GlideModule Cc(String s) {
        Object object0;
        Class class0;
        try {
            class0 = Class.forName(s);
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", classNotFoundException0);
        }
        try {
            object0 = class0.newInstance();
        }
        catch(InstantiationException instantiationException0) {
            throw new RuntimeException("Unable to instantiate GlideModule implementation for " + class0, instantiationException0);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException("Unable to instantiate GlideModule implementation for " + class0, illegalAccessException0);
        }
        if((object0 instanceof GlideModule)) {
            return (GlideModule)object0;
        }
        throw new RuntimeException("Expected instanceof GlideModule, but found: " + object0);
    }

    public List Dm() {
    }
}

