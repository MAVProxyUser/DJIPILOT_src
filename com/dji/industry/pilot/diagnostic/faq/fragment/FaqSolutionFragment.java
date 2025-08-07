package com.dji.industry.pilot.diagnostic.faq.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.industry.pandora.utils.CollectionUtil;
import com.dji.industry.pilot.common.AppFragment;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqSolutionContract.Presenter;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqSolutionContract.View;

public class FaqSolutionFragment extends AppFragment implements View {
    private static String TITLE;
    private static String cZR;
    Presenter daV;
    private FAQModel daW;
    Button mTvAdjusting;
    TextView mTvBack;
    TextView mTvContent;
    TextView mTvTitle;
    Button mTvUpload;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, FAQModel fAQModel0) {
        this.mTvTitle.setText(s);
        this.mTvContent.setText(fAQModel0.content);
        this.daW = fAQModel0;
        this.mTvUpload.setVisibility((CollectionUtil.isEmpty(fAQModel0.action) ? 8 : 0));
    }

    public static FaqSolutionFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, FAQModel fAQModel0) {
        FaqSolutionFragment faqSolutionFragment0 = new FaqSolutionFragment();
        Bundle bundle0 = new Bundle();
        bundle0.putString(FaqSolutionFragment.TITLE, s);
        bundle0.putSerializable(FaqSolutionFragment.cZR, fAQModel0);
        faqSolutionFragment0.setArguments(bundle0);
        return faqSolutionFragment0;
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.contract.FaqSolutionContract$View
    public void akp() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.contract.FaqSolutionContract$View
    public void akq() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.contract.FaqSolutionContract$View
    public void akr() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        android.view.View view0 = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        this.daV.onStart();
        view0.setClickable(true);
        return view0;
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onViewCreated(android.view.View view0, Bundle bundle0) {
    }
}

