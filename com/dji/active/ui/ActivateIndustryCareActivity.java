package com.dji.active.ui;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.dji.active.R.color;
import com.dji.active.R.drawable;
import com.dji.active.R.id;
import com.dji.active.R.layout;
import com.dji.active.controller.DJIIndustryCareManager;
import com.github.lzyzsd.jsbridge.BridgeHandler;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.github.lzyzsd.jsbridge.CallBackFunction;

public class ActivateIndustryCareActivity extends AppCompatActivity {
    private static final String TAG;
    private static final String bKG;
    private BridgeWebView bKH;
    private ActivateCommonDialog bKI;
    private boolean bKJ;
    private Toolbar mToolbar;

    static {
        ActivateIndustryCareActivity.TAG = ActivateIndustryCareActivity.class.getSimpleName();
        ActivateIndustryCareActivity.bKG = DJIIndustryCareManager.class.getSimpleName();
    }

    private void Hz() {

        class com.dji.active.ui.ActivateIndustryCareActivity.2 implements DialogInterface.OnClickListener {
            final ActivateIndustryCareActivity bKK;

            com.dji.active.ui.ActivateIndustryCareActivity.2() {
                ActivateIndustryCareActivity.this = activateIndustryCareActivity0;
                super();
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }


        class com.dji.active.ui.ActivateIndustryCareActivity.3 implements DialogInterface.OnClickListener {
            final ActivateIndustryCareActivity bKK;

            com.dji.active.ui.ActivateIndustryCareActivity.3(ActivateIndustryCareActivity activateIndustryCareActivity0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
                dialogInterface0.dismiss();
            }
        }

    }

    private void IM() {

        class com.dji.active.ui.ActivateIndustryCareActivity.1 implements BridgeHandler {
            final ActivateIndustryCareActivity bKK;

            com.dji.active.ui.ActivateIndustryCareActivity.1(ActivateIndustryCareActivity activateIndustryCareActivity0) {
            }

            @Override  // com.github.lzyzsd.jsbridge.BridgeHandler
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, CallBackFunction callBackFunction0) {
            }
        }

    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateIndustryCareActivity activateIndustryCareActivity0, boolean z) {
    }

    static String access$000() {
        return ActivateIndustryCareActivity.TAG;
    }

    static String access$100() {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onBackPressed() {
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(layout.activity_activate_industry_worry_free);
        this.getWindow().setFlags(0x400, 0x400);
        this.mToolbar = (Toolbar)this.findViewById(id.activate_industry_tool_bar);
        this.bKH = (BridgeWebView)this.findViewById(id.activate_industry_bridge_web_view);
        this.mToolbar.setNavigationIcon(this.getResources().getDrawable(drawable.arrow_back));
        this.mToolbar.setBackgroundColor(this.getResources().getColor(color.active_black));
        this.setSupportActionBar(this.mToolbar);
        if(this.getSupportActionBar() != null) {
            this.getSupportActionBar().setHomeButtonEnabled(true);
            this.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            this.getSupportActionBar().setTitle(null);
        }
        this.IM();
    }

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
        if(menuItem0.getItemId() == 0x102002C) {
            this.onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(menuItem0);
    }
}

