package com.dji.industry.pilot.missionflight.library.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.widget.CustomizedLayout;

public class SearchView extends CustomizedLayout {
    public interface OnStateChangeListener {
        void gl(String arg1);

        void onCancel();
    }

    private OnStateChangeListener fzP;
    EditText mSearchEdit;

    public SearchView(Context context0) {
        super(context0);
    }

    public SearchView(Context context0, AttributeSet attributeSet0) {
    }

    public SearchView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v, KeyEvent keyEvent0) {
    }

    private void akK() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CustomizedLayout
    public int getLayoutId() {
    }

    public void hide() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CustomizedLayout
    public void initialize() {
        this.mSearchEdit.setOnEditorActionListener(new -..Lambda.SearchView.IsGys2dr863fq8g_vC-yrsWJU-g(this));
    }

    public static boolean lambda$IsGys2dr863fq8g_vC-yrsWJU-g(SearchView searchView0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    void onCancel() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mSearchEdit.setOnEditorActionListener(null);
    }

    public void setOnStateChangeListener(OnStateChangeListener searchView$OnStateChangeListener0) {
    }

    public void show() {
        this.setVisibility(0);
        this.mSearchEdit.requestFocus();
        InputMethodManager inputMethodManager0 = (InputMethodManager)this.getContext().getSystemService("input_method");
        if(inputMethodManager0 != null) {
            inputMethodManager0.showSoftInput(this.mSearchEdit, 2);
        }
    }
}

