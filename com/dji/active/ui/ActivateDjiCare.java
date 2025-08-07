package com.dji.active.ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.dji.active.R.id;
import com.dji.active.model.DJICareModel;

public class ActivateDjiCare extends Activity implements View.OnClickListener {
    public static final String bKr;
    private DJICareModel bKs;
    private String mSn;

    private void eL(int v) {
    }

    private void initView() {
        TextView textView0 = (TextView)this.findViewById(id.active_skip);
        ((Button)this.findViewById(id.active_dji_care_btn)).setOnClickListener(this);
        textView0.setOnClickListener(this);
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
    }
}

