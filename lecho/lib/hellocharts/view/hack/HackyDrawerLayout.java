package lecho.lib.hellocharts.view.hack;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.drawerlayout.widget.DrawerLayout;

public class HackyDrawerLayout extends DrawerLayout {
    public HackyDrawerLayout(Context context0) {
    }

    public HackyDrawerLayout(Context context0, AttributeSet attributeSet0) {
    }

    public HackyDrawerLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // androidx.drawerlayout.widget.DrawerLayout
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        try {
            return super.onInterceptTouchEvent(motionEvent0);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return false;
        }
    }
}

