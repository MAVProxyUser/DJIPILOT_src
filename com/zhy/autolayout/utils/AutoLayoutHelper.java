package com.zhy.autolayout.utils;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import com.zhy.autolayout.AutoLayoutInfo;
import com.zhy.autolayout.config.AutoLayoutConifg;

public class AutoLayoutHelper {
    public interface AutoLayoutParams {
        AutoLayoutInfo Rv();
    }

    private final ViewGroup iRc;
    private static final int[] iRd;
    private static final int iRe;
    private static final int iRf;
    private static final int iRg;
    private static final int iRh;
    private static final int iRi;
    private static final int iRj;
    private static final int iRk;
    private static final int iRl;
    private static final int iRm;
    private static final int iRn;
    private static final int iRo;
    private static final int iRp;
    private static final int iRq;
    private static final int iRr;
    private static final int iRs;
    private static final int iRt;
    private static final int iRu;
    private static AutoLayoutConifg iRv;

    static {
    }

    public AutoLayoutHelper(ViewGroup viewGroup0) {
        this.iRc = viewGroup0;
        if(AutoLayoutHelper.iRv == null) {
            this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(viewGroup0);
        }
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(ViewGroup viewGroup0) {
    }

    public static AutoLayoutInfo Wwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    public void cMD() {
        AutoLayoutConifg.getInstance().checkParams();
        int v = this.iRc.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = this.iRc.getChildAt(v1);
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
            if((viewGroup$LayoutParams0 instanceof AutoLayoutParams)) {
                AutoLayoutInfo autoLayoutInfo0 = ((AutoLayoutParams)viewGroup$LayoutParams0).Rv();
                if(autoLayoutInfo0 != null) {
                    autoLayoutInfo0.cd(view0);
                }
            }
        }
    }
}

