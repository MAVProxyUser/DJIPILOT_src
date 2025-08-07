package com.facebook.stetho.inspector.elements;

public interface DocumentProviderListener {
    void onAttributeModified(Object arg1, String arg2, String arg3);

    void onAttributeRemoved(Object arg1, String arg2);

    void onInspectRequested(Object arg1);

    void onPossiblyChanged();
}

