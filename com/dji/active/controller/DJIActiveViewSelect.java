package com.dji.active.controller;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import com.dji.active.ui.ActivateStatementView;
import com.dji.active.ui.MainTopViewControl;
import com.dji.active.wm100.ActivateViewPager;
import java.util.ArrayList;

public class DJIActiveViewSelect implements View.OnClickListener, MainTopViewControl {
    class MainPagerAdapter extends PagerAdapter {
        final DJIActiveViewSelect bHU;

        private MainPagerAdapter(DJIActiveViewSelect dJIActiveViewSelect0) {
        }

        MainPagerAdapter(DJIActiveViewSelect dJIActiveViewSelect0, com.dji.active.controller.DJIActiveViewSelect.1 dJIActiveViewSelect$10) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
            Object object0 = (View)DJIActiveViewSelect.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bHU).get(v);
            viewGroup0.addView(((View)object0));
            return object0;
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v, Object object0) {
            viewGroup0.removeView(((View)DJIActiveViewSelect.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bHU).get(v)));
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Object object0) {
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return DJIActiveViewSelect.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bHU).size();
        }

        @Override  // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object object0) {
        }
    }

    private ImageView bHM;
    private TextView bHN;
    private ArrayList bHO;
    private ProgressDialog bHP;
    private ActivateViewPager bHQ;
    private MainPagerAdapter bHR;
    private ViewGroup bHS;
    private View bHT;
    private Context mContext;

    public DJIActiveViewSelect(Context context0, ViewGroup viewGroup0) {
    }

    @Override  // com.dji.active.ui.MainTopViewControl
    public void Ht() {
    }

    private void Hu() {
    }

    private void Hv() {
    }

    private void Hw() {
    }

    private void Hx() {
    }

    @Override  // com.dji.active.ui.MainTopViewControl
    public void Hy() {
    }

    private void Hz() {
    }

    private void Wwwwwwwwwwwww(ViewGroup viewGroup0) {

        class com.dji.active.controller.DJIActiveViewSelect.3 implements Runnable {
            final DJIActiveViewSelect bHU;

            com.dji.active.controller.DJIActiveViewSelect.3(DJIActiveViewSelect dJIActiveViewSelect0) {
            }

            @Override
            public void run() {
                DJIActiveViewSelect.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bHU).setCurrentItem(0);
            }
        }

    }

    static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveViewSelect dJIActiveViewSelect0) {
    }

    static ActivateViewPager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveViewSelect dJIActiveViewSelect0) {
    }

    @Override  // com.dji.active.ui.MainTopViewControl
    public void am(String s) {
    }

    @Override  // com.dji.active.ui.MainTopViewControl
    public void fail() {
        this.Hw();
    }

    @Override  // com.dji.active.ui.MainTopViewControl
    public void fail(String s) {

        class com.dji.active.controller.DJIActiveViewSelect.2 implements DialogInterface.OnClickListener {
            final DJIActiveViewSelect bHU;

            com.dji.active.controller.DJIActiveViewSelect.2(DJIActiveViewSelect dJIActiveViewSelect0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    private void initListener() {
    }

    private void j(boolean z) {
        this.bHO.add(new ActivateStatementView(this.mContext, null));
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    public void onDestroy() {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    @Override  // com.dji.active.ui.MainTopViewControl
    public void showDialog(String s) {

        class com.dji.active.controller.DJIActiveViewSelect.1 implements DialogInterface.OnClickListener {
            final DJIActiveViewSelect bHU;

            com.dji.active.controller.DJIActiveViewSelect.1(DJIActiveViewSelect dJIActiveViewSelect0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    @Override  // com.dji.active.ui.MainTopViewControl
    public void updateView(boolean z) {
    }
}

