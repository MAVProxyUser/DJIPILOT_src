package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

class AppCompatSeekBarHelper extends AppCompatProgressBarHelper {
    private final SeekBar ne;
    private Drawable nf;
    private ColorStateList ng;
    private PorterDuff.Mode nh;
    private boolean ni;
    private boolean nj;

    AppCompatSeekBarHelper(SeekBar seekBar0) {
    }

    private void Mmmmmmmmm() {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    @Override  // androidx.appcompat.widget.AppCompatProgressBarHelper
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0, int v) {
    }

    void drawableStateChanged() {
    }

    Drawable getTickMark() {
        return this.nf;
    }

    ColorStateList getTickMarkTintList() {
    }

    PorterDuff.Mode getTickMarkTintMode() {
    }

    void jumpDrawablesToCurrentState() {
    }

    void setTickMark(Drawable drawable0) {
    }

    void setTickMarkTintList(ColorStateList colorStateList0) {
    }

    void setTickMarkTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.nh = porterDuff$Mode0;
        this.nj = true;
        this.Mmmmmmmmm();
    }
}

