package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode.Callback;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.AutoSizeableTextView;

public class AppCompatButton extends Button implements TintableBackgroundView, AutoSizeableTextView {
    private final AppCompatBackgroundHelper mBackgroundTintHelper;
    private final AppCompatTextHelper mTextHelper;

    public AppCompatButton(Context context0) {
        this(context0, null);
    }

    public AppCompatButton(Context context0, AttributeSet attributeSet0) {
    }

    public AppCompatButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.widget.TextView
    protected void drawableStateChanged() {
    }

    @Override  // androidx.core.widget.AutoSizeableTextView, android.widget.TextView
    public int getAutoSizeMaxTextSize() {
    }

    @Override  // androidx.core.widget.AutoSizeableTextView, android.widget.TextView
    public int getAutoSizeMinTextSize() {
    }

    @Override  // androidx.core.widget.AutoSizeableTextView, android.widget.TextView
    public int getAutoSizeStepGranularity() {
    }

    @Override  // androidx.core.widget.AutoSizeableTextView, android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if(AppCompatButton.abQ) {
            return super.getAutoSizeTextAvailableSizes();
        }
        return this.mTextHelper == null ? new int[0] : this.mTextHelper.getAutoSizeTextAvailableSizes();
    }

    @Override  // androidx.core.widget.AutoSizeableTextView, android.widget.TextView
    public int getAutoSizeTextType() {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
    }

    @Override  // android.widget.TextView
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // androidx.core.widget.AutoSizeableTextView, android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int v, int v1, int v2, int v3) throws IllegalArgumentException {
    }

    @Override  // androidx.core.widget.AutoSizeableTextView, android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] arr_v, int v) throws IllegalArgumentException {
    }

    @Override  // androidx.core.widget.AutoSizeableTextView, android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int v) {
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
    }

    @Override  // android.view.View
    public void setBackgroundResource(int v) {
        super.setBackgroundResource(v);
        AppCompatBackgroundHelper appCompatBackgroundHelper0 = this.mBackgroundTintHelper;
        if(appCompatBackgroundHelper0 != null) {
            appCompatBackgroundHelper0.Illlllllllllllllllllllllll(v);
        }
    }

    @Override  // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback actionMode$Callback0) {
    }

    public void setSupportAllCaps(boolean z) {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList0) {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    @Override  // android.widget.TextView
    public void setTextAppearance(Context context0, int v) {
    }

    @Override  // android.widget.TextView
    public void setTextSize(int v, float f) {
    }
}

