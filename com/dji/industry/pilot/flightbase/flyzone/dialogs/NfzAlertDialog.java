package com.dji.industry.pilot.flightbase.flyzone.dialogs;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ViewAnimator;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pilot.flightbase.flyzone.events.NfzUIEvent.NfzUIEventAction;
import com.dji.industry.pilot.flightbase.flyzone.events.NfzUIEvent;
import com.dji.industry.pilot.flightbase.flyzone.views.NfzAlertView.Type;
import com.dji.industry.pilot.flightbase.flyzone.views.NfzAlertView;
import com.dji.industry.pilot.flightbase.flyzone.views.NfzCustomUnlockAlertView;
import com.dji.industry.pilot.flightbase.flyzone.views.NfzZoneDescView.NfzZoneViewType;
import com.dji.industry.pilot.flightbase.flyzone.views.NfzZoneDescView;
import com.hwangjr.rxbus.RxBus;
import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import java.util.List;

public class NfzAlertDialog extends BaseDialog {
    private View bOP;
    private static boolean dAy;
    NfzAlertView mNfzAlertView;
    NfzZoneDescView mNfzZoneDescView;
    private Unbinder mUnbinder;
    ViewAnimator mViewAnimator;

    public NfzAlertDialog(Context context0) {
    }

    public NfzAlertDialog(Context context0, int v, NfzZoneViewType nfzZoneDescView$NfzZoneViewType0) {
    }

    public NfzAlertDialog(Context context0, View view0, NfzZoneViewType nfzZoneDescView$NfzZoneViewType0) {
    }

    public static void Kkkkkkkkkkkkkkkkkkkkk(Context context0, String s) {
    }

    public static void Kkkkkkkkkkkkkkkkkkkkkk(Context context0, String s) {
    }

    public void Lllllll(List list0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void QB() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QD() {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, NfzZoneViewType nfzZoneDescView$NfzZoneViewType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, View view0, NfzZoneViewType nfzZoneDescView$NfzZoneViewType0) {
        this.bOP = view0;
        this.mUnbinder = ButterKnife.bind(this, this.bOP);
        this.mViewAnimator.setInAnimation(context0, 0x7F01003E);  // anim:slide_right_in
        this.mViewAnimator.setOutAnimation(context0, 0x7F01003D);  // anim:slide_left_out
        this.mNfzZoneDescView.setNfzZoneViewType(nfzZoneDescView$NfzZoneViewType0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, Type nfzAlertView$Type0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, List list0, Type nfzAlertView$Type0) {
        if(NfzAlertDialog.dAy) {
            return;
        }
        View view0 = LayoutInflater.from(context0).inflate(0x7F0D00E1, null, false);  // layout:dialog_nfz_yellow_alert
        ((NfzAlertView)view0.findViewById(0x7F0A08F3)).setViewType(nfzAlertView$Type0);  // id:nfz_alert
        NfzAlertDialog nfzAlertDialog0 = new NfzAlertDialog(context0, view0, NfzZoneViewType.AUTH_ZONE);
        nfzAlertDialog0.Lllllll(list0);
        nfzAlertDialog0.show();
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, List list0, CustomUnlockZone customUnlockZone0, Type nfzAlertView$Type0) {
        if(NfzAlertDialog.dAy) {
            return;
        }
        View view0 = LayoutInflater.from(context0).inflate(0x7F0D00DD, null, false);  // layout:dialog_nfz_custom_zone_alert
        NfzCustomUnlockAlertView nfzCustomUnlockAlertView0 = (NfzCustomUnlockAlertView)view0.findViewById(0x7F0A08F3);  // id:nfz_alert
        nfzCustomUnlockAlertView0.setViewType(nfzAlertView$Type0);
        nfzCustomUnlockAlertView0.setCustomUnlockZone(customUnlockZone0);
        NfzAlertDialog nfzAlertDialog0 = new NfzAlertDialog(context0, view0, NfzZoneViewType.LIMIT_ZONE);
        nfzAlertDialog0.Lllllll(list0);
        nfzAlertDialog0.show();
    }

    public List aug() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void dismiss() {
    }

    @Override  // android.app.Dialog
    public void onAttachedToWindow() {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
        Unbinder unbinder0 = this.mUnbinder;
        if(unbinder0 != null) {
            unbinder0.unbind();
        }
        RxBus.aWN().unregister(this);
        NfzAlertDialog.dAy = false;
        super.onDetachedFromWindow();
    }

    public void onEventNextView(NfzUIEvent nfzUIEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void show() {
    }

    class com.dji.industry.pilot.flightbase.flyzone.dialogs.NfzAlertDialog.1 {
        static final int[] dAz;

        static {
            com.dji.industry.pilot.flightbase.flyzone.dialogs.NfzAlertDialog.1.dAz = new int[NfzUIEventAction.values().length];
            try {
                com.dji.industry.pilot.flightbase.flyzone.dialogs.NfzAlertDialog.1.dAz[NfzUIEventAction.ACTION_NEXT_VIEW.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.dialogs.NfzAlertDialog.1.dAz[NfzUIEventAction.ACTION_PREV_VIEW.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.dialogs.NfzAlertDialog.1.dAz[NfzUIEventAction.ACTION_SHOW_PAGE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.flyzone.dialogs.NfzAlertDialog.1.dAz[NfzUIEventAction.ACTION_DISMISS.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

