package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.R.id;
import com.google.android.material.animation.AnimationUtils;
import java.util.List;

final class IndicatorViewController {
    private static final int CAPTION_OPACITY_FADE_ANIMATION_DURATION;
    private static final int CAPTION_STATE_ERROR;
    private static final int CAPTION_STATE_HELPER_TEXT;
    private static final int CAPTION_STATE_NONE;
    private static final int CAPTION_TRANSLATE_Y_ANIMATION_DURATION;
    static final int COUNTER_INDEX;
    static final int ERROR_INDEX;
    static final int HELPER_INDEX;
    private Animator captionAnimator;
    private FrameLayout captionArea;
    private int captionDisplayed;
    private int captionToShow;
    private final float captionTranslationYPx;
    private int captionViewsAdded;
    private final Context context;
    private boolean errorEnabled;
    private CharSequence errorText;
    private int errorTextAppearance;
    private TextView errorView;
    private CharSequence helperText;
    private boolean helperTextEnabled;
    private int helperTextTextAppearance;
    private TextView helperTextView;
    private LinearLayout indicatorArea;
    private int indicatorsAdded;
    private final TextInputLayout textInputView;
    private Typeface typeface;

    public IndicatorViewController(TextInputLayout textInputLayout0) {
    }

    static int access$002(IndicatorViewController indicatorViewController0, int v) {
    }

    static Animator access$102(IndicatorViewController indicatorViewController0, Animator animator0) {
    }

    static TextView access$200(IndicatorViewController indicatorViewController0) {
    }

    void addIndicator(TextView textView0, int v) {
    }

    void adjustIndicatorPadding() {
    }

    private boolean canAdjustIndicatorPadding() {
    }

    void cancelCaptionAnimator() {
    }

    private void createCaptionAnimators(List list0, boolean z, TextView textView0, int v, int v1, int v2) {
        if(textView0 != null && (z) && (v == v2 || v == v1)) {
            list0.add(this.createCaptionOpacityAnimator(textView0, v2 == v));
            if(v2 == v) {
                list0.add(this.createCaptionTranslationYAnimator(textView0));
            }
        }
    }

    private ObjectAnimator createCaptionOpacityAnimator(TextView textView0, boolean z) {
        ObjectAnimator objectAnimator0 = ObjectAnimator.ofFloat(textView0, View.ALPHA, new float[]{(z ? 1.0f : 0.0f)});
        objectAnimator0.setDuration(0xA7L);
        objectAnimator0.setInterpolator(AnimationUtils.LINEAR_INTERPOLATOR);
        return objectAnimator0;
    }

    private ObjectAnimator createCaptionTranslationYAnimator(TextView textView0) {
    }

    boolean errorIsDisplayed() {
        return this.isCaptionStateError(this.captionDisplayed);
    }

    boolean errorShouldBeShown() {
    }

    private TextView getCaptionViewFromDisplayState(int v) {
    }

    CharSequence getErrorText() {
    }

    int getErrorViewCurrentTextColor() {
    }

    ColorStateList getErrorViewTextColors() {
    }

    CharSequence getHelperText() {
    }

    ColorStateList getHelperTextViewColors() {
    }

    int getHelperTextViewCurrentTextColor() {
    }

    boolean helperTextIsDisplayed() {
    }

    boolean helperTextShouldBeShown() {
    }

    void hideError() {
    }

    void hideHelperText() {
    }

    private boolean isCaptionStateError(int v) {
    }

    private boolean isCaptionStateHelperText(int v) {
        return v == 2 && this.helperTextView != null && !TextUtils.isEmpty(this.helperText);
    }

    boolean isCaptionView(int v) {
    }

    boolean isErrorEnabled() {
    }

    boolean isHelperTextEnabled() {
    }

    void removeIndicator(TextView textView0, int v) {
    }

    private void setCaptionViewVisibilities(int v, int v1) {
    }

    void setErrorEnabled(boolean z) {
    }

    void setErrorTextAppearance(int v) {
        this.errorTextAppearance = v;
        TextView textView0 = this.errorView;
        if(textView0 != null) {
            this.textInputView.setTextAppearanceCompatWithErrorFallback(textView0, v);
        }
    }

    void setErrorViewTextColor(ColorStateList colorStateList0) {
        TextView textView0 = this.errorView;
        if(textView0 != null) {
            textView0.setTextColor(colorStateList0);
        }
    }

    void setHelperTextAppearance(int v) {
        this.helperTextTextAppearance = v;
        TextView textView0 = this.helperTextView;
        if(textView0 != null) {
            TextViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(textView0, v);
        }
    }

    void setHelperTextEnabled(boolean z) {
        if(this.helperTextEnabled == z) {
            return;
        }
        this.cancelCaptionAnimator();
        if(z) {
            this.helperTextView = new AppCompatTextView(this.context);
            this.helperTextView.setId(id.textinput_helper_text);
            Typeface typeface0 = this.typeface;
            if(typeface0 != null) {
                this.helperTextView.setTypeface(typeface0);
            }
            this.helperTextView.setVisibility(4);
            ViewCompat.Wwwwwwwwwwwwwwwwwwwww(this.helperTextView, 1);
            this.setHelperTextAppearance(this.helperTextTextAppearance);
            this.addIndicator(this.helperTextView, 1);
        }
        else {
            this.hideHelperText();
            this.removeIndicator(this.helperTextView, 1);
            this.helperTextView = null;
            this.textInputView.updateEditTextBackground();
            this.textInputView.updateTextInputBoxState();
        }
        this.helperTextEnabled = z;
    }

    void setHelperTextViewTextColor(ColorStateList colorStateList0) {
    }

    private void setTextViewTypeface(TextView textView0, Typeface typeface0) {
    }

    void setTypefaces(Typeface typeface0) {
        if(typeface0 != this.typeface) {
            this.typeface = typeface0;
            this.setTextViewTypeface(this.errorView, typeface0);
            this.setTextViewTypeface(this.helperTextView, typeface0);
        }
    }

    private void setViewGroupGoneIfEmpty(ViewGroup viewGroup0, int v) {
    }

    private boolean shouldAnimateCaptionView(TextView textView0, CharSequence charSequence0) {
    }

    void showError(CharSequence charSequence0) {
    }

    void showHelper(CharSequence charSequence0) {
    }

    private void updateCaptionViewsVisibility(int v, int v1, boolean z) {

        class com.google.android.material.textfield.IndicatorViewController.1 extends AnimatorListenerAdapter {
            final int val$captionToHide;
            final int val$captionToShow;
            final TextView val$captionViewToHide;
            final TextView val$captionViewToShow;

            com.google.android.material.textfield.IndicatorViewController.1(IndicatorViewController indicatorViewController0, int v, TextView textView0, int v1, TextView textView1) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
                TextView textView0 = this.val$captionViewToShow;
                if(textView0 != null) {
                    textView0.setVisibility(0);
                }
            }
        }

    }
}

