package com.dji.industry.pandora.uikit.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageButton;

public class StateImageButton extends AppCompatImageButton {
    public interface OnStateChangedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, int arg2, int arg3);
    }

    private int[] coI;
    private int coJ;
    private OnStateChangedListener coK;

    public StateImageButton(Context context0) {
    }

    public StateImageButton(Context context0, AttributeSet attributeSet0) {
    }

    public StateImageButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void Tf() {
    }

    public int getCurrentState() {
        return this.coJ;
    }

    public OnStateChangedListener getOnStateChangedListener() {
    }

    public int[] getStates() {
    }

    private boolean iN(int v) {
    }

    @Override  // android.widget.ImageView
    public int[] onCreateDrawableState(int v) {
    }

    @Override  // android.view.View
    public boolean performClick() {
    }

    public void setCurrentState(int v) {
    }

    public void setOnStateChangedListener(OnStateChangedListener stateImageButton$OnStateChangedListener0) {
    }

    public void setStates(int[] arr_v) {
    }
}

