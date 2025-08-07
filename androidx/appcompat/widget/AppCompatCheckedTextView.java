package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode.Callback;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

public class AppCompatCheckedTextView extends CheckedTextView {
    private static final int[] io;
    private final AppCompatTextHelper mTextHelper;

    static {
    }

    public AppCompatCheckedTextView(Context context0) {
    }

    public AppCompatCheckedTextView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0x10103C8);
    }

    public AppCompatCheckedTextView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.widget.CheckedTextView
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatTextHelper appCompatTextHelper0 = this.mTextHelper;
        if(appCompatTextHelper0 != null) {
            appCompatTextHelper0.Mmmmmmm();
        }
    }

    @Override  // android.widget.TextView
    public InputConnection onCreateInputConnection(EditorInfo editorInfo0) {
    }

    @Override  // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int v) {
    }

    @Override  // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback actionMode$Callback0) {
    }

    @Override  // android.widget.TextView
    public void setTextAppearance(Context context0, int v) {
        super.setTextAppearance(context0, v);
        AppCompatTextHelper appCompatTextHelper0 = this.mTextHelper;
        if(appCompatTextHelper0 != null) {
            appCompatTextHelper0.Wwwwwwwwwwwwwwwwwwwwwww(context0, v);
        }
    }
}

