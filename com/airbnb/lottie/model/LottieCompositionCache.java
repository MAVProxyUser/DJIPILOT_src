package com.airbnb.lottie.model;

import androidx.collection.LruCache;
import com.airbnb.lottie.LottieComposition;

public class LottieCompositionCache {
    private static final LottieCompositionCache bgU;
    private final LruCache bgV;

    static {
    }

    public LottieComposition Sssssssss(String s) {
        return s == null ? null : ((LottieComposition)this.bgV.get(s));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, LottieComposition lottieComposition0) {
        if(s == null) {
            return;
        }
        this.bgV.put(s, lottieComposition0);
    }

    public void clear() {
    }

    public static LottieCompositionCache getInstance() {
    }

    public void resize(int v) {
    }
}

