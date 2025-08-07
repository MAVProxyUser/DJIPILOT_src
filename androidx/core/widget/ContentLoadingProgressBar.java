package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

public class ContentLoadingProgressBar extends ProgressBar {
    private static final int abT;
    private static final int abU;
    boolean abV;
    boolean abW;
    private final Runnable abX;
    private final Runnable abY;
    boolean mDismissed;
    long mStartTime;

    public ContentLoadingProgressBar(Context context0) {
    }

    public ContentLoadingProgressBar(Context context0, AttributeSet attributeSet0) {
    }

    public void hide() {
    }

    private void iy() {
    }

    @Override  // android.widget.ProgressBar
    public void onAttachedToWindow() {
    }

    @Override  // android.widget.ProgressBar
    public void onDetachedFromWindow() {
    }

    public void show() {
    }

    class androidx.core.widget.ContentLoadingProgressBar.1 implements Runnable {
        final ContentLoadingProgressBar abZ;

        androidx.core.widget.ContentLoadingProgressBar.1() {
            ContentLoadingProgressBar.this = contentLoadingProgressBar0;
            super();
        }

        @Override
        public void run() {
        }
    }


    class androidx.core.widget.ContentLoadingProgressBar.2 implements Runnable {
        final ContentLoadingProgressBar abZ;

        androidx.core.widget.ContentLoadingProgressBar.2(ContentLoadingProgressBar contentLoadingProgressBar0) {
        }

        @Override
        public void run() {
        }
    }

}

