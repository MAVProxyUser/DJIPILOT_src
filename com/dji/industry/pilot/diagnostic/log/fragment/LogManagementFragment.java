package com.dji.industry.pilot.diagnostic.log.fragment;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.data.model.LogUploadResultModel;
import com.dji.industry.pilot.diagnostic.log.adapter.LogInfoAdapter;
import com.dji.industry.pilot.diagnostic.log.callback.UploadResultCallback;
import com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract.View;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonAlertDialog;
import java.util.ArrayList;
import java.util.List;

public class LogManagementFragment extends LogBaseFragment implements View {
    private FAQModel cZS;
    private TextView dgZ;
    public static final String dhn;
    public static final String dho;
    public static final int dhp;
    public static final int dhq;
    Presenter dhr;
    private ImageView dhs;
    private LogInfoAdapter dht;
    private List dhu;
    private int dhv;
    private List dhw;
    private int dhx;
    ConstraintLayout mBottomLayout;
    ConstraintLayout mErrorLayout;
    ConstraintLayout mLoading;
    TextView mLoadingProgress;
    ProgressBar mLoadingProgressBar;
    RecyclerView mLogInfoRecyclerView;
    TextView mTvErrMsg;
    TextView mTvLoadingTips;
    Button mTvRetryload;
    Button mTvSave2Local;
    TextView mTvSelectFileNum;
    Button mTvUpload;

    public LogManagementFragment() {
        this.dhu = new ArrayList();
        this.dhv = 0;
        this.dhw = new ArrayList();
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract$View
    public void Ssssssssss(List list0) {
    }

    private void V(android.view.View view0) {
        this.amT();
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract$View
    public void Wwwwwwwwwwwwwwwwwwww(boolean z, boolean z1) {

        class com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment.2 implements OnClickListener {
            final LogManagementFragment dhA;
            final boolean dhB;
            final CheckBox dhC;
            final CheckBox dhD;

            com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment.2(LogManagementFragment logManagementFragment0, boolean z, CheckBox checkBox0, CheckBox checkBox1) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, boolean z2) {

        class com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment.3 implements UploadResultCallback {
            final LogManagementFragment dhA;

            com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment.3(LogManagementFragment logManagementFragment0) {
            }

            @Override  // com.dji.industry.pilot.diagnostic.log.callback.UploadResultCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadResultModel logUploadResultModel0) {
            }

            @Override  // com.dji.industry.pilot.diagnostic.log.callback.UploadResultCallback
            public void amr() {
            }

            @Override  // com.dji.industry.pilot.diagnostic.log.callback.UploadResultCallback
            public void ams() {
            }

            @Override  // com.dji.industry.pilot.diagnostic.log.callback.UploadResultCallback
            public void onError() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CheckBox checkBox0, CheckBox checkBox1, CommonAlertDialog commonAlertDialog0, CompoundButton compoundButton0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseQuickAdapter baseQuickAdapter0, android.view.View view0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadResultModel logUploadResultModel0) {
        LogUploadResultFragment.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logUploadResultModel0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getChildFragmentManager());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, FAQModel fAQModel0) {

        class com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment.1 implements OnClickListener {
            final LogManagementFragment dhA;
            final boolean dhy;
            final FAQModel dhz;

            com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment.1(LogManagementFragment logManagementFragment0, boolean z, FAQModel fAQModel0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
                this.dhA.dhr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dhy, this.dhz);
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CheckBox checkBox0, CheckBox checkBox1, CommonAlertDialog commonAlertDialog0, CompoundButton compoundButton0, boolean z) {
        boolean z1 = (checkBox0.isChecked()) || (checkBox1.isChecked());
        commonAlertDialog0.Wwwwwwwwwwwwwwwwwwww(z1, (z1 ? this.getResources().getColor(0x7F0600B5) : this.getResources().getColor(0x7F0600B7)));  // color:dialog_btn_blue
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagementFragment logManagementFragment0, LogUploadResultModel logUploadResultModel0) {
        logManagementFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logUploadResultModel0);
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract$View
    public void amK() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract$View
    public void amL() {
        this.mLoading.setVisibility(8);
        this.mLogInfoRecyclerView.setVisibility(8);
        this.mErrorLayout.setVisibility(0);
        if(this.dhv > 3) {
            this.mTvErrMsg.setText(this.getString(0x7F111158));  // string:log_management_get_log_list_failed "Retrieving log failed. Restart remote 
                                                                 // controller and aircraft"
        }
        else {
            this.mTvErrMsg.setText(this.getString(0x7F11115E));  // string:log_management_retry_get_log_list "Unable to retrieve log. Check and try 
                                                                 // again"
        }
        this.ce(false);
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract$View
    public void amM() {
        this.mErrorLayout.setVisibility(8);
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.fragment.LogBaseFragment
    void amQ() {
    }

    private void amT() {
    }

    private void amU() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract$View
    public void cb(boolean z) {
        ToastBox.iT((z ? 0x7F111170 : 0x7F11116F));  // string:log_upload_cannot_upload_when_flying "Aircraft in flight. Unable to upload 
                                                     // log"
    }

    private void ce(boolean z) {
    }

    public static LogManagementFragment getInstance() {
        return LogManagementFragment.getInstance(2);
    }

    public static LogManagementFragment getInstance(int v) {
    }

    public static LogManagementFragment getInstance(int v, FAQModel fAQModel0) {
    }

    public static LogManagementFragment getInstance(FAQModel fAQModel0) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract$View
    public void lN(int v) {
    }

    private void lP(int v) {
    }

    public static void lambda$-s5C-ONYHfWcl3v_kaUFk48_bKI(LogManagementFragment logManagementFragment0, CheckBox checkBox0, CheckBox checkBox1, CommonAlertDialog commonAlertDialog0, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$HiSw3Ip3UVKtkgeL-hmNhyNn8jw(LogManagementFragment logManagementFragment0, CheckBox checkBox0, CheckBox checkBox1, CommonAlertDialog commonAlertDialog0, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$vdTHovbj2ylhZEQrMsReBtnGLP0(LogManagementFragment logManagementFragment0, android.view.View view0) {
    }

    public void onClick(android.view.View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.dhr.onStop();
        super.onDestroy();
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onDestroyView() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onViewCreated(android.view.View view0, Bundle bundle0) {
    }
}

