package com.dji.active;

import com.dji.active.ui.MainTopViewControl;

public interface ActivateStatusListener {
    boolean FF();

    boolean FG();

    boolean FH();

    boolean FI();

    boolean FJ();

    boolean FK();

    boolean FL();

    void onPause();

    void setMainTopViewControl(MainTopViewControl arg1);
}

