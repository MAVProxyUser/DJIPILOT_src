package com.facebook.stetho.inspector.elements.android;

import android.app.Application;
import com.facebook.stetho.common.Accumulator;
import com.facebook.stetho.inspector.elements.AbstractChainedDescriptor;
import com.facebook.stetho.inspector.elements.NodeType;

final class AndroidDocumentRoot extends AbstractChainedDescriptor {
    private final Application mApplication;

    public AndroidDocumentRoot(Application application0) {
    }

    protected void onGetChildren(AndroidDocumentRoot androidDocumentRoot0, Accumulator accumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onGetChildren(Object object0, Accumulator accumulator0) {
    }

    protected String onGetNodeName(AndroidDocumentRoot androidDocumentRoot0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public String onGetNodeName(Object object0) {
    }

    protected NodeType onGetNodeType(AndroidDocumentRoot androidDocumentRoot0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public NodeType onGetNodeType(Object object0) {
    }
}

