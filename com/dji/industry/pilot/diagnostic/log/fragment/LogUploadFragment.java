package com.dji.industry.pilot.diagnostic.log.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.industry.pilot.data.model.LogUploadResultModel;
import com.dji.industry.pilot.diagnostic.log.callback.UploadResultCallback;
import com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract.View;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonAlertDialog;
import io.reactivex.CompletableEmitter;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class LogUploadFragment extends BaseDialogFragment implements View {
    Presenter dhL;
    private static final String dhM;
    private static final String dhN;
    private static final String dhO;
    private static final String dhP;
    private static final String dhQ;
    private static final String dhR;
    private int dhS;
    private boolean dhT;
    private boolean dhU;
    private boolean dhV;
    private boolean dhW;
    private boolean dhX;
    private boolean dhY;
    private FAQModel dhZ;
    private List dia;
    private UploadResultCallback dib;
    ConstraintLayout mClDownloadLayout;
    ConstraintLayout mClUploadLayout;
    private CompositeDisposable mCompositeDisposable;
    ImageView mIvWaitingProgress;
    ProgressBar mPbDownloadBar;
    ProgressBar mPbUploadBar;
    TextView mTvDialogLeftBtn;
    TextView mTvDialogMsg;
    TextView mTvDialogRightBtn;
    TextView mTvDialogTitle;
    TextView mTvDowloadMsg;
    TextView mTvDownloadProgress;
    TextView mTvDownloadSize;
    TextView mTvUploadProgress;
    TextView mTvUploadSize;
    TextView mTvUploadSpeedOrMsg;

    @Override  // com.dji.industry.pilot.diagnostic.log.fragment.BaseDialogFragment
    protected void IN() {
    }

    private void Ow() {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadFragment logUploadFragment0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadFragment logUploadFragment0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadFragment logUploadFragment0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadFragment logUploadFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadResultModel logUploadResultModel0) {
    }

    public static LogUploadFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, boolean z2, boolean z3, FAQModel fAQModel0, List list0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UploadResultCallback uploadResultCallback0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, String s) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract$View
    public void Zzzzzz(int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract$View
    public void Zzzzzzz(int v, int v1) {
    }

    private void amN() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract$View
    public void amO() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.fragment.BaseDialogFragment
    protected void amQ() {
        this.mTvDialogTitle.setText((this.dhU ? 0x7F111134 : 0x7F111132));  // string:log_bottom_action_upload_log "Upload"
        this.mClDownloadLayout.setVisibility((this.dhT ? 0 : 8));
        this.mClUploadLayout.setVisibility((this.dhU ? 0 : 8));
        if((this.dhT) && (this.dhU)) {
            this.mTvDialogLeftBtn.setText(0x7F110294);  // string:cancel "Cancel"
            this.mTvDialogRightBtn.setText(0x7F111132);  // string:log_bottom_action_save_to_local "Save to Aircraft/RC"
            this.mTvDialogMsg.setVisibility(4);
            return;
        }
        if((this.dhT) && !this.dhU) {
            this.mTvDialogLeftBtn.setText(0x7F110294);  // string:cancel "Cancel"
            this.mTvDialogRightBtn.setVisibility(8);
            this.mTvDialogMsg.setVisibility(4);
            return;
        }
        if(!this.dhT && (this.dhU)) {
            this.mTvDialogLeftBtn.setText(0x7F110294);  // string:cancel "Cancel"
            this.mTvDialogRightBtn.setVisibility(8);
            this.mTvDialogMsg.setVisibility(0);
            this.mTvDialogMsg.setText(0x7F111162);  // string:log_progress_dialog_msg_wait_for_download "Data will be saved to aircraft/RC 
                                                    // after processing and can be uploaded later"
        }
    }

    private void amV() throws Exception {
        this.mIvWaitingProgress.setImageDrawable(null);
        this.amR();
    }

    private void cf(boolean z) {

        class com.dji.industry.pilot.diagnostic.log.fragment.LogUploadFragment.1 implements OnClickListener {
            final CommonAlertDialog dic;
            final boolean did;
            final LogUploadFragment die;

            com.dji.industry.pilot.diagnostic.log.fragment.LogUploadFragment.1(LogUploadFragment logUploadFragment0, CommonAlertDialog commonAlertDialog0, boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.diagnostic.log.fragment.BaseDialogFragment
    protected int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract$View
    public void lO(int v) {
    }

    private int lQ(int v) {
    }

    public static void lambda$Be_v1hT2Q0E635XoUCal5FaN6ZM(LogUploadFragment logUploadFragment0, CompletableEmitter completableEmitter0) {
        logUploadFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(completableEmitter0);
    }

    public static void lambda$vpT9d3oIeL10DHww1xUHf_Rw7HQ(LogUploadFragment logUploadFragment0) {
    }

    public void onClick(android.view.View view0) {
    }

    @Override  // androidx.fragment.app.DialogFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.fragment.BaseDialogFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.fragment.BaseDialogFragment
    public void onDestroyView() {
    }
}

