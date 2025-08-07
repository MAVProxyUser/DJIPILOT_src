package dji.ui.widget;

import android.content.Context;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.ActionCallback;
import dji.ui.R.drawable;
import dji.ui.R.id;
import dji.ui.base.DULButtonWidget;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.internal.SlidingDialog;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.ButtonWidgetAppearances;

public class TakeOffWidget extends DULButtonWidget {
    private static final String TAG;
    private boolean areMotorsOn;
    private boolean dmq;
    private SlidingDialog fQf;
    private String flightModeString;
    private boolean isFlying;
    private DJIKey mQM;
    private int mXa;
    private ButtonWidgetAppearances mXc;
    private DJIKey mXe;
    private DJIKey mXf;
    private static final int mXh;
    private int mXj;
    private static final float mXl;
    private boolean mXm;
    private int mXn;
    private int mXo;
    private int mXp;
    private int mXq;
    private static final int mXr;
    private static final int mXs;
    private static final int mXt;
    private DJIKey mXu;
    private DJIKey mXv;

    public TakeOffWidget(Context context0) {
    }

    public TakeOffWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public TakeOffWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Vy(int v) {
        if(this.fQf == null) {
            this.fQf = new SlidingDialog(this.getContext());
            this.fQf.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OnEventListener() {
                final TakeOffWidget mXw;

                @Override  // dji.ui.internal.SlidingDialog$OnEventListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
                }

                @Override  // dji.ui.internal.SlidingDialog$OnEventListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
                }

                @Override  // dji.ui.internal.SlidingDialog$OnEventListener
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
                }
            });
            this.fQf.setOnDismissListener(new DialogInterface.OnDismissListener() {
                final TakeOffWidget mXw;

                @Override  // android.content.DialogInterface$OnDismissListener
                public void onDismiss(DialogInterface dialogInterface0) {
                }
            });
        }
        if(this.fQf != null && !this.fQf.isShowing()) {
            this.mXj = v;
            this.ecT();
        }
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if((this.areMotorsOn) && !this.isFlying) {
            this.wM(false);
            return;
        }
        this.wM(true);
        if(!this.areMotorsOn) {
            this.onTakeOffStatusChange(false);
            return;
        }
        if(this.mXm) {
            this.onLandingStatusChange(true);
            return;
        }
        this.onTakeOffStatusChange(true);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TakeOffWidget takeOffWidget0) {
        takeOffWidget0.ecO();
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TakeOffWidget takeOffWidget0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TakeOffWidget takeOffWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TakeOffWidget takeOffWidget0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TakeOffWidget takeOffWidget0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void ecM() {
    }

    private void ecO() {
    }

    public void ecS() {

        class dji.ui.widget.TakeOffWidget.4 implements ActionCallback {
            final TakeOffWidget mXw;

            dji.ui.widget.TakeOffWidget.4(TakeOffWidget takeOffWidget0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    private void ecT() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        super.initView(context0, attributeSet0, v);
        this.mXn = drawable.leftmenu_dlg_takeoff;
        this.mXo = drawable.leftmenu_dlg_landing;
        this.mXq = drawable.selector_button;
        this.mXp = drawable.leftmenu_dlg_cancel;
        this.msC = this.mXn;
        this.msE = (ImageView)this.findViewById(id.image_button_foreground);
        this.msD = (ImageButton)this.findViewById(id.image_button_background);
        this.msD.setOnClickListener(this);
    }

    public void onCancelLandingActionResult(DJIError dJIError0) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        int v = this.mXa;
        if(v == this.mXp) {
            this.ecM();
            this.performCancelLandingAction();
            return;
        }
        if(v == this.mXo) {
            this.Vy(2);
            return;
        }
        this.Vy(1);
    }

    public void onLandingActionResult(DJIError dJIError0) {
    }

    public void onLandingConfirmedResult(DJIError dJIError0) {
    }

    public void onLandingStatusChange(boolean z) {
    }

    public void onTakeOffActionResult(DJIError dJIError0) {
    }

    public void onTakeOffStatusChange(boolean z) {
    }

    public void performCancelLandingAction() {
        FlightControllerKey flightControllerKey0 = FlightControllerKey.create("CancelAutoLanding");
        if(KeyManager.getInstance() != null) {
            KeyManager.getInstance().performAction(flightControllerKey0, new ActionCallback() {
                final TakeOffWidget mXw;

                @Override  // dji.keysdk.callback.ActionCallback
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.keysdk.callback.ActionCallback
                public void onSuccess() {
                }
            }, new Object[0]);
        }
    }

    public void performLandingAction() {
        FlightControllerKey flightControllerKey0 = FlightControllerKey.create("AutoLanding");
        if(KeyManager.getInstance() != null) {
            KeyManager.getInstance().performAction(flightControllerKey0, new ActionCallback() {
                final TakeOffWidget mXw;

                @Override  // dji.keysdk.callback.ActionCallback
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.keysdk.callback.ActionCallback
                public void onSuccess() {
                }
            }, new Object[0]);
        }
    }

    public void performTakeOffAction() {

        class dji.ui.widget.TakeOffWidget.1 implements ActionCallback {
            final TakeOffWidget mXw;

            dji.ui.widget.TakeOffWidget.1() {
                TakeOffWidget.this = takeOffWidget0;
                super();
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.ActionCallback
            public void onSuccess() {
            }
        }

    }

    public void wM(boolean z) {
    }
}

