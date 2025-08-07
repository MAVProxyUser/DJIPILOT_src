package com.dji.industry.pilot.missionflight.waypoint.precise;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class PreciseImagePreviewDialog_ViewBinding implements Unbinder {
    private PreciseImagePreviewDialog fSl;
    private View fSm;
    private View fSn;

    public PreciseImagePreviewDialog_ViewBinding(PreciseImagePreviewDialog preciseImagePreviewDialog0) {
    }

    public PreciseImagePreviewDialog_ViewBinding(PreciseImagePreviewDialog preciseImagePreviewDialog0, View view0) {
        this.fSl = preciseImagePreviewDialog0;
        preciseImagePreviewDialog0.imageView = (PreciseZoomImageView)Utils.findRequiredViewAsType(view0, 0x7F0A0AA4, "field \'imageView\'", PreciseZoomImageView.class);  // id:precise_preview_image_view
        View view1 = Utils.findRequiredView(view0, 0x7F0A0AA7, "method \'onZoomIn\'");  // id:precise_preview_zoom_btn
        this.fSm = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(preciseImagePreviewDialog0) {
            final PreciseImagePreviewDialog fSo;
            final PreciseImagePreviewDialog_ViewBinding fSp;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.fSo.onZoomIn();
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A0AA2, "method \'onEdit\'");  // id:precise_preview_edit_btn
        this.fSn = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(preciseImagePreviewDialog0) {
            final PreciseImagePreviewDialog fSo;
            final PreciseImagePreviewDialog_ViewBinding fSp;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

