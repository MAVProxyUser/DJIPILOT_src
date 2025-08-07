package com.facebook.stetho.inspector.elements.android;

import android.app.Application;
import android.os.Handler;
import com.facebook.stetho.common.ThreadBound;
import com.facebook.stetho.common.UncheckedCallable;
import com.facebook.stetho.inspector.elements.DocumentProvider;
import com.facebook.stetho.inspector.elements.DocumentProviderFactory;
import java.util.List;

public final class AndroidDocumentProviderFactory implements ThreadBound, DocumentProviderFactory {
    private final Application mApplication;
    private final List mDescriptorProviders;
    private final Handler mHandler;

    public AndroidDocumentProviderFactory(Application application0, List list0) {
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public boolean checkThreadAccess() {
    }

    @Override  // com.facebook.stetho.inspector.elements.DocumentProviderFactory
    public DocumentProvider create() {
        return new AndroidDocumentProvider(this.mApplication, this.mDescriptorProviders, this);
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public Object postAndWait(UncheckedCallable uncheckedCallable0) {
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public void postAndWait(Runnable runnable0) {
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public void postDelayed(Runnable runnable0, long v) {
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public void removeCallbacks(Runnable runnable0) {
    }

    @Override  // com.facebook.stetho.common.ThreadBound
    public void verifyThreadAccess() {
    }
}

