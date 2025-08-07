package com.dji.industry.pilot.diagnostic.log.fragment;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener;
import com.chad.library.adapter.base.BaseQuickAdapter.OnItemLongClickListener;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.diagnostic.log.manager.model.LogRecord;
import com.dji.diagnostic.log.manager.model.UploadStatus;
import com.dji.industry.pilot.diagnostic.log.adapter.LogLocalRecordAdapter;
import com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract.View;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonAlertDialog;
import com.hwangjr.rxbus.RxBus;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

public class LogLocalRecordFragment extends LogBaseFragment implements OnItemChildClickListener, OnItemLongClickListener, View {
    Presenter dgY;
    private TextView dgZ;
    private LogLocalRecordAdapter dha;
    private List dhb;
    private List dhc;
    ConstraintLayout mBottomLayout;
    RecyclerView mLocalRecordRecyclerView;
    Button mTvDelete;
    TextView mTvSelectAll;
    TextView mTvSelectFileNum;
    Button mTvUpload;

    public LogLocalRecordFragment() {
        this.dhb = new ArrayList();
        this.dhc = new ArrayList();
    }

    private void Sssssss(List list0) {

        class com.dji.industry.pilot.diagnostic.log.fragment.LogLocalRecordFragment.2 implements OnClickListener {
            final LogLocalRecordFragment dhe;
            final List dhf;

            com.dji.industry.pilot.diagnostic.log.fragment.LogLocalRecordFragment.2(List list0) {
                LogLocalRecordFragment.this = logLocalRecordFragment0;
                this.dhf = list0;
                super();
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
                LogLocalRecordFragment.this.dgY.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordFragment.this.getContext(), this.dhf);
            }
        }

    }

    private void Ssssssss(List list0) {
    }

    private void Sssssssss(List list0) {

        class com.dji.industry.pilot.diagnostic.log.fragment.LogLocalRecordFragment.1 implements OnClickListener {
            final List dhd;
            final LogLocalRecordFragment dhe;

            com.dji.industry.pilot.diagnostic.log.fragment.LogLocalRecordFragment.1(LogLocalRecordFragment logLocalRecordFragment0, List list0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract$View
    public void Ssssssssss(List list0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord logRecord0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord logRecord0) {
        CommonAlertDialog commonAlertDialog0 = new CommonAlertDialog(this.getContext());
        commonAlertDialog0.setTitle(0x7F111154);  // string:log_management_cancel_upload_confirm "Stopping will result in the loss of 
                                                  // all uploaded information. Re-uploading required. Continue?"
        commonAlertDialog0.Wwwwww(this.getResources().getColor(0x7F0600B5), "Continue");  // color:dialog_btn_blue
        commonAlertDialog0.Wwwwwww(this.getResources().getColor(0x7F0600B7), "Cancel");  // color:dialog_btn_gray
        commonAlertDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OnClickListener(logRecord0) {
            final LogLocalRecordFragment dhe;
            final LogRecord dhg;

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        });
        commonAlertDialog0.Wwwwwwwwwwww(false, null);
        commonAlertDialog0.show();
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0) {

        class com.dji.industry.pilot.diagnostic.log.fragment.LogLocalRecordFragment.4 implements OnClickListener {
            final List dhd;
            final LogLocalRecordFragment dhe;

            com.dji.industry.pilot.diagnostic.log.fragment.LogLocalRecordFragment.4(LogLocalRecordFragment logLocalRecordFragment0, List list0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord logRecord0, int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord logRecord0, UploadStatus uploadStatus0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract$View
    public void amI() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract$View
    public void amJ() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.fragment.LogBaseFragment
    void amQ() {
    }

    public static LogLocalRecordFragment amS() {
        LogLocalRecordFragment logLocalRecordFragment0 = new LogLocalRecordFragment();
        logLocalRecordFragment0.setArguments(new Bundle());
        return logLocalRecordFragment0;
    }

    public void bZ(boolean z) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract$View
    public void ca(boolean z) {
    }

    private void cd(boolean z) {
    }

    private void ce(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void lP(int v) {
        LogRecord logRecord0 = (LogRecord)this.dha.getItem(v);
        if(logRecord0 == null) {
            return;
        }
        boolean z = false;
        if(logRecord0.isSelected) {
            this.dhc.remove(logRecord0);
            ((LogRecord)this.dha.getItem(v)).isSelected = false;
        }
        else {
            this.dhc.add(logRecord0);
            ((LogRecord)this.dha.getItem(v)).isSelected = true;
        }
        this.dha.notifyDataSetChanged();
        this.mTvSelectFileNum.setText(String.format(Locale.getDefault(), this.getString(0x7F111133), this.dhc.size()));  // string:log_bottom_action_select_log_count "(%d) Selected"
        this.ce(this.dhc.size() > 0);
        TextView textView0 = this.mTvSelectAll;
        if(this.dhc.size() > 0 && this.dhb.size() > 0 && this.dhc.size() == this.dhb.size()) {
            z = true;
        }
        textView0.setSelected(z);
    }

    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.dgY.onStop();
        RxBus.aWN().unregister(this);
        super.onDestroy();
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onDestroyView() {
    }

    public void onEventLogStatusCancelAll(Object object0) {
    }

    public void onEventLogStatusChanged(LogRecord logRecord0) {
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener
    public void onItemChildClick(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
        LogRecord logRecord0 = (LogRecord)this.dhb.get(v);
        if(logRecord0 == null) {
            return;
        }
        switch(view0.getId()) {
            case 0x7F0A063C: {  // id:iv_log_local_record_action
                LinkedList linkedList0 = new LinkedList();
                linkedList0.add(logRecord0);
                this.Ssssssss(linkedList0);
                return;
            }
            case 0x7F0A063E: {  // id:iv_log_local_record_progress
                if(logRecord0.bXf == UploadStatus.DOING) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logRecord0);
                    return;
                }
                this.dgY.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logRecord0);
                return;
            }
            case 0x7F0A063F: {  // id:iv_log_local_record_select
                this.lP(v);
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // com.chad.library.adapter.base.BaseQuickAdapter$OnItemLongClickListener
    public boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
    }

    private void selectAll() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
    }
}

