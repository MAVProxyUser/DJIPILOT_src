package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build.VERSION;
import android.text.Layout.Alignment;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

class AppCompatTextViewAutoSizeHelper {
    private static final String TAG;
    private final Context mContext;
    private final TextView mTextView;
    private static final RectF nR;
    private static final int nS;
    private static final int nT;
    private static final int nU;
    private static ConcurrentHashMap nV;
    static final float nW;
    private static final int nX;
    private int nY;
    private boolean nZ;
    private float oa;
    private float ob;
    private float oc;
    private int[] od;
    private boolean oe;
    private TextPaint og;

    static {
    }

    AppCompatTextViewAutoSizeHelper(TextView textView0) {
    }

    private boolean Mm() {
    }

    private boolean Mmm() {
    }

    boolean Mmmmm() {
    }

    void Mmmmmm() {
        if(!this.Mmmmm()) {
            return;
        }
        if(this.nZ) {
            if(this.mTextView.getMeasuredHeight() > 0 && this.mTextView.getMeasuredWidth() > 0) {
                int v = ((Boolean)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mTextView, "getHorizontallyScrolling", Boolean.valueOf(false))).booleanValue() ? 0x100000 : this.mTextView.getMeasuredWidth() - this.mTextView.getTotalPaddingLeft() - this.mTextView.getTotalPaddingRight();
                int v1 = this.mTextView.getHeight() - this.mTextView.getCompoundPaddingBottom() - this.mTextView.getCompoundPaddingTop();
                if(v <= 0 || v1 <= 0) {
                    return;
                }
                RectF rectF0 = AppCompatTextViewAutoSizeHelper.nR;
                synchronized(rectF0) {
                    AppCompatTextViewAutoSizeHelper.nR.setEmpty();
                    AppCompatTextViewAutoSizeHelper.nR.right = (float)v;
                    AppCompatTextViewAutoSizeHelper.nR.bottom = (float)v1;
                    float f = (float)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppCompatTextViewAutoSizeHelper.nR);
                    if(f != this.mTextView.getTextSize()) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, f);
                    }
                    goto label_21;
                }
            }
            return;
        }
    label_21:
        this.nZ = true;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(float f) {
        if(f != this.mTextView.getPaint().getTextSize()) {
            this.mTextView.getPaint().setTextSize(f);
            boolean z = Build.VERSION.SDK_INT < 18 ? false : this.mTextView.isInLayout();
            if(this.mTextView.getLayout() != null) {
                this.nZ = false;
                try {
                    Method method0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("nullLayouts");
                    if(method0 != null) {
                        method0.invoke(this.mTextView);
                    }
                }
                catch(Exception exception0) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", exception0);
                }
                if(z) {
                    this.mTextView.forceLayout();
                }
                else {
                    this.mTextView.requestLayout();
                }
                this.mTextView.invalidate();
            }
        }
    }

    private int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
        if(arr_v.length == 0) {
            return arr_v;
        }
        Arrays.sort(arr_v);
        ArrayList arrayList0 = new ArrayList();
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            int v2 = arr_v[v1];
            if(v2 > 0 && Collections.binarySearch(arrayList0, Integer.valueOf(v2)) < 0) {
                arrayList0.add(Integer.valueOf(v2));
            }
        }
        if(arr_v.length == arrayList0.size()) {
            return arr_v;
        }
        int v3 = arrayList0.size();
        int[] arr_v1 = new int[v3];
        for(int v = 0; v < v3; ++v) {
            arr_v1[v] = (int)(((Integer)arrayList0.get(v)));
        }
        return arr_v1;
    }

    private Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0) {
        int v = typedArray0.length();
        int[] arr_v = new int[v];
        if(v > 0) {
            for(int v1 = 0; v1 < v; ++v1) {
                arr_v[v1] = typedArray0.getDimensionPixelSize(v1, -1);
            }
            this.od = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v);
            this.Mmm();
        }
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    private StaticLayout Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Layout.Alignment layout$Alignment0, int v) {
    }

    private StaticLayout Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CharSequence charSequence0, Layout.Alignment layout$Alignment0, int v, int v1) {
    }

    private Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, Object object1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) throws IllegalArgumentException {
        if(f > 0.0f) {
            if(f1 > f) {
                if(f2 > 0.0f) {
                    this.nY = 1;
                    this.ob = f;
                    this.oc = f1;
                    this.oa = f2;
                    this.oe = false;
                    return;
                }
                throw new IllegalArgumentException("The auto-size step granularity (" + f2 + "px) is less or equal to (0px)");
            }
            throw new IllegalArgumentException("Maximum auto-size text size (" + f1 + "px) is less or equal to minimum auto-size " + "text size (" + f + "px)");
        }
        throw new IllegalArgumentException("Minimum auto-size text size (" + f + "px) is less or equal to (0px)");
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, RectF rectF0) {
        CharSequence charSequence0 = this.mTextView.getText();
        TransformationMethod transformationMethod0 = this.mTextView.getTransformationMethod();
        if(transformationMethod0 != null) {
            CharSequence charSequence1 = transformationMethod0.getTransformation(charSequence0, this.mTextView);
            if(charSequence1 != null) {
                charSequence0 = charSequence1;
            }
        }
        int v1 = Build.VERSION.SDK_INT < 16 ? -1 : this.mTextView.getMaxLines();
        TextPaint textPaint0 = this.og;
        if(textPaint0 == null) {
            this.og = new TextPaint();
        }
        else {
            textPaint0.reset();
        }
        this.og.set(this.mTextView.getPaint());
        this.og.setTextSize(((float)v));
        Layout.Alignment layout$Alignment0 = (Layout.Alignment)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mTextView, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL);
        StaticLayout staticLayout0 = Build.VERSION.SDK_INT < 23 ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, layout$Alignment0, Math.round(rectF0.right)) : this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(charSequence0, layout$Alignment0, Math.round(rectF0.right), v1);
        return v1 != -1 && (staticLayout0.getLineCount() > v1 || staticLayout0.getLineEnd(staticLayout0.getLineCount() - 1) != charSequence0.length()) ? false : ((float)staticLayout0.getHeight()) <= rectF0.bottom;
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedValue.applyDimension(v, f, (this.mContext == null ? Resources.getSystem() : this.mContext.getResources()).getDisplayMetrics()));
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0, int v) {
    }

    int getAutoSizeMaxTextSize() {
    }

    int getAutoSizeMinTextSize() {
    }

    int getAutoSizeStepGranularity() {
    }

    int[] getAutoSizeTextAvailableSizes() {
        return this.od;
    }

    int getAutoSizeTextType() {
    }

    void setAutoSizeTextTypeUniformWithConfiguration(int v, int v1, int v2, int v3) throws IllegalArgumentException {
    }

    void setAutoSizeTextTypeUniformWithPresetSizes(int[] arr_v, int v) throws IllegalArgumentException {
        if(this.tooSimple()) {
            if(arr_v.length > 0) {
                int[] arr_v1 = new int[arr_v.length];
                if(v == 0) {
                    arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
                }
                else {
                    DisplayMetrics displayMetrics0 = this.mContext.getResources().getDisplayMetrics();
                    for(int v1 = 0; v1 < arr_v.length; ++v1) {
                        arr_v1[v1] = Math.round(TypedValue.applyDimension(v, ((float)arr_v[v1]), displayMetrics0));
                    }
                }
                this.od = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v1);
                if(!this.Mmm()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(arr_v));
                }
            }
            else {
                this.oe = false;
            }
            if(this.Mm()) {
                this.Mmmmmm();
            }
        }
    }

    void setAutoSizeTextTypeWithDefaults(int v) {
    }

    private boolean tooSimple() {
    }

    private void tooYoung() {
    }
}

