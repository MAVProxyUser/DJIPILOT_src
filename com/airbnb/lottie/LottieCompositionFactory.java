package com.airbnb.lottie;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.airbnb.lottie.model.LottieCompositionCache;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Utils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.Okio;
import org.json.JSONObject;

public class LottieCompositionFactory {
    private static final Map bcO;

    static {
    }

    private static boolean Kkkk(Context context0) {
    }

    public static LottieResult Wwwwwwww(String s, String s1) {
        return LottieCompositionFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Okio.buffer(Okio.source(new ByteArrayInputStream(s.getBytes())))), s1);
    }

    public static LottieTask Wwwwwwwww(String s, String s1) {
        return LottieCompositionFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s1, new Callable(s, s1) {
            final String bcQ;
            final String bcW;

            {
                this.bcW = s;
                this.bcQ = s1;
                super();
            }

            @Override
            public Object call() throws Exception {
            }

            public LottieResult ue() {
            }
        });
    }

    private static String Wwwwwwwwww(Context context0, int v) {
    }

    public static LottieResult Wwwwwwwwwww(Context context0, int v) {
        return LottieCompositionFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, v, LottieCompositionFactory.Wwwwwwwwww(context0, v));
    }

    public static LottieTask Wwwwwwwwwwww(Context context0, int v) {
        return LottieCompositionFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, v, LottieCompositionFactory.Wwwwwwwwww(context0, v));
    }

    public static LottieResult Wwwwwwwwwwwwwwwwwwww(Context context0, String s) {
    }

    public static LottieTask Wwwwwwwwwwwwwwwwwwwww(Context context0, String s) {
    }

    public static LottieResult Wwwwwwwwwwwwwwwwwwwwww(Context context0, String s) {
    }

    public static LottieTask Wwwwwwwwwwwwwwwwwwwwwww(Context context0, String s) {
    }

    public static LottieResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
    }

    public static LottieTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {

        class com.airbnb.lottie.LottieCompositionFactory.2 implements Callable {
            final Context TY;
            final String bcQ;
            final String bcR;

            com.airbnb.lottie.LottieCompositionFactory.2(Context context0, String s, String s1) {
            }

            @Override
            public Object call() throws Exception {
                return this.ue();
            }

            public LottieResult ue() {
            }
        }

    }

    public static LottieTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
        return LottieCompositionFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s1, new Callable(context0, s) {
            final String bcP;
            final Context val$context;

            @Override
            public Object call() throws Exception {
            }

            public LottieResult ue() {
            }
        });
    }

    public static LottieResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, String s) {
    }

    private static LottieResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZipInputStream zipInputStream0, String s) {
        LottieComposition lottieComposition0;
        HashMap hashMap0 = new HashMap();
        try {
            ZipEntry zipEntry0 = zipInputStream0.getNextEntry();
            lottieComposition0 = null;
            while(zipEntry0 != null) {
                String s1 = zipEntry0.getName();
                if(s1.contains("__MACOSX")) {
                    zipInputStream0.closeEntry();
                }
                else if(zipEntry0.getName().contains(".json")) {
                    lottieComposition0 = (LottieComposition)LottieCompositionFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Okio.buffer(Okio.source(zipInputStream0))), null, false).getValue();
                }
                else if(!s1.contains(".png") && !s1.contains(".webp")) {
                    zipInputStream0.closeEntry();
                }
                else {
                    String[] arr_s = s1.split("/");
                    hashMap0.put(arr_s[arr_s.length - 1], BitmapFactory.decodeStream(zipInputStream0));
                }
                zipEntry0 = zipInputStream0.getNextEntry();
            }
        }
        catch(IOException iOException0) {
            return new LottieResult(iOException0);
        }
        if(lottieComposition0 == null) {
            return new LottieResult(new IllegalArgumentException("Unable to parse composition"));
        }
        for(Object object0: hashMap0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            LottieImageAsset lottieImageAsset0 = LottieCompositionFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lottieComposition0, ((String)map$Entry0.getKey()));
            if(lottieImageAsset0 == null) {
                continue;
            }
            lottieImageAsset0.setBitmap(Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Bitmap)map$Entry0.getValue()), lottieImageAsset0.getWidth(), lottieImageAsset0.getHeight()));
        }
        for(Object object1: lottieComposition0.uc().entrySet()) {
            Map.Entry map$Entry1 = (Map.Entry)object1;
            if(((LottieImageAsset)map$Entry1.getValue()).getBitmap() != null) {
                continue;
            }
            return new LottieResult(new IllegalStateException("There is no image for " + ((LottieImageAsset)map$Entry1.getValue()).getFileName()));
        }
        if(s != null) {
            LottieCompositionCache.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, lottieComposition0);
        }
        return new LottieResult(lottieComposition0);
    }

    public static LottieResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, String s) {
    }

    public static LottieResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, String s) {
    }

    public static LottieResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZipInputStream zipInputStream0, String s) {
    }

    public static LottieResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0, String s) {
    }

    public static LottieTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, String s) {
        return LottieCompositionFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, new Callable(inputStream0, s) {
            final String bcQ;
            final InputStream bcU;

            @Override
            public Object call() throws Exception {
            }

            public LottieResult ue() {
            }
        });
    }

    private static LottieImageAsset Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0, String s) {
    }

    private static LottieResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, String s, boolean z) {
    }

    private static LottieResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0, String s, boolean z) {
        LottieResult lottieResult0;
        try {
            lottieResult0 = LottieCompositionFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Okio.buffer(Okio.source(inputStream0))), s);
        }
        catch(Throwable throwable0) {
            if(z) {
                Utils.closeQuietly(inputStream0);
            }
            throw throwable0;
        }
        if(z) {
            Utils.closeQuietly(inputStream0);
        }
        return lottieResult0;
    }

    public static LottieTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, String s) {

        class com.airbnb.lottie.LottieCompositionFactory.3 implements Callable {
            final Context TY;
            final WeakReference bcS;
            final int bcT;

            com.airbnb.lottie.LottieCompositionFactory.3(WeakReference weakReference0, Context context0, int v) {
                this.bcS = weakReference0;
                this.TY = context0;
                this.bcT = v;
                super();
            }

            @Override
            public Object call() throws Exception {
            }

            public LottieResult ue() {
                Context context0 = (Context)this.bcS.get();
                if(context0 == null) {
                    context0 = this.TY;
                }
                return LottieCompositionFactory.Wwwwwwwwwww(context0, this.bcT);
            }
        }

    }

    public static LottieTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonReader jsonReader0, String s) {

        class com.airbnb.lottie.LottieCompositionFactory.7 implements Callable {
            final String bcQ;
            final JsonReader bcX;

            com.airbnb.lottie.LottieCompositionFactory.7(JsonReader jsonReader0, String s) {
            }

            @Override
            public Object call() throws Exception {
            }

            public LottieResult ue() {
            }
        }

    }

    private static LottieTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Callable callable0) {

        class com.airbnb.lottie.LottieCompositionFactory.9 implements Callable {
            final LottieComposition bcZ;

            com.airbnb.lottie.LottieCompositionFactory.9(LottieComposition lottieComposition0) {
            }

            @Override
            public Object call() throws Exception {
            }

            public LottieResult ue() {
            }
        }


        class com.airbnb.lottie.LottieCompositionFactory.10 implements LottieListener {
            final String bcQ;

            com.airbnb.lottie.LottieCompositionFactory.10(String s) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LottieComposition lottieComposition0) {
            }

            @Override  // com.airbnb.lottie.LottieListener
            public void onResult(Object object0) {
            }
        }


        class com.airbnb.lottie.LottieCompositionFactory.11 implements LottieListener {
            final String bcQ;

            com.airbnb.lottie.LottieCompositionFactory.11(String s) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
            }

            @Override  // com.airbnb.lottie.LottieListener
            public void onResult(Object object0) {
            }
        }

    }

    public static LottieTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZipInputStream zipInputStream0, String s) {

        class com.airbnb.lottie.LottieCompositionFactory.8 implements Callable {
            final String bcQ;
            final ZipInputStream bcY;

            com.airbnb.lottie.LottieCompositionFactory.8(ZipInputStream zipInputStream0, String s) {
            }

            @Override
            public Object call() throws Exception {
            }

            public LottieResult ue() {
            }
        }

    }

    public static LottieTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0, String s) {

        class com.airbnb.lottie.LottieCompositionFactory.5 implements Callable {
            final String bcQ;
            final JSONObject bcV;

            com.airbnb.lottie.LottieCompositionFactory.5(JSONObject jSONObject0, String s) {
            }

            @Override
            public Object call() throws Exception {
            }

            public LottieResult ue() {
            }
        }

    }

    static Map access$000() {
    }

    public static void dh(int v) {
        LottieCompositionCache.getInstance().resize(v);
    }
}

