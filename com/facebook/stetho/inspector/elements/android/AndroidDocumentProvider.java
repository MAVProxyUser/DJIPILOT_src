package com.facebook.stetho.inspector.elements.android;

import android.app.Application;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.stetho.common.Accumulator;
import com.facebook.stetho.common.Predicate;
import com.facebook.stetho.common.ThreadBound;
import com.facebook.stetho.inspector.elements.Descriptor;
import com.facebook.stetho.inspector.elements.DescriptorMap;
import com.facebook.stetho.inspector.elements.DocumentProvider;
import com.facebook.stetho.inspector.elements.DocumentProviderListener;
import com.facebook.stetho.inspector.elements.NodeDescriptor;
import com.facebook.stetho.inspector.helper.ThreadBoundProxy;
import java.util.ArrayList;
import java.util.List;

final class AndroidDocumentProvider extends ThreadBoundProxy implements DocumentProvider, AndroidDescriptorHost {
    final class InspectModeHandler {
        final class OverlayView extends DocumentHiddenView {
            public OverlayView(InspectModeHandler androidDocumentProvider$InspectModeHandler0, Context context0) {
            }

            @Override  // android.view.View
            protected void onDraw(Canvas canvas0) {
            }

            @Override  // android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent0) {
            }
        }

        private List mOverlays;
        private final Predicate mViewSelector;

        private InspectModeHandler(AndroidDocumentProvider androidDocumentProvider0) {
        }

        InspectModeHandler(AndroidDocumentProvider androidDocumentProvider0, com.facebook.stetho.inspector.elements.android.AndroidDocumentProvider.1 androidDocumentProvider$10) {
        }

        static List access$400(InspectModeHandler androidDocumentProvider$InspectModeHandler0) {
        }

        public void disable() {
            AndroidDocumentProvider.this.verifyThreadAccess();
            if(this.mOverlays == null) {
                return;
            }
            for(int v = 0; v < this.mOverlays.size(); ++v) {
                View view0 = (View)this.mOverlays.get(v);
                ((ViewGroup)view0.getParent()).removeView(view0);
            }
            this.mOverlays = null;
        }

        public void enable() {
            AndroidDocumentProvider.this.verifyThreadAccess();
            if(this.mOverlays != null) {
                this.disable();
            }
            this.mOverlays = new ArrayList();
            com.facebook.stetho.inspector.elements.android.AndroidDocumentProvider.InspectModeHandler.2 androidDocumentProvider$InspectModeHandler$20 = new Accumulator() {
                public void store(Window window0) {
                }

                @Override  // com.facebook.stetho.common.Accumulator
                public void store(Object object0) {
                    this.store(((Window)object0));
                }
            };
            AndroidDocumentProvider.access$500(AndroidDocumentProvider.this, androidDocumentProvider$InspectModeHandler$20);
        }

        class com.facebook.stetho.inspector.elements.android.AndroidDocumentProvider.InspectModeHandler.1 implements Predicate {
            com.facebook.stetho.inspector.elements.android.AndroidDocumentProvider.InspectModeHandler.1(InspectModeHandler androidDocumentProvider$InspectModeHandler0) {
            }

            public boolean apply(View view0) {
            }

