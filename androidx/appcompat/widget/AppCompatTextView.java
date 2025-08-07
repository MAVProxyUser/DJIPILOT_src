package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode.Callback;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.text.PrecomputedTextCompat.Params;
import androidx.core.text.PrecomputedTextCompat;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.AutoSizeableTextView;
import androidx.core.widget.TextViewCompat;
import java.util.concurrent.Future;

public class AppCompatTextView extends TextView implements TintableBackgroundView, AutoSizeableTextView {
    private final AppCompatBackgroundHelper mBackgroundTintHelper;
    private final AppCompatTextHelper mTextHelper;
    private Future nQ;

    public AppCompatTextView(Context context0) {
        this(context0, null);
    }

    public AppCompatTextView(Context context0, AttributeSet attributeSet0) {
    }

    public AppCompatTextView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Mmmm() {
    }

    @Override  // android.widget.TextView
    protected void drawableStateChanged() {
    }

    @Override  // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public int getAutoSizeMaxTextSize() {
        if(AppCompatTextView.abQ) {
            return super.getAutoSizeMaxTextSize();
        }
        return this.mTextHelper == null ? -1 : this.mTextHelper.getAutoSizeMaxTextSize();
    }

    @Override  // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public int getAutoSizeMinTextSize() {
        if(AppCompatTextView.abQ) {
            return super.getAutoSizeMinTextSize();
        }
        return this.mTextHelper == null ? -1 : this.mTextHelper.getAutoSizeMinTextSize();
    }

    @Override  // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public int getAutoSizeStepGranularity() {
    }

    @Override  // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public int[] getAutoSizeTextAvailableSizes() {
    }

    @Override  // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public int getAutoSizeTextType() {
    }

    @Override  // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return TextViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
    }

    @Override  // android.widget.TextView
    public CharSequence getText() {
    }

    public Params getTextMetricsParamsCompat() {
        return TextViewCompat.Wwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // android.widget.TextView
    public InputConnection onCreateInputConnection(EditorInfo editorInfo0) {
    }

    @Override  // android.widget.TextView
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.TextView
    protected void onMeasure(int v, int v1) {
        this.Mmmm();
        super.onMeasure(v, v1);
    }

    @Override  // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int v, int v1, int v2, int v3) throws IllegalArgumentException {
        if(AppCompatTextView.abQ) {
            super.setAutoSizeTextTypeUniformWithConfiguration(v, v1, v2, v3);
            return;
        }
        AppCompatTextHelper appCompatTextHelper0 = this.mTextHelper;
        if(appCompatTextHelper0 != null) {
            appCompatTextHelper0.setAutoSizeTextTypeUniformWithConfiguration(v, v1, v2, v3);
        }
    }

    @Override  // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] arr_v, int v) throws IllegalArgumentException {
    }

    @Override  // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    public void setAutoSizeTextTypeWithDefaults(int v) {
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
        super.setBackgroundDrawable(drawable0);
        AppCompatBackgroundHelper appCompatBackgroundHelper0 = this.mBackgroundTintHelper;
        if(appCompatBackgroundHelper0 != null) {
            appCompatBackgroundHelper0.Wwwwwwwwwwwwwwwwwwwwwwwwww(drawable0);
        }
    }

    @Override  // android.view.View
    public void setBackgroundResource(int v) {
    }

    @Override  // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback actionMode$Callback0) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, actionMode$Callback0));
    }

    @Override  // android.widget.TextView
    public void setFirstBaselineToTopHeight(int v) {
    }

    @Override  // android.widget.TextView
    public void setLastBaselineToBottomHeight(int v) {
    }

    @Override  // android.widget.TextView
    public void setLineHeight(int v) {
    }

    public void setPrecomputedText(PrecomputedTextCompat precomputedTextCompat0) {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList0) {
        AppCompatBackgroundHelper appCompatBackgroundHelper0 = this.mBackgroundTintHelper;
        if(appCompatBackgroundHelper0 != null) {
            appCompatBackgroundHelper0.setSupportBackgroundTintList(colorStateList0);
        }
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // android.widget.TextView
    public void setTextAppearance(Context context0, int v) {
    }

    public void setTextFuture(Future future0) {
        this.nQ = future0;
        this.requestLayout();
    }

    public void setTextMetricsParamsCompat(Params precomputedTextCompat$Params0) {
    }

    @Override  // android.widget.TextView
    public void setTextSize(int v, float f) {
    }
}

