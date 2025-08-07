package com.facebook.stetho.inspector.elements.android;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;

abstract class ViewHighlightOverlays {
    static class NoOpViewHighlightOverlays extends ViewHighlightOverlays {
        private NoOpViewHighlightOverlays() {
        }

        NoOpViewHighlightOverlays(com.facebook.stetho.inspector.elements.android.ViewHighlightOverlays.1 viewHighlightOverlays$10) {
        }

        @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlightOverlays
        void highlightView(View view0, Rect rect0, int v) {
        }

        @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlightOverlays
        void removeHighlight(View view0) {
        }
    }

    static class ViewHighlightOverlaysJellybeanMR2 extends ViewHighlightOverlays {
        static abstract class HighlightDrawable extends ColorDrawable {
            protected final Rect mMargins;
            protected final Rect mPaddings;

            public HighlightDrawable() {
                this.mMargins = new Rect();
                this.mPaddings = new Rect();
            }

            HighlightDrawable(int v) {
            }

            void highlightView(View view0) {
            }
        }

        static class MainHighlightDrawable extends HighlightDrawable {
            @Override  // android.graphics.drawable.ColorDrawable
            public void draw(Canvas canvas0) {
            }

            @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlightOverlays$ViewHighlightOverlaysJellybeanMR2$HighlightDrawable
            void highlightView(View view0) {
                super.highlightView(view0);
            }
        }

        static class MarginBottomHighlightDrawable extends HighlightDrawable {
            MarginBottomHighlightDrawable() {
                super(0xAAF4CA9E);
            }

            @Override  // android.graphics.drawable.ColorDrawable
            public void draw(Canvas canvas0) {
            }

            @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlightOverlays$ViewHighlightOverlaysJellybeanMR2$HighlightDrawable
            void highlightView(View view0) {
            }
        }

        static class MarginLeftHighlightDrawable extends HighlightDrawable {
            @Override  // android.graphics.drawable.ColorDrawable
            public void draw(Canvas canvas0) {
            }

            @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlightOverlays$ViewHighlightOverlaysJellybeanMR2$HighlightDrawable
            void highlightView(View view0) {
            }
        }

        static class MarginRightHighlightDrawable extends HighlightDrawable {
            @Override  // android.graphics.drawable.ColorDrawable
            public void draw(Canvas canvas0) {
                canvas0.translate(((float)this.mMargins.right), ((float)(-(this.mMargins.top + this.mMargins.bottom))));
                super.draw(canvas0);
            }

            @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlightOverlays$ViewHighlightOverlaysJellybeanMR2$HighlightDrawable
            void highlightView(View view0) {
                super.highlightView(view0);
                this.setBounds(view0.getWidth() - this.mMargins.right, 0, view0.getWidth(), view0.getHeight() + this.mMargins.top + this.mMargins.bottom);
            }
        }

        static class MarginTopHighlightDrawable extends HighlightDrawable {
            @Override  // android.graphics.drawable.ColorDrawable
            public void draw(Canvas canvas0) {
                canvas0.translate(0.0f, ((float)(-this.mMargins.top)));
                super.draw(canvas0);
            }

            @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlightOverlays$ViewHighlightOverlaysJellybeanMR2$HighlightDrawable
            void highlightView(View view0) {
            }
        }

        static class PaddingBottomHighlightDrawable extends HighlightDrawable {
            @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlightOverlays$ViewHighlightOverlaysJellybeanMR2$HighlightDrawable
            void highlightView(View view0) {
            }
        }

        static class PaddingLeftHighlightDrawable extends HighlightDrawable {
            @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlightOverlays$ViewHighlightOverlaysJellybeanMR2$HighlightDrawable
            void highlightView(View view0) {
                super.highlightView(view0);
                this.setBounds(0, 0, this.mPaddings.left, view0.getHeight());
            }
        }

        static class PaddingRightHighlightDrawable extends HighlightDrawable {
            @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlightOverlays$ViewHighlightOverlaysJellybeanMR2$HighlightDrawable
            void highlightView(View view0) {
                super.highlightView(view0);
                this.setBounds(view0.getWidth() - this.mPaddings.right, 0, view0.getWidth(), view0.getHeight());
            }
        }

        static class PaddingTopHighlightDrawable extends HighlightDrawable {
            @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlightOverlays$ViewHighlightOverlaysJellybeanMR2$HighlightDrawable
            void highlightView(View view0) {
                super.highlightView(view0);
                this.setBounds(this.mPaddings.left, 0, view0.getWidth() - this.mPaddings.right, this.mPaddings.top);
            }
        }

        private static final int MARGIN_OVERLAY_COLOR;
        private static final int PADDING_OVERLAY_COLOR;
        private final HighlightDrawable[] mHighlightDrawables;
        private final MainHighlightDrawable mMainHighlightDrawable;

        @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlightOverlays
        void highlightView(View view0, Rect rect0, int v) {
        }

        @Override  // com.facebook.stetho.inspector.elements.android.ViewHighlightOverlays
        void removeHighlight(View view0) {
        }
    }

    abstract void highlightView(View arg1, Rect arg2, int arg3);

    static ViewHighlightOverlays newInstance() {
    }

    abstract void removeHighlight(View arg1);

    class com.facebook.stetho.inspector.elements.android.ViewHighlightOverlays.1 {
    }

}

