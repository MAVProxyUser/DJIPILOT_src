package com.google.android.gms.common.util;

import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class CollectionUtils {
    public static boolean isEmpty(Collection collection0) {
    }

    public static List listOf() {
    }

    public static List listOf(Object object0) {
    }

    public static List listOf(Object[] arr_object) {
    }

    public static Map mapOf(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
    }

    public static Map mapOf(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11) {
    }

    public static Map mapOfKeyValueArrays(Object[] arr_object, Object[] arr_object1) {
    }

    public static Set mutableSetOfWithSize(int v) {
        return v == 0 ? new ArraySet() : CollectionUtils.zza(v, true);
    }

    public static Set setOf(Object object0, Object object1, Object object2) {
    }

    public static Set setOf(Object[] arr_object) {
    }

    private static Set zza(int v, boolean z) {
    }

    private static Map zzb(int v, boolean z) {
        return v <= 0x100 ? new ArrayMap(v) : new HashMap(v, 1.0f);
    }
}

