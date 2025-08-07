package com.dji.industry.pilot.diagnostic.faq.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.diagnostic.faq.model.FAQModel;
import java.util.List;

public class FaqAdapter extends BaseQuickAdapter {
    public FaqAdapter(List list0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, FAQModel fAQModel0) {
        baseViewHolder0.setText(0x7F0A1001, fAQModel0.title);  // id:tv_item_faq_title
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder0, Object object0) {
    }
}

