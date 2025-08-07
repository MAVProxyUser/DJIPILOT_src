package com.dji.active.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface.OnDismissListener;
import android.widget.CompoundButton.OnCheckedChangeListener;
import com.dji.active.ActiveInjectManager;
import com.dji.active.IActiveInject;

public class ActivateCommonDialog {
    private DialogInterface.OnDismissListener Ssssssss;
    private DialogInterface.OnClickListener bJQ;
    private DialogInterface.OnClickListener bJR;
    private CompoundButton.OnCheckedChangeListener bJS;
    private String bJT;
    private String bJU;
    private boolean bJV;
    private String bJW;
    private String bJX;
    private boolean isCheck;
    private Context mContext;
    private String mTitle;

    public ActivateCommonDialog(Context context0) {
        this.mContext = context0;
    }

    public boolean In() {
    }

    public Dialog Io() {
        IActiveInject iActiveInject0 = ActiveInjectManager.getInstance.getActiveInject();
        if(iActiveInject0 != null) {
            Dialog dialog0 = iActiveInject0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Activity)this.mContext), this.mTitle, this.bJT, this.bJX, this.bJR, this.bJW, this.bJQ, this.bJU, this.bJV, this.bJS);
            if(dialog0 != null) {
                DialogInterface.OnDismissListener dialogInterface$OnDismissListener0 = this.Ssssssss;
                if(dialogInterface$OnDismissListener0 != null) {
                    dialog0.setOnDismissListener(dialogInterface$OnDismissListener0);
                }
            }
            return dialog0;
        }
        throw new RuntimeException("Active component is null");
    }

    public ActivateCommonDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
        this.bJR = dialogInterface$OnClickListener0;
        return this;
    }

    public ActivateCommonDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnDismissListener dialogInterface$OnDismissListener0) {
    }

    public ActivateCommonDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface.OnClickListener dialogInterface$OnClickListener0) {
    }

    public ActivateCommonDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
    }

    public ActivateCommonDialog ar(String s) {
    }

    public ActivateCommonDialog as(String s) {
        this.bJT = s;
        return this;
    }

    public ActivateCommonDialog at(String s) {
    }

    public ActivateCommonDialog au(String s) {
    }

    public ActivateCommonDialog av(String s) {
    }

    public ActivateCommonDialog eE(int v) {
    }

    public ActivateCommonDialog eF(int v) {
        this.bJT = this.eJ(v);
        return this;
    }

    public ActivateCommonDialog eG(int v) {
    }

    public ActivateCommonDialog eH(int v) {
    }

    public ActivateCommonDialog eI(int v) {
    }

    private String eJ(int v) {
    }

    public ActivateCommonDialog o(boolean z) {
        this.bJV = z;
        this.p(z);
        return this;
    }

    public void p(boolean z) {
    }
}

