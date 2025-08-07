package androidx.core.util;

import android.util.LruCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

public final class LruCacheKt {
    public static final LruCache Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Function2 function20, Function1 function10, Function4 function40) {
    }

    public static LruCache Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Function2 function20, Function1 function10, Function4 function40, int v1, Object object0) {
        if((v1 & 2) != 0) {
            function20 = LruCacheKt.lruCache.1.INSTANCE;
        }
        if((v1 & 4) != 0) {
            function10 = LruCacheKt.lruCache.2.INSTANCE;
        }
        if((v1 & 8) != 0) {
            function40 = LruCacheKt.lruCache.3.INSTANCE;
        }
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function20, "sizeOf");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function10, "create");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function40, "onEntryRemoved");
        return new LruCacheKt.lruCache.4(function20, function10, function40, v, v);
    }
}

