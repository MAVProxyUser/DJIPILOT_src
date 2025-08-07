package com.dji.industry.pilot.filepicker.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.industry.pilot.filepicker.adapter.BreadCrumbAdapter;
import java.util.List;
import java.util.Stack;

public class BreadCrumbs extends ConstraintLayout {
    public interface OnClickBreadCrumbListener {
        void onClickPosition(int arg1);
    }

    private Stack dqE;
    private BreadCrumbAdapter dqN;
    private List dqO;
    private OnClickBreadCrumbListener dqP;
    private CompoundButton.OnCheckedChangeListener dqQ;
    CheckBox mCheckBox;
    RecyclerView mRecyclerView;
    TextView mSelectAlTv;

    public BreadCrumbs(Context context0) {
    }

    public BreadCrumbs(Context context0, AttributeSet attributeSet0) {
    }

    public BreadCrumbs(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }

    public void arY() {
    }

    private void arZ() {
    }

    public void gM(String s) {
        this.dqE.push(s);
        this.arZ();
    }

    public void gN(String s) {
    }

    public OnClickBreadCrumbListener getOnClickBreadCrumbListener() {
    }

    public static void lambda$mPw2ACL5G9bhy8QWBXgQjrYt2yU(BreadCrumbs breadCrumbs0, BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
        breadCrumbs0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseQuickAdapter0, view0, v);
    }

    public void setOnClickBreadCrumbListener(OnClickBreadCrumbListener breadCrumbs$OnClickBreadCrumbListener0) {
    }

    public void setOnSelectAllCheckListener(CompoundButton.OnCheckedChangeListener compoundButton$OnCheckedChangeListener0) {
    }

    public void setSelectAllChecked(boolean z) {
        this.mCheckBox.setOnCheckedChangeListener(null);
        this.mCheckBox.setChecked(z);
        this.mCheckBox.setOnCheckedChangeListener(this.dqQ);
    }

    public void setSelectAllVisible(boolean z) {
    }
}

