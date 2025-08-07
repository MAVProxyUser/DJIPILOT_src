package com.dji.industry.pilot.homepage.menu;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.systemui.SystemUiHelper;
import com.dji.industry.pilot.utils.Navigator;
import java.util.Locale;

public class IndustryWorryFreeActivity extends AppCompatActivity {
    private final String eIo;
    protected SystemUiHelper mSystemUiHelper;
    Toolbar mToolbar;

    public static Intent QQOOOO(Context context0) {
    }

    public void lambda$onCreate$0$IndustryWorryFreeActivity(int v) {
        if((v & 4) == 0) {
            this.mSystemUiHelper.hide();
        }
    }

    @OnClick({0x7F0A05FB, 0x7F0A05F9})  // id:industry_worry_free_inquire
    public void onClick(View view0) {
        String s = Locale.getDefault().getLanguage();
        switch(view0.getId()) {
            case 0x7F0A05F9: {  // id:industry_worry_free_activation
                Navigator.Wwwwwwwwwwwwwwwwww(this, "", "https://service.dji.com/enterprise/guide?lang=" + s);
                return;
            }
            case 0x7F0A05FB: {  // id:industry_worry_free_inquire
                Navigator.Wwwwwwwwwwwwwwwwww(this, "", "https://service.dji.com/djicare/coverage?lang=" + s);
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // androidx.appcompat.app.AppCompatActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(0x7F0D016A);  // layout:industry_worry_free_layout
        ButterKnife.bind(this);
        this.setSupportActionBar(this.mToolbar);
        if(this.getSupportActionBar() != null) {
            this.getSupportActionBar().setHomeButtonEnabled(true);
            this.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            this.getSupportActionBar().setTitle(null);
        }
        this.mSystemUiHelper = new SystemUiHelper(this, 3, 2);
        this.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new -..Lambda.IndustryWorryFreeActivity.ehkTPvSjhmaXANSpj5n0XWPR9YE(this));
    }

    @Override  // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onResume() {
    }
}

