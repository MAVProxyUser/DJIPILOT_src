package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.base.zap;

public final class ListenerHolder {
    public static final class ListenerKey {
        private final Object zajk;
        private final String zajn;

        ListenerKey(Object object0, String s) {
        }

        @Override
        public final boolean equals(Object object0) {
        }

        @Override
        public final int hashCode() {
        }
    }

    public interface Notifier {
        void notifyListener(Object arg1);

        void onNotifyListenerFailed();
    }

    final class zaa extends zap {
        private final ListenerHolder zajm;

        public zaa(ListenerHolder listenerHolder0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public final void handleMessage(Message message0) {
        }
    }

    private final zaa zajj;
    private volatile Object zajk;
    private final ListenerKey zajl;

    ListenerHolder(Looper looper0, Object object0, String s) {
    }

    public final void clear() {
    }

    public final ListenerKey getListenerKey() {
        return this.zajl;
    }

    public final boolean hasListener() {
    }

    public final void notifyListener(Notifier listenerHolder$Notifier0) {
    }

    final void notifyListenerInternal(Notifier listenerHolder$Notifier0) {
    }
}

