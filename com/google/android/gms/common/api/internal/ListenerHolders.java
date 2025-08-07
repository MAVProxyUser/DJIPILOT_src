package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Set;

public class ListenerHolders {
    private final Set zajo;

    public static ListenerHolder createListenerHolder(Object object0, Looper looper0, String s) {
    }

    public static ListenerKey createListenerKey(Object object0, String s) {
        Preconditions.checkNotNull(object0, "Listener must not be null");
        Preconditions.checkNotNull(s, "Listener type must not be null");
        Preconditions.checkNotEmpty(s, "Listener type must not be empty");
        return new ListenerKey(object0, s);
    }

    public final void release() {
        for(Object object0: this.zajo) {
            ((ListenerHolder)object0).clear();
        }
        this.zajo.clear();
    }

    public final ListenerHolder zaa(Object object0, Looper looper0, String s) {
    }
}

