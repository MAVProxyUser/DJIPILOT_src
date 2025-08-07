package com.dji.industry.pilot.manualflight;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout.LayoutParams;
import com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPanel;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;

public class ManualActivity extends BaseFpvActivity {
    public static Intent QQOOOO(Context context0) {
        ManualActivity.eQz = System.currentTimeMillis();
        Intent intent0 = new Intent(context0, ManualActivity.class);
        intent0.addFlags(0x30000000);
        return intent0;
    }

    private void Wwwwwww(Bundle bundle0) {
    }

    private void Wwwwwwww(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    protected void Wwwwwwwwww(Bundle bundle0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPanel baseLiveVideoPanel0) {
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)baseLiveVideoPanel0.getLayoutParams();
        frameLayout$LayoutParams0.width = -1;
        frameLayout$LayoutParams0.height = -1;
        baseLiveVideoPanel0.setLayoutParams(frameLayout$LayoutParams0);
        baseLiveVideoPanel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState.Maximal);
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    protected int aXU() {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    protected boolean aXV() {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    protected void aYe() {
        if(this.eQL != null && this.eQL.getVisibility() == 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eQL);
            this.aZF();
            return;
        }
        if(this.eQI != null && this.eQI.getVisibility() == 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eQI);
        }
    }

    private void aZD() {
    }

    private void aZE() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState.Maximal);
        this.eQB.setDefaultMaximalView(this.eQL);
    }

    private void aZF() {
    }

    public static void lambda$K_jg9tdKVjBE6UHgOFEOj5r-zKY(ManualActivity manualActivity0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.BaseFpvActivity
    public void onDestroy() {
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
        if(this.eQK != null) {
            this.eQK.onDestroy();
            this.eQK = null;
        }
        super.onDestroy();
    }
}

