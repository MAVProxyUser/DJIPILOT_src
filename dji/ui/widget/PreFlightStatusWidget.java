package dji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import dji.common.bus.LogicEventBus;
import dji.internal.logics.FPVTipLogic.FPVTipEvent;
import dji.internal.logics.LogicManager;
import dji.internal.logics.Message.Type;
import dji.internal.logics.Message;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.android.schedulers.AndroidSchedulers;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.ui.R.drawable;
import dji.ui.base.BaseFrameLayout;
import dji.ui.base.MarqueeTextView;
import dji.ui.model.base.BaseWidgetAppearances;

public class PreFlightStatusWidget extends BaseFrameLayout {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class StatusType extends Enum {
        public static final enum StatusType ERROR;
        public static final enum StatusType GOOD;
        public static final enum StatusType OFFLINE;
        public static final enum StatusType WARNING;
        private static final StatusType[] mVX;
        private final int value;

        static {
        }

        private StatusType(String s, int v, int v1) {
        }

        public int getValue() {
        }

        public static StatusType valueOf(String s) {
            return (StatusType)Enum.valueOf(StatusType.class, s);
        }

        public static StatusType[] values() {
        }
    }

    private String ewU;
    private ImageView ewX;
    private MarqueeTextView mVU;
    private StatusType mVV;
    private BaseWidgetAppearances msQ;

    public PreFlightStatusWidget(Context context0) {
    }

    public PreFlightStatusWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public PreFlightStatusWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.ewU = "";
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
        if(message0 == null) {
            return;
        }
        this.onStatusChange(message0);
    }

    private StatusType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Type message$Type0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreFlightStatusWidget preFlightStatusWidget0, Message message0) {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public void initView(Context context0, AttributeSet attributeSet0, int v) {

        class dji.ui.widget.PreFlightStatusWidget.1 implements View.OnClickListener {
            final PreFlightStatusWidget mVW;

            dji.ui.widget.PreFlightStatusWidget.1(PreFlightStatusWidget preFlightStatusWidget0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class dji.ui.widget.PreFlightStatusWidget.2 implements View.OnClickListener {
            final PreFlightStatusWidget mVW;

            dji.ui.widget.PreFlightStatusWidget.2(PreFlightStatusWidget preFlightStatusWidget0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.isInEditMode()) {
            return;
        }
        LogicManager.getInstance().startFPVTipLogic();
        CompositeSubscription compositeSubscription0 = this.subscription;
        Scheduler scheduler0 = AndroidSchedulers.mainThread();
        dji.ui.widget.PreFlightStatusWidget.3 preFlightStatusWidget$30 = new Action1() {
            final PreFlightStatusWidget mVW;

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FPVTipEvent fPVTipLogic$FPVTipEvent0) {
                PreFlightStatusWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mVW, fPVTipLogic$FPVTipEvent0.getMessage());
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        };
        dji.ui.widget.PreFlightStatusWidget.4 preFlightStatusWidget$40 = new Action1() {
            final PreFlightStatusWidget mVW;

            {
                PreFlightStatusWidget.this = preFlightStatusWidget0;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                this.call(((Throwable)object0));
            }

            public void call(Throwable throwable0) {
            }
        };
        compositeSubscription0.add(LogicEventBus.getInstance().register(FPVTipEvent.class).observeOn(scheduler0).subscribe(preFlightStatusWidget$30, preFlightStatusWidget$40));
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public void onDetachedFromWindow() {
    }

    public void onStatusChange(Message message0) {
        StatusType preFlightStatusWidget$StatusType0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(message0.getType());
        String s = message0.getTitle();
        if(this.mVV != preFlightStatusWidget$StatusType0) {
            this.mVV = preFlightStatusWidget$StatusType0;
            if(preFlightStatusWidget$StatusType0 == StatusType.GOOD) {
                this.ewX.setBackgroundResource(drawable.connected_status);
            }
            else if(preFlightStatusWidget$StatusType0 == StatusType.WARNING) {
                this.ewX.setBackgroundResource(drawable.warning_status);
            }
            else if(preFlightStatusWidget$StatusType0 == StatusType.ERROR) {
                this.ewX.setBackgroundResource(drawable.error_status);
            }
            else {
                this.ewX.setBackgroundResource(drawable.disconnected_status);
            }
        }
        if(!this.ewU.equals(s)) {
            this.ewU = s;
            this.mVU.setText(s);
        }
    }
}

