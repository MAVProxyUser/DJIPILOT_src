package com.google.android.datatransport.runtime.util;

import android.util.SparseArray;
import com.google.android.datatransport.Priority;
import java.util.EnumMap;

public final class PriorityMapping {
    private static EnumMap PRIORITY_INT_MAP;
    private static SparseArray PRIORITY_MAP;

    static {
    }

    public static int toInt(Priority priority0) {
    }

    public static Priority valueOf(int v) {
        Priority priority0 = (Priority)PriorityMapping.PRIORITY_MAP.get(v);
        if(priority0 != null) {
            return priority0;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + v);
    }
}

