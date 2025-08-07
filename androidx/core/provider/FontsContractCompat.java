package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.provider.BaseColumns;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.core.content.res.ResourcesCompat.FontCallback;
import androidx.core.graphics.TypefaceCompatUtil;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

public class FontsContractCompat {
    public static final class Columns implements BaseColumns {
        public static final String FILE_ID;
        public static final String ITALIC;
        public static final String RESULT_CODE;
        public static final int RESULT_CODE_FONT_NOT_FOUND;
        public static final int RESULT_CODE_FONT_UNAVAILABLE;
        public static final int RESULT_CODE_MALFORMED_QUERY;
        public static final int RESULT_CODE_OK;
        public static final String TTC_INDEX;
        public static final String VARIATION_SETTINGS;
        public static final String WEIGHT;

    }

    public static class FontFamilyResult {
        public static final int STATUS_OK;
        public static final int STATUS_UNEXPECTED_DATA_PROVIDED;
        public static final int STATUS_WRONG_CERTIFICATES;
        private final int Ud;
        private final FontInfo[] Ue;

        public FontFamilyResult(int v, FontInfo[] arr_fontsContractCompat$FontInfo) {
        }

        public FontInfo[] gL() {
        }

        public int getStatusCode() {
        }
    }

    public static class FontInfo {
        private final boolean QA;
        private final int QC;
        private final int Qz;
        private final int mResultCode;
        private final Uri mUri;

        public FontInfo(Uri uri0, int v, int v1, boolean z, int v2) {
            this.mUri = (Uri)Preconditions.checkNotNull(uri0);
            this.QC = v;
            this.Qz = v1;
            this.QA = z;
            this.mResultCode = v2;
        }

        public int getResultCode() {
            return this.mResultCode;
        }

        public int getTtcIndex() {
        }

        public Uri getUri() {
        }

        public int getWeight() {
        }

        public boolean isItalic() {
        }
    }

    public static class FontRequestCallback {
        public @interface FontRequestFailReason {
        }

        public static final int FAIL_REASON_FONT_LOAD_ERROR;
        public static final int FAIL_REASON_FONT_NOT_FOUND;
        public static final int FAIL_REASON_FONT_UNAVAILABLE;
        public static final int FAIL_REASON_MALFORMED_QUERY;
        public static final int FAIL_REASON_PROVIDER_NOT_FOUND;
        public static final int FAIL_REASON_WRONG_CERTIFICATES;
        public static final int RESULT_OK;
        public static final int Uf;

        public void onTypefaceRequestFailed(int v) {
        }

        public void onTypefaceRetrieved(Typeface typeface0) {
        }
    }

    static final class TypefaceResult {
        final Typeface Ug;
        final int Uh;

        TypefaceResult(Typeface typeface0, int v) {
        }
    }

    static final LruCache Ru;
    public static final String TJ;
    static final int TK;
    static final int TL;
    private static final int TM;
    private static final SelfDestructiveThread TN;
    static final SimpleArrayMap TP;
    private static final Comparator TQ;
    static final Object sLock;

