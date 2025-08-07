package com.dji.industry.pilot.view;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pilot.domain.model.media.Media;
import com.dji.industry.pilot.domain.model.media.MediaDetailsMap;

public class MediaDetailDialog extends BaseDialog {
    LinearLayout detailsTable;
    private View dtP;
    TextView mTitleTv;
    TextView showMoreText;

    public MediaDetailDialog(Context context0) {
        super(context0);
        this.initialize(context0);
    }

    public MediaDetailDialog(Context context0, int v) {
    }

    protected MediaDetailDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QE() {
    }

    private void Wwwwwwwwwwwwwwww(Media media0) {
    }

    public void Wwwwwwwwwwwwwwwww(Media media0) {

        class com.dji.industry.pilot.view.MediaDetailDialog.1 implements View.OnClickListener {
            final Media cPk;
            final MediaDetailDialog gIC;

            com.dji.industry.pilot.view.MediaDetailDialog.1(MediaDetailDialog mediaDetailDialog0, Media media0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaDetailsMap mediaDetailsMap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaDetailDialog mediaDetailDialog0, Media media0) {
        mediaDetailDialog0.Wwwwwwwwwwwwwwww(media0);
    }

    private void initialize(Context context0) {
    }

    @OnClick({0x7F0A031D})  // id:details_conform
    public void onClick(View view0) {
        this.dismiss();
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    public void setTitle(String s) {
    }
}

