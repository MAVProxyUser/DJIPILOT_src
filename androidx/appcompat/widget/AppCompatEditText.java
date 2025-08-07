package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.ActionMode.Callback;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.core.view.TintableBackgroundView;

public class AppCompatEditText extends EditText implements TintableBackgroundView {
    private final AppCompatBackgroundHelper mBackgroundTintHelper;
    private final AppCompatTextHelper mTextHelper;

    public AppCompatEditText(Context context0) {
    }

    public AppCompatEditText(Context context0, AttributeSet attributeSet0) {
    }

    public AppCompatEditText(Context context0, AttributeSet attributeSet0, int v) {
        super(TintContextWrapper.Wwwwwwwwwwwwwwwwwwwwwww(context0), attributeSet0, v);
        this.mBackgroundTintHelper = new AppCompatBackgroundHelper(this);
        this.mBackgroundTintHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(attributeSet0, v);
        this.mTextHelper = new AppCompatTextHelper(this);
        this.mTextHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(attributeSet0, v);
        this.mTextHelper.Mmmmmmm();
    }

    @Override  // android.widget.TextView
    protected void drawableStateChanged() {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return this.mBackgroundTintHelper == null ? null : this.mBackgroundTintHelper.getSupportBackgroundTintMode();
    }

    @Override  // android.widget.EditText
    public Editable getText() {
    }

    @Override  // android.widget.EditText
    public CharSequence getText() {
    }

    @Override  // android.widget.TextView
    public InputConnection onCreateInputConnection(EditorInfo editorInfo0) {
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
}

