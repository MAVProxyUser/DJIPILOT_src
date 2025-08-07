package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;

public class ContentFrameLayout extends FrameLayout {
    public interface OnAttachListener {
        void Kkkk();

        void onDetachedFromWindow();
    }

    private TypedValue oo;
    private TypedValue oq;
    private TypedValue or;
    private TypedValue ot;
    private TypedValue ov;
    private TypedValue ow;
    private final Rect ox;
    private OnAttachListener oy;

    public ContentFrameLayout(Context context0) {
        this(context0, null);
    }

    public ContentFrameLayout(Context context0, AttributeSet attributeSet0) {
    }

    public ContentFrameLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0) {
    }

    public TypedValue getFixedHeightMajor() {
    }

    public TypedValue getFixedHeightMinor() {
        if(this.ow == null) {
            this.ow = new TypedValue();
        }
        return this.ow;
    }

    public TypedValue getFixedWidthMajor() {
    }

    public TypedValue getFixedWidthMinor() {
        if(this.ot == null) {
            this.ot = new TypedValue();
        }
        return this.ot;
    }

    public TypedValue getMinWidthMajor() {
    }

    public TypedValue getMinWidthMinor() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.widget.FrameLayout
    protected void onMeasure(int v, int v1) {
    }

    public void setAttachListener(OnAttachListener contentFrameLayout$OnAttachListener0) {
    }
}

