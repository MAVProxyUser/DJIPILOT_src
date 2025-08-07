package com.dji.industry.pilot.flightbase.checklist.rid;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout;
import com.dji.industry.pilot.flightbase.checklist.ChecklistUtil.Type;
import com.dji.service.areacode.DJIAreaCodeManger.DJIAreaCodeEvent;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.ProductKey;
import dji.midware.util.DJIEventBusUtil;
import dji.sdk.uas.RidWorkingStatusPush;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public final class RidStatusWidget extends BaseCheckListItemLayout implements KeyView {
    public static final class Companion {
        private Companion() {
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker0) {
        }
    }

    private static final String TAG;
    private final KeyPresenter drg;
    private final ProductKey dvN;
    private final ProductKey dvO;
    private final FlightControllerKey dvP;
    private boolean dvQ;
    private boolean dvR;
    private RidWorkingStatusPush dvS;
    private RidWorkingStatusPush dvT;
    private Model dvU;
    private Model dvV;
    private String dvW;
    private String dvX;
    private Type dvY;
    private Type dvZ;
    public static final Companion dwa;
    private HashMap dwb;

    static {
        RidStatusWidget.dwa = new Companion(null);
    }

    public RidStatusWidget(Context context0) {
    }

    public RidStatusWidget(Context context0, AttributeSet attributeSet0) {
    }

    public RidStatusWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public RidStatusWidget(Context context0, AttributeSet attributeSet0, int v, int v1, DefaultConstructorMarker defaultConstructorMarker0) {
    }

    private final void asS() {
    }

    public void asT() {
    }

    public View nc(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.drg.onStart();
        DJIEventBusUtil.getDefault().register(this);
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onDetachedFromWindow() {
        DJIEventBusUtil.getDefault().unregister(this);
        this.drg.onStop();
        super.onDetachedFromWindow();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent3MainThread(DJIAreaCodeEvent dJIAreaCodeManger$DJIAreaCodeEvent0) {
        String s;
        this.dvW = this.dvX;
        if(dJIAreaCodeManger$DJIAreaCodeEvent0 == null) {
            s = "";
        }
        else {
            s = dJIAreaCodeManger$DJIAreaCodeEvent0.areaCode;
            if(s == null) {
                s = "";
            }
        }
        this.dvX = s;
        if((Intrinsics.areEqual(this.dvX, this.dvW) ^ 1) != 0) {
            this.asS();
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

