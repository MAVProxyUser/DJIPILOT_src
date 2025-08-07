package com.squareup.wire.internal;

import com.squareup.wire.ProtoAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public final class Internal {
    public static int Kkkkkkkkkkkkkkkkkkkk(Object object0, Object object1) {
    }

    public static IllegalStateException Wwwww(Object[] arr_object) {
    }

    public static void Wwwwwwwwww(Map map0) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwww(String s, List list0) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, List list0) {
        if(list0 != null) {
            return list0 != Collections.emptyList() && !(list0 instanceof ImmutableList) ? new ArrayList(list0) : new MutableOnWriteList(list0);
        }
        throw new NullPointerException(s + " == null");
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, Object object2) {
    }

    public static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Map map0) {
    }

    public static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Map map0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, Object object2, Object object3, Object[] arr_object) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, ProtoAdapter protoAdapter0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, ProtoAdapter protoAdapter0) {
        for(Object object0: map0.entrySet()) {
            ((Map.Entry)object0).setValue(protoAdapter0.ee(((Map.Entry)object0).getValue()));
        }
    }

    public static List cFx() {
    }

    public static Map cFy() {
    }

    public static void ef(List list0) {
    }

    public static boolean equals(Object object0, Object object1) {
    }
}

