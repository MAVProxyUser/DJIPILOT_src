package com.dji.industry.pilot.diagnostic.log.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.dji.industry.pilot.common.AppFragment;
import com.dji.industry.pilot.diagnostic.log.callback.StateChangeListener;

public abstract class LogBaseFragment extends AppFragment {
    private StateChangeListener dgX;

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StateChangeListener stateChangeListener0) {
    }

    abstract void amQ();

    public boolean amo() {
        return this.dgX == null ? false : this.dgX.amo();
    }

    public void bV(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        View view0 = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.amQ();
        return view0;
    }
}

