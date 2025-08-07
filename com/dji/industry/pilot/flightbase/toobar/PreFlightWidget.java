package com.dji.industry.pilot.flightbase.toobar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.hwangjr.rxbus.RxBus;
import dji.internal.logics.Message.Type;
import dji.internal.logics.Message;
import dji.keysdk.DJIKey;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiFunction;
import java.util.List;

public class PreFlightWidget extends ConstraintLayout implements KeyView {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class StatusType extends Enum {
        public static final enum StatusType ERROR;
        public static final enum StatusType GOOD;
        public static final enum StatusType OFFLINE;
        public static final enum StatusType WARNING;
        private static final StatusType[] exb;
        private final int value;

        static {
        }

        private StatusType(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public int getValue() {
            return this.value;
        }

        public static StatusType valueOf(String s) {
        }

        public static StatusType[] values() {
        }
    }

    private int Dv;
    private KeyPresenter dtQ;
    private DJIKey dzJ;
    private String ewU;
    private StatusType ewV;
    private TextView ewW;
    private ImageView ewX;
    private DJIKey ewY;
    private boolean ewZ;
    protected CompositeDisposable mCompositeDisposable;
    private View.OnClickListener rt;

    public PreFlightWidget(Context context0) {
    }

    public PreFlightWidget(Context context0, AttributeSet attributeSet0) {
    }

    public PreFlightWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void OO000000000(Context context0) {

        class com.dji.industry.pilot.flightbase.toobar.PreFlightWidget.1 implements View.OnClickListener {
            final PreFlightWidget exa;

            com.dji.industry.pilot.flightbase.toobar.PreFlightWidget.1(PreFlightWidget preFlightWidget0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.dji.industry.pilot.flightbase.toobar.PreFlightWidget.2 implements View.OnClickListener {
            final PreFlightWidget exa;

            com.dji.industry.pilot.flightbase.toobar.PreFlightWidget.2(PreFlightWidget preFlightWidget0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
    }

    private StatusType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type message$Type0) {
    }

    private Message Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0, Message message1) throws Exception {
    }

    static View.OnClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreFlightWidget preFlightWidget0) {
    }

    private Message Zzzz(List list0) throws Exception {
        return (list0.isEmpty()) || this.getContext() == null ? new Message(Type.GOOD, null, null) : new Message(Type.ERROR, false, "Unable to take off", 0x80000000L);
    }

    private BiFunction asr() {
    }

    private Observable gn(String s) {
    }

    private void il(String s) {
    }

    private boolean im(String s) {
    }

    public static Message lambda$1SA3uygIelO77pcc04bwTN8dWIg(PreFlightWidget preFlightWidget0, Message message0, Message message1) {
    }

    public static void lambda$7ifNKitATxLPcHog-c_M3lvxH5U(PreFlightWidget preFlightWidget0, Message message0) {
    }

    public static Message lambda$Plj31edBhcdsHLbh5pQZ2vE3L-I(PreFlightWidget preFlightWidget0, List list0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        this.dtQ.onStop();
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
        RxBus.aWN().unregister(this);
        super.onDetachedFromWindow();
    }

    public void onEventUnitChanged(Integer integer0) {
    }

    public void onStatusChange(Message message0) {
    }

    private String pH(int v) {
    }

    @Override  // android.view.View
    public void setOnClickListener(View.OnClickListener view$OnClickListener0) {
        this.rt = view$OnClickListener0;
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

