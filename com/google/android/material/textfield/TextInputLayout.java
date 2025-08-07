package com.google.android.material.textfield;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.CollapsingTextHelper;

public class TextInputLayout extends LinearLayout {
    public static class AccessibilityDelegate extends AccessibilityDelegateCompat {
        private final TextInputLayout layout;

        public AccessibilityDelegate(TextInputLayout textInputLayout0) {
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat0) {
        }

        @Override  // androidx.core.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
            super.onPopulateAccessibilityEvent(view0, accessibilityEvent0);
            EditText editText0 = this.layout.getEditText();
            CharSequence charSequence0 = editText0 == null ? null : editText0.getText();
            if(TextUtils.isEmpty(charSequence0)) {
                charSequence0 = this.layout.getHint();
            }
            if(!TextUtils.isEmpty(charSequence0)) {
                accessibilityEvent0.getText().add(charSequence0);
            }
        }
    }

    public @interface BoxBackgroundMode {
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        CharSequence error;
        boolean isPasswordToggledVisible;

        static {
            SavedState.CREATOR = new Parcelable.ClassLoaderCreator() {
                public SavedState createFromParcel(Parcel parcel0) {
                }

                public SavedState createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
                }

                @Override  // android.os.Parcelable$Creator
                public Object createFromParcel(Parcel parcel0) {
                    return this.createFromParcel(parcel0);
                }

                @Override  // android.os.Parcelable$ClassLoaderCreator
                public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
                }

                public SavedState[] newArray(int v) {
                    return new SavedState[v];
                }

                @Override  // android.os.Parcelable$Creator
                public Object[] newArray(int v) {
                }
            };
        }

        SavedState(Parcel parcel0, ClassLoader classLoader0) {
        }

        SavedState(Parcelable parcelable0) {
            super(parcelable0);
        }

        @Override
        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + this.error + "}";
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }
    }

    public static final int BOX_BACKGROUND_FILLED;
    public static final int BOX_BACKGROUND_NONE;
    public static final int BOX_BACKGROUND_OUTLINE;
    private static final int INVALID_MAX_LENGTH;
    private static final int LABEL_SCALE_ANIMATION_DURATION;
    private static final String LOG_TAG;
    private ValueAnimator animator;
    private GradientDrawable boxBackground;
    private int boxBackgroundColor;
    private int boxBackgroundMode;
    private final int boxBottomOffsetPx;
    private final int boxCollapsedPaddingTopPx;
    private float boxCornerRadiusBottomEnd;
    private float boxCornerRadiusBottomStart;
    private float boxCornerRadiusTopEnd;
    private float boxCornerRadiusTopStart;
    private final int boxLabelCutoutPaddingPx;
    private int boxStrokeColor;
    private final int boxStrokeWidthDefaultPx;
    private final int boxStrokeWidthFocusedPx;
    private int boxStrokeWidthPx;
    final CollapsingTextHelper collapsingTextHelper;
    boolean counterEnabled;
    private int counterMaxLength;
    private final int counterOverflowTextAppearance;
    private boolean counterOverflowed;
    private final int counterTextAppearance;
    private TextView counterView;
    private ColorStateList defaultHintTextColor;
    private final int defaultStrokeColor;
    private final int disabledColor;
    EditText editText;
    private Drawable editTextOriginalDrawable;
    private int focusedStrokeColor;
    private ColorStateList focusedTextColor;
    private boolean hasPasswordToggleTintList;
    private boolean hasPasswordToggleTintMode;
    private boolean hasReconstructedEditTextBackground;
    private CharSequence hint;
    private boolean hintAnimationEnabled;
    private boolean hintEnabled;
    private boolean hintExpanded;
    private final int hoveredStrokeColor;
    private boolean inDrawableStateChanged;
    private final IndicatorViewController indicatorViewController;
    private final FrameLayout inputFrame;
    private boolean isProvidingHint;
    private Drawable originalEditTextEndDrawable;
    private CharSequence originalHint;
    private CharSequence passwordToggleContentDesc;
    private Drawable passwordToggleDrawable;
    private Drawable passwordToggleDummyDrawable;
    private boolean passwordToggleEnabled;
    private ColorStateList passwordToggleTintList;
    private PorterDuff.Mode passwordToggleTintMode;
    private CheckableImageButton passwordToggleView;
    private boolean passwordToggledVisible;
    private boolean restoringSavedState;
    private final Rect tmpRect;
    private final RectF tmpRectF;
    private Typeface typeface;

    public TextInputLayout(Context context0) {
    }

    public TextInputLayout(Context context0, AttributeSet attributeSet0) {
    }

    public TextInputLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    static boolean access$000(TextInputLayout textInputLayout0) {
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    void animateToExpansionFraction(float f) {

        class com.google.android.material.textfield.TextInputLayout.3 implements ValueAnimator.AnimatorUpdateListener {
            com.google.android.material.textfield.TextInputLayout.3(TextInputLayout textInputLayout0) {
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        }

    }

    private void applyBoxAttributes() {
        if(this.boxBackground == null) {
            return;
        }
        this.setBoxAttributes();
        EditText editText0 = this.editText;
        if(editText0 != null && this.boxBackgroundMode == 2) {
            if(editText0.getBackground() != null) {
                this.editTextOriginalDrawable = this.editText.getBackground();
            }
            ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.editText, null);
        }
        EditText editText1 = this.editText;
        if(editText1 != null && this.boxBackgroundMode == 1) {
            Drawable drawable0 = this.editTextOriginalDrawable;
            if(drawable0 != null) {
                ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(editText1, drawable0);
            }
        }
        int v = this.boxStrokeWidthPx;
        if(v > -1) {
            int v1 = this.boxStrokeColor;
            if(v1 != 0) {
                this.boxBackground.setStroke(v, v1);
            }
        }
        this.boxBackground.setCornerRadii(this.getCornerRadiiAsArray());
        this.boxBackground.setColor(this.boxBackgroundColor);
        this.invalidate();
    }

    private void applyCutoutPadding(RectF rectF0) {
    }

    private void applyPasswordToggleTint() {
        if(this.passwordToggleDrawable != null && ((this.hasPasswordToggleTintList) || (this.hasPasswordToggleTintMode))) {
            this.passwordToggleDrawable = DrawableCompat.Wwwwwwwww(this.passwordToggleDrawable).mutate();
            if(this.hasPasswordToggleTintList) {
                DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.passwordToggleDrawable, this.passwordToggleTintList);
            }
            if(this.hasPasswordToggleTintMode) {
                DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.passwordToggleDrawable, this.passwordToggleTintMode);
            }
            CheckableImageButton checkableImageButton0 = this.passwordToggleView;
            if(checkableImageButton0 != null) {
                Drawable drawable0 = checkableImageButton0.getDrawable();
                Drawable drawable1 = this.passwordToggleDrawable;
                if(drawable0 != drawable1) {
                    this.passwordToggleView.setImageDrawable(drawable1);
                }
            }
        }
    }

    private void assignBoxBackgroundByMode() {
    }

    private int calculateBoxBackgroundTop() {
        EditText editText0 = this.editText;
        if(editText0 == null) {
            return 0;
        }
        switch(this.boxBackgroundMode) {
            case 1: {
                return editText0.getTop();
            }
            case 2: {
                return editText0.getTop() + this.calculateLabelMarginTop();
            }
            default: {
                return 0;
            }
        }
    }

    private int calculateCollapsedTextTopBounds() {
    }

    private int calculateLabelMarginTop() {
    }

    private void closeCutout() {
    }

    private void collapseHint(boolean z) {
    }

    private boolean cutoutEnabled() {
    }

    boolean cutoutIsOpen() {
    }

    @Override  // android.view.ViewGroup
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure0, int v) {
    }

    @Override  // android.view.ViewGroup
    protected void dispatchRestoreInstanceState(SparseArray sparseArray0) {
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
    }

    @Override  // android.view.ViewGroup
    protected void drawableStateChanged() {
    }

    private void ensureBackgroundDrawableStateWorkaround() {
    }

    private void expandHint(boolean z) {
    }

    private Drawable getBoxBackground() {
    }

    public int getBoxBackgroundColor() {
    }

    public float getBoxCornerRadiusBottomEnd() {
    }

    public float getBoxCornerRadiusBottomStart() {
    }

    public float getBoxCornerRadiusTopEnd() {
    }

    public float getBoxCornerRadiusTopStart() {
    }

    public int getBoxStrokeColor() {
    }

    private float[] getCornerRadiiAsArray() {
    }

    public int getCounterMaxLength() {
    }

    CharSequence getCounterOverflowDescription() {
        if((this.counterEnabled) && (this.counterOverflowed)) {
            return this.counterView == null ? null : this.counterView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getDefaultHintTextColor() {
    }

    public EditText getEditText() {
    }

    public CharSequence getError() {
    }

    public int getErrorCurrentTextColors() {
    }

    final int getErrorTextCurrentColor() {
        return this.indicatorViewController.getErrorViewCurrentTextColor();
    }

    public CharSequence getHelperText() {
    }

    public int getHelperTextCurrentTextColor() {
    }

    public CharSequence getHint() {
    }

    final float getHintCollapsedTextHeight() {
    }

    final int getHintCurrentCollapsedTextColor() {
    }

    public CharSequence getPasswordVisibilityToggleContentDescription() {
    }

    public Drawable getPasswordVisibilityToggleDrawable() {
    }

    public Typeface getTypeface() {
    }

    private boolean hasPasswordTransformation() {
    }

    public boolean isCounterEnabled() {
    }

    public boolean isErrorEnabled() {
    }

    final boolean isHelperTextDisplayed() {
        return this.indicatorViewController.helperTextIsDisplayed();
    }

    public boolean isHelperTextEnabled() {
    }

    public boolean isHintAnimationEnabled() {
    }

    public boolean isHintEnabled() {
    }

    final boolean isHintExpanded() {
    }

    public boolean isPasswordVisibilityToggleEnabled() {
    }

    boolean isProvidingHint() {
    }

    private void onApplyBoxBackgroundMode() {
    }

    @Override  // android.widget.LinearLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.LinearLayout
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    public Parcelable onSaveInstanceState() {
    }

    private void openCutout() {
    }

    public void passwordVisibilityToggleRequested(boolean z) {
    }

    private static void recursiveSetEnabled(ViewGroup viewGroup0, boolean z) {
    }

    private void setBoxAttributes() {
    }

    public void setBoxBackgroundColor(int v) {
    }

    public void setBoxBackgroundColorResource(int v) {
    }

    public void setBoxBackgroundMode(int v) {
    }

    public void setBoxCornerRadii(float f, float f1, float f2, float f3) {
        if(((this.boxCornerRadiusTopStart != f || this.boxCornerRadiusTopEnd != f1 || this.boxCornerRadiusBottomEnd != f3)) || this.boxCornerRadiusBottomStart != f2) {
            this.boxCornerRadiusTopStart = f;
            this.boxCornerRadiusTopEnd = f1;
            this.boxCornerRadiusBottomEnd = f3;
            this.boxCornerRadiusBottomStart = f2;
            this.applyBoxAttributes();
        }
    }

    public void setBoxCornerRadiiResources(int v, int v1, int v2, int v3) {
    }

    public void setBoxStrokeColor(int v) {
    }

    public void setCounterEnabled(boolean z) {
    }

    public void setCounterMaxLength(int v) {
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList0) {
    }

    private void setEditText(EditText editText0) {

        class com.google.android.material.textfield.TextInputLayout.1 implements TextWatcher {
            com.google.android.material.textfield.TextInputLayout.1(TextInputLayout textInputLayout0) {
            }

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }
        }

    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
        TextInputLayout.recursiveSetEnabled(this, z);
        super.setEnabled(z);
    }

    public void setError(CharSequence charSequence0) {
    }

    public void setErrorEnabled(boolean z) {
    }

    public void setErrorTextAppearance(int v) {
    }

    public void setErrorTextColor(ColorStateList colorStateList0) {
        this.indicatorViewController.setErrorViewTextColor(colorStateList0);
    }

    public void setHelperText(CharSequence charSequence0) {
    }

    public void setHelperTextColor(ColorStateList colorStateList0) {
    }

    public void setHelperTextEnabled(boolean z) {
        this.indicatorViewController.setHelperTextEnabled(z);
    }

    public void setHelperTextTextAppearance(int v) {
    }

    public void setHint(CharSequence charSequence0) {
    }

    public void setHintAnimationEnabled(boolean z) {
    }

    public void setHintEnabled(boolean z) {
    }

    private void setHintInternal(CharSequence charSequence0) {
    }

    public void setHintTextAppearance(int v) {
    }

    public void setPasswordVisibilityToggleContentDescription(int v) {
    }

    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence0) {
    }

    public void setPasswordVisibilityToggleDrawable(int v) {
        this.setPasswordVisibilityToggleDrawable((v == 0 ? null : AppCompatResources.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), v)));
    }

    public void setPasswordVisibilityToggleDrawable(Drawable drawable0) {
    }

    public void setPasswordVisibilityToggleEnabled(boolean z) {
    }

    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList0) {
    }

    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    void setTextAppearanceCompatWithErrorFallback(TextView textView0, int v) {
    }

    public void setTextInputAccessibilityDelegate(AccessibilityDelegate textInputLayout$AccessibilityDelegate0) {
    }

    public void setTypeface(Typeface typeface0) {
        if(typeface0 != this.typeface) {
            this.typeface = typeface0;
            this.collapsingTextHelper.setTypefaces(typeface0);
            this.indicatorViewController.setTypefaces(typeface0);
            TextView textView0 = this.counterView;
            if(textView0 != null) {
                textView0.setTypeface(typeface0);
            }
        }
    }

    private boolean shouldShowPasswordIcon() {
    }

    void updateCounter(int v) {
    }

    void updateEditTextBackground() {
    }

    private void updateEditTextBackgroundBounds() {
    }

    private void updateInputLayoutMargins() {
    }

    private void updateLabelState(boolean z, boolean z1) {
    }

    void updateLabelState(boolean z) {
    }

    private void updatePasswordToggleView() {

        class com.google.android.material.textfield.TextInputLayout.2 implements View.OnClickListener {
            com.google.android.material.textfield.TextInputLayout.2(TextInputLayout textInputLayout0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
                TextInputLayout.this.passwordVisibilityToggleRequested(false);
            }
        }

    }

    private void updateTextInputBoxBounds() {
    }

    void updateTextInputBoxState() {
    }
}

