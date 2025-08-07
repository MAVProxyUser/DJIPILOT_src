package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class AdjustableSeekbarCell_ViewBinding implements Unbinder {
    private AdjustableSeekbarCell fVw;

    public AdjustableSeekbarCell_ViewBinding(AdjustableSeekbarCell adjustableSeekbarCell0) {
    }

    public AdjustableSeekbarCell_ViewBinding(AdjustableSeekbarCell adjustableSeekbarCell0, View view0) {
        this.fVw = adjustableSeekbarCell0;
        adjustableSeekbarCell0.cellTitle = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0239, "field \'cellTitle\'", TextView.class);  // id:cell_title
        adjustableSeekbarCell0.editorView = (SeekbarEditorView)Utils.findRequiredViewAsType(view0, 0x7F0A0236, "field \'editorView\'", SeekbarEditorView.class);  // id:cell_param_layout
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

