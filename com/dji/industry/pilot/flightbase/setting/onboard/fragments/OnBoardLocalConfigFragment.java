package com.dji.industry.pilot.flightbase.setting.onboard.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pilot.data.model.IOConfigOnBoard;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.onboard.OnBoardLocalConfigContract.View;
import com.dji.industry.pilot.flightbase.setting.onboard.OnBoardLocalConfigPresenter;
import com.dji.industry.pilot.flightbase.setting.onboard.OnBoardProductType;
import com.dji.industry.pilot.flightbase.setting.onboard.view.OnBoardConfigView;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import com.dji.industry.pilot.view.CommonLoadingDialog;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;

public class OnBoardLocalConfigFragment extends MenuFragment implements View {
    static class OnBoardLocalConfigAdapter extends Adapter {
        static class LocalConfigModel {
            public IOConfigOnBoard efF;
            public boolean efG;

            public LocalConfigModel(IOConfigOnBoard iOConfigOnBoard0) {
            }

            public LocalConfigModel(IOConfigOnBoard iOConfigOnBoard0, boolean z) {
            }
        }

        public interface OnBoardLocalConfigItemClickListener {
            void oQ(int arg1);

            void oR(int arg1);

            void oS(int arg1);
        }

        class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder implements View.OnClickListener {
            private TextCell efH;
            private OnBoardConfigView efI;
            private Button efJ;
            private Button efK;
            final OnBoardLocalConfigAdapter efL;
            private LinearLayout mContentLayout;
            private int mIndex;

            ViewHolder(OnBoardLocalConfigAdapter onBoardLocalConfigFragment$OnBoardLocalConfigAdapter0, android.view.View view0) {
            }

            static LinearLayout Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$ViewHolder0) {
                return onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$ViewHolder0.mContentLayout;
            }

            static OnBoardConfigView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$ViewHolder0) {
            }

