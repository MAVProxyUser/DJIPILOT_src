package com.dji.industry.pilot.flightbase.setting.rc.professional;

import android.content.Context;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pilot.view.CommonLoadingDialog;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.internal.RcProUsersConfigHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;

public class RcProSelectFileDialog extends BaseDialog implements View.OnClickListener {
    class FileListAdapter extends BaseAdapter {
        final RcProSelectFileDialog epV;

        private FileListAdapter(RcProSelectFileDialog rcProSelectFileDialog0) {
        }

        FileListAdapter(RcProSelectFileDialog rcProSelectFileDialog0, com.dji.industry.pilot.flightbase.setting.rc.professional.RcProSelectFileDialog.1 rcProSelectFileDialog$10) {
        }

        @Override  // android.widget.Adapter
        public int getCount() {
        }

        @Override  // android.widget.Adapter
        public Object getItem(int v) {
        }

        @Override  // android.widget.Adapter
        public long getItemId(int v) {
        }

        @Override  // android.widget.Adapter
        public View getView(int v, View view0, ViewGroup viewGroup0) {
        }
    }

    static final class ViewHolder {
        public TextView epW;

        private ViewHolder() {
            this.epW = null;
        }

        ViewHolder(com.dji.industry.pilot.flightbase.setting.rc.professional.RcProSelectFileDialog.1 rcProSelectFileDialog$10) {
        }
    }

    private CommonLoadingDialog eoC;
    private String[] epT;
    private RcProUsersConfigHelper epU;
    private ListView listView;

    public RcProSelectFileDialog(Context context0) {
    }

    private void SY() {
    }

    static String[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProSelectFileDialog rcProSelectFileDialog0) {
        return rcProSelectFileDialog0.epT;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProSelectFileDialog rcProSelectFileDialog0) {
    }

    private void aLb() {
    }

    @Override  // android.app.Dialog
    public void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {

        class com.dji.industry.pilot.flightbase.setting.rc.professional.RcProSelectFileDialog.1 implements DJIDataCallBack {
            final RcProSelectFileDialog epV;

            com.dji.industry.pilot.flightbase.setting.rc.professional.RcProSelectFileDialog.1(RcProSelectFileDialog rcProSelectFileDialog0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }

    @Subscribe(tags = {@Tag("tag_close_custom_button_dialog")}, thread = EventThread.MAIN_THREAD)
    public void onEventCloseDialog(Boolean boolean0) {
        if(this.isShowing()) {
            this.dismiss();
        }
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void show() {
    }
}

