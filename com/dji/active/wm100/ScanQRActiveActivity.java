package com.dji.active.wm100;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.dji.active.ActivateStatusListener;
import com.dji.active.R.layout;
import com.dji.active.ui.ActivateDataManager;
import com.dji.active.ui.ActivateScanQRStatementView;
import com.dji.active.ui.ActivateTermsOfUseView;
import com.dji.active.ui.MainTopViewControl;
import com.dji.active.wm100.controller.WM100SnManager;
import java.util.ArrayList;

public class ScanQRActiveActivity extends Activity implements IScanQRViewContainer {
    public class MainPagerAdapter extends PagerAdapter {
        final ScanQRActiveActivity bPg;

        public MainPagerAdapter(ScanQRActiveActivity scanQRActiveActivity0) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
            return view0 == object0;
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object object0) {
        }
    }

    private ActivateViewPager bHQ;
    WM100SnManager bPd;
    private ArrayList bPe;
    MainTopViewControl bPf;

    private void Ju() {
        ActivateTermsOfUseView activateTermsOfUseView0 = (ActivateTermsOfUseView)LayoutInflater.from(this).inflate(layout.activate_terms_layout, null);
        activateTermsOfUseView0.setMainTopViewControl(this.bPf);
        this.bPe.add(activateTermsOfUseView0);
        if(ActivateDataManager.getInstance().IC()) {
            FlightSafeWebView flightSafeWebView0 = (FlightSafeWebView)LayoutInflater.from(this).inflate(layout.activate_flight_safe, null);
            flightSafeWebView0.setMainTopViewControl(this.bPf);
            this.bPe.add(flightSafeWebView0);
        }
        ActivateScanQRStatementView activateScanQRStatementView0 = new ActivateScanQRStatementView(this, null);
        activateScanQRStatementView0.setMainTopViewControl(this.bPf);
        this.bPe.add(activateScanQRStatementView0);
        Wm100ActivateAccountView wm100ActivateAccountView0 = new Wm100ActivateAccountView(this, null);
        wm100ActivateAccountView0.setMainTopViewControl(this.bPf);
        this.bPe.add(wm100ActivateAccountView0);
        ScanQRFinishView scanQRFinishView0 = new ScanQRFinishView(this, null);
        scanQRFinishView0.setMainTopViewControl(this.bPf);
        this.bPe.add(scanQRFinishView0);
    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScanQRActiveActivity scanQRActiveActivity0) {
    }

    @Override  // com.dji.active.wm100.IScanQRViewContainer
    public void next() {
        int v = this.bPe.size();
        int v1 = this.bHQ.getCurrentItem();
        if(v1 < v - 1) {
            this.bHQ.setCurrentItem(v1 + 1);
        }
        else {
            this.finish();
        }
        View view0 = (View)this.bPe.get(this.bHQ.getCurrentItem());
        try {
            ((ActivateStatusListener)view0).FI();
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
    }

    @Override  // android.app.Activity
    public void onBackPressed() {
    }

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    protected void onDestroy() {
    }

    @Override  // android.app.Activity
    protected void onResume() {
    }

    class com.dji.active.wm100.ScanQRActiveActivity.1 implements MainTopViewControl {
        final ScanQRActiveActivity bPg;

        com.dji.active.wm100.ScanQRActiveActivity.1(ScanQRActiveActivity scanQRActiveActivity0) {
        }

        @Override  // com.dji.active.ui.MainTopViewControl
        public void Ht() {
        }

        @Override  // com.dji.active.ui.MainTopViewControl
        public void Hy() {
        }

        @Override  // com.dji.active.ui.MainTopViewControl
        public void am(String s) {
        }

        @Override  // com.dji.active.ui.MainTopViewControl
        public void fail() {
        }

        @Override  // com.dji.active.ui.MainTopViewControl
        public void fail(String s) {
        }

        @Override  // com.dji.active.ui.MainTopViewControl
        public void showDialog(String s) {
        }

        @Override  // com.dji.active.ui.MainTopViewControl
        public void updateView(boolean z) {
        }
    }

}

