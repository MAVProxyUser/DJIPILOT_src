package com.dji.industry.pandora.uikit;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import butterknife.Unbinder;

public abstract class BaseFragment extends Fragment {
    protected View ceR;
    private Unbinder mUnbinder;

    protected void Ql() {
        if(this.getChildFragmentManager().getBackStackEntryCount() > 1) {
            this.getChildFragmentManager().popBackStack();
        }
    }

    protected static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0) {
    }

    protected static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, int v, BaseFragment baseFragment0) {
    }

    protected static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, int v, BaseFragment baseFragment0) {
        if(fragmentManager0 != null && baseFragment0 != null) {
            FragmentTransaction fragmentTransaction0 = fragmentManager0.jY();
            fragmentTransaction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, baseFragment0);
            fragmentTransaction0.Kkk(baseFragment0.getClass().getSimpleName());
            fragmentTransaction0.commitAllowingStateLoss();
        }
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, BaseFragment baseFragment0) {
    }

    protected abstract int getLayoutId();

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroyView() {
    }
}

