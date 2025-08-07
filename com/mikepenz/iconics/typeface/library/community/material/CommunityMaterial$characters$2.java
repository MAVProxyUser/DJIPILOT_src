package com.mikepenz.iconics.typeface.library.community.material;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class CommunityMaterial.characters.2 extends Lambda implements Function0 {
    public static final CommunityMaterial.characters.2 ivS;

    static {
    }

    public final Map cEp() {
        Map map0 = new LinkedHashMap();
        Icon[] arr_communityMaterial$Icon = Icon.values();
        for(int v1 = 0; v1 < arr_communityMaterial$Icon.length; ++v1) {
            Icon communityMaterial$Icon0 = arr_communityMaterial$Icon[v1];
            Pair pair0 = TuplesKt.Kkk(communityMaterial$Icon0.name(), Character.valueOf(communityMaterial$Icon0.getCharacter()));
            map0.put(pair0.getFirst(), pair0.getSecond());
        }
        Icon2[] arr_communityMaterial$Icon2 = Icon2.values();
        for(int v = 0; v < arr_communityMaterial$Icon2.length; ++v) {
            Icon2 communityMaterial$Icon20 = arr_communityMaterial$Icon2[v];
            Pair pair1 = TuplesKt.Kkk(communityMaterial$Icon20.name(), Character.valueOf(communityMaterial$Icon20.getCharacter()));
            map0.put(pair1.getFirst(), pair1.getSecond());
        }
        return map0;
    }

    @Override  // kotlin.jvm.functions.Function0
    public Object invoke() {
        return this.cEp();
    }
}

