package androidx.appcompat.app;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.view.MenuItem;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout.DrawerListener;
import androidx.drawerlayout.widget.DrawerLayout;

public class ActionBarDrawerToggle implements DrawerListener {
    public interface Delegate {
        boolean Wwwwww();

        Context Wwwwwww();

        Drawable Wwwwwwww();

        void Wwwwwwwwwwwwww(int arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable arg1, int arg2);
    }

    public interface DelegateProvider {
        Delegate getDrawerToggleDelegate();
    }

    static class FrameworkActionBarDelegate implements Delegate {
        private SetIndicatorInfo Illllllllllllllllllll;
        private final Activity mActivity;

        FrameworkActionBarDelegate(Activity activity0) {
        }

        @Override  // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        public boolean Wwwwww() {
        }

        @Override  // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        public Context Wwwwwww() {
        }

        @Override  // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        public Drawable Wwwwwwww() {
            if(Build.VERSION.SDK_INT >= 18) {
                TypedArray typedArray0 = this.Wwwwwww().obtainStyledAttributes(null, new int[]{0x101030B}, 0x10102CE, 0);
                Drawable drawable0 = typedArray0.getDrawable(0);
                typedArray0.recycle();
                return drawable0;
            }
            return ActionBarDrawerToggleHoneycomb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mActivity);
        }

        @Override  // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        public void Wwwwwwwwwwwwww(int v) {
        }

        @Override  // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v) {
        }
    }

    static class ToolbarCompatDelegate implements Delegate {
        final CharSequence Illllllllllllllllll;
        final Drawable Illlllllllllllllllll;
        final Toolbar mToolbar;

        ToolbarCompatDelegate(Toolbar toolbar0) {
            this.mToolbar = toolbar0;
            this.Illlllllllllllllllll = toolbar0.getNavigationIcon();
            this.Illllllllllllllllll = toolbar0.getNavigationContentDescription();
        }

        @Override  // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        public boolean Wwwwww() {
        }

        @Override  // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        public Context Wwwwwww() {
        }

        @Override  // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        public Drawable Wwwwwwww() {
        }

        @Override  // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        public void Wwwwwwwwwwwwww(int v) {
        }

        @Override  // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v) {
        }
    }

    private boolean Illllllllllllllllllllll;
    View.OnClickListener Illlllllllllllllllllllll;
    private final int Illllllllllllllllllllllll;
    private final int Illlllllllllllllllllllllll;
    private boolean Illllllllllllllllllllllllll;
    boolean Illlllllllllllllllllllllllll;
    private Drawable Illllllllllllllllllllllllllll;
    private boolean Kk;
    private DrawerArrowDrawable Kkk;
    private final DrawerLayout Kkkk;
    private final Delegate Kkkkk;

    ActionBarDrawerToggle(Activity activity0, Toolbar toolbar0, DrawerLayout drawerLayout0, DrawerArrowDrawable drawerArrowDrawable0, int v, int v1) {
        this.Kk = true;
        this.Illlllllllllllllllllllllllll = true;
        this.Illllllllllllllllllllll = false;
        if(toolbar0 != null) {
            this.Kkkkk = new ToolbarCompatDelegate(toolbar0);
            toolbar0.setNavigationOnClickListener(new View.OnClickListener() {
                final ActionBarDrawerToggle Illlllllllllllllllllll;

                @Override  // android.view.View$OnClickListener
                public void onClick(View view0) {
                }
            });
        }
        else if((activity0 instanceof DelegateProvider)) {
            this.Kkkkk = ((DelegateProvider)activity0).getDrawerToggleDelegate();
        }
        else {
            this.Kkkkk = new FrameworkActionBarDelegate(activity0);
        }
        this.Kkkk = drawerLayout0;
        this.Illlllllllllllllllllllllll = v;
        this.Illllllllllllllllllllllll = v1;
        this.Kkk = drawerArrowDrawable0 == null ? new DrawerArrowDrawable(this.Kkkkk.Wwwwwww()) : drawerArrowDrawable0;
        this.Illllllllllllllllllllllllllll = this.Wwwwwwww();
    }

    public ActionBarDrawerToggle(Activity activity0, DrawerLayout drawerLayout0, int v, int v1) {
    }

    public ActionBarDrawerToggle(Activity activity0, DrawerLayout drawerLayout0, Toolbar toolbar0, int v, int v1) {
    }

    Drawable Wwwwwwww() {
    }

    public View.OnClickListener Wwwwwwwww() {
    }

    public boolean Wwwwwwwwww() {
    }

    public DrawerArrowDrawable Wwwwwwwwwww() {
        return this.Kkk;
    }

    public boolean Wwwwwwwwwwww() {
    }

    public void Wwwwwwwwwwwww() {
    }

    void Wwwwwwwwwwwwww(int v) {
    }

    @Override  // androidx.drawerlayout.widget.DrawerLayout$DrawerListener
    public void Wwwwwwwwwwwwwww(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    @Override  // androidx.drawerlayout.widget.DrawerLayout$DrawerListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
    }

    @Override  // androidx.drawerlayout.widget.DrawerLayout$DrawerListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View.OnClickListener view$OnClickListener0) {
    }

    @Override  // androidx.drawerlayout.widget.DrawerLayout$DrawerListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f) {
        if(this.Kk) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Math.min(1.0f, Math.max(0.0f, f)));
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0.0f);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DrawerArrowDrawable drawerArrowDrawable0) {
    }

    public void onConfigurationChanged(Configuration configuration0) {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem0) {
    }

    public void setHomeAsUpIndicator(int v) {
    }

    public void setHomeAsUpIndicator(Drawable drawable0) {
    }

    void toggle() {
    }
}

