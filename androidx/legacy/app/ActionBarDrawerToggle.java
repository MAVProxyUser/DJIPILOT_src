package androidx.legacy.app;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import androidx.drawerlayout.widget.DrawerLayout.DrawerListener;
import androidx.drawerlayout.widget.DrawerLayout;
import java.lang.reflect.Method;

public class ActionBarDrawerToggle implements DrawerListener {
    public interface Delegate {
        Drawable Wwwwwwww();

        void Wwwwwwwwwwwwww(int arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable arg1, int arg2);
    }

    public interface DelegateProvider {
        Delegate kx();
    }

    static class SetIndicatorInfo {
        Method aqg;
        Method aqh;
        ImageView aqi;

        SetIndicatorInfo(Activity activity0) {
        }
    }

    class SlideDrawable extends InsetDrawable implements Drawable.Callback {
        private float Kkkkkkkkkkkkk;
        private final Rect aeW;
        private final boolean aqj;
        private float aqk;
        final ActionBarDrawerToggle aql;

        SlideDrawable(ActionBarDrawerToggle actionBarDrawerToggle0, Drawable drawable0) {
        }

        public void Illllllllllllllllllllllllll(float f) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f) {
        }

        @Override  // android.graphics.drawable.DrawableWrapper
        public void draw(Canvas canvas0) {
        }

        public float ky() {
            return this.aqk;
        }
    }

    private static final int[] Illlllllllllllllll;
    private final int Illllllllllllllllllllllll;
    private final int Illlllllllllllllllllllllll;
    private boolean Illllllllllllllllllllllllll;
    private boolean Illlllllllllllllllllllllllll;
    private Drawable Illllllllllllllllllllllllllll;
    private final DrawerLayout Kkkk;
    private static final String TAG;
    private static final float apZ;
    private static final int aqa;
    private final Delegate aqb;
    private Drawable aqc;
    private SlideDrawable aqd;
    private final int aqe;
    private SetIndicatorInfo aqf;
    final Activity mActivity;

    static {
        ActionBarDrawerToggle.Illlllllllllllllll = new int[]{0x101030B};
    }

    public ActionBarDrawerToggle(Activity activity0, DrawerLayout drawerLayout0, int v, int v1, int v2) {
        this(activity0, drawerLayout0, ((boolean)(ActionBarDrawerToggle.Kkkkkkkkkkkkkkk(activity0) ^ 1)), v, v1, v2);
    }

    public ActionBarDrawerToggle(Activity activity0, DrawerLayout drawerLayout0, boolean z, int v, int v1, int v2) {
    }

    private static boolean Kkkkkkkkkkkkkkk(Context context0) {
    }

    private Drawable Wwwwwwww() {
        Delegate actionBarDrawerToggle$Delegate0 = this.aqb;
        if(actionBarDrawerToggle$Delegate0 != null) {
            return actionBarDrawerToggle$Delegate0.Wwwwwwww();
        }
        if(Build.VERSION.SDK_INT >= 18) {
            ActionBar actionBar0 = this.mActivity.getActionBar();
            Context context0 = actionBar0 == null ? this.mActivity : actionBar0.getThemedContext();
            TypedArray typedArray0 = context0.obtainStyledAttributes(null, ActionBarDrawerToggle.Illlllllllllllllll, 0x10102CE, 0);
            Drawable drawable0 = typedArray0.getDrawable(0);
            typedArray0.recycle();
            return drawable0;
        }
        TypedArray typedArray1 = this.mActivity.obtainStyledAttributes(ActionBarDrawerToggle.Illlllllllllllllll);
        Drawable drawable1 = typedArray1.getDrawable(0);
        typedArray1.recycle();
        return drawable1;
    }

    public boolean Wwwwwwwwwwww() {
    }

    public void Wwwwwwwwwwwww() {
    }

    private void Wwwwwwwwwwwwww(int v) {
        Delegate actionBarDrawerToggle$Delegate0 = this.aqb;
        if(actionBarDrawerToggle$Delegate0 != null) {
            actionBarDrawerToggle$Delegate0.Wwwwwwwwwwwwww(v);
            return;
        }
        if(Build.VERSION.SDK_INT >= 18) {
            ActionBar actionBar0 = this.mActivity.getActionBar();
            if(actionBar0 != null) {
                actionBar0.setHomeActionContentDescription(v);
                return;
            }
        }
        else {
            if(this.aqf == null) {
                this.aqf = new SetIndicatorInfo(this.mActivity);
            }
            if(this.aqf.aqg != null) {
                try {
                    ActionBar actionBar1 = this.mActivity.getActionBar();
                    this.aqf.aqh.invoke(actionBar1, v);
                    actionBar1.setSubtitle(actionBar1.getSubtitle());
                }
                catch(Exception exception0) {
                    Log.w("ActionBarDrawerToggle", "Couldn\'t set content description via JB-MR2 API", exception0);
                }
                return;
            }
        }
    }

    @Override  // androidx.drawerlayout.widget.DrawerLayout$DrawerListener
    public void Wwwwwwwwwwwwwww(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
        if(z != this.Illlllllllllllllllllllllllll) {
            if(z) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aqd, (this.Kkkk.B(0x800003) ? this.Illllllllllllllllllllllll : this.Illlllllllllllllllllllllll));
            }
            else {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Illllllllllllllllllllllllllll, 0);
            }
            this.Illlllllllllllllllllllllllll = z;
        }
    }

    @Override  // androidx.drawerlayout.widget.DrawerLayout$DrawerListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
    }

    @Override  // androidx.drawerlayout.widget.DrawerLayout$DrawerListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
        this.aqd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1.0f);
        if(this.Illlllllllllllllllllllllllll) {
            this.Wwwwwwwwwwwwww(this.Illllllllllllllllllllllll);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v) {
    }

    @Override  // androidx.drawerlayout.widget.DrawerLayout$DrawerListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, float f) {
    }

    public void onConfigurationChanged(Configuration configuration0) {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem0) {
    }

    public void setHomeAsUpIndicator(int v) {
    }

    public void setHomeAsUpIndicator(Drawable drawable0) {
    }
}

