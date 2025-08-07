package com.dji.industry.pilot.flightbase.checklist.electronic;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.diagnostic.hms.HealthManagerService;
import com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout;
import dji.internal.logics.Message;
import dji.keysdk.DJIKey;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import java.util.List;

public class ElectronicStatusWidget extends BaseCheckListItemLayout implements KeyView {
    private static final String TAG;
    private KeyPresenter drg;
    private DJIKey dsT;
    private Message duf;
    private boolean mIsConnected;

    public ElectronicStatusWidget(Context context0) {
    }

    public ElectronicStatusWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ElectronicStatusWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private static Message Ooooooo(List list0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) throws Exception {
    }

    private static Message Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0, Message message1) throws Exception {
    }

    private void asC() {
    }

    private BiFunction asr() {
    }

    private Observable gn(String s) {
        return HealthManagerService.gn(s).map(-..Lambda.ElectronicStatusWidget.g190S2GHJB-m8aUWzaD4YgVikKM.INSTANCE);
    }

    private void init() {
    }

    public static void lambda$WLPLs-ihCMgAZKCYmlkQZOFFXfk(ElectronicStatusWidget electronicStatusWidget0, Message message0) {
    }

    public static Message lambda$g190S2GHJB-m8aUWzaD4YgVikKM(List list0) {
    }

    public static Message lambda$tdqYQTNc2CwJzuoFMf8qXuSXBdg(Message message0, Message message1) {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.init();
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

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

