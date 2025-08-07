package com.dji.industry.pilot.diagnostic.log.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class LogUploadFragment_ViewBinding implements Unbinder {
    private LogUploadFragment dif;
    private View dih;
    private View dii;

    public LogUploadFragment_ViewBinding(LogUploadFragment logUploadFragment0, View view0) {
        this.dif = logUploadFragment0;
        logUploadFragment0.mTvDialogTitle = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0ABF, "field \'mTvDialogTitle\'", TextView.class);  // id:progress_dialog_title
        logUploadFragment0.mTvDialogMsg = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0ABD, "field \'mTvDialogMsg\'", TextView.class);  // id:progress_dialog_msg
        View view1 = Utils.findRequiredView(view0, 0x7F0A0AB3, "field \'mTvDialogLeftBtn\' and method \'onClick\'");  // id:progress_dialog_bottom_left_btn
        logUploadFragment0.mTvDialogLeftBtn = (TextView)Utils.castView(view1, 0x7F0A0AB3, "field \'mTvDialogLeftBtn\'", TextView.class);  // id:progress_dialog_bottom_left_btn
        this.dih = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(logUploadFragment0) {
            final LogUploadFragment dij;
            final LogUploadFragment_ViewBinding dik;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A0AB4, "field \'mTvDialogRightBtn\' and method \'onClick\'");  // id:progress_dialog_bottom_right_btn
        logUploadFragment0.mTvDialogRightBtn = (TextView)Utils.castView(view2, 0x7F0A0AB4, "field \'mTvDialogRightBtn\'", TextView.class);  // id:progress_dialog_bottom_right_btn
        this.dii = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(logUploadFragment0) {
            final LogUploadFragment dij;
            final LogUploadFragment_ViewBinding dik;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        logUploadFragment0.mClDownloadLayout = (ConstraintLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0AB6, "field \'mClDownloadLayout\'", ConstraintLayout.class);  // id:progress_dialog_download_layout
        logUploadFragment0.mTvDowloadMsg = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0AB7, "field \'mTvDowloadMsg\'", TextView.class);  // id:progress_dialog_download_msg
        logUploadFragment0.mPbDownloadBar = (ProgressBar)Utils.findRequiredViewAsType(view0, 0x7F0A0AB9, "field \'mPbDownloadBar\'", ProgressBar.class);  // id:progress_dialog_download_progress_bar
        logUploadFragment0.mTvDownloadProgress = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0AB8, "field \'mTvDownloadProgress\'", TextView.class);  // id:progress_dialog_download_progress
        logUploadFragment0.mTvDownloadSize = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0ABA, "field \'mTvDownloadSize\'", TextView.class);  // id:progress_dialog_download_size
        logUploadFragment0.mClUploadLayout = (ConstraintLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0AC0, "field \'mClUploadLayout\'", ConstraintLayout.class);  // id:progress_dialog_upload_layout
        logUploadFragment0.mTvUploadSpeedOrMsg = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0AC4, "field \'mTvUploadSpeedOrMsg\'", TextView.class);  // id:progress_dialog_upload_speed_or_msg
        logUploadFragment0.mPbUploadBar = (ProgressBar)Utils.findRequiredViewAsType(view0, 0x7F0A0AC2, "field \'mPbUploadBar\'", ProgressBar.class);  // id:progress_dialog_upload_progress_bar
        logUploadFragment0.mTvUploadProgress = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0AC1, "field \'mTvUploadProgress\'", TextView.class);  // id:progress_dialog_upload_progress
        logUploadFragment0.mTvUploadSize = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0AC3, "field \'mTvUploadSize\'", TextView.class);  // id:progress_dialog_upload_size
        logUploadFragment0.mIvWaitingProgress = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A0633, "field \'mIvWaitingProgress\'", ImageView.class);  // id:iv_dialog_waiting_for_end_progress
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

