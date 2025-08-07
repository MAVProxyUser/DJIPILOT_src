package com.dji.industry.pilot.homepage.menu.dataprotection;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;
import butterknife.ButterKnife;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.homepage.menu.dataprotection.fragments.DataProtectionFragment;
import com.dji.industry.pilot.utils.Navigator;
import dji.keysdk.DJIKey;

public class DataProtectionActivity extends AppActivity implements KeyView {
    private static String eIQ;
    private static int eIR;
    private DataProtectionFragment eIS;
    Toolbar mToolbar;
    AppCompatButton mToolbarRightButton;

    static {
    }

    public static Intent Llllll(Context context0) {
    }

    public static Intent QQOOOO(Context context0) {
    }

    public AppCompatButton aTk() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public boolean isNeedGlobalLayoutListener() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onAircraftDisconnected() {
        Navigator.Wwwwwwwwwwwwwwwwwwwwwwwwww(this, true);
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        ButterKnife.bind(this);
        this.mToolbar.setNavigationIcon(this.getResources().getDrawable(0x7F0800EB));  // drawable:arrow_back
        this.setSupportActionBar(this.mToolbar);
        if(this.getSupportActionBar() != null) {
            this.getSupportActionBar().setHomeButtonEnabled(true);
            this.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            this.getSupportActionBar().setTitle(null);
        }
        this.getIntent();
        this.eIS = new DataProtectionFragment();
        this.addFragment(0x7F0A04A6, this.eIS);  // id:fragment_content
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onDestroy() {
    }

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

