package com.dji.industry.pilot.flightbase.setting.rc.professional;

import android.content.Context;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View.OnFocusChangeListener;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.utils.RxBusUtil;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import com.dji.industry.pilot.view.CommonLoadingDialog;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.thread.EventThread;
import dji.internal.RcC3SdrUsersConfigHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;

public class RcProEditUserDialog extends BaseDialog implements DialogInterface.OnDismissListener, View.OnClickListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Event extends Enum {
        public static final enum Event DISMISS;
        private static final Event[] epk;

        static {
        }

        private Event(String s, int v) {
        }

        public static Event valueOf(String s) {
            return (Event)Enum.valueOf(Event.class, s);
        }

        public static Event[] values() {
        }
    }

    private CommonLoadingDialog eoC;
    private RcProUserItemView[] eoU;
    private ImageButton eoV;
    private ImageButton eoW;
    private ImageButton eoX;
    private ImageButton eoY;
    private Button eoZ;
    private RcC3SdrUsersConfigHelper eox;
    private Button epa;
    private ImageView epb;
    private boolean epc;
    private int epd;

    protected RcProEditUserDialog(Context context0) {
    }

    public void Ik() {
        String[] arr_s = this.eox.cVE();
        if(arr_s == null) {
            return;
        }
        for(int v = 0; v < 5; ++v) {
            this.eoU[v].setUsername((v >= arr_s.length ? "" : arr_s[v]));
        }
        if(arr_s.length >= 5) {
            this.eoV.setImageAlpha(102);
            this.eoV.setClickable(false);
            this.eoV.setFocusable(false);
            return;
        }
        this.eoV.setImageAlpha(0xFF);
        this.eoV.setClickable(true);
        this.eoV.setFocusable(true);
    }

    private void SY() {
    }

    static RcC3SdrUsersConfigHelper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProEditUserDialog rcProEditUserDialog0) {
    }

    static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProEditUserDialog rcProEditUserDialog0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProEditUserDialog rcProEditUserDialog0) {
    }

    private void aLb() {
        if(this.eoC != null && (this.eoC.isShowing())) {
            this.eoC.dismiss();
        }
    }

    private void aLc() {
    }

    private void aLd() {
        this.Ik();
        this.eoV.setVisibility(0);
        this.eoW.setVisibility(0);
        this.eoZ.setVisibility(8);
        this.epa.setVisibility(8);
        this.epa.setTextColor(this.getContext().getResources().getColor(0x7F060332));  // color:setting_ui_rc_pro_text_disable
        this.epa.setClickable(false);
        this.epa.setFocusable(false);
    }

    private void aLe() {
    }

    private void aLf() {
    }

    private boolean aLg() {

        class com.dji.industry.pilot.flightbase.setting.rc.professional.RcProEditUserDialog.2 implements DJIDataCallBack {
            final RcProEditUserDialog epf;

            com.dji.industry.pilot.flightbase.setting.rc.professional.RcProEditUserDialog.2(RcProEditUserDialog rcProEditUserDialog0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {

                class com.dji.industry.pilot.flightbase.setting.rc.professional.RcProEditUserDialog.2.1 implements Runnable {
                    final com.dji.industry.pilot.flightbase.setting.rc.professional.RcProEditUserDialog.2 epg;

                    com.dji.industry.pilot.flightbase.setting.rc.professional.RcProEditUserDialog.2.1(com.dji.industry.pilot.flightbase.setting.rc.professional.RcProEditUserDialog.2 rcProEditUserDialog$20) {
                    }

                    @Override
                    public void run() {
                        RcProEditUserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epg.epf);
                        this.epg.epf.Ik();
                        Toast.makeText(this.epg.epf.getContext(), 0x7F111C67, 0).show();  // string:setting_ui_set_fails "Last Settings\' Change failed. Try again later."
                    }
                }

            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                RcProEditUserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epf);
                this.epf.Ik();
            }
        }

    }

    private void aLh() {

        class com.dji.industry.pilot.flightbase.setting.rc.professional.RcProEditUserDialog.3 implements DJIDataCallBack {
            final RcProEditUserDialog epf;
            final String eph;
            final String epi;

            com.dji.industry.pilot.flightbase.setting.rc.professional.RcProEditUserDialog.3(RcProEditUserDialog rcProEditUserDialog0, String s, String s1) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                RcProEditUserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epf).Mmmmmmmmmmm(this.eph, this.epi);
                RcProEditUserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epf).postDelayed(new Runnable() {
                    final com.dji.industry.pilot.flightbase.setting.rc.professional.RcProEditUserDialog.3 epj;

                    @Override
                    public void run() {
                    }
                }, 100L);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void aLi() {
        int v;
        for(v = 0; v < 5 && this.eoU[v].getMode() != Mode.NONE; ++v) {
        }
        if(v < 5 && this.eoU[v].getMode() == Mode.NONE) {
            this.eox.aLi();
        }
        this.Ik();
    }

    private void aLj() {

        class com.dji.industry.pilot.flightbase.setting.rc.professional.RcProEditUserDialog.4 implements OnClickListener {
            final RcProEditUserDialog epf;

            com.dji.industry.pilot.flightbase.setting.rc.professional.RcProEditUserDialog.4(RcProEditUserDialog rcProEditUserDialog0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    private void aLk() {
    }

    private void initView() {

        class com.dji.industry.pilot.flightbase.setting.rc.professional.RcProEditUserDialog.1 implements View.OnFocusChangeListener {
            final RcProUserItemView epe;
            final RcProEditUserDialog epf;

            com.dji.industry.pilot.flightbase.setting.rc.professional.RcProEditUserDialog.1(RcProUserItemView rcProUserItemView0) {
                RcProEditUserDialog.this = rcProEditUserDialog0;
                this.epe = rcProUserItemView0;
                super();
            }

            @Override  // android.view.View$OnFocusChangeListener
            public void onFocusChange(View view0, boolean z) {
            }
        }

    }

    @Override  // android.app.Dialog
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        RxBusUtil.register(this);
        this.epc = true;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        switch(view0.getId()) {
            case 0x7F0A0DF0: {  // id:setting_ui_rc_pro_add_user_btn
                this.aLi();
                return;
            }
            case 0x7F0A0DF1: {  // id:setting_ui_rc_pro_apply_btn
                if(this.eoU[0].getMode() == Mode.EDIT) {
                    this.aLh();
                    return;
                }
                if(this.eoU[0].getMode() == Mode.SELECT && (this.aLg())) {
                    this.aLf();
                    return;
                }
                return;
            }
            case 0x7F0A0DF5: {  // id:setting_ui_rc_pro_cancel_btn
                this.aLf();
                return;
            }
            case 0x7F0A0DFB: {  // id:setting_ui_rc_pro_delete_user_btn
                this.aLe();
                return;
            }
            case 0x7F0A0DFD: {  // id:setting_ui_rc_pro_file_in_btn
                this.aLj();
                return;
            }
            case 0x7F0A0DFE: {  // id:setting_ui_rc_pro_file_out_btn
                this.aLk();
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }

    @Override  // android.content.DialogInterface$OnDismissListener
    public void onDismiss(DialogInterface dialogInterface0) {

        class com.dji.industry.pilot.flightbase.setting.rc.professional.RcProEditUserDialog.5 implements DJIDataCallBack {
            final RcProEditUserDialog epf;

            com.dji.industry.pilot.flightbase.setting.rc.professional.RcProEditUserDialog.5(RcProEditUserDialog rcProEditUserDialog0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                RcProEditUserDialog.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.epf);
                ToastBox.iT(0x7F111C67);  // string:setting_ui_set_fails "Last Settings\' Change failed. Try again later."
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void onEventCloseDialog(Boolean boolean0) {
    }

    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void onEventSelectFile(RcProSelectFileDialog rcProSelectFileDialog0) {
        this.Ik();
    }

    public void onEventUserItem(com.dji.industry.pilot.flightbase.setting.rc.professional.RcProUserItemView.Event rcProUserItemView$Event0) {
    }

    public void onEventUserItemMode(Mode rcProUserItemView$Mode0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void show() {
    }
}

