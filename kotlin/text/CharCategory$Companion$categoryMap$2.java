package kotlin.text;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

final class CharCategory.Companion.categoryMap.2 extends Lambda implements Function0 {
    public static final CharCategory.Companion.categoryMap.2 nCa;

    static {
    }

    CharCategory.Companion.categoryMap.2() {
        super(0);
    }

    public final Map cEp() {
        CharCategory[] arr_charCategory = CharCategory.values();
        Map map0 = new LinkedHashMap(RangesKt.eA(MapsKt.XX(arr_charCategory.length), 16));
        for(int v = 0; v < arr_charCategory.length; ++v) {
            CharCategory charCategory0 = arr_charCategory[v];
            map0.put(Integer.valueOf(charCategory0.getValue()), charCategory0);
        }
        return map0;
    }

    @Override  // kotlin.jvm.functions.Function0
    public Object invoke() {
    }
}

