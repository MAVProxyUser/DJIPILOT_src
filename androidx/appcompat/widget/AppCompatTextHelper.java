package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat.FontCallback;
import java.lang.ref.WeakReference;

class AppCompatTextHelper {
    private int mStyle;
    private static final int nB;
    private static final int nC;
    private static final int nD;
    private final TextView nE;
    private TintInfo nF;
    private TintInfo nG;
    private TintInfo nH;
    private TintInfo nI;
    private TintInfo nJ;
    private TintInfo nK;
    private final AppCompatTextViewAutoSizeHelper nL;
    private Typeface nM;
    private boolean nN;

    AppCompatTextHelper(TextView textView0) {
        this.mStyle = 0;
        this.nE = textView0;
        this.nL = new AppCompatTextViewAutoSizeHelper(this.nE);
    }

    boolean Mmmmm() {
    }

    void Mmmmmm() {
    }

    void Mmmmmmm() {
    }

    void Wwwwwwwwwwwwwwwwwwwwwww(Context context0, int v) {
    }

    private static TintInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AppCompatDrawableManager appCompatDrawableManager0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, TintTypedArray tintTypedArray0) {

        class androidx.appcompat.widget.AppCompatTextHelper.1 extends FontCallback {
            final WeakReference nO;
            final AppCompatTextHelper nP;

            androidx.appcompat.widget.AppCompatTextHelper.1(AppCompatTextHelper appCompatTextHelper0, WeakReference weakReference0) {
            }

            @Override  // androidx.core.content.res.ResourcesCompat$FontCallback
            public void onFontRetrievalFailed(int v) {
            }

            @Override  // androidx.core.content.res.ResourcesCompat$FontCallback
            public void onFontRetrieved(Typeface typeface0) {
                this.nP.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nO, typeface0);
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, TintInfo tintInfo0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0, int v) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WeakReference weakReference0, Typeface typeface0) {
    }

    int getAutoSizeMaxTextSize() {
    }

    int getAutoSizeMinTextSize() {
    }

    int getAutoSizeStepGranularity() {
    }

    int[] getAutoSizeTextAvailableSizes() {
        return this.nL.getAutoSizeTextAvailableSizes();
    }

    int getAutoSizeTextType() {
    }

    void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    void setAllCaps(boolean z) {
    }

    void setAutoSizeTextTypeUniformWithConfiguration(int v, int v1, int v2, int v3) throws IllegalArgumentException {
    }

    void setAutoSizeTextTypeUniformWithPresetSizes(int[] arr_v, int v) throws IllegalArgumentException {
        this.nL.setAutoSizeTextTypeUniformWithPresetSizes(arr_v, v);
    }

    void setAutoSizeTextTypeWithDefaults(int v) {
    }

    void setTextSize(int v, float f) {
    }
}

