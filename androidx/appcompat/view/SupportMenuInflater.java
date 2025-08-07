package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff.Mode;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.R.styleable;
import androidx.appcompat.widget.DrawableUtils;
import androidx.core.view.ActionProvider;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class SupportMenuInflater extends MenuInflater {
    static class InflatedOnMenuItemClickListener implements MenuItem.OnMenuItemClickListener {
        private Object fS;
        private static final Class[] fT;
        private Method mMethod;

        static {
        }

        public InflatedOnMenuItemClickListener(Object object0, String s) {
        }

        @Override  // android.view.MenuItem$OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem0) {
        }
    }

    class MenuState {
        private Menu fU;
        private int fV;
        private int fW;
        private int fX;
        private boolean fY;
        private boolean fZ;
        private static final int gA;
        private static final int gB;
        private static final int gC;
        private static final boolean gD;
        private static final boolean gE;
        private static final boolean gF;
        final SupportMenuInflater gG;
        private boolean ga;
        private int gb;
        private int gc;
        private CharSequence gd;
        private CharSequence ge;
        private int gf;
        private char gg;
        private int gh;
        private char gi;
        private int gj;
        private int gk;
        private boolean gl;
        private boolean gm;
        private boolean gn;
        private int go;
        private int gp;
        private String gq;
        private String gr;
        private int groupId;
        private String gs;
        ActionProvider gt;
        private CharSequence gu;
        private CharSequence gv;
        private ColorStateList gw;
        private PorterDuff.Mode gx;
        private static final int gy;
        private static final int gz;

        public MenuState(Menu menu0) {
            this.gw = null;
            this.gx = null;
            this.fU = menu0;
            this.OO000();
        }

        public SubMenu OO0() {
        }

        public void OO00() {
        }

        public void OO000() {
        }

        public boolean QQOOOOOOOOO() {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
            TypedArray typedArray0 = SupportMenuInflater.this.mContext.obtainStyledAttributes(attributeSet0, styleable.MenuItem);
            this.gb = typedArray0.getResourceId(styleable.MenuItem_android_id, 0);
            this.gc = typedArray0.getInt(styleable.MenuItem_android_menuCategory, this.fV) & 0xFFFF0000 | typedArray0.getInt(styleable.MenuItem_android_orderInCategory, this.fW) & 0xFFFF;
            this.gd = typedArray0.getText(styleable.MenuItem_android_title);
            this.ge = typedArray0.getText(styleable.MenuItem_android_titleCondensed);
            this.gf = typedArray0.getResourceId(styleable.MenuItem_android_icon, 0);
            this.gg = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0.getString(styleable.MenuItem_android_alphabeticShortcut));
            this.gh = typedArray0.getInt(styleable.MenuItem_alphabeticModifiers, 0x1000);
            this.gi = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0.getString(styleable.MenuItem_android_numericShortcut));
            this.gj = typedArray0.getInt(styleable.MenuItem_numericModifiers, 0x1000);
            this.gk = typedArray0.hasValue(styleable.MenuItem_android_checkable) ? typedArray0.getBoolean(styleable.MenuItem_android_checkable, false) : this.fX;
            this.gl = typedArray0.getBoolean(styleable.MenuItem_android_checked, false);
            this.gm = typedArray0.getBoolean(styleable.MenuItem_android_visible, this.fY);
            this.gn = typedArray0.getBoolean(styleable.MenuItem_android_enabled, this.fZ);
            this.go = typedArray0.getInt(styleable.MenuItem_showAsAction, -1);
            this.gs = typedArray0.getString(styleable.MenuItem_android_onClick);
            this.gp = typedArray0.getResourceId(styleable.MenuItem_actionLayout, 0);
            this.gq = typedArray0.getString(styleable.MenuItem_actionViewClass);
            this.gr = typedArray0.getString(styleable.MenuItem_actionProviderClass);
            int v = this.gr == null ? 0 : 1;
            if(v != 0 && this.gp == 0 && this.gq == null) {
                this.gt = (ActionProvider)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gr, SupportMenuInflater.fP, SupportMenuInflater.this.fR);
            }
            else {
                if(v != 0) {
                    Log.w("SupportMenuInflater", "Ignoring attribute \'actionProviderClass\'. Action view already specified.");
                }
                this.gt = null;
            }
            this.gu = typedArray0.getText(styleable.MenuItem_contentDescription);
            this.gv = typedArray0.getText(styleable.MenuItem_tooltipText);
            this.gx = typedArray0.hasValue(styleable.MenuItem_iconTintMode) ? DrawableUtils.parseTintMode(typedArray0.getInt(styleable.MenuItem_iconTintMode, -1), this.gx) : null;
            this.gw = typedArray0.hasValue(styleable.MenuItem_iconTint) ? typedArray0.getColorStateList(styleable.MenuItem_iconTint) : null;
            typedArray0.recycle();
            this.ga = false;
        }

        private char Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
        }

        private Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Class[] arr_class, Object[] arr_object) {
            try {
                Constructor constructor0 = SupportMenuInflater.this.mContext.getClassLoader().loadClass(s).getConstructor(arr_class);
                constructor0.setAccessible(true);
                return constructor0.newInstance(arr_object);
            }
            catch(Exception exception0) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + s, exception0);
                return null;
            }
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
        }
    }

    static final String LOG_TAG;
    static final int NO_ID;
    private static final String fL;
    private static final String fM;
    private static final String fN;
    static final Class[] fO;
    static final Class[] fP;
    final Object[] fQ;
    final Object[] fR;
    private Object fS;
    Context mContext;

    static {
    }

    public SupportMenuInflater(Context context0) {
    }

    Object OO0000() {
    }

    private Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0) {
        if((object0 instanceof Activity)) {
            return object0;
        }
        return (object0 instanceof ContextWrapper) ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ContextWrapper)object0).getBaseContext()) : object0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Menu menu0) throws XmlPullParserException, IOException {
    }

    @Override  // android.view.MenuInflater
    public void inflate(int v, Menu menu0) {
    }
}

