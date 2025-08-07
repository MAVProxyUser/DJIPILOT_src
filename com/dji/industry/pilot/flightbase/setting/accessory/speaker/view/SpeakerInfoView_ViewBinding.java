package com.dji.industry.pilot.flightbase.setting.accessory.speaker.view;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class SpeakerInfoView_ViewBinding implements Unbinder {
    private SpeakerInfoView dMX;
    private View dMY;

    public SpeakerInfoView_ViewBinding(SpeakerInfoView speakerInfoView0) {
    }

    public SpeakerInfoView_ViewBinding(SpeakerInfoView speakerInfoView0, View view0) {
        this.dMX = speakerInfoView0;
        View view1 = Utils.findRequiredView(view0, 0x7F0A0E50, "field \'mAddBtn\' and method \'onClick\'");  // id:speaker_add_btn
        speakerInfoView0.mAddBtn = (Button)Utils.castView(view1, 0x7F0A0E50, "field \'mAddBtn\'", Button.class);  // id:speaker_add_btn
        this.dMY = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(speakerInfoView0) {
            final SpeakerInfoView dMZ;
            final SpeakerInfoView_ViewBinding dNa;

            {
                SpeakerInfoView_ViewBinding.this = speakerInfoView_ViewBinding0;
                this.dMZ = speakerInfoView0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        speakerInfoView0.mStorageView = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0E55, "field \'mStorageView\'", TextView.class);  // id:speaker_storage_tv
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

