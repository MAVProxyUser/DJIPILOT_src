package com.dji.industry.pilot.missionflight.mapping.setting.model;

import com.dji.industry.pandora.utils.CollectionUtil;
import com.dji.industry.pilot.ppe.model.PPEResult;
import java.util.List;

public class MappingObliqueParam {
    private static final int fGP;
    private final List fGQ;
    private final List fGR;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PPEResult pPEResult0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PPEResult pPEResult0, List list0) {
    }

    private void ai(List list0) {
        if(CollectionUtil.isEmpty(list0)) {
            return;
        }
        this.fGR.add(list0);
    }

    public List bqA() {
    }

    public List bqB() {
        return this.fGR;
    }

    public void clear() {
    }

    public boolean isValid() {
        return (CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGQ)) && (CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fGR)) && this.fGR.size() == 4 && this.fGQ.size() == 4;
    }
}

