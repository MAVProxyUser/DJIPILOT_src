package com.dji.industry.pilot.diagnostic.log.fragment;

import android.os.Bundle;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.diagnostic.log.manager.model.LogRecord;
import com.dji.industry.pilot.diagnostic.log.adapter.LogUploadedRecordAdapter;
import com.dji.industry.pilot.diagnostic.log.contract.LogUploadedRecordContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.contract.LogUploadedRecordContract.View;
import java.util.List;

public class LogUploadedRecordFragment extends LogBaseFragment implements View {
    private TextView dgZ;
    private List dhu;
    Presenter diu;
    private LogUploadedRecordAdapter div;
    RecyclerView mUploadedRecordRecyclerView;

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogUploadedRecordContract$View
    public void Ssssssssss(List list0) {
        this.mUploadedRecordRecyclerView.stopScroll();
        this.dhu.clear();
        this.div.addData(list0);
        this.dgZ.setText(this.getString(0x7F111148, new Object[]{list0.size()}));  // string:log_header_related_log_info_count "Relevant Logs (%d):"
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord logRecord0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.fragment.LogBaseFragment
    void amQ() {
    }

    public static LogUploadedRecordFragment amW() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$S6P5nnGzg888S2zElxdTFVKAYqM(LogUploadedRecordFragment logUploadedRecordFragment0, BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onDestroyView() {
    }

    public void onEventLogStatusChanged(LogRecord logRecord0) {
    }
}