            @Override  // com.facebook.stetho.common.Predicate
            public boolean apply(Object object0) {
            }
        }

    }

    private static final int INSPECT_HOVER_COLOR;
    private static final int INSPECT_OVERLAY_COLOR;
    private static final long REPORT_CHANGED_INTERVAL_MS;
    private final Application mApplication;
    private final DescriptorMap mDescriptorMap;
    private final AndroidDocumentRoot mDocumentRoot;
    private final ViewHighlighter mHighlighter;
    private final Rect mHighlightingBoundsRect;
    private final Rect mHitRect;
    private final InspectModeHandler mInspectModeHandler;
    private boolean mIsReportChangesTimerPosted;
    private DocumentProviderListener mListener;
    private final Runnable mReportChangesTimer;

    public AndroidDocumentProvider(Application application0, List list0, ThreadBound threadBound0) {
    }

    static boolean access$002(AndroidDocumentProvider androidDocumentProvider0, boolean z) {
    }

    static DocumentProviderListener access$100(AndroidDocumentProvider androidDocumentProvider0) {
    }

    static Application access$300(AndroidDocumentProvider androidDocumentProvider0) {
    }

    static void access$500(AndroidDocumentProvider androidDocumentProvider0, Accumulator accumulator0) {
    }

    static Rect access$600(AndroidDocumentProvider androidDocumentProvider0) {
    }

    static Rect access$700(AndroidDocumentProvider androidDocumentProvider0) {
    }

    static ViewHighlighter access$800(AndroidDocumentProvider androidDocumentProvider0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.DocumentProvider
    public void dispose() {
        this.verifyThreadAccess();
        this.mHighlighter.clearHighlight();
        this.mInspectModeHandler.disable();
        this.removeCallbacks(this.mReportChangesTimer);
        this.mIsReportChangesTimerPosted = false;
        this.mListener = null;
    }

    @Override  // com.facebook.stetho.inspector.elements.Descriptor$Host
    public Descriptor getDescriptor(Object object0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.android.AndroidDescriptorHost
    public HighlightableDescriptor getHighlightableDescriptor(Object object0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.DocumentProvider
    public NodeDescriptor getNodeDescriptor(Object object0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.DocumentProvider
    public Object getRootElement() {
    }

    private void getWindows(Accumulator accumulator0) {
        Descriptor descriptor0 = this.getDescriptor(this.mApplication);
        if(descriptor0 != null) {
            com.facebook.stetho.inspector.elements.android.AndroidDocumentProvider.2 androidDocumentProvider$20 = new Accumulator(accumulator0) {
                final Accumulator val$accumulator;

                @Override  // com.facebook.stetho.common.Accumulator
                public void store(Object object0) {
                    if((object0 instanceof Window)) {
                        this.val$accumulator.store(((Window)object0));
                        return;
                    }
                    Descriptor descriptor0 = AndroidDocumentProvider.this.getDescriptor(object0);
                    if(descriptor0 != null) {
                        descriptor0.getChildren(object0, this);
                    }
                }
            };
            descriptor0.getChildren(this.mApplication, androidDocumentProvider$20);
        }
    }

    @Override  // com.facebook.stetho.inspector.elements.DocumentProvider
    public void hideHighlight() {
    }

    @Override  // com.facebook.stetho.inspector.elements.DocumentProvider
    public void highlightElement(Object object0, int v) {
        this.verifyThreadAccess();
        HighlightableDescriptor highlightableDescriptor0 = this.getHighlightableDescriptor(object0);
        if(highlightableDescriptor0 == null) {
            this.mHighlighter.clearHighlight();
            return;
        }
        this.mHighlightingBoundsRect.setEmpty();
        View view0 = highlightableDescriptor0.getViewAndBoundsForHighlighting(object0, this.mHighlightingBoundsRect);
        if(view0 == null) {
            this.mHighlighter.clearHighlight();
            return;
        }
        this.mHighlighter.setHighlightedView(view0, this.mHighlightingBoundsRect, v);
    }

    @Override  // com.facebook.stetho.inspector.elements.Descriptor$Host
    public void onAttributeModified(Object object0, String s, String s1) {
    }

    @Override  // com.facebook.stetho.inspector.elements.Descriptor$Host
    public void onAttributeRemoved(Object object0, String s) {
    }

    @Override  // com.facebook.stetho.inspector.elements.DocumentProvider
    public void setAttributesAsText(Object object0, String s) {
    }

    @Override  // com.facebook.stetho.inspector.elements.DocumentProvider
    public void setInspectModeEnabled(boolean z) {
    }

    @Override  // com.facebook.stetho.inspector.elements.DocumentProvider
    public void setListener(DocumentProviderListener documentProviderListener0) {
    }

    class com.facebook.stetho.inspector.elements.android.AndroidDocumentProvider.1 implements Runnable {
        com.facebook.stetho.inspector.elements.android.AndroidDocumentProvider.1(AndroidDocumentProvider androidDocumentProvider0) {
        }

        @Override
        public void run() {
        }
    }

}

