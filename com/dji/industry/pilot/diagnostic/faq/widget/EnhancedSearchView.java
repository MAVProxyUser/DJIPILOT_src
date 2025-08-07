package com.dji.industry.pilot.diagnostic.faq.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.CustomizedLayout;

public class EnhancedSearchView extends CustomizedLayout {
    public interface OnStateChangeListener {
        void gl(String arg1);

        void onCancel();

        void onClear();
    }

    private OnStateChangeListener dbs;
    ImageView mClear;
    EditText mSearchEdit;

    public EnhancedSearchView(Context context0) {
    }

    public EnhancedSearchView(Context context0, AttributeSet attributeSet0) {
    }

    public EnhancedSearchView(Context context0, AttributeSet attributeSet0, int v) {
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

        class com.dji.industry.pilot.diagnostic.faq.widget.EnhancedSearchView.1 implements TextWatcher {
            final EnhancedSearchView dbt;

            com.dji.industry.pilot.diagnostic.faq.widget.EnhancedSearchView.1(EnhancedSearchView enhancedSearchView0) {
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

    public static boolean lambda$9pGryiRHE3eLlHByf53DY-oZ794(EnhancedSearchView enhancedSearchView0, TextView textView0, int v, KeyEvent keyEvent0) {
    }

    @OnClick({0x7F0A0228})  // id:cancel_btn
    void onCancel() {
        this.hide();
        OnStateChangeListener enhancedSearchView$OnStateChangeListener0 = this.dbs;
        if(enhancedSearchView$OnStateChangeListener0 != null) {
            enhancedSearchView$OnStateChangeListener0.onCancel();
        }
    }

    @OnClick({0x7F0A0632})  // id:iv_clear_text
    void onClear() {
        this.mSearchEdit.setText("");
        this.mSearchEdit.clearFocus();
        this.akK();
        this.mClear.setVisibility(8);
        OnStateChangeListener enhancedSearchView$OnStateChangeListener0 = this.dbs;
        if(enhancedSearchView$OnStateChangeListener0 != null) {
            enhancedSearchView$OnStateChangeListener0.onClear();
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mSearchEdit.setOnEditorActionListener(null);
    }

    public void setOnStateChangeListener(OnStateChangeListener enhancedSearchView$OnStateChangeListener0) {
    }

    public void show() {
    }
}

