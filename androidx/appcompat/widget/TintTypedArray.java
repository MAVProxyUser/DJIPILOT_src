package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.content.res.ResourcesCompat.FontCallback;

public class TintTypedArray {
    private final Context mContext;
    private TypedValue mT;
    private final TypedArray tB;

    private TintTypedArray(Context context0, TypedArray typedArray0) {
    }

    public Drawable Illllllllllll(int v) {
    }

    public static TintTypedArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, int[] arr_v) {
    }

    public static TintTypedArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int[] arr_v) {
    }

    public static TintTypedArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int[] arr_v, int v, int v1) {
    }

    public Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, FontCallback resourcesCompat$FontCallback0) {
    }

    public boolean getBoolean(int v, boolean z) {
        return this.tB.getBoolean(v, z);
    }

    public int getChangingConfigurations() {
    }

    public int getColor(int v, int v1) {
    }

    public ColorStateList getColorStateList(int v) {
    }

    public float getDimension(int v, float f) {
    }

    public int getDimensionPixelOffset(int v, int v1) {
    }

    public int getDimensionPixelSize(int v, int v1) {
    }

    public Drawable getDrawable(int v) {
    }

    public float getFloat(int v, float f) {
    }

    public float getFraction(int v, int v1, int v2, float f) {
        return this.tB.getFraction(v, v1, v2, f);
    }

    public int getIndex(int v) {
        return this.tB.getIndex(v);
    }

    public int getIndexCount() {
    }

    public int getInt(int v, int v1) {
    }

    public int getInteger(int v, int v1) {
    }

    public int getLayoutDimension(int v, int v1) {
    }

    public int getLayoutDimension(int v, String s) {
    }

    public String getNonResourceString(int v) {
    }

    public String getPositionDescription() {
        return this.tB.getPositionDescription();
    }

    public int getResourceId(int v, int v1) {
    }

    public Resources getResources() {
    }

    public String getString(int v) {
    }

    public CharSequence getText(int v) {
    }

    public CharSequence[] getTextArray(int v) {
        return this.tB.getTextArray(v);
    }

    public int getType(int v) {
        if(Build.VERSION.SDK_INT >= 21) {
            return this.tB.getType(v);
        }
        if(this.mT == null) {
            this.mT = new TypedValue();
        }
        this.tB.getValue(v, this.mT);
        return this.mT.type;
    }

    public boolean getValue(int v, TypedValue typedValue0) {
    }

    public boolean hasValue(int v) {
    }

    public int length() {
    }

    public TypedValue peekValue(int v) {
        return this.tB.peekValue(v);
    }

    public void recycle() {
    }
}

