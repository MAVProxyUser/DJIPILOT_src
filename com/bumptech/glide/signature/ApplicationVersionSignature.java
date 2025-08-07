package com.bumptech.glide.signature;

import android.content.Context;
import com.bumptech.glide.load.Key;
import java.util.concurrent.ConcurrentHashMap;

public final class ApplicationVersionSignature {
    private static final ConcurrentHashMap bBJ;

    static {
    }

    private static Key Illllllllllllllllll(Context context0) {
    }

    public static Key Illlllllllllllllllll(Context context0) {
        Key key0 = (Key)ApplicationVersionSignature.bBJ.get("com.dji.industry.pilot");
        if(key0 == null) {
            key0 = ApplicationVersionSignature.Illllllllllllllllll(context0);
            Key key1 = (Key)ApplicationVersionSignature.bBJ.putIfAbsent("com.dji.industry.pilot", key0);
            return key1 == null ? key0 : key1;
        }
        return key0;
    }

    static void reset() {
    }
}

