package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

class AppCompatPopupWindow extends PopupWindow {
    private static final boolean mY;
    private boolean mZ;

    static {
        AppCompatPopupWindow.mY = Build.VERSION.SDK_INT < 21;
    }

    public AppCompatPopupWindow(Context context0, AttributeSet attributeSet0, int v) {
    }

    public AppCompatPopupWindow(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Wwww(boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    @Override  // android.widget.PopupWindow
    public void showAsDropDown(View view0, int v, int v1) {
    }

    @Override  // android.widget.PopupWindow
    public void showAsDropDown(View view0, int v, int v1, int v2) {
    }

    @Override  // android.widget.PopupWindow
    public void update(View view0, int v, int v1, int v2, int v3) {
    }
}

