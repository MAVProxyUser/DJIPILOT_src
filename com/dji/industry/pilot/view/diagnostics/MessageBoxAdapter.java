package com.dji.industry.pilot.view.diagnostics;

import android.text.TextUtils;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.model.Diagnostics.Level;
import com.dji.industry.pilot.domain.model.Diagnostics;
import dji.log.DJILog;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;

public class MessageBoxAdapter extends BaseQuickAdapter implements OnItemChildClickListener {
    DiagnosticRepository dct;
    private Disposable gKC;
    private Disposable gKD;
    AircraftInteractor mAircraftInteractor;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FAQModel fAQModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, FAQModel fAQModel0) throws Exception {
        this.gKD.dispose();
        if(TextUtils.isEmpty(fAQModel0.faqId)) {
            baseViewHolder0.setGone(0x7F0A084E, false);  // id:message_box_item_arrow_img
        }
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, Diagnostics diagnostics0) {
        int v;
        if(diagnostics0.apg() == Level.DANGEROUS) {
            baseViewHolder0.itemView.setBackgroundResource(0x7F080241);  // drawable:edge_message_box_red
            baseViewHolder0.setTextColor(0x7F0A0851, this.mContext.getResources().getColor(0x7F060389));  // id:message_box_item_title_tv
            v = 0x7F080215;  // drawable:diagnostics_dangerous_ic
            goto label_9;
        }
        else if(diagnostics0.apg() == Level.ABNORMAL) {
            baseViewHolder0.itemView.setBackgroundResource(0x7F080243);  // drawable:edge_message_box_yellow
            baseViewHolder0.setTextColor(0x7F0A0851, this.mContext.getResources().getColor(0x7F0600B1));  // id:message_box_item_title_tv
            v = 0x7F080214;  // drawable:diagnostics_abnormal_ic
        label_9:
            if(diagnostics0.apl() != 0) {
                v = diagnostics0.apl();
            }
            if(v == 0) {
                baseViewHolder0.setGone(0x7F0A0850, false);  // id:message_box_item_icon
            }
            else {
                baseViewHolder0.setImageResource(0x7F0A0850, v);  // id:message_box_item_icon
                baseViewHolder0.setGone(0x7F0A0850, true);  // id:message_box_item_icon
            }
            if(this.mx(diagnostics0.NA())) {
                DJILog.d("FaqID", "convert is allow to faq: " + diagnostics0.NA(), new Object[0]);
                baseViewHolder0.setGone(0x7F0A084E, true);  // id:message_box_item_arrow_img
                baseViewHolder0.addOnClickListener(new int[]{0x7F0A084E});  // id:message_box_item_arrow_img
                this.gKD = this.go(diagnostics0.NA()).subscribe(new -..Lambda.MessageBoxAdapter.zX_b5okIpcC5y2bFQx7kx-Y8AJM(this, baseViewHolder0));
            }
            else {
                baseViewHolder0.setGone(0x7F0A084E, false);  // id:message_box_item_arrow_img
            }
            baseViewHolder0.setText(0x7F0A0851, diagnostics0.getReason());  // id:message_box_item_title_tv
            if(!TextUtils.isEmpty(diagnostics0.getSolution())) {
                baseViewHolder0.setText(0x7F0A084F, diagnostics0.getSolution());  // id:message_box_item_desc_tv
                baseViewHolder0.setGone(0x7F0A084F, true);  // id:message_box_item_desc_tv
                return;
            }
            baseViewHolder0.setGone(0x7F0A084F, false);  // id:message_box_item_desc_tv
        }
    }

    private void atQ() {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder0, Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseViewHolder0, ((Diagnostics)object0));
    }

    private Observable go(String s) {
    }

    public static void lambda$PNQhhDGskXljjenexULBKHnp1DY(MessageBoxAdapter messageBoxAdapter0, FAQModel fAQModel0) {
    }

    public static void lambda$zX_b5okIpcC5y2bFQx7kx-Y8AJM(MessageBoxAdapter messageBoxAdapter0, BaseViewHolder baseViewHolder0, FAQModel fAQModel0) {
    }

    void lx(boolean z) {
    }

    private boolean mx(String s) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }
}

