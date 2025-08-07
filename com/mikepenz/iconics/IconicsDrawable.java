package com.mikepenz.iconics;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.text.TextPaint;
import com.mikepenz.iconics.animation.IconicsAnimatedDrawable;
import com.mikepenz.iconics.typeface.IIcon;
import com.mikepenz.iconics.typeface.ITypeface;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public class IconicsDrawable extends Drawable {
    private final Context context;
    private int iconPadding;
    private final IconicsBrush itY;
    private final IconicsBrush itZ;
    private final IconicsBrush iua;
    private final IconicsBrush iub;
    private final Rect iuc;
    private final RectF iud;
    private int iue;
    private int iuf;
    private boolean iug;
    private boolean iuh;
    private boolean iui;
    private float iuj;
    private float iuk;
    private int iul;
    private int ium;
    private int iun;
    private int iuo;
    private ColorFilter iup;
    private ColorFilter iuq;
    private int iur;
    private IIcon ius;
    private String iut;
    private boolean iuu;
    private final Path path;
    private int shadowColor;
    private float shadowDx;
    private float shadowDy;
    private float shadowRadius;
    private ColorStateList tint;
    private PorterDuff.Mode tintMode;

    public IconicsDrawable(Context context0) {
    }

    public IconicsDrawable(Context context0, char c) {
    }

    public IconicsDrawable(Context context0, IIcon iIcon0) {
    }

    protected IconicsDrawable(Context context0, ITypeface iTypeface0, IIcon iIcon0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "context");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(iTypeface0, "typeface");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(iIcon0, "icon");
        this(context0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iTypeface0, iIcon0);
    }

    public IconicsDrawable(Context context0, String s) {
    }

    protected void CP(int v) {
        this.iur = v;
    }

    public final IconicsDrawable CQ(int v) {
    }

    public final IconicsDrawable Wwwwwwww(Function0 function00) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function00, "typefaceProducer");
        Typeface typeface0 = (Typeface)function00.invoke();
        if(typeface0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typeface0);
        }
        return this;
    }

    public final IconicsDrawable Wwwwwwwww(Function0 function00) {
    }

    public final IconicsDrawable Wwwwwwwwww(Function0 function00) {
    }

    public final IconicsDrawable Wwwwwwwwwww(Function0 function00) {
    }

    public final IconicsDrawable Wwwwwwwwwwww(Function0 function00) {
    }

    public final IconicsDrawable Wwwwwwwwwwwww(Function0 function00) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwww(Function0 function00) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwww(Function0 function00) {
    }

    private final void Wwwwwwwwwwwwwwww(Rect rect0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwww(Function0 function00) {
    }

    private final void Wwwwwwwwwwwwwwwww(Rect rect0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwww(Function0 function00) {
    }

    private final void Wwwwwwwwwwwwwwwwww(Rect rect0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwww(Function0 function00) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwww(Function0 function00) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwww(Function0 function00) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwww(Function0 function00) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwww(Function0 function00) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwww(Function0 function00) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function00, "sizeXProducer");
        IconicsSize iconicsSize0 = (IconicsSize)function00.invoke();
        if(iconicsSize0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsSize0);
        }
        return this;
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwww(IconicsSize iconicsSize0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwww(Function0 function00) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize iconicsSize0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwww(Function0 function00) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwww(char c) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize iconicsSize0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwww(Function0 function00) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize iconicsSize0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwww(Function0 function00) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function00, "iconOffsetXProducer");
        IconicsSize iconicsSize0 = (IconicsSize)function00.invoke();
        if(iconicsSize0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsSize0);
        }
        return this;
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize iconicsSize0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(iconicsSize0, "size");
        this.iuj = iconicsSize0.cg(this.context);
        this.invalidateSelf();
        return this;
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Function0 function00) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function00, "colorProducer");
        IconicsColor iconicsColor0 = (IconicsColor)function00.invoke();
        if(iconicsColor0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsColor0);
        }
        return this;
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize iconicsSize0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function0 function00) {
    }

    public static final int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize iconicsSize0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IIcon iIcon0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function0 function00) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0) {
        return iconicsDrawable0.shadowDy;
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsColor iconicsColor0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize iconicsSize0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(iconicsSize0, "size");
        this.iuf = iconicsSize0.cf(this.context);
        this.iue = this.iuf;
        this.setBounds(0, 0, this.iue, this.iuf);
        this.invalidateSelf();
        return this;
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function0 function00) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0, float f) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Typeface typeface0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsColor iconicsColor0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize iconicsSize0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function0 function00) {
    }

    public static final float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0, float f) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(char c, Typeface typeface0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorFilter colorFilter0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsColor iconicsColor0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize iconicsSize0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Typeface typeface0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function0 function00) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(function00, "iconProducer");
        String s = (String)function00.invoke();
        if(s != null) {
            this.sA(s);
        }
        return this;
    }

    private final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0) {
        ColorStateList colorStateList0 = this.cDr();
        if(colorStateList0 != null) {
            iconicsDrawable0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsColor.itV.Wwwwwwwwwwwwwwwww(colorStateList0));
        }
        ColorStateList colorStateList1 = this.cDu();
        if(colorStateList1 != null) {
            iconicsDrawable0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsColor.itV.Wwwwwwwwwwwwwwwww(colorStateList1));
        }
        ColorStateList colorStateList2 = this.cDt();
        if(colorStateList2 != null) {
            iconicsDrawable0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsColor.itV.Wwwwwwwwwwwwwwwww(colorStateList2));
        }
        ColorStateList colorStateList3 = this.cDw();
        if(colorStateList3 != null) {
            iconicsDrawable0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsColor.itV.Wwwwwwwwwwwwwwwww(colorStateList3));
        }
        IconicsDrawable iconicsDrawable1 = iconicsDrawable0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize.iuC.Wwwwwwwwwwwwwwww(Integer.valueOf(this.iue))).Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize.iuC.Wwwwwwwwwwwwwwww(Integer.valueOf(this.iuf))).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize.iuC.Wwwwwwwwwwwwwwww(Integer.valueOf(this.iun))).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize.iuC.Wwwwwwwwwwwwwwww(Integer.valueOf(this.iuo))).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize.iuC.Wwwwwwwwwwwwwwww(Integer.valueOf(this.iconPadding)));
        boolean z = this.iug;
        IconicsSize iconicsSize0 = IconicsSize.iuC.Wwwwwwwwwwwwwwww(Float.valueOf(this.iuj));
        IconicsSize iconicsSize1 = IconicsSize.iuC.Wwwwwwwwwwwwwwww(Float.valueOf(this.iuk));
        IconicsSize iconicsSize2 = IconicsSize.iuC.Wwwwwwwwwwwwwwww(Integer.valueOf(this.iul));
        boolean z1 = this.iuh;
        IconicsSize iconicsSize3 = IconicsSize.iuC.Wwwwwwwwwwwwwwww(Integer.valueOf(this.ium));
        boolean z2 = this.iui;
        IconicsSize iconicsSize4 = IconicsSize.iuC.Wwwwwwwwwwwwwwww(Float.valueOf(this.shadowRadius));
        IconicsSize iconicsSize5 = IconicsSize.iuC.Wwwwwwwwwwwwwwww(Float.valueOf(this.shadowDx));
        IconicsSize iconicsSize6 = IconicsSize.iuC.Wwwwwwwwwwwwwwww(Float.valueOf(this.shadowDy));
        IconicsColor iconicsColor0 = IconicsColor.itV.CN(this.shadowColor);
        iconicsDrawable1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((TextPaint)this.itY.getPaint()).getTypeface()).oF(z).Wwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsSize0).Wwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsSize1).Wwwwwwwwwwwwwwwwwwwwwwwww(iconicsSize2).oG(z1).Wwwwwwwwwwwwwwwwwwwwwwww(iconicsSize3).oH(z2).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsSize4, iconicsSize5, iconicsSize6, iconicsColor0).CQ(this.cDo());
        if(this.ius == null || iconicsDrawable0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ius) == null) {
            String s = this.iut;
            if(s != null) {
                IconicsDrawable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iconicsDrawable0, s, null, 2, null);
            }
        }
        return iconicsDrawable0;
    }

    public static IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0, IconicsSize iconicsSize0, IconicsSize iconicsSize1, IconicsSize iconicsSize2, IconicsColor iconicsColor0, int v, Object object0) {
    }

    public static IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0, String s, Typeface typeface0, int v, Object object0) {
    }

    public static IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0, Function0 function00, Function0 function01, Function0 function02, Function0 function03, int v, Object object0) {
        if(object0 == null) {
            if((v & 1) != 0) {
                function00 = new IconicsDrawable.shadow.1(iconicsDrawable0);
            }
            if((v & 2) != 0) {
                function01 = new IconicsDrawable.shadow.2(iconicsDrawable0);
            }
            if((v & 4) != 0) {
                function02 = new IconicsDrawable.shadow.3(iconicsDrawable0);
            }
            if((v & 8) != 0) {
                function03 = new IconicsDrawable.shadow.4(iconicsDrawable0);
            }
            return iconicsDrawable0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(function00, function01, function02, function03);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shadow");
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0, float f) {
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsDrawable iconicsDrawable0, int v) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Paint.Style paint$Style0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsColor iconicsColor0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize iconicsSize0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IconicsSize iconicsSize0, IconicsSize iconicsSize1, IconicsSize iconicsSize2, IconicsColor iconicsColor0) {
    }

    protected final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ITypeface iTypeface0, IIcon iIcon0) {
    }

    public final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Function0 function00, Function0 function01, Function0 function02, Function0 function03) {
    }

    public final IconicsAnimatedDrawable cDA() {
    }

    public final IconicsDrawable cDB() {
    }

    public final IconicsDrawable cDC() {
        ((TextPaint)this.itY.getPaint()).clearShadowLayer();
        this.invalidateSelf();
        return this;
    }

    protected final IconicsBrush cDk() {
        return this.itY;
    }

    protected final IconicsBrush cDl() {
    }

    protected final IconicsBrush cDm() {
        return this.iua;
    }

    protected final IconicsBrush cDn() {
    }

    public int cDo() {
    }

    public final IIcon cDp() {
    }

    public final String cDq() {
    }

    public final ColorStateList cDr() {
    }

    public final int cDs() {
    }

    public final ColorStateList cDt() {
    }

    public final ColorStateList cDu() {
    }

    public final int cDv() {
    }

    public final ColorStateList cDw() {
    }

    public final boolean cDx() {
    }

    public final Bitmap cDy() {
    }

    public final IconicsDrawable cDz() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new IconicsDrawable(this.context));
    }

    @Override  // android.graphics.drawable.Drawable
    public void clearColorFilter() {
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.cDo();
    }

    public final int getBackgroundColor() {
    }

    public final int getColor() {
    }

    protected final Context getContext() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.iue;
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isStateful() {
    }

    private final void oE(boolean z) {
        this.iuu = z;
        if(Build.VERSION.SDK_INT >= 19) {
            this.setAutoMirrored(z);
        }
    }

    public final IconicsDrawable oF(boolean z) {
    }

    public final IconicsDrawable oG(boolean z) {
    }

    public final IconicsDrawable oH(boolean z) {
    }

    public final IconicsDrawable oI(boolean z) {
        this.oE(z);
        this.invalidateSelf();
        return this;
    }

    @Override  // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect0) {
    }

    @Override  // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] arr_v) {
    }

    private final boolean qU() {
    }

    public final IconicsDrawable sA(String s) {
    }

    public final IconicsDrawable sB(String s) {
        return IconicsDrawable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, s, null, 2, null);
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean setState(int[] arr_v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    private final void updateTintFilter() {
    }
}

