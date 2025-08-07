package com.dji.industry.pilot.upgrade2.rollback.adapters;

import android.view.View;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.dji.industry.pilot.upgrade2.model.UpElement;
import com.dji.industry.pilot.upgrade2.rollback.models.RollbackComponentModel;
import java.util.List;

public class RollbackComponentAdapter extends BaseQuickAdapter {
    public interface Callback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollbackComponentModel arg1, UpElement arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollbackComponentModel arg1, boolean arg2);
    }

    private Callback gCB;

    public RollbackComponentAdapter() {
        super(0x7F0D0267);  // layout:rollback2_component_item
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollbackComponentModel rollbackComponentModel0, CompoundButton compoundButton0, boolean z) {
        Callback rollbackComponentAdapter$Callback0 = this.gCB;
        if(rollbackComponentAdapter$Callback0 != null) {
            rollbackComponentAdapter$Callback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rollbackComponentModel0, z);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, RollbackComponentModel rollbackComponentModel0, AdapterView adapterView0, View view0, int v, long v1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseViewHolder baseViewHolder0, RollbackComponentModel rollbackComponentModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback rollbackComponentAdapter$Callback0) {
    }

    public Callback bMW() {
        return this.gCB;
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder0, Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseViewHolder0, ((RollbackComponentModel)object0));
    }

    public static void lambda$S5tLdUGVya4M3Aehz6DVUdoT3vQ(RollbackComponentAdapter rollbackComponentAdapter0, RollbackComponentModel rollbackComponentModel0, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$t3NVjKTErALhPn4w9NJLr5QVeyc(RollbackComponentAdapter rollbackComponentAdapter0, List list0, RollbackComponentModel rollbackComponentModel0, AdapterView adapterView0, View view0, int v, long v1) {
    }
}

