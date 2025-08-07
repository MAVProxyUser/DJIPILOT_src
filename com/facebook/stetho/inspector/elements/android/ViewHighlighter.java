package com.facebook.stetho.inspector.elements.android;

import android.graphics.Rect;
import android.os.Handler;
import android.view.View;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

abstract class ViewHighlighter {
    static final class NoopHighlighter extends ViewHighlighter {
        private NoopHighlighter() {
        }

        NoopHighlighter(com.facebook.stetho.inspector.elements.android.ViewHighlighter.1 viewHighlighter$10) {
        }

        @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlighter
        public void clearHighlight() {
        }

        @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlighter
        public void setHighlightedView(View view0, Rect rect0, int v) {
        }
    }

    static final class OverlayHighlighter extends ViewHighlighter {
        private AtomicReference mBoundsToHighlight;
        private AtomicInteger mContentColor;
        private final Rect mEmptyRect;
        private final Handler mHandler;
        private final ViewHighlightOverlays mHighlightOverlays;
        private final Runnable mHighlightViewOnUiThreadRunnable;
        private final Rect mHighlightedBounds;
        private View mHighlightedView;
        private AtomicReference mViewToHighlight;

        static void access$100(OverlayHighlighter viewHighlighter$OverlayHighlighter0) {
        }

        @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlighter
        public void clearHighlight() {
        }

        private void highlightViewOnUiThread() {
        }

        @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlighter
        public void setHighlightedView(View view0, Rect rect0, int v) {
        }

        private void setHighlightedViewImpl(View view0, Rect rect0, int v) {
        }

        class com.facebook.stetho.inspector.elements.android.ViewHighlighter.OverlayHighlighter.1 implements Runnable {
            com.facebook.stetho.inspector.elements.android.ViewHighlighter.OverlayHighlighter.1(OverlayHighlighter viewHighlighter$OverlayHighlighter0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public abstract void clearHighlight();

    public static ViewHighlighter newInstance() {
    }

    public abstract void setHighlightedView(View arg1, Rect arg2, int arg3);

    class com.facebook.stetho.inspector.elements.android.ViewHighlighter.1 {
    }

}

