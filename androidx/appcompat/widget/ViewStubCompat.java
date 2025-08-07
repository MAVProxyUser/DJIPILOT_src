package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import java.lang.ref.WeakReference;

public final class ViewStubCompat extends View {
    public interface OnInflateListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewStubCompat arg1, View arg2);
    }

    private LayoutInflater QQOOOOOOOOO;
    private int ut;
    private int uu;
    private WeakReference uv;
    private OnInflateListener uw;

    public ViewStubCompat(Context context0, AttributeSet attributeSet0) {
    }

    public ViewStubCompat(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View
    protected void dispatchDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
    }

    public int getInflatedId() {
    }

    public LayoutInflater getLayoutInflater() {
    }

    public int getLayoutResource() {
        return this.ut;
    }

    public View inflate() {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    public void setInflatedId(int v) {
    }

    public void setLayoutInflater(LayoutInflater layoutInflater0) {
    }

    public void setLayoutResource(int v) {
        this.ut = v;
    }

    public void setOnInflateListener(OnInflateListener viewStubCompat$OnInflateListener0) {
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
    }
}

