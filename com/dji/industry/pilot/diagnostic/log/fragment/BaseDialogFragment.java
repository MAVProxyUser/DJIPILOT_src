package com.dji.industry.pilot.diagnostic.log.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import butterknife.ButterKnife;
import butterknife.Unbinder;

public abstract class BaseDialogFragment extends DialogFragment {
    protected View ceR;
    private Unbinder mUnbinder;

    protected abstract void IN();

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0) {
    }

    protected abstract void amQ();

    public void amR() {
    }

    protected abstract int getLayoutId();

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        this.ceR = layoutInflater0.inflate(this.getLayoutId(), viewGroup0, false);
        this.mUnbinder = ButterKnife.bind(this, this.ceR);
        return this.ceR;
    }

    @Override  // androidx.fragment.app.DialogFragment
    public void onDestroyView() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onViewCreated(View view0, Bundle bundle0) {
    }
}

