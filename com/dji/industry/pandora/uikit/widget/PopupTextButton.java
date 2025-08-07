package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

public class PopupTextButton extends BasePopupButton {
    public PopupTextButton(Context context0) {
    }

    public PopupTextButton(Context context0, AttributeSet attributeSet0) {
    }

    public PopupTextButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.BasePopupButton
    protected View getButton() {
    }

    protected TextView getButton() {
        return new TextView(this.getContext());
    }
}

