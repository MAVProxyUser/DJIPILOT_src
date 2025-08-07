package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.CompoundButtonCompat;

class AppCompatCompoundButtonHelper {
    interface DirectSetButtonDrawableInterface {
        void setButtonDrawable(Drawable arg1);
    }

    private PorterDuff.Mode mA;
    private boolean mB;
    private boolean mC;
    private boolean mD;
    private final CompoundButton my;
    private ColorStateList mz;

    AppCompatCompoundButtonHelper(CompoundButton compoundButton0) {
    }

    void Ccc() {
        Drawable drawable0 = CompoundButtonCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.my);
        if(drawable0 != null && ((this.mB) || (this.mC))) {
            Drawable drawable1 = DrawableCompat.Wwwwwwwww(drawable0).mutate();
            if(this.mB) {
                DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable1, this.mz);
            }
            if(this.mC) {
                DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable1, this.mA);
            }
            if(drawable1.isStateful()) {
                drawable1.setState(this.my.getDrawableState());
            }
            this.my.setButtonDrawable(drawable1);
        }
    }

    void Cccc() {
    }

    int Illllllllllllllllllllllll(int v) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0, int v) {
    }

    ColorStateList getSupportButtonTintList() {
    }

    PorterDuff.Mode getSupportButtonTintMode() {
    }

    void setSupportButtonTintList(ColorStateList colorStateList0) {
    }

    void setSupportButtonTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }
}

