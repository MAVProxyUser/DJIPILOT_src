package com.facebook.stetho.inspector.runtime;

import android.content.Context;
import com.facebook.stetho.inspector.console.RuntimeRepl;
import com.facebook.stetho.inspector.console.RuntimeReplFactory;

public class RhinoDetectingRuntimeReplFactory implements RuntimeReplFactory {
    private final Context mContext;
    private RuntimeException mRhinoJsUnexpectedError;
    private RuntimeReplFactory mRhinoReplFactory;
    private boolean mSearchedForRhinoJs;

    public RhinoDetectingRuntimeReplFactory(Context context0) {
    }

    static RuntimeException access$000(RhinoDetectingRuntimeReplFactory rhinoDetectingRuntimeReplFactory0) {
    }

    private static RuntimeReplFactory findRhinoReplFactory(Context context0) throws RuntimeException {
    }

    @Override  // com.facebook.stetho.inspector.console.RuntimeReplFactory
    public RuntimeRepl newInstance() {

        class com.facebook.stetho.inspector.runtime.RhinoDetectingRuntimeReplFactory.1 implements RuntimeRepl {
            com.facebook.stetho.inspector.runtime.RhinoDetectingRuntimeReplFactory.1(RhinoDetectingRuntimeReplFactory rhinoDetectingRuntimeReplFactory0) {
            }

            @Override  // com.facebook.stetho.inspector.console.RuntimeRepl
            public Object evaluate(String s) throws Exception {
            }
        }

    }
}

