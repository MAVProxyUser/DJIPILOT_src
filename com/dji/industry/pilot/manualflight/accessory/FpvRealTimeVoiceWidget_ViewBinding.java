package com.dji.industry.pilot.manualflight.accessory;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewAnimator;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pilot.manualflight.livevideo.widgets.RecordButton;

public class FpvRealTimeVoiceWidget_ViewBinding implements Unbinder {
    private FpvRealTimeVoiceWidget eVS;
    private View eVT;

    public FpvRealTimeVoiceWidget_ViewBinding(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0) {
    }

    public FpvRealTimeVoiceWidget_ViewBinding(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0, View view0) {
        this.eVS = fpvRealTimeVoiceWidget0;
        View view1 = Utils.findRequiredView(view0, 0x7F0A1147, "field \'mRecordButton\' and method \'onClickRecorderButton\'");  // id:widget_speaker_record_btn
        fpvRealTimeVoiceWidget0.mRecordButton = (RecordButton)Utils.castView(view1, 0x7F0A1147, "field \'mRecordButton\'", RecordButton.class);  // id:widget_speaker_record_btn
        this.eVT = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(fpvRealTimeVoiceWidget0) {
            final FpvRealTimeVoiceWidget eVU;
            final FpvRealTimeVoiceWidget_ViewBinding eVV;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        fpvRealTimeVoiceWidget0.mRecordTipsTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A1149, "field \'mRecordTipsTv\'", TextView.class);  // id:widget_speaker_record_tips
        fpvRealTimeVoiceWidget0.mRecordTimesTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A1148, "field \'mRecordTimesTv\'", TextView.class);  // id:widget_speaker_record_times
        fpvRealTimeVoiceWidget0.mRecordViewAnimator = (ViewAnimator)Utils.findRequiredViewAsType(view0, 0x7F0A114A, "field \'mRecordViewAnimator\'", ViewAnimator.class);  // id:widget_speaker_record_wrapper
        fpvRealTimeVoiceWidget0.mUploadFinishIv = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A114B, "field \'mUploadFinishIv\'", ImageView.class);  // id:widget_speaker_upload_finished_iv
        fpvRealTimeVoiceWidget0.mPlayingTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A113B, "field \'mPlayingTv\'", TextView.class);  // id:widget_playing_tips
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

