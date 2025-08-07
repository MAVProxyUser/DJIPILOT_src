package com.dji.industry.pilot.nfz;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class NfzOtherLicenseActivity_ViewBinding implements Unbinder {
    private NfzOtherLicenseActivity fZP;

    public NfzOtherLicenseActivity_ViewBinding(NfzOtherLicenseActivity nfzOtherLicenseActivity0) {
        this(nfzOtherLicenseActivity0, nfzOtherLicenseActivity0.getWindow().getDecorView());
    }

    public NfzOtherLicenseActivity_ViewBinding(NfzOtherLicenseActivity nfzOtherLicenseActivity0, View view0) {
        this.fZP = nfzOtherLicenseActivity0;
        nfzOtherLicenseActivity0.mToolbar = (Toolbar)Utils.findRequiredViewAsType(view0, 0x7F0A0F91, "field \'mToolbar\'", Toolbar.class);  // id:toolbar
        nfzOtherLicenseActivity0.mRecyclerView = (RecyclerView)Utils.findRequiredViewAsType(view0, 0x7F0A0B59, "field \'mRecyclerView\'", RecyclerView.class);  // id:recycler_view
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        NfzOtherLicenseActivity nfzOtherLicenseActivity0 = this.fZP;
        if(nfzOtherLicenseActivity0 != null) {
            this.fZP = null;
            nfzOtherLicenseActivity0.mToolbar = null;
            nfzOtherLicenseActivity0.mRecyclerView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

