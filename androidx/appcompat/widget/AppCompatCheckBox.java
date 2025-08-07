package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckBox;
import androidx.core.widget.TintableCompoundButton;

public class AppCompatCheckBox extends CheckBox implements TintableCompoundButton {
    private final AppCompatCompoundButtonHelper mCompoundButtonHelper;
    private final AppCompatTextHelper mTextHelper;

    public AppCompatCheckBox(Context context0) {
    }

    public AppCompatCheckBox(Context context0, AttributeSet attributeSet0) {
    }

    public AppCompatCheckBox(Context context0, AttributeSet attributeSet0, int v) {
        super(TintContextWrapper.Wwwwwwwwwwwwwwwwwwwwwww(context0), attributeSet0, v);
        this.mCompoundButtonHelper = new AppCompatCompoundButtonHelper(this);
        this.mCompoundButtonHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(attributeSet0, v);
        this.mTextHelper = new AppCompatTextHelper(this);
        this.mTextHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(attributeSet0, v);
    }

    @Override  // android.widget.CompoundButton
    public int getCompoundPaddingLeft() {
        int v = super.getCompoundPaddingLeft();
        return this.mCompoundButtonHelper == null ? v : this.mCompoundButtonHelper.Illllllllllllllllllllllll(v);
    }

    @Override  // androidx.core.widget.TintableCompoundButton
    public ColorStateList getSupportButtonTintList() {
    }

    @Override  // androidx.core.widget.TintableCompoundButton
    public PorterDuff.Mode getSupportButtonTintMode() {
    }

    @Override  // android.widget.CompoundButton
    public void setButtonDrawable(int v) {
    }

    @Override  // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable0) {
    }

    @Override  // androidx.core.widget.TintableCompoundButton
    public void setSupportButtonTintList(ColorStateList colorStateList0) {
    }

    @Override  // androidx.core.widget.TintableCompoundButton
    public void setSupportButtonTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }
}

