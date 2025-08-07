package com.dji.active.util;

import android.app.AlertDialog.Builder;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.dji.active.R.color;
import com.dji.active.R.drawable;
import com.dji.active.R.id;
import com.dji.active.R.layout;

public class WebViewActivity extends AppCompatActivity {
    public static final String EXTRA_TITLE;
    String bLi;
    public static final String bOK;
    FrameLayout mContainer;
    String mTitle;
    TextView mTitleTv;
    Toolbar mToolbar;

    public WebViewActivity() {
        this.bLi = "";
        this.mTitle = "";
    }

    protected void Jr() {

        class com.dji.active.util.WebViewActivity.1 implements OnSetActivityTitleListener {
            final WebViewActivity bOL;

            com.dji.active.util.WebViewActivity.1(WebViewActivity webViewActivity0) {
            }

            @Override  // com.dji.active.util.WebViewFragment$OnSetActivityTitleListener
            public void setActivityTitle(String s) {
            }
        }

    }

    private boolean Js() {
        if(!URLUtil.isNetworkUrl(this.bLi)) {
            return false;
        }
        new AlertDialog.Builder(this).setMessage("当前处于本地数据模式，无法访问网络").setPositiveButton("确认", new DialogInterface.OnClickListener() {
            final WebViewActivity bOL;

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }).setCancelable(false).create().show();
        return true;
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
    }

    @Override  // android.app.Activity
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(layout.web_view_activity_container);
        this.getWindow().setFlags(0x400, 0x400);
        this.mTitleTv = (TextView)this.findViewById(id.activate_web_view_toolbar_title);
        this.mToolbar = (Toolbar)this.findViewById(id.activate_web_view_toolbar);
        this.mContainer = (FrameLayout)this.findViewById(id.activate_web_view_container);
        Intent intent0 = this.getIntent();
        this.bLi = intent0.getStringExtra("extra_url");
        this.mTitle = intent0.getStringExtra("extra_title");
        this.mTitleTv.setText(this.mTitle);
        this.mToolbar.setNavigationIcon(this.getResources().getDrawable(drawable.arrow_back));
        this.mToolbar.setBackgroundColor(this.getResources().getColor(color.active_black));
        this.setSupportActionBar(this.mToolbar);
        if(this.getSupportActionBar() != null) {
            this.getSupportActionBar().setHomeButtonEnabled(true);
            this.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            this.getSupportActionBar().setTitle(null);
        }
        this.Jr();
    }

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onResume() {
    }
}