            static TextCell Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$ViewHolder0) {
            }

            public int getIndex() {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(android.view.View view0) {
            }

            public void setIndex(int v) {
            }
        }

        private List efD;
        private OnBoardLocalConfigItemClickListener efE;
        private Context mContext;

        public OnBoardLocalConfigAdapter(Context context0, List list0) {
        }

        public ViewHolder Wwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
        }

        static OnBoardLocalConfigItemClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigAdapter onBoardLocalConfigFragment$OnBoardLocalConfigAdapter0) {
        }

        static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigAdapter onBoardLocalConfigFragment$OnBoardLocalConfigAdapter0) {
        }

        static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigAdapter onBoardLocalConfigFragment$OnBoardLocalConfigAdapter0) {
            return onBoardLocalConfigFragment$OnBoardLocalConfigAdapter0.efD;
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigItemClickListener onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$OnBoardLocalConfigItemClickListener0) {
            this.efE = onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$OnBoardLocalConfigItemClickListener0;
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewHolder onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$ViewHolder0, int v) {
        }

        public void Zzzzzzzzz(List list0) {
        }

        public void aIq() {
        }

        public OnBoardLocalConfigItemClickListener aIr() {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
        public int getItemCount() {
            return this.efD.size();
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
        public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder recyclerView$ViewHolder0, int v) {
        }

        @Override  // androidx.recyclerview.widget.RecyclerView$Adapter
        public androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup0, int v) {
        }
    }

    private CompositeDisposable dTP;
    private boolean efA;
    private OnBoardProductType efB;
    OnBoardLocalConfigPresenter efw;
    private OnBoardLocalConfigAdapter efx;
    private List efy;
    private List efz;
    private CommonLoadingDialog mLoadingDialog;
    RecyclerView mOnBoardLocalConfigRv;

    public OnBoardLocalConfigFragment() {
        this.efy = new ArrayList();
        this.efz = new ArrayList();
        this.efA = false;
        this.efB = ProductTypeUtils.Kkkk(GlobalParamsManager.getInstance().bNK()) ? OnBoardProductType.PM420 : OnBoardProductType.M210;
    }

    private static void Wwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        materialDialog0.dismiss();
    }

    private static void Wwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Wwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    static OnBoardLocalConfigAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigFragment onBoardLocalConfigFragment0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigFragment onBoardLocalConfigFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocalConfigModel onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$LocalConfigModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocalConfigModel onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$LocalConfigModel0) {
        if(onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$LocalConfigModel0 != null && onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$LocalConfigModel0.efF != null) {
            if(this.efB.value() != onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$LocalConfigModel0.efF.Wv()) {
                new Builder(this.getActivity()).Kkkkkkkkk(this.getString(0x7F1115CD)).gs(0x7F1100F4).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.OnBoardLocalConfigFragment.nAFDE027vOFuM9_xvVFdyQyWGkI.INSTANCE).QY().show();  // string:onboard_local_config_load_type_err "The configured model does not match the 
                                                                                                                                                                                                                                 // current model"
                return;
            }
            new Builder(this.getActivity()).fY(0x7F1115CC).Kkkkkkkkk(this.getString(0x7F1115C9)).gs(0x7F1100F4).gA(0x7F1100E0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.OnBoardLocalConfigFragment.DYdG-rmQsBb5h2allH2OQocOp8A(this, onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$LocalConfigModel0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.OnBoardLocalConfigFragment.MbBpz5j6MjKVB1c3nlzxrZCb_sY.INSTANCE).af(true).ae(true).QY().show();  // string:onboard_local_config_load_title "Loading Local Configuration"
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocalConfigModel onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$LocalConfigModel0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocalConfigModel onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$LocalConfigModel0, int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocalConfigModel onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$LocalConfigModel0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigFragment onBoardLocalConfigFragment0, LocalConfigModel onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$LocalConfigModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigFragment onBoardLocalConfigFragment0, LocalConfigModel onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$LocalConfigModel0, int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.onboard.OnBoardLocalConfigContract$View
    public void Xxx(List list0) {
    }

    private void Xxxxxxx(Boolean boolean0) throws Exception {
    }

    private List Zzzzzzzzzz(List list0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void initView() {

        class com.dji.industry.pilot.flightbase.setting.onboard.fragments.OnBoardLocalConfigFragment.1 implements OnBoardLocalConfigItemClickListener {
            final OnBoardLocalConfigFragment efC;

            com.dji.industry.pilot.flightbase.setting.onboard.fragments.OnBoardLocalConfigFragment.1(OnBoardLocalConfigFragment onBoardLocalConfigFragment0) {
            }

            @Override  // com.dji.industry.pilot.flightbase.setting.onboard.fragments.OnBoardLocalConfigFragment$OnBoardLocalConfigAdapter$OnBoardLocalConfigItemClickListener
            public void oQ(int v) {
            }

            @Override  // com.dji.industry.pilot.flightbase.setting.onboard.fragments.OnBoardLocalConfigFragment$OnBoardLocalConfigAdapter$OnBoardLocalConfigItemClickListener
            public void oR(int v) {
            }

            @Override  // com.dji.industry.pilot.flightbase.setting.onboard.fragments.OnBoardLocalConfigFragment$OnBoardLocalConfigAdapter$OnBoardLocalConfigItemClickListener
            public void oS(int v) {
            }
        }

    }

    public static void lambda$6IUUlkvswbtlrksyIeTMh4ddulI(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$DYdG-rmQsBb5h2allH2OQocOp8A(OnBoardLocalConfigFragment onBoardLocalConfigFragment0, LocalConfigModel onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$LocalConfigModel0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$MbBpz5j6MjKVB1c3nlzxrZCb_sY(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$QwFKLomHBoyYzjhAju7tk8y5sdo(OnBoardLocalConfigFragment onBoardLocalConfigFragment0, LocalConfigModel onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$LocalConfigModel0, int v, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$gTx3iDXQfT86T1cVxawiBry0MuI(OnBoardLocalConfigFragment onBoardLocalConfigFragment0, Boolean boolean0) {
    }

    public static void lambda$nAFDE027vOFuM9_xvVFdyQyWGkI(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$sOfuFkEPbaTnvpNR4R9q9CiNPIg(OnBoardLocalConfigFragment onBoardLocalConfigFragment0, int v, Boolean boolean0) {
    }

    public static void lambda$su3xvH13xKI1uOnfDLonJ70kTg8(OnBoardLocalConfigFragment onBoardLocalConfigFragment0, LocalConfigModel onBoardLocalConfigFragment$OnBoardLocalConfigAdapter$LocalConfigModel0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }
}

