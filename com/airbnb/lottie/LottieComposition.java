package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class LottieComposition {
    public static class Factory {
        static final class ListenerAdapter implements Cancellable, LottieListener {
            private final OnCompositionLoadedListener bcN;
            private boolean cancelled;

            private ListenerAdapter(OnCompositionLoadedListener onCompositionLoadedListener0) {
            }

            ListenerAdapter(OnCompositionLoadedListener onCompositionLoadedListener0, com.airbnb.lottie.LottieComposition.1 lottieComposition$10) {
                this(onCompositionLoadedListener0);
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
            }

            @Override  // com.airbnb.lottie.Cancellable
            public void cancel() {
            }

            @Override  // com.airbnb.lottie.LottieListener
            public void onResult(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LottieComposition)object0));
            }
        }

        public static LottieComposition QQOOOOOOOOO(String s) {
        }

        @Deprecated
        public static LottieComposition Wwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s) {
            return (LottieComposition)LottieCompositionFactory.Wwwwwwwwwwwwwwwwwwww(context0, s).getValue();
        }

        public static LottieComposition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0) {
        }

        public static Cancellable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, OnCompositionLoadedListener onCompositionLoadedListener0) {
        }

        public static Cancellable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, OnCompositionLoadedListener onCompositionLoadedListener0) {
        }

        public static Cancellable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, OnCompositionLoadedListener onCompositionLoadedListener0) {
        }

        public static Cancellable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, OnCompositionLoadedListener onCompositionLoadedListener0) {
        }

        public static Cancellable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, OnCompositionLoadedListener onCompositionLoadedListener0) {
        }

        public static LottieComposition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, JSONObject jSONObject0) {
        }

        public static LottieComposition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0) throws IOException {
        }

        public static LottieComposition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, boolean z) {
        }
    }

    private final PerformanceTracker bcA;
    private final HashSet bcB;
    private Map bcC;
    private Map bcD;
    private Map bcE;
    private List bcF;
    private SparseArrayCompat bcG;
    private LongSparseArray bcH;
    private List bcI;
    private float bcJ;
    private float bcK;
    private boolean bcL;
    private int bcM;
    private Rect bounds;
    private float frameRate;

    public LottieComposition() {
        this.bcA = new PerformanceTracker();
        this.bcB = new HashSet();
        this.bcM = 0;
    }

    public Layer Kkkkkkkkkkkkkkkkkkkkkkkk(long v) {
    }

    public Marker OO0(String s) {
    }

    public List OO00(String s) {
    }

    public void OO000(String s) {
    }

    public void Uuu(boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, float f, float f1, float f2, List list0, LongSparseArray longSparseArray0, Map map0, Map map1, SparseArrayCompat sparseArrayCompat0, Map map2, List list1) {
    }

    public void dg(int v) {
        this.bcM += v;
    }

    public Rect getBounds() {
    }

    public float getDuration() {
    }

    public float getFrameRate() {
    }

    public PerformanceTracker getPerformanceTracker() {
    }

    public void setPerformanceTrackingEnabled(boolean z) {
    }

    public boolean tS() {
        return this.bcL;
    }

    public int tT() {
    }

    public ArrayList tU() {
        return new ArrayList(Arrays.asList(this.bcB.toArray(new String[this.bcB.size()])));
    }

    public float tV() {
    }

    public float tW() {
        return this.bcK;
    }

    public List tX() {
    }

    public SparseArrayCompat tY() {
    }

    public Map tZ() {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("LottieComposition:\n");
        for(Object object0: this.bcI) {
            stringBuilder0.append(((Layer)object0).toString("\t"));
        }
        return stringBuilder0.toString();
    }

    public List ua() {
    }

    public boolean ub() {
        return this.bcD.isEmpty() ^ 1;
    }

    public Map uc() {
        return this.bcD;
    }

    public float ud() {
        return this.bcK - this.bcJ;
    }

    class com.airbnb.lottie.LottieComposition.1 {
    }

}

