package com.dji.industry.pilot.diagnostic.faq.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import dji.common.product.Model;
import java.util.List;

public class FaqAircraftLinearAdapter extends BaseQuickAdapter {
    private String cLL;

    public FaqAircraftLinearAdapter(List list0) {
        super(0x7F0D0170, list0);  // layout:item_faq_aircraft_linear
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, Model model0) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder0, Object object0) {
    }

    public void gg(String s) {
        this.cLL = s;
        this.notifyDataSetChanged();
    }
}

