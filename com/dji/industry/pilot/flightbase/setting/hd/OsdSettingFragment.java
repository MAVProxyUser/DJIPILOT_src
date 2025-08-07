package com.dji.industry.pilot.flightbase.setting.hd;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell.OnSeekBarChangeListener;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.domain.model.CommonPosition;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;

public class OsdSettingFragment extends MenuFragment implements OnSeekBarChangeListener, OnCheckedChangedListener {
    private Presenter dXV;
    private boolean dYN;
    SeekBarCell mBottomMarginCell;
    SeekBarCell mLeftMarginCell;
    LinearLayout mOsdMarginLy;
    SwitcherCell mOsdSwitchCell;
    SeekBarCell mRightMarginCell;
    SeekBarCell mTopMarginCell;

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OsdSettingFragment osdSettingFragment0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v) {

        class com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.7 implements Consumer {
            final SeekBarCell dWC;
            final OsdSettingFragment dYO;
            final CommonPosition dYP;

            com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.7(CommonPosition commonPosition0, SeekBarCell seekBarCell0) {
                OsdSettingFragment.this = osdSettingFragment0;
                this.dYP = commonPosition0;
                this.dWC = seekBarCell0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {

                class com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.7.1 implements Consumer {
                    final com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.7 dYQ;

                    com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.7.1(com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.7 osdSettingFragment$70) {
                    }

                    public void Illllllllllll(Integer integer0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.Consumer
                    public void accept(Object object0) throws Exception {
                    }
                }

            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean)object0));
            }
        }

    }

    static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OsdSettingFragment osdSettingFragment0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OsdSettingFragment osdSettingFragment0, boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v, boolean z) {
    }

    private void amQ() {

        class com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.1 implements Consumer {
            final OsdSettingFragment dYO;

            com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.1(OsdSettingFragment osdSettingFragment0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                this.dYO.mOsdSwitchCell.setChecked(boolean0.booleanValue());
                this.dYO.mOsdSwitchCell.setOnCheckedChangedListener(this.dYO);
                OsdSettingFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dYO, boolean0.booleanValue());
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean)object0));
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    private void eN(boolean z) {

        class com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.3 implements Consumer {
            final OsdSettingFragment dYO;

            com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.3() {
                OsdSettingFragment.this = osdSettingFragment0;
                super();
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.4 implements Consumer {
            final OsdSettingFragment dYO;

            com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.4(OsdSettingFragment osdSettingFragment0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.5 implements Consumer {
            final OsdSettingFragment dYO;

            com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.5(OsdSettingFragment osdSettingFragment0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Illllllllllll(((Integer)object0));
            }
        }


        class com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.6 implements Consumer {
            final OsdSettingFragment dYO;

            com.dji.industry.pilot.flightbase.setting.hd.OsdSettingFragment.6() {
                OsdSettingFragment.this = osdSettingFragment0;
                super();
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dXV.bH(z).subscribe(new Consumer(z) {
            final boolean dRl;
            final OsdSettingFragment dYO;

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                if(boolean0.booleanValue()) {
                    OsdSettingFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dYO, this.dRl);
                    return;
                }
                this.dYO.mOsdSwitchCell.setOnCheckedChangedListener(null);
                this.dYO.mOsdSwitchCell.setChecked(((boolean)(this.dRl ^ 1)));
                this.dYO.mOsdSwitchCell.setOnCheckedChangedListener(this.dYO);
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Boolean)object0));
            }
        }));
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    public void setPresenter(Presenter hDMenuContract$Presenter0) {
    }
}

