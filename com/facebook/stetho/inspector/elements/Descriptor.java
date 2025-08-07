package com.facebook.stetho.inspector.elements;

import com.facebook.stetho.common.ThreadBound;
import com.facebook.stetho.common.UncheckedCallable;
import java.util.Map;

public abstract class Descriptor implements NodeDescriptor {
    public interface Host extends ThreadBound {
        Descriptor getDescriptor(Object arg1);

        void onAttributeModified(Object arg1, String arg2, String arg3);

        void onAttributeRemoved(Object arg1, String arg2);
    }

    private Host mHost;

    @Override  // com.facebook.stetho.common.ThreadBound
    public final boolean checkThreadAccess() {
    }

    public final Host getHost() {
    }

    final void initialize(Host descriptor$Host0) {
    }

    final boolean isInitialized() {
    }

    protected static Map parseSetAttributesAsTextArg(String s) {
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public final Object postAndWait(UncheckedCallable uncheckedCallable0) {
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public final void postAndWait(Runnable runnable0) {
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public final void postDelayed(Runnable runnable0, long v) {
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public final void removeCallbacks(Runnable runnable0) {
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public final void verifyThreadAccess() {
    }
}

