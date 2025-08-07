package com.dji.industry.pilot.gdpr.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import butterknife.Unbinder;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import io.reactivex.disposables.CompositeDisposable;

public abstract class PrivacyBaseFragment extends Fragment {
    private View ceR;
    private Unbinder dxm;
    private CompositeDisposable mCompositeDisposable;

    public AppActivity UI() {
        return (AppActivity)this.getActivity();
    }

    protected static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, MenuFragment menuFragment0) {
    }

    protected static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, MenuFragment menuFragment0, boolean z) {
    }

    protected abstract int aRe();

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroyView() {
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
        Unbinder unbinder0 = this.dxm;
        if(unbinder0 != null) {
            unbinder0.unbind();
        }
        this.ceR = null;
        super.onDestroyView();
    }
}

