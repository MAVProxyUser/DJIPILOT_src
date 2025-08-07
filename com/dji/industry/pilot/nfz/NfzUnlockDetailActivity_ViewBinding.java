package com.dji.industry.pilot.nfz;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class NfzUnlockDetailActivity_ViewBinding implements Unbinder {
    private NfzUnlockDetailActivity gah;
    private View gai;

    public NfzUnlockDetailActivity_ViewBinding(NfzUnlockDetailActivity nfzUnlockDetailActivity0) {
    }

    public NfzUnlockDetailActivity_ViewBinding(NfzUnlockDetailActivity nfzUnlockDetailActivity0, View view0) {

        class com.dji.industry.pilot.nfz.NfzUnlockDetailActivity_ViewBinding.1 extends DebouncingOnClickListener {
            final NfzUnlockDetailActivity gaj;
            final NfzUnlockDetailActivity_ViewBinding gak;

            com.dji.industry.pilot.nfz.NfzUnlockDetailActivity_ViewBinding.1(NfzUnlockDetailActivity nfzUnlockDetailActivity0) {
                NfzUnlockDetailActivity_ViewBinding.this = nfzUnlockDetailActivity_ViewBinding0;
                this.gaj = nfzUnlockDetailActivity0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.gaj.onClick(view0);
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

