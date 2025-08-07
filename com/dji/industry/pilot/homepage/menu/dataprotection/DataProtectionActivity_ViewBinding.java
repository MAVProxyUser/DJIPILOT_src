package com.dji.industry.pilot.homepage.menu.dataprotection;

import android.view.View;
import butterknife.Unbinder;

public class DataProtectionActivity_ViewBinding implements Unbinder {
    private DataProtectionActivity eIT;

    public DataProtectionActivity_ViewBinding(DataProtectionActivity dataProtectionActivity0) {
    }

    public DataProtectionActivity_ViewBinding(DataProtectionActivity dataProtectionActivity0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        DataProtectionActivity dataProtectionActivity0 = this.eIT;
        if(dataProtectionActivity0 != null) {
            this.eIT = null;
            dataProtectionActivity0.mToolbar = null;
            dataProtectionActivity0.mToolbarRightButton = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

