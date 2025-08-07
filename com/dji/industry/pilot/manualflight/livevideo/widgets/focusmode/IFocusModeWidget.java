package com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode;

import android.view.View;

public interface IFocusModeWidget {
    public interface OnFocusModeChangeListener {
        void onFocusMode(int arg1, boolean arg2);
    }

    void bir();

    void bis();

    boolean bit();

    View getView();

    void setChecked(boolean arg1);

    void setClickAble(boolean arg1);

    void setOnFocusModeChangeListener(OnFocusModeChangeListener arg1);

    void setTopMode(boolean arg1);

    void toggle();
}

