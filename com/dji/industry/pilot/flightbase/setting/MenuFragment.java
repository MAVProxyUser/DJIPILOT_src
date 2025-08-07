package com.dji.industry.pilot.flightbase.setting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.dji.industry.pandora.utils.PreferencesUtil;
import com.dji.industry.pilot.common.AppFragment;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.utils.Loader.LoaderListener;
import com.dji.industry.pilot.utils.Loader;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;

public abstract class MenuFragment extends AppFragment {
    private Loader dKT;

    @Override  // com.dji.industry.pilot.common.AppFragment
    public boolean Kkkkkkkkkkk() {
    }

    protected void Kkkkkkkkkkkkkkk(String s, int v) {

        class com.dji.industry.pilot.flightbase.setting.MenuFragment.4 implements SingleOnSubscribe {
            final MenuFragment dKU;
            final String val$tag;
            final int val$value;

            com.dji.industry.pilot.flightbase.setting.MenuFragment.4(MenuFragment menuFragment0, String s, int v) {
            }

            @Override  // io.reactivex.SingleOnSubscribe
            public void subscribe(SingleEmitter singleEmitter0) throws Exception {
            }
        }

    }

    protected void Kkkkkkkkkkkkkkkk(String s, int v) {
        Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SingleOnSubscribe(s, v) {
            final MenuFragment dKU;
            final int val$position;
            final String val$tag;

            @Override  // io.reactivex.SingleOnSubscribe
            public void subscribe(SingleEmitter singleEmitter0) throws Exception {
                PreferencesUtil.putInt(this.val$tag, this.val$position);
                new SimpleEvent(this.val$tag, ((int)this.val$position)).send();
            }
        }).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL()).subscribe();
    }

    protected void Wwwwwwwwwwwwwww(String s, boolean z) {

        class com.dji.industry.pilot.flightbase.setting.MenuFragment.2 implements SingleOnSubscribe {
            final MenuFragment dKU;
            final boolean dKV;
            final String val$tag;

            com.dji.industry.pilot.flightbase.setting.MenuFragment.2(MenuFragment menuFragment0, String s, boolean z) {
            }

            @Override  // io.reactivex.SingleOnSubscribe
            public void subscribe(SingleEmitter singleEmitter0) throws Exception {
            }
        }

    }

    protected static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0) {
    }

    protected static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, MenuFragment menuFragment0) {
    }

    protected static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManager fragmentManager0, MenuFragment menuFragment0, boolean z) {
    }

    protected abstract String azL();

    protected void azM() {
    }

    protected void azN() {
    }

    protected void azO() {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        View view0 = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.dKT = Loader.bOf();
        this.dKT.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LoaderListener() {
            final MenuFragment dKU;

            {
                MenuFragment.this = menuFragment0;
                super();
            }

            @Override  // com.dji.industry.pilot.utils.Loader$LoaderListener
            public void azP() {
            }

            @Override  // com.dji.industry.pilot.utils.Loader$LoaderListener
            public void azQ() {
            }

            @Override  // com.dji.industry.pilot.utils.Loader$LoaderListener
            public void azR() {
            }
        }).start();
        return view0;
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onDestroyView() {
    }
}

