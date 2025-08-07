package com.dji.industry.pandora.uikit.bottomaction;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pandora.uikit.menu.ActionMenu;
import java.util.Map;

public class BottomActionView extends LinearLayout {
    public static class BottomActionViewBuilder {
        private Callback ceY;
        private int mBackgroundColor;
        private Context mContext;

        public BottomActionViewBuilder(Context context0) {
        }

        public BottomActionView Qr() {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BottomActionViewBuilder bottomActionView$BottomActionViewBuilder0) {
        }

        static Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BottomActionViewBuilder bottomActionView$BottomActionViewBuilder0) {
        }

        public BottomActionViewBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback bottomActionView$Callback0) {
        }

        public BottomActionViewBuilder fA(int v) {
        }
    }

    public interface Callback {
        void Wwwwwwwwwwwwwwwwwwww(MenuItem arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwww(Menu arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuInflater arg1, Menu arg2);
    }

    private MenuInflater Xxxxxxx;
    private ActionMenu ceS;
    private ConstraintLayout ceT;
    private boolean ceU;
    private Map ceV;
    private Animation ceW;
    private Animation ceX;
    private Callback ceY;

    public BottomActionView(Context context0) {
    }

    public BottomActionView(Context context0, AttributeSet attributeSet0) {
    }

    public BottomActionView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public BottomActionView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Qm() {
    }

    private void Qn() {
    }

    public void Qo() {
    }

    private void Qp() {

        class com.dji.industry.pandora.uikit.bottomaction.BottomActionView.1 implements Animation.AnimationListener {
            final BottomActionView ceZ;

            com.dji.industry.pandora.uikit.bottomaction.BottomActionView.1(BottomActionView bottomActionView0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationEnd(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationRepeat(Animation animation0) {
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationStart(Animation animation0) {
            }
        }

    }

    private void Qq() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintLayout constraintLayout0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintLayout constraintLayout0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, View view0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BottomActionViewBuilder bottomActionView$BottomActionViewBuilder0) {
    }

    public void dismiss() {
    }

    private MenuInflater getMenuInflater() {
    }

    public boolean isShowing() {
    }

    public static void lambda$44CSr1OnHqrDUx32hmBmNAXyQ5I(BottomActionView bottomActionView0, MenuItem menuItem0, View view0) {
    }

    public static void lambda$v73yj9omY9qUzAPNqVAXM23VaUQ(BottomActionView bottomActionView0) {
        bottomActionView0.Qq();
    }
}

