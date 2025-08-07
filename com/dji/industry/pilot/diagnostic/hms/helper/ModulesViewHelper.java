package com.dji.industry.pilot.diagnostic.hms.helper;

import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pilot.diagnostic.hms.model.HmsModuleStatusViewObject;
import com.dji.industry.pilot.diagnostic.hms.modules.HmsModulesStatusViewFactory;
import com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView.OnItemClickListener;
import com.dji.industry.pilot.diagnostic.hms.widget.AbstractHmsModuleStatusView;

public class ModulesViewHelper {
    public static final int aDd;
    private static final String ddH;

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintLayout constraintLayout0, HmsModuleStatusViewObject[] arr_hmsModuleStatusViewObject, int v, int v1, int v2, int v3, int v4) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConstraintLayout constraintLayout0, HmsModuleStatusViewObject[] arr_hmsModuleStatusViewObject, int v, int v1, int v2, int v3, OnItemClickListener abstractHmsModuleStatusView$OnItemClickListener0) {
        if(arr_hmsModuleStatusViewObject != null && arr_hmsModuleStatusViewObject.length != 0) {
            for(int v4 = 0; v4 < arr_hmsModuleStatusViewObject.length; ++v4) {
                HmsModuleStatusViewObject hmsModuleStatusViewObject0 = arr_hmsModuleStatusViewObject[v4];
                AbstractHmsModuleStatusView abstractHmsModuleStatusView0 = HmsModulesStatusViewFactory.Kkkkkkkkkkkkkkkkkkkk(constraintLayout0.getContext(), hmsModuleStatusViewObject0.alq());
                abstractHmsModuleStatusView0.setModuleObject(hmsModuleStatusViewObject0);
                abstractHmsModuleStatusView0.setOnItemClickListener(abstractHmsModuleStatusView$OnItemClickListener0);
                constraintLayout0.addView(abstractHmsModuleStatusView0, new LayoutParams(0, 0));
            }
            ModulesViewHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(constraintLayout0, arr_hmsModuleStatusViewObject, v, constraintLayout0.getResources().getDimensionPixelSize(0x7F070B1B), v1, v2, v3);  // dimen:s_8_dp
        }
    }
}

