package com.dji.industry.pilot.flightrecord;

import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.os.Bundle;
import android.view.View;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pandora.uikit.widget.TabGroupWidget.OnTabChangeListener;
import com.dji.industry.pandora.uikit.widget.TabGroupWidget;

public class FlightRecordSyncDialog extends BaseDialog {
    public interface OnClickListener {
        void aPy();

        void aPz();

        void onClickCancel();

        void onTabChanged(int arg1, int arg2);
    }

    private View dtP;
    private OnClickListener eBp;
    TabGroupWidget syncTabWidget;

    public FlightRecordSyncDialog(Context context0) {
    }

    public FlightRecordSyncDialog(Context context0, int v) {
    }

    protected FlightRecordSyncDialog(Context context0, boolean z, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
    }

    static OnClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordSyncDialog flightRecordSyncDialog0) {
        return flightRecordSyncDialog0.eBp;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnClickListener flightRecordSyncDialog$OnClickListener0) {
    }

    private void initialize(Context context0) {

        class com.dji.industry.pilot.flightrecord.FlightRecordSyncDialog.1 implements OnTabChangeListener {
            final FlightRecordSyncDialog eBq;

            com.dji.industry.pilot.flightrecord.FlightRecordSyncDialog.1(FlightRecordSyncDialog flightRecordSyncDialog0) {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.TabGroupWidget$OnTabChangeListener
            public void onTabChanged(int v, int v1) {
            }
        }

    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(this.dtP);
        this.setCancelable(true);
        this.setCanceledOnTouchOutside(true);
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }

    @OnClick({0x7F0A042B, 0x7F0A0428, 0x7F0A0429})  // id:flight_record_sync_start_btn
    public void onViewClicked(View view0) {
        switch(view0.getId()) {
            case 0x7F0A0428: {  // id:flight_record_sync_cancel_btn
                OnClickListener flightRecordSyncDialog$OnClickListener0 = this.eBp;
                if(flightRecordSyncDialog$OnClickListener0 != null) {
                    flightRecordSyncDialog$OnClickListener0.onClickCancel();
                    return;
                }
                return;
            }
            case 0x7F0A0429: {  // id:flight_record_sync_clear_btn
                OnClickListener flightRecordSyncDialog$OnClickListener1 = this.eBp;
                if(flightRecordSyncDialog$OnClickListener1 != null) {
                    flightRecordSyncDialog$OnClickListener1.aPz();
                    return;
                }
                return;
            }
            case 0x7F0A042B: {  // id:flight_record_sync_start_btn
                OnClickListener flightRecordSyncDialog$OnClickListener2 = this.eBp;
                if(flightRecordSyncDialog$OnClickListener2 != null) {
                    flightRecordSyncDialog$OnClickListener2.aPy();
                    return;
                }
                return;
            }
            default: {
                return;
            }
        }
    }

    public void setCheckedIndex(int v) {
    }
}

