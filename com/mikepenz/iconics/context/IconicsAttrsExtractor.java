package com.mikepenz.iconics.context;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import com.mikepenz.iconics.Iconics;
import com.mikepenz.iconics.IconicsColor;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.iconics.IconicsSize;
import com.mikepenz.iconics.animation.IconicsAnimatedDrawable;
import com.mikepenz.iconics.animation.IconicsAnimationProcessor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

public final class IconicsAttrsExtractor {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }
    }

    private final Context context;
    private int iconId;
    private final TypedArray iuR;
    private int iuS;
    private int iuT;
    private int iuU;
    private int iuV;
    private int iuW;
    private int iuX;
    private int iuY;
    private int iuZ;
    private static final int iuw;
    private int iva;
    private int ivb;
    private int ivc;
    private int ivd;
    private int ive;
    private int ivf;
    private int ivg;
    private int ivh;
    private int ivi;
    private static final int ivj;
    public static final Companion ivk;

    static {
        IconicsAttrsExtractor.ivk = new Companion(null);
    }

    public IconicsAttrsExtractor(Context context0, TypedArray typedArray0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8, int v9, int v10, int v11, int v12, int v13, int v14, int v15, int v16, int v17) {
    }

    public IconicsAttrsExtractor(Context context0, TypedArray typedArray0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8, int v9, int v10, int v11, int v12, int v13, int v14, int v15, int v16, int v17, int v18, DefaultConstructorMarker defaultConstructorMarker0) {
        this(context0, typedArray0, ((v18 & 4) == 0 ? v : 0), ((v18 & 8) == 0 ? v1 : 0), ((v18 & 16) == 0 ? v2 : 0), ((v18 & 0x20) == 0 ? v3 : 0), ((v18 & 0x40) == 0 ? v4 : 0), ((v18 & 0x80) == 0 ? v5 : 0), ((v18 & 0x100) == 0 ? v6 : 0), ((v18 & 0x200) == 0 ? v7 : 0), ((v18 & 0x400) == 0 ? v8 : 0), ((v18 & 0x800) == 0 ? v9 : 0), ((v18 & 0x1000) == 0 ? v10 : 0), ((v18 & 0x2000) == 0 ? v11 : 0), ((v18 & 0x4000) == 0 ? v12 : 0), ((0x8000 & v18) == 0 ? v13 : 0), ((0x10000 & v18) == 0 ? v14 : 0), ((0x20000 & v18) == 0 ? v15 : 0), ((0x40000 & v18) == 0 ? v16 : 0), ((v18 & 0x80000) == 0 ? v17 : 0));
    }

    private final Integer Wwwwwwwwwwwwwwwww(TypedArray typedArray0, int v) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0) {
    }

    private final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0, Context context0) {
    }

    private final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0, boolean z) {
        List list1;
        IconicsDrawable iconicsDrawable1 = iconicsDrawable0 == null ? null : iconicsDrawable0.cDz();
        String s = this.iuR.getString(this.iconId);
        if(s != null && s.length() != 0) {
            iconicsDrawable1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1, this.context).sA(s);
        }
        ColorStateList colorStateList0 = this.iuR.getColorStateList(this.iuT);
        if(colorStateList0 != null) {
            IconicsDrawable iconicsDrawable2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1, this.context);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(colorStateList0, "it");
            iconicsDrawable1 = iconicsDrawable2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsColor.itV.Wwwwwwwwwwwwwwwww(colorStateList0));
        }
        Integer integer0 = this.Wwwwwwwwwwwwwwwww(this.iuR, this.iuS);
        if(integer0 != null) {
            int v = integer0.intValue();
            iconicsDrawable1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1, this.context).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize.iuC.Wwwwwwwwwwwwwwww(Integer.valueOf(v)));
        }
        Integer integer1 = this.Wwwwwwwwwwwwwwwww(this.iuR, this.iuU);
        if(integer1 != null) {
            int v1 = integer1.intValue();
            iconicsDrawable1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1, this.context).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize.iuC.Wwwwwwwwwwwwwwww(Integer.valueOf(v1)));
        }
        if(z) {
            Integer integer2 = this.Wwwwwwwwwwwwwwwww(this.iuR, this.iuW);
            if(integer2 != null) {
                int v2 = integer2.intValue();
                iconicsDrawable1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1, this.context).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize.iuC.Wwwwwwwwwwwwwwww(Integer.valueOf(v2)));
            }
            Integer integer3 = this.Wwwwwwwwwwwwwwwww(this.iuR, this.iuV);
            if(integer3 != null) {
                int v3 = integer3.intValue();
                iconicsDrawable1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1, this.context).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize.iuC.Wwwwwwwwwwwwwwww(Integer.valueOf(v3)));
            }
        }
        ColorStateList colorStateList1 = this.iuR.getColorStateList(this.iuX);
        if(colorStateList1 != null) {
            IconicsDrawable iconicsDrawable3 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1, this.context);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(colorStateList1, "it");
            iconicsDrawable1 = iconicsDrawable3.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsColor.itV.Wwwwwwwwwwwwwwwww(colorStateList1));
        }
        Integer integer4 = this.Wwwwwwwwwwwwwwwww(this.iuR, this.iuY);
        if(integer4 != null) {
            int v4 = integer4.intValue();
            iconicsDrawable1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1, this.context).Wwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize.iuC.Wwwwwwwwwwwwwwww(Integer.valueOf(v4)));
        }
        ColorStateList colorStateList2 = this.iuR.getColorStateList(this.iuZ);
        if(colorStateList2 != null) {
            IconicsDrawable iconicsDrawable4 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1, this.context);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(colorStateList2, "it");
            iconicsDrawable1 = iconicsDrawable4.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsColor.itV.Wwwwwwwwwwwwwwwww(colorStateList2));
        }
        Integer integer5 = this.Wwwwwwwwwwwwwwwww(this.iuR, this.iva);
        if(integer5 != null) {
            int v5 = integer5.intValue();
            iconicsDrawable1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1, this.context).Wwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize.iuC.Wwwwwwwwwwwwwwww(Integer.valueOf(v5)));
        }
        ColorStateList colorStateList3 = this.iuR.getColorStateList(this.ivb);
        if(colorStateList3 != null) {
            IconicsDrawable iconicsDrawable5 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1, this.context);
            Intrinsics.Wwwwwwwwwwwwwwwwwwwwwwwwww(colorStateList3, "it");
            iconicsDrawable1 = iconicsDrawable5.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsColor.itV.Wwwwwwwwwwwwwwwww(colorStateList3));
        }
        Integer integer6 = this.Wwwwwwwwwwwwwwwww(this.iuR, this.ivc);
        if(integer6 != null) {
            int v6 = integer6.intValue();
            iconicsDrawable1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1, this.context).Wwwwwwwwwwwwwwwwwwwwwwww(IconicsSize.iuC.Wwwwwwwwwwwwwwww(Integer.valueOf(v6)));
        }
        Integer integer7 = this.Wwwwwwwwwwwwwwwww(this.iuR, this.ivd);
        Integer integer8 = this.Wwwwwwwwwwwwwwwww(this.iuR, this.ive);
        Integer integer9 = this.Wwwwwwwwwwwwwwwww(this.iuR, this.ivf);
        int v7 = this.iuR.getColor(this.ivg, 0x80000000);
        if(integer7 != null && integer8 != null && integer9 != null && v7 != 0x80000000) {
            iconicsDrawable1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1, this.context).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize.iuC.Wwwwwwwwwwwwwwww(integer7), IconicsSize.iuC.Wwwwwwwwwwwwwwww(integer8), IconicsSize.iuC.Wwwwwwwwwwwwwwww(integer9), IconicsColor.itV.CN(v7));
        }
        CharSequence charSequence0 = this.iuR.getString(this.ivh);
        if(charSequence0 != null && !StringsKt.isBlank(charSequence0)) {
            List list0 = new Regex("\\|").split(charSequence0, 0);
            if(!list0.isEmpty()) {
                ListIterator listIterator0 = list0.listIterator(list0.size());
                while(listIterator0.hasPrevious()) {
                    if(((String)listIterator0.previous()).length() == 0) {
                        continue;
                    }
                    list1 = CollectionsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, listIterator0.nextIndex() + 1);
                    goto label_71;
                }
            }
            list1 = CollectionsKt.emptyList();
        label_71:
            Collection collection0 = new ArrayList();
            for(Object object0: list1) {
                IconicsAnimationProcessor iconicsAnimationProcessor0 = Iconics.sw(((String)object0));
                if(iconicsAnimationProcessor0 == null) {
                    continue;
                }
                collection0.add(iconicsAnimationProcessor0);
            }
            IconicsAnimatedDrawable iconicsAnimatedDrawable0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1, this.context).cDA();
            Object[] arr_object = ((List)collection0).toArray(new IconicsAnimationProcessor[0]);
            if(arr_object != null) {
                iconicsDrawable1 = iconicsAnimatedDrawable0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((IconicsAnimationProcessor[])Arrays.copyOf(((IconicsAnimationProcessor[])arr_object), ((IconicsAnimationProcessor[])arr_object).length)));
                goto label_85;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
    label_85:
        boolean z1 = this.iuR.getBoolean(this.ivi, false);
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable1, this.context).oI(z1);
    }

    public final IconicsDrawable cDJ() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, false), this.context);
    }

    public final IconicsDrawable cDK() {
    }

    public final IconicsDrawable cDL() {
    }
}

