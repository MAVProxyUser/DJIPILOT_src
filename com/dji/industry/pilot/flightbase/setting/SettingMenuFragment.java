package com.dji.industry.pilot.flightbase.setting;

import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue.IdleHandler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager.BackStackEntry;
import androidx.fragment.app.FragmentManager.OnBackStackChangedListener;
import androidx.fragment.app.FragmentManager;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.dji.industry.pilot.flightbase.setting.onboard.IOOnboardManager;
import com.hwangjr.rxbus.RxBus;
import dji.internal.logics.CommonUtil;

public class SettingMenuFragment extends Fragment implements OnBackStackChangedListener {
    private FragmentManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private View ceR;
    public static final String dLi;
    private static final String dLj;
    private String dLk;
    private String dLl;
    private MessageQueue.IdleHandler dLm;
    ImageView mBackBtn;
    ImageView mCloseIv;
    View mPerceptionState;
    ImageView mProgressBar;
    TextView mTitleView;
    private Unbinder mUnbinder;

    public static SettingMenuFragment Wwwwwwwwwwwwww(String s, boolean z) {
        SettingMenuFragment settingMenuFragment0 = new SettingMenuFragment();
        Bundle bundle0 = settingMenuFragment0.getArguments();
        if(bundle0 == null) {
            bundle0 = new Bundle();
        }
        bundle0.putString("fragment_tag", s);
        bundle0.putBoolean("need_lazy_inflate", z);
        settingMenuFragment0.setArguments(bundle0);
        settingMenuFragment0.hd(s);
        return settingMenuFragment0;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SettingMenuFragment settingMenuFragment0) {
        settingMenuFragment0.azS();
    }

    private void azS() {
    }

    private void azT() {
    }

    private void azU() {
        int v = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getBackStackEntryCount();
        ImageView imageView0 = this.mBackBtn;
        int v1 = 0;
        if(imageView0 != null) {
            imageView0.setVisibility((v <= 1 ? 4 : 0));
        }
        View view0 = this.mPerceptionState;
        if(view0 != null) {
            if(!CommonUtil.isPM430Platform() || v != 1 || !TextUtils.equals(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.U(0).getName(), "Obstacle Sensing Settings")) {
                v1 = 4;
            }
            view0.setVisibility(v1);
        }
        if(v > 0) {
            BackStackEntry fragmentManager$BackStackEntry0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.U(v - 1);
            if(fragmentManager$BackStackEntry0 != null) {
                TextView textView0 = this.mTitleView;
                if(textView0 != null) {
                    textView0.setText(fragmentManager$BackStackEntry0.getName());
                }
            }
        }
    }

    private MenuFragment azV() {
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getFragments().size() > 0) {
            Fragment fragment0 = (Fragment)this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getFragments().get(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.getFragments().size() - 1);
            return (fragment0 instanceof MenuFragment) ? ((MenuFragment)fragment0) : null;
        }
        return null;
    }

    public String azW() {
    }

    public static SettingMenuFragment hc(String s) {
    }

    public void hd(String s) {
        this.dLl = s;
    }

    @Override  // androidx.fragment.app.FragmentManager$OnBackStackChangedListener
    public void onBackStackChanged() {
    }

    public void onClick() {
    }

    @OnClick({0x7F0A0D1A})  // id:setting_menu_header_close
    public void onCloseClick() {
        Boolean boolean0 = Boolean.valueOf(true);
        if((IOOnboardManager.getInstance().aHU()) && (IOOnboardManager.getInstance().aHV())) {
            RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_io_onboard_save_warning", boolean0);
            return;
        }
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_on_setting_menu_close", boolean0);
    }

    @Override  // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = this.getChildFragmentManager();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.dLk = this.getArguments().getString("fragment_tag");
        this.dLm = new MessageQueue.IdleHandler() {
            final SettingMenuFragment dLn;

            @Override  // android.os.MessageQueue$IdleHandler
            public boolean queueIdle() {
                SettingMenuFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dLn);
                return false;
            }
        };
    }

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.mProgressBar.setVisibility(8);
        if(this.dLm != null) {
            Looper.myQueue().removeIdleHandler(this.dLm);
        }
        Unbinder unbinder0 = this.mUnbinder;
        if(unbinder0 != null) {
            unbinder0.unbind();
        }
        this.ceR = null;
        super.onDestroyView();
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDetach() {
    }

    public void onPerceptionStateClick() {
    }
}

