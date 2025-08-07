package com.dji.diagnostic.faq;

import android.content.Context;
import com.dji.diagnostic.db.DataBaseProxy;
import com.dji.diagnostic.db.model.TableHmsModel;
import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.diagnostic.faq.model.HMSModel;
import com.dji.diagnostic.faq.model.ModuleModel;
import dji.common.product.Model;
import java.util.List;

public class FAQProxyImpl implements FAQProxy {
    private DataBaseProxy bVT;
    private Context context;

    @Override  // com.dji.diagnostic.faq.FAQProxy
    public List No() {
    }

    @Override  // com.dji.diagnostic.faq.FAQProxy
    public void Ob() {
    }

    @Override  // com.dji.diagnostic.faq.FAQProxy
    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ModuleModel moduleModel0) {
    }

    @Override  // com.dji.diagnostic.faq.FAQProxy
    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Model model0) {
    }

    @Override  // com.dji.diagnostic.faq.FAQProxy
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, DataBaseProxy dataBaseProxy0) {
    }

    @Override  // com.dji.diagnostic.faq.FAQProxy
    public List bM(String s) {
    }

    @Override  // com.dji.diagnostic.faq.FAQProxy
    public HMSModel bN(String s) {
        TableHmsModel tableHmsModel0 = this.bVT.by(s);
        if(tableHmsModel0 == null) {
            return null;
        }
        HMSModel hMSModel0 = new HMSModel();
        hMSModel0.moduleModel = ModuleModel.find(tableHmsModel0.moduleId);
        hMSModel0.faqId = tableHmsModel0.faqId;
        hMSModel0.title = this.bP(tableHmsModel0.bWU);
        hMSModel0.content = this.bP(tableHmsModel0.bWV);
        hMSModel0.alarmId = tableHmsModel0.alarmId;
        hMSModel0.statusLevel = tableHmsModel0.statusLevel;
        hMSModel0.statusGroup = tableHmsModel0.statusGroup;
        hMSModel0.statusContent = this.bP(tableHmsModel0.bWY);
        hMSModel0.fpvTipContent = this.bP(tableHmsModel0.bWZ);
        return hMSModel0;
    }

    @Override  // com.dji.diagnostic.faq.FAQProxy
    public FAQModel bO(String s) {
    }

    private String bP(String s) {
    }
}

