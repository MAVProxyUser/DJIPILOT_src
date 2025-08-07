package androidx.core.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.text.Editable;
import android.text.TextDirectionHeuristic;
import android.view.ActionMode.Callback;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.core.text.PrecomputedTextCompat.Params;
import androidx.core.text.PrecomputedTextCompat;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public final class TextViewCompat {
    public @interface AutoSizeTextType {
    }

    static class OreoCallback implements ActionMode.Callback {
        private static final int acR;
        private final ActionMode.Callback acS;
        private Class acT;
        private Method acU;
        private boolean acV;
        private boolean acW;
        private final TextView mTextView;

        OreoCallback(ActionMode.Callback actionMode$Callback0, TextView textView0) {
            this.acS = actionMode$Callback0;
            this.mTextView = textView0;
            this.acW = false;
        }

        private boolean Wwwwwwwwwwwwwwwwwww(TextView textView0) {
            return ((textView0 instanceof Editable)) && (textView0.onCheckIsTextEditor()) && (textView0.isEnabled());
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0) {
        }

        private Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolveInfo resolveInfo0, TextView textView0) {
            return this.iI().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", ((boolean)(this.Wwwwwwwwwwwwwwwwwww(textView0) ^ 1))).setClassName(resolveInfo0.activityInfo.packageName, resolveInfo0.activityInfo.name);
        }

        private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, PackageManager packageManager0) {
            List list0 = new ArrayList();
            if(!(context0 instanceof Activity)) {
                return list0;
            }
            for(Object object0: packageManager0.queryIntentActivities(this.iI(), 0)) {
                ResolveInfo resolveInfo0 = (ResolveInfo)object0;
                if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resolveInfo0, context0)) {
                    continue;
                }
                list0.add(resolveInfo0);
            }
            return list0;
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolveInfo resolveInfo0, Context context0) {
        }

        private Intent iI() {
        }

        @Override  // android.view.ActionMode$Callback
        public boolean onActionItemClicked(ActionMode actionMode0, MenuItem menuItem0) {
        }

        @Override  // android.view.ActionMode$Callback
        public boolean onCreateActionMode(ActionMode actionMode0, Menu menu0) {
        }

        @Override  // android.view.ActionMode$Callback
        public void onDestroyActionMode(ActionMode actionMode0) {
        }

        @Override  // android.view.ActionMode$Callback
        public boolean onPrepareActionMode(ActionMode actionMode0, Menu menu0) {
        }
    }

    public static final int AUTO_SIZE_TEXT_TYPE_NONE;
    public static final int AUTO_SIZE_TEXT_TYPE_UNIFORM;
    private static final String LOG_TAG;
    private static Field acI;
    private static boolean acJ;
    private static Field acK;
    private static boolean acL;
    private static Field acM;
    private static boolean acN;
    private static Field acO;
    private static boolean acP;
    private static final int acQ;

    private static Field Kkkkkkkkkkkk(String s) {
    }

    public static PorterDuff.Mode Wwwwwwwwwwwwwwwwwwww(TextView textView0) {
    }

    public static ColorStateList Wwwwwwwwwwwwwwwwwwwww(TextView textView0) {
    }

    private static TextDirectionHeuristic Wwwwwwwwwwwwwwwwwwwwww(TextView textView0) {
    }

    public static Params Wwwwwwwwwwwwwwwwwwwwwww(TextView textView0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwww(TextView textView0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0) {
        return textView0.getPaddingTop() - textView0.getPaint().getFontMetricsInt().top;
    }

    public static int[] Wwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0) {
        if(Build.VERSION.SDK_INT >= 27) {
            return textView0.getAutoSizeStepGranularity();
        }
        return (textView0 instanceof AutoSizeableTextView) ? ((AutoSizeableTextView)textView0).getAutoSizeStepGranularity() : -1;
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v) {
    }

    public static Drawable[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextDirectionHeuristic textDirectionHeuristic0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0) {
    }

    public static ActionMode.Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, ActionMode.Callback actionMode$Callback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v) {
        if(Build.VERSION.SDK_INT >= 27) {
            textView0.setAutoSizeTextTypeWithDefaults(v);
            return;
        }
        if((textView0 instanceof AutoSizeableTextView)) {
            ((AutoSizeableTextView)textView0).setAutoSizeTextTypeWithDefaults(v);
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, int v1, int v2, int v3) throws IllegalArgumentException {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
        if(Build.VERSION.SDK_INT >= 18) {
            textView0.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable0, drawable1, drawable2, drawable3);
            return;
        }
        if(Build.VERSION.SDK_INT >= 17) {
            int v = textView0.getLayoutDirection() == 1 ? 1 : 0;
            Drawable drawable4 = v == 0 ? drawable0 : drawable2;
            if(v == 0) {
                drawable0 = drawable2;
            }
            textView0.setCompoundDrawablesWithIntrinsicBounds(drawable4, drawable1, drawable0, drawable3);
            return;
        }
        textView0.setCompoundDrawablesWithIntrinsicBounds(drawable0, drawable1, drawable2, drawable3);
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Field field0, TextView textView0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, int v1, int v2, int v3) {
        if(Build.VERSION.SDK_INT >= 18) {
            textView0.setCompoundDrawablesRelativeWithIntrinsicBounds(v, v1, v2, v3);
            return;
        }
        if(Build.VERSION.SDK_INT >= 17) {
            int v4 = textView0.getLayoutDirection() == 1 ? 1 : 0;
            int v5 = v4 == 0 ? v : v2;
            if(v4 == 0) {
                v = v2;
            }
            textView0.setCompoundDrawablesWithIntrinsicBounds(v5, v1, v, v3);
            return;
        }
        textView0.setCompoundDrawablesWithIntrinsicBounds(v, v1, v2, v3);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, ColorStateList colorStateList0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, PorterDuff.Mode porterDuff$Mode0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, ActionMode.Callback actionMode$Callback0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, Params precomputedTextCompat$Params0) {
        if(Build.VERSION.SDK_INT >= 18) {
            textView0.setTextDirection(TextViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(precomputedTextCompat$Params0.getTextDirection()));
        }
        if(Build.VERSION.SDK_INT < 23) {
            float f = precomputedTextCompat$Params0.getTextPaint().getTextScaleX();
            textView0.getPaint().set(precomputedTextCompat$Params0.getTextPaint());
            if(f == textView0.getTextScaleX()) {
                textView0.setTextScaleX(f / 2.0f + 1.0f);
            }
            textView0.setTextScaleX(f);
            return;
        }
        textView0.getPaint().set(precomputedTextCompat$Params0.getTextPaint());
        textView0.setBreakStrategy(precomputedTextCompat$Params0.getBreakStrategy());
        textView0.setHyphenationFrequency(precomputedTextCompat$Params0.getHyphenationFrequency());
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, PrecomputedTextCompat precomputedTextCompat0) {
        if(Build.VERSION.SDK_INT >= 29) {
            textView0.setText(precomputedTextCompat0.gX());
            return;
        }
        if(TextViewCompat.Wwwwwwwwwwwwwwwwwwwwwww(textView0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(precomputedTextCompat0.gY())) {
            textView0.setText(precomputedTextCompat0);
            return;
        }
        throw new IllegalArgumentException("Given text can not be applied to TextView.");
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int[] arr_v, int v) throws IllegalArgumentException {
    }
}

