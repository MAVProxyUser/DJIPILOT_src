package com.dji.industry.pilot.flightbase.checklist.emmc;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import butterknife.OnClick;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout;
import dji.keysdk.DJIKey;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.internal.SlidingDialog;

public class EMMCStatusWidget extends BaseCheckListItemLayout implements KeyView {
    private KeyPresenter drg;
    private DJIKey dug;
    private DJIKey duh;
    private DJIKey dui;
    private DJIKey duj;
    private boolean duk;
    private int dul;
    private SlidingDialog dum;
    private boolean dun;
    private boolean duo;

    public EMMCStatusWidget(Context context0) {
    }

    public EMMCStatusWidget(Context context0, AttributeSet attributeSet0) {
    }

    public EMMCStatusWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    private void Illllllllllllllllllllllll(Boolean boolean0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EMMCStatusWidget eMMCStatusWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EMMCStatusWidget eMMCStatusWidget0, boolean z) {
    }

    private void asD() {
    }

    private void asE() {

        class com.dji.industry.pilot.flightbase.checklist.emmc.EMMCStatusWidget.1 implements OnEventListener {
            final EMMCStatusWidget dup;

            com.dji.industry.pilot.flightbase.checklist.emmc.EMMCStatusWidget.1(EMMCStatusWidget eMMCStatusWidget0) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        }

    }

    private void asF() {
    }

    private void asG() {
    }

    private void init() {
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.asD();
        this.initView();
    }

    private void initView() {
        this.mLogoIv.setBackground(this.getResources().getDrawable(0x7F0803DC));  // drawable:ic_checklist_emmc
        this.mTitleTv.setText("EMMC Remaining Capacity");
        this.mFormatTv.setVisibility(0);
        this.mFormatTv.setEnabled(true);
        this.mFormatTv.setText("Format");
    }

    public static void lambda$gv6CiIDomaqLMfCuPBObWBYa_kk(EMMCStatusWidget eMMCStatusWidget0, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onAttachedToWindow() {
    }

    @OnClick({0x7F0A025B})  // id:checklist_item_format_tv
    public void onClick(View view0) {
        if(view0.getId() == 0x7F0A025B) {  // id:checklist_item_format_tv
            this.asE();
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    private void updateView() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

