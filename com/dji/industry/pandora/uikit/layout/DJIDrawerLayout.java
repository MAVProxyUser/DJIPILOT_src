package com.dji.industry.pandora.uikit.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout.DrawerListener;
import androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.ArrayList;
import java.util.List;

public class DJIDrawerLayout extends DrawerLayout {
    public static abstract class DJISimpleDrawerListener extends SimpleDrawerListener {
        public void Rx() {
        }
    }

    private List mListeners;

    public DJIDrawerLayout(Context context0) {
    }

    public DJIDrawerLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.mListeners = new ArrayList();
    }

    public DJIDrawerLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    View Illlllllllllllllllllllll(int v, int v1) {
    }

    @Override  // androidx.drawerlayout.widget.DrawerLayout
    public boolean Ooooooooooo(View view0) {
    }

    protected void Rw() {
    }

    @Override  // androidx.drawerlayout.widget.DrawerLayout
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DrawerListener drawerLayout$DrawerListener0) {
    }

    @Override  // androidx.drawerlayout.widget.DrawerLayout
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DrawerListener drawerLayout$DrawerListener0) {
    }

    @Override  // androidx.drawerlayout.widget.DrawerLayout
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }
}

