package com.mikepenz.iconics;

import android.content.Context;
import android.text.Editable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import android.widget.Button;
import android.widget.TextView;
import com.mikepenz.iconics.animation.IconicsAnimationProcessor;
import com.mikepenz.iconics.typeface.IIcon;
import com.mikepenz.iconics.typeface.ITypeface;
import com.mikepenz.iconics.utils.IconicsExtensionsKt;
import com.mikepenz.iconics.utils.IconicsLogger;
import com.mikepenz.iconics.utils.IconicsPreconditions;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

public final class Iconics {
    public static final class Builder {
        private final LinkedList itK;
        private final HashMap itL;
        private final LinkedList itM;

        public final BuilderString Illlllllllllllllll(CharSequence charSequence0) {
        }

        public final BuilderView Wwwwwwwwwwww(TextView textView0) {
        }

        public final Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ITypeface iTypeface0) {
        }

        public final BuilderString Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Spanned spanned0) {
        }

        public final BuilderString Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0) {
        }

        public final BuilderView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Button button0) {
        }

        public final Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IIcon iIcon0, CharacterStyle[] arr_characterStyle) {
        }

        public final Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CharacterStyle[] arr_characterStyle) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(s, "styleFor");
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(arr_characterStyle, "styles");
            String s1 = IconicsExtensionsKt.sH(s);
            for(int v = 0; v < arr_characterStyle.length; ++v) {
                CharacterStyle characterStyle0 = arr_characterStyle[v];
                Map map0 = this.itL;
                Object object0 = map0.get(s1);
                if(object0 == null) {
                    object0 = new LinkedList();
                    map0.put(s1, object0);
                }
                ((List)object0).add(characterStyle0);
            }
            return this;
        }

        public final Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharacterStyle[] arr_characterStyle) {
        }

        public final BuilderString sx(String s) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(s, "on");
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SpannableString(s));
        }
    }

    public static final class BuilderString {
        private final List itN;
        private final Spanned itO;
        private final List itP;
        private final HashMap itQ;

        public BuilderString(List list0, Spanned spanned0, List list1, HashMap hashMap0) {
        }

        public final Spanned cDg() {
        }
    }

    public static final class BuilderView {
        private final List itN;
        private final List itP;
        private final HashMap itQ;
        private final TextView itR;

        public BuilderView(List list0, TextView textView0, List list1, HashMap hashMap0) {
        }

        public final void build() {
        }
    }

    public static final String TAG;
    public static Context applicationContext;
    private static boolean itF;
    private static final HashMap itG;
    private static final HashMap itH;
    public static IconicsLogger itI;
    public static final Iconics itJ;

    static {
    }

    private static final Map Wwwwwwwwwwwww(Map map0) {
    }

    public static final ITypeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IIcon iIcon0) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, Object object0) {
        if((v & 1) != 0) {
            context0 = (Context)0;
        }
        return Iconics.cd(context0);
    }

    @JvmStatic
    private static final ITypeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ITypeface iTypeface0) {
        IconicsPreconditions.sI(iTypeface0.getMappingPrefix());
        return iTypeface0;
    }

    public static final ITypeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Context context0) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, Object object0) {
    }

    public static final Spanned Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Spanned spanned0) {
    }

    public static final Spanned Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Spanned spanned0, List list0, Map map1) {
    }

    public static ITypeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Context context0, int v, Object object0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, Object object0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Editable editable0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsAnimationProcessor iconicsAnimationProcessor0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Editable editable0, List list0, Map map1) {
    }

    public static final boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ITypeface iTypeface0) {
    }

    public static void cDb() {
    }

    public static final void cDc() {
    }

    private final List cDd() {
    }

    public static void cDe() {
    }

    public static final List cDf() {
    }

    public static final void cb(Context context0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "<set-?>");
        Iconics.applicationContext = context0;
    }

    public static final List cc(Context context0) {
    }

    public static final List cd(Context context0) {
    }

    public static final Context getApplicationContext() {
        Context context0 = Iconics.applicationContext;
        if(context0 == null) {
            Intrinsics.Dn("applicationContext");
        }
        return context0;
    }

    public static final void init(Context context0) {
    }

    public static final boolean sv(String s) {
    }

    public static final IconicsAnimationProcessor sw(String s) {
    }
}

