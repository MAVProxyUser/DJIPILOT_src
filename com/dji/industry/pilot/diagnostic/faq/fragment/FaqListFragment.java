package com.dji.industry.pilot.diagnostic.faq.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.diagnostic.faq.model.ModuleModel;
import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.common.AppFragment;
import com.dji.industry.pilot.diagnostic.faq.adapter.FaqAdapter;
import com.dji.industry.pilot.diagnostic.faq.adapter.FaqModuleAdapter;
import com.dji.industry.pilot.diagnostic.faq.component.DaggerFaqListComponent;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqListContract.Presenter;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqListContract.View;
import com.dji.industry.pilot.diagnostic.faq.module.FaqListModule;
import dji.common.product.Model;
import java.util.List;

public class FaqListFragment extends AppFragment implements View {
    private static String MODEL;
    private static final String SCHEME;
    private static String cZR;
    private FAQModel cZS;
    Presenter daF;
    private FaqSolutionFragment daG;
    private FaqModuleAdapter daH;
    private List daI;
    private FaqAdapter daJ;
    private List daK;
    private android.view.View daL;
    private TextView daM;
    private static final String daN;
    private static final String daO;
    private static final String daP;
    private static final String daQ;
    private static final String daR;
    private static final String daS;
    RecyclerView mFaqRecyclerView;
    RecyclerView mModuleRecyclerView;

    static {
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.contract.FaqListContract$View
    public void O000000000(List list0) {

        class com.dji.industry.pilot.diagnostic.faq.fragment.FaqListFragment.2 implements OnItemClickListener {
            final FaqListFragment daT;

            com.dji.industry.pilot.diagnostic.faq.fragment.FaqListFragment.2(FaqListFragment faqListFragment0) {
            }

            @Override  // com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.contract.FaqListContract$View
    public void O0000000000(List list0) {
        if(this.daH == null) {
            this.daH = new FaqModuleAdapter(this.daI);
            this.daH.setOnItemClickListener(new OnItemClickListener() {
                final FaqListFragment daT;

                {
                    FaqListFragment.this = faqListFragment0;
                    super();
                }

                @Override  // com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener
                public void onItemClick(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
                    FaqListFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListFragment.this).lj(v);
                    int v1 = FaqListFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListFragment.this).ake();
                    ModuleModel moduleModel0 = (ModuleModel)FaqListFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListFragment.this).getItem(v1);
                    if(moduleModel0 == null) {
                        return;
                    }
                    FaqListFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListFragment.this).setText(moduleModel0.getModuleName());
                    FaqListFragment.this.daF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(moduleModel0);
                    FaqListFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListFragment.this);
                }
            });
            this.mModuleRecyclerView.setAdapter(this.daH);
        }
        this.mModuleRecyclerView.scrollToPosition(0);
        this.mModuleRecyclerView.stopScroll();
        this.daI.clear();
        this.daH.addData(list0);
        this.daH.lj(0);
        ModuleModel moduleModel0 = (ModuleModel)this.daH.getItem(0);
        this.daF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(moduleModel0);
        this.aks();
        this.daM.setText((moduleModel0 == null ? "" : moduleModel0.getModuleName()));
    }

    static FaqAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListFragment faqListFragment0) {
        return faqListFragment0.daJ;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListFragment faqListFragment0) {
    }

    static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListFragment faqListFragment0) {
        return faqListFragment0.daM;
    }

    static FaqModuleAdapter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListFragment faqListFragment0) {
        return faqListFragment0.daH;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FAQModel fAQModel0) {
        ModuleModel moduleModel0 = fAQModel0.moduleModel;
        int v = this.daI.size();
        int v1 = 0;
        while(v1 < v) {
            if(moduleModel0.equals(this.daI.get(v1))) {
                goto label_8;
            }
            ++v1;
        }
        v1 = -1;
    label_8:
        if(v1 < 0) {
            return;
        }
        this.mModuleRecyclerView.smoothScrollToPosition(v1);
        this.daH.lj(v1);
        this.daM.setText(((ModuleModel)this.daI.get(v1)).getModuleName());
        this.daF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ModuleModel)this.daI.get(v1)));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fAQModel0.title, fAQModel0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, FAQModel fAQModel0) {
        FragmentTransaction fragmentTransaction0 = this.getChildFragmentManager().jY();
        fragmentTransaction0.Wwwwwwwwwwwwwwwwwwww(0x7F010036, 0x7F010037, 0x7F010031, 0x7F010032);  // anim:push_right_in
        FaqSolutionFragment faqSolutionFragment0 = this.daG;
        if(faqSolutionFragment0 == null) {
            this.daG = FaqSolutionFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, fAQModel0);
            fragmentTransaction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F0A03AF, this.daG);  // id:faq_detail_container
        }
        else {
            fragmentTransaction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqSolutionFragment0);
            this.daG.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, fAQModel0);
        }
        fragmentTransaction0.commitAllowingStateLoss();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Model model0, FAQModel fAQModel0) {
    }

    public static FaqListFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Model model0, FAQModel fAQModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqListFragment faqListFragment0, String s, FAQModel fAQModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, FAQModel fAQModel0) {
    }

    private void aks() {
        FaqSolutionFragment faqSolutionFragment0 = this.daG;
        if(faqSolutionFragment0 == null) {
            return;
        }
        if(!faqSolutionFragment0.isVisible()) {
            return;
        }
        FragmentTransaction fragmentTransaction0 = this.getChildFragmentManager().jY();
        fragmentTransaction0.Wwwwwwwwwwwwwwwwwwww(0x7F010036, 0x7F010037, 0x7F010031, 0x7F010032);  // anim:push_right_in
        fragmentTransaction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.daG);
        fragmentTransaction0.commitAllowingStateLoss();
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void gj(String s) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
        DaggerFaqListComponent.akj().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((AppActivity)this.getActivity()).getAppComponent()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FaqListModule(this)).akk().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        super.onCreate(bundle0);
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onViewCreated(android.view.View view0, Bundle bundle0) {
    }

    class com.dji.industry.pilot.diagnostic.faq.fragment.FaqListFragment.3 {
        static final int[] cat;

        static {
            com.dji.industry.pilot.diagnostic.faq.fragment.FaqListFragment.3.cat = new int[ModuleModel.values().length];
            try {
                com.dji.industry.pilot.diagnostic.faq.fragment.FaqListFragment.3.cat[ModuleModel.GUIDE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.diagnostic.faq.fragment.FaqListFragment.3.cat[ModuleModel.MAINTENANCE_RULE.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

