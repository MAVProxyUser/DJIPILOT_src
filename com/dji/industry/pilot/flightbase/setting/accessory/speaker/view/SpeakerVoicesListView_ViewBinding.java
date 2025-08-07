package com.dji.industry.pilot.flightbase.setting.accessory.speaker.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class SpeakerVoicesListView_ViewBinding implements Unbinder {
    private SpeakerVoicesListView dNk;

    public SpeakerVoicesListView_ViewBinding(SpeakerVoicesListView speakerVoicesListView0) {
    }

    public SpeakerVoicesListView_ViewBinding(SpeakerVoicesListView speakerVoicesListView0, View view0) {
        this.dNk = speakerVoicesListView0;
        speakerVoicesListView0.mMemoRecyclerView = (RecyclerView)Utils.findRequiredViewAsType(view0, 0x7F0A0DA8, "field \'mMemoRecyclerView\'", RecyclerView.class);  // id:setting_speaker_payload_memos_list
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

