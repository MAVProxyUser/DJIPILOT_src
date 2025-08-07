package com.dji.industry.pilot.playback.ui;

import android.content.Context;
import android.content.DialogInterface;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.playback.R.string;

public class DownloadUIDelegate {
    private MediaControlPresenter ggK;
    private SimpleDialog ggL;
    private Context mContext;

    public DownloadUIDelegate(Context context0, MediaControlPresenter baseMediaContract$MediaControlPresenter0) {
    }

    private void Kk(DialogInterface dialogInterface0) {
    }

    private void O000000000(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public void R(float f) {
    }

    public void Uuuuuuuuuuu(long v) {
    }

    public void bAT() {
    }

    public void bzH() {
    }

    public void kl(boolean z) {
    }

    public static void lambda$8EDIqPFQAzOvZJM8n5iiyIbPfWM(DownloadUIDelegate downloadUIDelegate0, DialogInterface dialogInterface0) {
        downloadUIDelegate0.Kk(dialogInterface0);
    }

    public static void lambda$cJOHdRwoJL9R3BXBKNvdbheO9sU(DownloadUIDelegate downloadUIDelegate0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public void onDownloadFail(String s) {
        SimpleDialog simpleDialog0 = this.ggL;
        if(simpleDialog0 != null) {
            simpleDialog0.dismiss();
        }
        new Builder(this.mContext).fY(string.app_tip).Kkkkkkkkk(s).gs(string.app_ok).ad(false).QY().show();
    }
}

