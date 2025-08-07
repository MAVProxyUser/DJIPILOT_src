package com.facebook.stetho.inspector.elements.android;

import android.app.Activity;
import android.app.Application;
import com.facebook.stetho.common.Accumulator;
import com.facebook.stetho.inspector.elements.AbstractChainedDescriptor;
import com.facebook.stetho.inspector.elements.NodeType;
import java.util.List;
import java.util.Map;

final class ApplicationDescriptor extends AbstractChainedDescriptor {
    class ElementContext {
        private Application mElement;
        private final Listener mListener;

        public ElementContext() {
            this.mListener = new Listener() {
                @Override  // com.facebook.stetho.inspector.elements.android.ActivityTracker$Listener
                public void onActivityAdded(Activity activity0) {
                }

                @Override  // com.facebook.stetho.inspector.elements.android.ActivityTracker$Listener
                public void onActivityRemoved(Activity activity0) {
                }
            };
        }

        public List getActivitiesList() {
        }

        public void hook(Application application0) {
        }

        public void unhook() {
        }
    }

    private final ActivityTracker mActivityTracker;
    private final Map mElementToContextMap;

    static ActivityTracker access$000(ApplicationDescriptor applicationDescriptor0) {
    }

    private ElementContext getContext(Application application0) {
    }

    protected void onGetChildren(Application application0, Accumulator accumulator0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onGetChildren(Object object0, Accumulator accumulator0) {
    }

    protected NodeType onGetNodeType(Application application0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public NodeType onGetNodeType(Object object0) {
    }

    protected void onHook(Application application0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onHook(Object object0) {
    }

    protected void onUnhook(Application application0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.AbstractChainedDescriptor
    public void onUnhook(Object object0) {
    }
}

