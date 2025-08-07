package com.dji.industry.pilot.flightbase.checklist.version;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout;
import dji.internal.logics.Message;
import dji.keysdk.DJIKey;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import java.util.List;

public class VersionStatusWidget extends BaseCheckListItemLayout implements KeyView {
    private KeyPresenter drg;
    private DJIKey dsT;
    private Message dxF;
    private boolean mIsConnected;

    public VersionStatusWidget(Context context0) {
        this(context0, null);
    }

    public VersionStatusWidget(Context context0, AttributeSet attributeSet0) {
    }

    public VersionStatusWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private static Message Ooooooo(List list0) throws Exception {
    }

    private Observable Wwwwwwwwwwwwwwwwwwww(String[] arr_s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) throws Exception {
    }

    private static Message Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0, Message message1) throws Exception {
    }

    private BiFunction asr() {
    }

    private void init() {
    }

    public static Message lambda$3wggETLDWd2R4YLvAG2bAVgDG7c(List list0) {
    }

    public static void lambda$Hw1mRRtrgbTnMBbV49iZloctT2A(VersionStatusWidget versionStatusWidget0, Message message0) {
    }

    public static Message lambda$YanLrgFEVDXwid1Yjn02jAoFgAU(Message message0, Message message1) {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onDetachedFromWindow() {
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
        super.onDetachedFromWindow();
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    private void updateVisionStatus() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(this.dsT.equals(dJIKey0)) {
            this.mIsConnected = ((Boolean)object0).booleanValue();
            this.updateVisionStatus();
        }
    }
}

