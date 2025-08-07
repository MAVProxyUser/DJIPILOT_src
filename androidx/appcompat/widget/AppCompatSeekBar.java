package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.SeekBar;

public class AppCompatSeekBar extends SeekBar {
    private final AppCompatSeekBarHelper nd;

    public AppCompatSeekBar(Context context0) {
        this(context0, null);
    }

    public AppCompatSeekBar(Context context0, AttributeSet attributeSet0) {
    }

    public AppCompatSeekBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.widget.AbsSeekBar
    protected void drawableStateChanged() {
    }

    @Override  // android.widget.AbsSeekBar
    public void jumpDrawablesToCurrentState() {
    }

    @Override  // android.widget.AbsSeekBar
    protected void onDraw(Canvas canvas0) {
        synchronized(this) {
            super.onDraw(canvas0);
            this.nd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0);
        }
    }
}

