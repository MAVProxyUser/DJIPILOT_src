package com.dji.industry.pilot.flightbase.setting.accessory.speaker.view;

import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class SpeakerVolumeView_ViewBinding implements Unbinder {
    private SpeakerVolumeView dNn;

    public SpeakerVolumeView_ViewBinding(SpeakerVolumeView speakerVolumeView0) {
    }

    public SpeakerVolumeView_ViewBinding(SpeakerVolumeView speakerVolumeView0, View view0) {
        this.dNn = speakerVolumeView0;
        speakerVolumeView0.mValueTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A114E, "field \'mValueTv\'", TextView.class);  // id:widget_speaker_volume_value_tv
        speakerVolumeView0.mValueSeekBar = (SeekBar)Utils.findRequiredViewAsType(view0, 0x7F0A114C, "field \'mValueSeekBar\'", SeekBar.class);  // id:widget_speaker_volume_seek_bar
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        SpeakerVolumeView speakerVolumeView0 = this.dNn;
        if(speakerVolumeView0 != null) {
            this.dNn = null;
            speakerVolumeView0.mValueTv = null;
            speakerVolumeView0.mValueSeekBar = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