    static {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FontRequest fontRequest0, FontRequestCallback fontsContractCompat$FontRequestCallback0, Handler handler0) {

        class androidx.core.provider.FontsContractCompat.4 implements Runnable {
            final FontRequest TR;
            final Context TY;
            final Handler TZ;
            final FontRequestCallback Ua;

            androidx.core.provider.FontsContractCompat.4(Context context0, FontRequest fontRequest0, Handler handler0, FontRequestCallback fontsContractCompat$FontRequestCallback0) {
            }

            @Override
            public void run() {
                FontFamilyResult fontsContractCompat$FontFamilyResult0;
                try {
                    fontsContractCompat$FontFamilyResult0 = FontsContractCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.TY, null, this.TR);
                }
                catch(PackageManager.NameNotFoundException unused_ex) {
                    androidx.core.provider.FontsContractCompat.4.1 fontsContractCompat$4$10 = new Runnable() {
                        final androidx.core.provider.FontsContractCompat.4 Ub;

                        {
                            androidx.core.provider.FontsContractCompat.4.this = fontsContractCompat$40;
                            super();
                        }

                        @Override
                        public void run() {
                        }
                    };
                    this.TZ.post(fontsContractCompat$4$10);
                    return;
                }
                if(fontsContractCompat$FontFamilyResult0.getStatusCode() != 0) {
                    switch(fontsContractCompat$FontFamilyResult0.getStatusCode()) {
                        case 1: {
                            androidx.core.provider.FontsContractCompat.4.2 fontsContractCompat$4$20 = new Runnable() {
                                final androidx.core.provider.FontsContractCompat.4 Ub;

                                @Override
                                public void run() {
                                }
                            };
                            this.TZ.post(fontsContractCompat$4$20);
                            return;
                        }
                        case 2: {
                            break;
                        }
                        default: {
                            androidx.core.provider.FontsContractCompat.4.4 fontsContractCompat$4$40 = new Runnable() {
                                final androidx.core.provider.FontsContractCompat.4 Ub;

                                {
                                    androidx.core.provider.FontsContractCompat.4.this = fontsContractCompat$40;
                                    super();
                                }

                                @Override
                                public void run() {
                                }
                            };
                            this.TZ.post(fontsContractCompat$4$40);
                            return;
                        }
                    }
                    androidx.core.provider.FontsContractCompat.4.3 fontsContractCompat$4$30 = new Runnable() {
                        final androidx.core.provider.FontsContractCompat.4 Ub;

                        {
                            androidx.core.provider.FontsContractCompat.4.this = fontsContractCompat$40;
                            super();
                        }

                        @Override
                        public void run() {
                        }
                    };
                    this.TZ.post(fontsContractCompat$4$30);
                    return;
                }
                FontInfo[] arr_fontsContractCompat$FontInfo = fontsContractCompat$FontFamilyResult0.gL();
                if(arr_fontsContractCompat$FontInfo != null && arr_fontsContractCompat$FontInfo.length != 0) {
                    for(int v = 0; v < arr_fontsContractCompat$FontInfo.length; ++v) {
                        FontInfo fontsContractCompat$FontInfo0 = arr_fontsContractCompat$FontInfo[v];
                        if(fontsContractCompat$FontInfo0.getResultCode() != 0) {
                            int v1 = fontsContractCompat$FontInfo0.getResultCode();
                            if(v1 < 0) {
                                androidx.core.provider.FontsContractCompat.4.6 fontsContractCompat$4$60 = new Runnable() {
                                    final androidx.core.provider.FontsContractCompat.4 Ub;

                                    @Override
                                    public void run() {
                                    }
                                };
                                this.TZ.post(fontsContractCompat$4$60);
                                return;
                            }
                            androidx.core.provider.FontsContractCompat.4.7 fontsContractCompat$4$70 = new Runnable(v1) {
                                final androidx.core.provider.FontsContractCompat.4 Ub;
                                final int Uc;

                                @Override
                                public void run() {
                                }
                            };
                            this.TZ.post(fontsContractCompat$4$70);
                            return;
                        }
                    }
                    Typeface typeface0 = FontsContractCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.TY, null, arr_fontsContractCompat$FontInfo);
                    if(typeface0 == null) {
                        androidx.core.provider.FontsContractCompat.4.8 fontsContractCompat$4$80 = new Runnable() {
                            final androidx.core.provider.FontsContractCompat.4 Ub;

                            {
                                androidx.core.provider.FontsContractCompat.4.this = fontsContractCompat$40;
                                super();
                            }

                            @Override
                            public void run() {
                            }
                        };
                        this.TZ.post(fontsContractCompat$4$80);
                        return;
                    }
                    androidx.core.provider.FontsContractCompat.4.9 fontsContractCompat$4$90 = new Runnable(typeface0) {
                        final Typeface QL;
                        final androidx.core.provider.FontsContractCompat.4 Ub;

                        {
                            androidx.core.provider.FontsContractCompat.4.this = fontsContractCompat$40;
                            this.QL = typeface0;
                            super();
                        }

                        @Override
                        public void run() {
                        }
                    };
                    this.TZ.post(fontsContractCompat$4$90);
                    return;
                }
                androidx.core.provider.FontsContractCompat.4.5 fontsContractCompat$4$50 = new Runnable() {
                    final androidx.core.provider.FontsContractCompat.4 Ub;

                    @Override
                    public void run() {
                    }
                };
                this.TZ.post(fontsContractCompat$4$50);
            }
        }

    }

    public static ProviderInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PackageManager packageManager0, FontRequest fontRequest0, Resources resources0) throws PackageManager.NameNotFoundException {
    }

    public static Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CancellationSignal cancellationSignal0, FontInfo[] arr_fontsContractCompat$FontInfo) {
    }

    public static Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FontRequest fontRequest0, FontCallback resourcesCompat$FontCallback0, Handler handler0, boolean z, int v, int v1) {

        class androidx.core.provider.FontsContractCompat.1 implements Callable {
            final FontRequest TR;
            final int TT;
            final String TU;
            final Context val$context;

            androidx.core.provider.FontsContractCompat.1(Context context0, FontRequest fontRequest0, int v, String s) {
            }

            @Override
            public Object call() throws Exception {
            }

            public TypefaceResult gK() throws Exception {
                TypefaceResult fontsContractCompat$TypefaceResult0 = FontsContractCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$context, this.TR, this.TT);
                if(fontsContractCompat$TypefaceResult0.Ug != null) {
                    FontsContractCompat.Ru.put(this.TU, fontsContractCompat$TypefaceResult0.Ug);
                }
                return fontsContractCompat$TypefaceResult0;
            }
        }


        class androidx.core.provider.FontsContractCompat.2 implements ReplyCallback {
            final FontCallback TV;
            final Handler TX;

            androidx.core.provider.FontsContractCompat.2(FontCallback resourcesCompat$FontCallback0, Handler handler0) {
            }

            @Override  // androidx.core.provider.SelfDestructiveThread$ReplyCallback
            public void Wwwwwwwwwwwww(Object object0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypefaceResult fontsContractCompat$TypefaceResult0) {
            }
        }


        class androidx.core.provider.FontsContractCompat.3 implements ReplyCallback {
            final String TU;

            androidx.core.provider.FontsContractCompat.3(String s) {
            }

            @Override  // androidx.core.provider.SelfDestructiveThread$ReplyCallback
            public void Wwwwwwwwwwwww(Object object0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((TypefaceResult)object0));
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypefaceResult fontsContractCompat$TypefaceResult0) {
            }
        }

    }

    public static FontFamilyResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CancellationSignal cancellationSignal0, FontRequest fontRequest0) throws PackageManager.NameNotFoundException {
    }

    static TypefaceResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FontRequest fontRequest0, int v) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FontRequest fontRequest0, Resources resources0) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Signature[] arr_signature) {
        List list0 = new ArrayList();
        for(int v = 0; v < arr_signature.length; ++v) {
            list0.add(arr_signature[v].toByteArray());
        }
        return list0;
    }

    public static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FontInfo[] arr_fontsContractCompat$FontInfo, CancellationSignal cancellationSignal0) {
        HashMap hashMap0 = new HashMap();
        for(int v = 0; v < arr_fontsContractCompat$FontInfo.length; ++v) {
            FontInfo fontsContractCompat$FontInfo0 = arr_fontsContractCompat$FontInfo[v];
            if(fontsContractCompat$FontInfo0.getResultCode() == 0) {
                Uri uri0 = fontsContractCompat$FontInfo0.getUri();
                if(!hashMap0.containsKey(uri0)) {
                    hashMap0.put(uri0, TypefaceCompatUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, cancellationSignal0, uri0));
                }
            }
        }
        return Collections.unmodifiableMap(hashMap0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FontRequest fontRequest0, FontRequestCallback fontsContractCompat$FontRequestCallback0, Handler handler0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    static FontInfo[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FontRequest fontRequest0, String s, CancellationSignal cancellationSignal0) {
    }

    public static void gJ() {
    }

    class androidx.core.provider.FontsContractCompat.5 implements Comparator {
        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

}

