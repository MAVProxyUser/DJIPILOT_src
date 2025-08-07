package com.dji.industry.pilot.homepage.upgrade;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface.OnKeyListener;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.dji.industry.pilot.domain.model.AppUpgrade;

public class UpgradeDialog extends AlertDialog {
    private AppUpgrade eMf;
    private static final String eMg;
    View mBottomDivider;
    Button mCancelButton;
    TextView mLogTv;
    TextView mTitleTv;

    public UpgradeDialog(Context context0, AppUpgrade appUpgrade0) {
        super(context0);
        this.eMf = appUpgrade0;
    }

    public void onClick(View view0) {
    }

    @Override  // android.app.AlertDialog
    protected void onCreate(Bundle bundle0) {

        class com.dji.industry.pilot.homepage.upgrade.UpgradeDialog.1 implements DialogInterface.OnKeyListener {
            final UpgradeDialog eMh;

            com.dji.industry.pilot.homepage.upgrade.UpgradeDialog.1() {
                UpgradeDialog.this = upgradeDialog0;
                super();
            }

            @Override  // android.content.DialogInterface$OnKeyListener
            public boolean onKey(DialogInterface dialogInterface0, int v, KeyEvent keyEvent0) {
                return v == 84;
            }
        }

    }
}

