package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RadioButton;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.widget.TintableCompoundButton;

public class AppCompatRadioButton extends RadioButton implements TintableCompoundButton {
    private final AppCompatCompoundButtonHelper mCompoundButtonHelper;
    private final AppCompatTextHelper mTextHelper;

    public AppCompatRadioButton(Context context0) {
    }

    public AppCompatRadioButton(Context context0, AttributeSet attributeSet0) {
    }

    public AppCompatRadioButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.widget.CompoundButton
    public int getCompoundPaddingLeft() {
    }

    @Override  // androidx.core.widget.TintableCompoundButton
    public ColorStateList getSupportButtonTintList() {
        return this.mCompoundButtonHelper == null ? null : this.mCompoundButtonHelper.getSupportButtonTintList();
    }

    @Override  // androidx.core.widget.TintableCompoundButton
    public PorterDuff.Mode getSupportButtonTintMode() {
    }

    @Override  // android.widget.CompoundButton
    public void setButtonDrawable(int v) {
        this.setButtonDrawable(AppCompatResources.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), v));
    }

    @Override  // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable0) {
        super.setButtonDrawable(drawable0);
        AppCompatCompoundButtonHelper appCompatCompoundButtonHelper0 = this.mCompoundButtonHelper;
        if(appCompatCompoundButtonHelper0 != null) {
            appCompatCompoundButtonHelper0.Cccc();
        }
    }

    @Override  // androidx.core.widget.TintableCompoundButton
    public void setSupportButtonTintList(ColorStateList colorStateList0) {
    }

    @Override  // androidx.core.widget.TintableCompoundButton
    public void setSupportButtonTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }
}

