package com.dji.active.ui;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import android.widget.ListView;
import android.widget.PopupWindow.OnDismissListener;
import android.widget.PopupWindow;
import android.widget.Switch;
import com.dji.active.ActivateWiFiManager;
import java.util.ArrayList;
import java.util.HashMap;

public class ActivateWifiListView {
    class WifiItemClick implements AdapterView.OnItemClickListener {
        final ActivateWifiListView bMP;

        WifiItemClick(ActivateWifiListView activateWifiListView0) {
        }

        @Override  // android.widget.AdapterView$OnItemClickListener
        public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        }
    }

    private ListView bME;
    private View bMF;
    private ActivateWiFiManager bMG;
    private HashMap bMH;
    private ArrayList bMI;
    private PopupWindow bMJ;
    View bMK;
    private IActivateAccountView bML;
    Switch bMM;
    View bMN;
    private boolean bMO;
    private Context mContext;

    public ActivateWifiListView(Context context0, View view0, IActivateAccountView iActivateAccountView0) {
    }

    private void IX() {

        class com.dji.active.ui.ActivateWifiListView.1 implements View.OnTouchListener {
            final ActivateWifiListView bMP;

            com.dji.active.ui.ActivateWifiListView.1(ActivateWifiListView activateWifiListView0) {
            }

            @Override  // android.view.View$OnTouchListener
            public boolean onTouch(View view0, MotionEvent motionEvent0) {
            }
        }


        class com.dji.active.ui.ActivateWifiListView.2 implements CompoundButton.OnCheckedChangeListener {
            final ActivateWifiListView bMP;

            com.dji.active.ui.ActivateWifiListView.2(ActivateWifiListView activateWifiListView0) {
            }

            @Override  // android.widget.CompoundButton$OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
            }
        }

    }

    public int IY() {
        return this.bMI.size();
    }

    static IActivateAccountView Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateWifiListView activateWifiListView0) {
    }

    static HashMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateWifiListView activateWifiListView0) {
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateWifiListView activateWifiListView0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateWifiListView activateWifiListView0) {
    }

    static ActivateWiFiManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateWifiListView activateWifiListView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateWifiListView activateWifiListView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateWifiListView activateWifiListView0, boolean z) {
    }

    public void dismiss() {
    }

    public void show() {

        class com.dji.active.ui.ActivateWifiListView.3 implements PopupWindow.OnDismissListener {
            final ActivateWifiListView bMP;

            com.dji.active.ui.ActivateWifiListView.3(ActivateWifiListView activateWifiListView0) {
            }

            @Override  // android.widget.PopupWindow$OnDismissListener
            public void onDismiss() {
            }
        }

    }
}

