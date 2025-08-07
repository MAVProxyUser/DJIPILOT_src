package com.dji.industry.pilot.diagnostic.faq.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewStub;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.industry.pilot.common.AppFragment;
import com.dji.industry.pilot.diagnostic.faq.adapter.FaqAircraftGridAdapter;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqDocContract.Presenter;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqDocContract.View;
import com.dji.industry.pilot.diagnostic.faq.fragment.FaqListFragment;
import com.dji.industry.pilot.diagnostic.faq.widget.AircraftListExpandPanel;
import com.dji.industry.pilot.diagnostic.faq.widget.FaqSearchExpandPanel.OnKeywordsChangeListener;
import com.dji.industry.pilot.diagnostic.faq.widget.FaqSearchExpandPanel.OnResultItemClickListener;
import com.dji.industry.pilot.diagnostic.faq.widget.FaqSearchExpandPanel;
import com.dji.industry.pilot.playback.ThemedActivity;
import com.dji.industry.pilot.utils.Navigator;
import dji.common.product.Model;
import java.util.List;

public class FaqDocumentActivity extends ThemedActivity implements View {
    private String cLL;
    Presenter cZQ;
    private static String cZR;
    private FAQModel cZS;
    private FaqAircraftGridAdapter cZT;
    private List cZU;
    private FaqListFragment cZV;
    private AircraftListExpandPanel cZW;
    private FaqSearchExpandPanel cZX;
    private boolean cZY;
    private boolean cZZ;
    ViewStub expandStub;
    RecyclerView mAircraftRecyclerView;
    ImageButton mIbBack;
    ImageView mIvExpand;
    ImageView mIvSearch;
    TextView mTvFaqTitle;
    TextView mTvLogManagement;
    ViewStub searchStub;

    static {
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.contract.FaqDocContract$View
    public void IIl(List list0) {
        FaqSearchExpandPanel faqSearchExpandPanel0 = this.cZX;
        if(faqSearchExpandPanel0 == null) {
            return;
        }
        if(faqSearchExpandPanel0.getVisibility() != 0) {
            return;
        }
        this.cZX.O00000(list0);
    }

    public static Intent QQOOOO(Context context0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Model model0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.contract.FaqDocContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Model model0) {
    }

    static FaqListFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqDocumentActivity faqDocumentActivity0) {
    }

    static FaqSearchExpandPanel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqDocumentActivity faqDocumentActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppFragment appFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppFragment appFragment0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqDocumentActivity faqDocumentActivity0) {
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FAQModel fAQModel0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.contract.FaqDocContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, List list0) {

        class com.dji.industry.pilot.diagnostic.faq.activity.FaqDocumentActivity.1 implements OnItemClickListener {
            final FaqDocumentActivity daa;

            com.dji.industry.pilot.diagnostic.faq.activity.FaqDocumentActivity.1(FaqDocumentActivity faqDocumentActivity0) {
            }

            @Override  // com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
                Model model0 = (Model)this.daa.cZT.getItem(v);
                if(model0 == null) {
                    return;
                }
                this.daa.ge(model0.getDisplayName());
                FaqDocumentActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.daa);
                this.daa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(model0);
            }
        }

    }

    private void ajZ() {
        this.mAircraftRecyclerView.stopScroll();
        this.mAircraftRecyclerView.setVisibility(8);
    }

    private void aka() {
    }

    private boolean akb() {
    }

    private void akc() {
        this.cZW = (AircraftListExpandPanel)this.expandStub.inflate();
        this.cZW.setOnItemClickListener(new -..Lambda.FaqDocumentActivity.jHmQ-bA4Y5thm97Z4eQ-gV69Mfc(this));
        this.cZW.setOnPlaceHolderClickListener(new -..Lambda.FaqDocumentActivity.bvBP2c1KZHkjBdif3PI6oszKOIo(this));
    }

    private void akd() {
    }

    private void bQ(boolean z) {
        if(z) {
            if(this.cZX == null) {
                this.cZX = (FaqSearchExpandPanel)this.searchStub.inflate();
            }
            this.cZX.setOnKeywordsChangeListener(new OnKeywordsChangeListener() {
                final FaqDocumentActivity daa;

                @Override  // com.dji.industry.pilot.diagnostic.faq.widget.FaqSearchExpandPanel$OnKeywordsChangeListener
                public void gf(String s) {
                    this.daa.cZQ.gi(s);
                }
            });
            this.cZX.setOnResultItemClickListener(new OnResultItemClickListener() {
                final FaqDocumentActivity daa;

                @Override  // com.dji.industry.pilot.diagnostic.faq.widget.FaqSearchExpandPanel$OnResultItemClickListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FAQModel fAQModel0) {
                    FaqDocumentActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.daa).O00000(null);
                    FaqDocumentActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.daa).hide();
                    FaqDocumentActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.daa).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fAQModel0);
                }
            });
            this.cZX.show();
            return;
        }
        FaqSearchExpandPanel faqSearchExpandPanel0 = this.cZX;
        if(faqSearchExpandPanel0 == null) {
            return;
        }
        faqSearchExpandPanel0.hide();
    }

    private void bR(boolean z) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.contract.FaqDocContract$View
    public void ge(String s) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    public static void lambda$jHmQ-bA4Y5thm97Z4eQ-gV69Mfc(FaqDocumentActivity faqDocumentActivity0, Model model0) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
        if(this.cZZ) {
            if(this.mAircraftRecyclerView.getVisibility() == 0) {
                super.onBackPressed();
                return;
            }
            this.bR(false);
            this.aka();
            this.ge("");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cZV);
            return;
        }
        super.onBackPressed();
    }

    @OnClick({0x7F0A03B3, 0x7F0A03B8, 0x7F0A03B5, 0x7F0A03B6, 0x7F0A03B7})  // id:faq_toolbar_back
    public void onClick(android.view.View view0) {
        switch(view0.getId()) {
            case 0x7F0A03B3: {  // id:faq_toolbar_back
                this.onBackPressed();
                return;
            }
            case 0x7F0A03B6: {  // id:faq_toolbar_log_management
                Navigator.aQ(this);
                return;
            }
            case 0x7F0A03B7: {  // id:faq_toolbar_search
                this.bR(false);
                this.bQ(true);
                return;
            }
            case 0x7F0A03B5:   // id:faq_toolbar_expand
            case 0x7F0A03B8: {  // id:faq_toolbar_title
                if(!this.cZY) {
                    return;
                }
                this.bR(((boolean)(this.akb() ^ 1)));
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.playback.ThemedActivity
    public void onDestroy() {
    }
}

