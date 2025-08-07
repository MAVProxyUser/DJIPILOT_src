package com.dji.active.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dji.active.ActivateStatusListener;
import com.dji.active.ActivateUtils;
import com.dji.active.DeviceCheckStatus;
import com.dji.active.DeviceCheckViewInterface;
import com.dji.active.IActiveInject;
import com.dji.active.R.string;
import com.dji.active.controller.DJICareManager.ResultCallBack;
import com.dji.active.controller.DJICareManager;
import com.dji.realname.bean.DJIVerifyPhoneModel;
import com.dji.realname.controller.DJIVerifyPhoneManager.CheckSnPhoneCallback;
import com.dji.realname.controller.DJIVerifyPhoneManager.SnPhoneStatus;
import com.dji.realname.controller.DJIVerifyPhoneManager;
import com.dji.realname.protocol.PhoneVerifyProtocolBox.VerifyPhoneCallBack;
import com.dji.realname.protocol.PhoneVerifyProtocolBox;
import com.dji.service.areacode.AreaCodeStrategy;
import com.dji.service.areacode.DJIAreaCodeManger.DJIAreaCodeCallback;
import dji.common.error.DJIError;
import dji.log.DJILog;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.data.config.P3.ProductType;
import dji.sdksharedlib.listener.DJISetCallback;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

public abstract class BaseActivateAccountView extends ConstraintLayout implements View.OnClickListener, ActivateStatusListener {
    static class ActivateHandler extends Handler {
        private WeakReference bNG;

        public ActivateHandler(BaseActivateAccountView baseActivateAccountView0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class ActiveState extends Enum {
        public static final enum ActiveState bNH;
        public static final enum ActiveState bNI;
        public static final enum ActiveState bNJ;
        public static final enum ActiveState bNK;
        public static final enum ActiveState bNL;
        public static final enum ActiveState bNM;
        private static final ActiveState[] bNN;

        static {
            ActiveState.bNH = new ActiveState("INIT", 0);
            ActiveState.bNI = new ActiveState("NEED_SERVER", 1);
            ActiveState.bNJ = new ActiveState("NEED_DEVICE", 2);
            ActiveState.bNK = new ActiveState("NEED_PAYLOAD_SERVER", 3);
            ActiveState.bNL = new ActiveState("NEED_PAYLOAD_DEVICE", 4);
            ActiveState.bNM = new ActiveState("FINISH", 5);
            ActiveState.bNN = new ActiveState[]{ActiveState.bNH, ActiveState.bNI, ActiveState.bNJ, ActiveState.bNK, ActiveState.bNL, ActiveState.bNM};
        }

        private ActiveState(String s, int v) {
            super(s, v);
        }

        public static ActiveState valueOf(String s) {
            return (ActiveState)Enum.valueOf(ActiveState.class, s);
        }

        public static ActiveState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class RealNameBindType extends Enum {
        public static final enum RealNameBindType bNO;
        public static final enum RealNameBindType bNP;
        public static final enum RealNameBindType bNQ;
        public static final enum RealNameBindType bNR;
        public static final enum RealNameBindType bNS;
        public static final enum RealNameBindType bNT;
        private static final RealNameBindType[] bNU;

        static {
            RealNameBindType.bNO = new RealNameBindType("UNKNOWN", 0);
            RealNameBindType.bNP = new RealNameBindType("NOT_NEED", 1);
            RealNameBindType.bNQ = new RealNameBindType("NEED_VER_PHONE", 2);
            RealNameBindType.bNR = new RealNameBindType("LOGIN_BY_PHONE", 3);
            RealNameBindType.bNS = new RealNameBindType("VER_BY_HISTORY", 4);
            RealNameBindType.bNT = new RealNameBindType("BIND_FINISH", 5);
            RealNameBindType.bNU = new RealNameBindType[]{RealNameBindType.bNO, RealNameBindType.bNP, RealNameBindType.bNQ, RealNameBindType.bNR, RealNameBindType.bNS, RealNameBindType.bNT};
        }

        private RealNameBindType(String s, int v) {
        }

        public static RealNameBindType valueOf(String s) {
            return (RealNameBindType)Enum.valueOf(RealNameBindType.class, s);
        }

        public static RealNameBindType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class TaskType extends Enum {
        public static final enum TaskType bNV;
        public static final enum TaskType bNW;
        public static final enum TaskType bNX;
        public static final enum TaskType bNY;
        public static final enum TaskType bNZ;
        public static final enum TaskType bOa;
        private static final TaskType[] bOb;
        int id;
        boolean isFinish;

        static {
        }

        private TaskType(String s, int v, int v1) {
            super(s, v);
            this.isFinish = true;
            this.id = v1;
        }

        public TaskType[] Jl() {
        }

        public static TaskType getFirstUndoTask() {
        }

        public static void reset() {
            TaskType[] arr_baseActivateAccountView$TaskType = TaskType.values();
            for(int v = 0; v < arr_baseActivateAccountView$TaskType.length; ++v) {
                arr_baseActivateAccountView$TaskType[v].isFinish = false;
            }
        }

        public static TaskType valueOf(String s) {
        }

        public static TaskType[] values() {
        }
    }

    private static final String TAG;
    IActiveInject activeInject;
    protected MainTopViewControl bJH;
    public boolean bNh;
    public boolean bNi;
    private String bNj;
    protected boolean bNk;
    protected boolean bNl;
    protected TextView bNm;
    protected TextView bNn;
    protected View bNo;
    protected Button bNp;
    protected ActiveState bNq;
    boolean bNr;
    protected static final int bNs;
    private RealNameBindType bNt;
    private VerifyPhoneCallBack bNu;
    DJIVerifyPhoneModel bNv;
    protected Dialog mDialog;
    private Handler mHandler;
    protected TextView mTvTitle;

    static {
    }

    public BaseActivateAccountView(Context context0, AttributeSet attributeSet0) {
    }

    protected void A(boolean z) {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FF() {
        return false;
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FG() {
        this.bNl = false;
        return false;
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FH() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FI() {
        this.bNl = true;
        if(!ActivateUtils.Illlllllllllll(this.getContext()) && (this.bNk)) {
            this.Jc();
        }
        this.bNk = false;
        this.updateView();
        return true;
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FJ() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FK() {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public boolean FL() {
    }

    protected void IS() {

        class com.dji.active.ui.BaseActivateAccountView.13 implements DialogInterface.OnClickListener {
            final BaseActivateAccountView bNw;

            com.dji.active.ui.BaseActivateAccountView.13(BaseActivateAccountView baseActivateAccountView0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    private boolean IZ() {
    }

    protected abstract void Ie();

    public abstract void If();

    private void Ja() {

        class com.dji.active.ui.BaseActivateAccountView.8 implements DialogInterface.OnClickListener {
            final BaseActivateAccountView bNw;

            com.dji.active.ui.BaseActivateAccountView.8() {
                BaseActivateAccountView.this = baseActivateAccountView0;
                super();
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }


        class com.dji.active.ui.BaseActivateAccountView.9 implements DialogInterface.OnClickListener {
            final BaseActivateAccountView bNw;

            com.dji.active.ui.BaseActivateAccountView.9(BaseActivateAccountView baseActivateAccountView0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    private boolean Jb() {
        if(this.bNt == RealNameBindType.bNT) {
            return true;
        }
        this.A(false);
        DJIVerifyPhoneModel dJIVerifyPhoneModel0 = DJIVerifyPhoneManager.getInstance().bZw();
        if((this.bNh) && (this.activeInject.Gu()) && this.bNt == RealNameBindType.bNR) {
            this.bNp.setText(string.v2_active_uploading);
            PhoneVerifyProtocolBox.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getSn(), this.bNu);
            return false;
        }
        if((this.bNh) && this.bNt == RealNameBindType.bNS) {
            this.bNp.setText(string.v2_active_uploading);
            PhoneVerifyProtocolBox.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getSn(), dJIVerifyPhoneModel0.verifyPhone, DJIVerifyPhoneManager.getInstance().bZD(), this.bNu);
            return false;
        }
        if((this.bNh) && this.bNt == RealNameBindType.bNQ) {
            this.bNp.setText(string.v2_active_uploading);
            PhoneVerifyProtocolBox.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIVerifyPhoneModel0.verifyPhone, "86", this.getSn(), DJIVerifyPhoneManager.getInstance().bZD(), this.bNu);
            return false;
        }
        return true;
    }

    protected void Jc() {

        class com.dji.active.ui.BaseActivateAccountView.10 implements DialogInterface.OnClickListener {
            final BaseActivateAccountView bNw;

            com.dji.active.ui.BaseActivateAccountView.10(BaseActivateAccountView baseActivateAccountView0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
                dialogInterface0.dismiss();
            }
        }

    }

    public boolean Jd() {

        class com.dji.active.ui.BaseActivateAccountView.11 implements DialogInterface.OnClickListener {
            final BaseActivateAccountView bNw;

            com.dji.active.ui.BaseActivateAccountView.11(BaseActivateAccountView baseActivateAccountView0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    protected void Je() {
    }

    protected void Jf() {
    }

    protected void Jg() {
    }

    protected void Jh() {
    }

    public void Ji() {
    }

    private void Jj() {

        class com.dji.active.ui.BaseActivateAccountView.14 implements DJISetCallback {
            final BaseActivateAccountView bNw;

            com.dji.active.ui.BaseActivateAccountView.14(BaseActivateAccountView baseActivateAccountView0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                DJILog.logWriteE("BaseActivateAccountView", " set MAX_FLIGHT_RADIUS_LIMITATION_ENABLED value fail!", "active");
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {

                class com.dji.active.ui.BaseActivateAccountView.14.1 implements DJISetCallback {
                    final com.dji.active.ui.BaseActivateAccountView.14 bND;

                    com.dji.active.ui.BaseActivateAccountView.14.1(com.dji.active.ui.BaseActivateAccountView.14 baseActivateAccountView$140) {
                    }

                    @Override  // dji.sdksharedlib.listener.DJISetCallback
                    public void onFails(DJIError dJIError0) {
                    }

                    @Override  // dji.sdksharedlib.listener.DJISetCallback
                    public void onSuccess() {
                        DJILog.logWriteI(BaseActivateAccountView.Jk(), " set MAX_FLIGHT_RADIUS value success!", "active");
                    }
                }

            }
        }

    }

    // String Decryptor: 1 succeeded, 0 failed
    static String Jk() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(int v, String s) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object) {
        ActivateUtils.log(("getIsNeedVerPhone=" + this.activeInject.Wwwwwwwwwwwwwwwwwwwwwwww(null) + " pType=" + this.getProductType()));
        if((this.activeInject.Wwwwwwwwwwwwwwwwwwwwwwww(this.getProductType())) && !ActivateDataManager.getInstance().IA()) {
            DJIVerifyPhoneManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getSn(), new CheckSnPhoneCallback() {
                final BaseActivateAccountView bNw;

                {
                    BaseActivateAccountView.this = baseActivateAccountView0;
                    super();
                }

                @Override  // com.dji.realname.controller.DJIVerifyPhoneManager$CheckSnPhoneCallback
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object[] arr_object) {
                }

                @Override  // com.dji.realname.controller.DJIVerifyPhoneManager$CheckSnPhoneCallback
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneModel dJIVerifyPhoneModel0, Object[] arr_object) {
                    ActivateUtils.log("csp success");
                    BaseActivateAccountView.this.bNv = dJIVerifyPhoneModel0;
                    if(dJIVerifyPhoneModel0.status != SnPhoneStatus.BindOk && dJIVerifyPhoneModel0.status != SnPhoneStatus.NeedBind && dJIVerifyPhoneModel0.status != SnPhoneStatus.NeedBindLock) {
                        BaseActivateAccountView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseActivateAccountView.this, RealNameBindType.bNT);
                    }
                    else {
                        BaseActivateAccountView.this.bNh = true;
                        BaseActivateAccountView.this.Ie();
                    }
                    TaskType.bNV.isFinish = true;
                    BaseActivateAccountView.this.z(false);
                }
            }, arr_object);
            return;
        }
        this.bNt = RealNameBindType.bNT;
        TaskType.bNV.isFinish = true;
        this.z(false);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseActivateAccountView baseActivateAccountView0) {
    }

    static RealNameBindType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseActivateAccountView baseActivateAccountView0, RealNameBindType baseActivateAccountView$RealNameBindType0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseActivateAccountView baseActivateAccountView0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1, DialogInterface.OnClickListener dialogInterface$OnClickListener0, DialogInterface.OnClickListener dialogInterface$OnClickListener1) {

        class com.dji.active.ui.BaseActivateAccountView.12 implements Runnable {
            final int bNA;
            final DialogInterface.OnClickListener bNB;
            final BaseActivateAccountView bNw;
            final String bNx;
            final int bNy;
            final DialogInterface.OnClickListener bNz;

            com.dji.active.ui.BaseActivateAccountView.12(BaseActivateAccountView baseActivateAccountView0, String s, int v, DialogInterface.OnClickListener dialogInterface$OnClickListener0, int v1, DialogInterface.OnClickListener dialogInterface$OnClickListener1) {
            }

            @Override
            public void run() {
                Activity activity0 = (Activity)this.bNw.getContext();
                if((this.bNw.bNl) && !this.bNw.bNi && activity0 != null && !activity0.isFinishing()) {
                    this.bNw.bNi = true;
                    ActivateCommonDialog activateCommonDialog0 = new ActivateCommonDialog(this.bNw.getContext());
                    activateCommonDialog0.ar(this.bNw.eJ(string.v2_activate_activate)).as(this.bNx).eG(this.bNy).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bNz).eH(this.bNA).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bNB);
                    Dialog dialog0 = activateCommonDialog0.Io();
                    dialog0.setOnCancelListener(new DialogInterface.OnCancelListener() {
                        final com.dji.active.ui.BaseActivateAccountView.12 bNC;

                        {
                            com.dji.active.ui.BaseActivateAccountView.12.this = baseActivateAccountView$120;
                            super();
                        }

                        @Override  // android.content.DialogInterface$OnCancelListener
                        public void onCancel(DialogInterface dialogInterface0) {
                        }
                    });
                    dialog0.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        final com.dji.active.ui.BaseActivateAccountView.12 bNC;

                        @Override  // android.content.DialogInterface$OnDismissListener
                        public void onDismiss(DialogInterface dialogInterface0) {
                        }
                    });
                    dialog0.setCancelable(false);
                    this.bNw.mDialog = dialog0;
                }
            }
        }

    }

    public void aC(String s) {
    }

    protected String eJ(int v) {
    }

    private void getAccountHistory() {

        class com.dji.active.ui.BaseActivateAccountView.3 implements VerifyPhoneCallBack {
            final BaseActivateAccountView bNw;

            com.dji.active.ui.BaseActivateAccountView.3(BaseActivateAccountView baseActivateAccountView0) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void eN(int v) {
            }
        }

    }

    private void getCC() {

        class com.dji.active.ui.BaseActivateAccountView.6 implements DJIAreaCodeCallback {
            final String bNF;
            final BaseActivateAccountView bNw;

            com.dji.active.ui.BaseActivateAccountView.6(BaseActivateAccountView baseActivateAccountView0, String s) {
            }

            @Override  // com.dji.service.areacode.DJIAreaCodeManger$DJIAreaCodeCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AreaCodeStrategy areaCodeStrategy0) {
            }

            @Override  // com.dji.service.areacode.DJIAreaCodeManger$DJIAreaCodeCallback
            public void onFailure(int v) {
                ActivateUtils.log("set cc on failure");
                this.bNw.setCC("us");
            }
        }

    }

    private void getDJICare() {
        ActivateUtils.log("getDJICare");
        String s = this.getSn();
        ProductType productType0 = this.getProductType();
        com.dji.active.ui.BaseActivateAccountView.5 baseActivateAccountView$50 = new ResultCallBack() {
            final BaseActivateAccountView bNw;

            @Override  // com.dji.active.controller.DJICareManager$ResultCallBack
            public void HC() {
            }

            @Override  // com.dji.active.controller.DJICareManager$ResultCallBack
            public void onFailure(Throwable throwable0, int v, String s) {
            }

            @Override  // com.dji.active.controller.DJICareManager$ResultCallBack
            public void onSuccess(String s) {
            }
        };
        DJICareManager.instance.getCanShowDJICare(s, productType0, baseActivateAccountView$50);
    }

    private void getDeviceCheck() {

        class com.dji.active.ui.BaseActivateAccountView.4 implements DeviceCheckViewInterface {
            final BaseActivateAccountView bNw;

            com.dji.active.ui.BaseActivateAccountView.4(BaseActivateAccountView baseActivateAccountView0) {
            }

            @Override  // com.dji.active.DeviceCheckViewInterface
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceCheckStatus deviceCheckStatus0) {

                class com.dji.active.ui.BaseActivateAccountView.4.1 implements DialogInterface.OnClickListener {
                    final com.dji.active.ui.BaseActivateAccountView.4 bNE;

                    com.dji.active.ui.BaseActivateAccountView.4.1(com.dji.active.ui.BaseActivateAccountView.4 baseActivateAccountView$40) {
                    }

                    @Override  // android.content.DialogInterface$OnClickListener
                    public void onClick(DialogInterface dialogInterface0, int v) {
                    }
                }


                class com.dji.active.ui.BaseActivateAccountView.4.2 implements DialogInterface.OnClickListener {
                    final com.dji.active.ui.BaseActivateAccountView.4 bNE;

                    com.dji.active.ui.BaseActivateAccountView.4.2(com.dji.active.ui.BaseActivateAccountView.4 baseActivateAccountView$40) {
                    }

                    @Override  // android.content.DialogInterface$OnClickListener
                    public void onClick(DialogInterface dialogInterface0, int v) {
                    }
                }


                class com.dji.active.ui.BaseActivateAccountView.4.3 implements DialogInterface.OnClickListener {
                    final com.dji.active.ui.BaseActivateAccountView.4 bNE;

                    com.dji.active.ui.BaseActivateAccountView.4.3(com.dji.active.ui.BaseActivateAccountView.4 baseActivateAccountView$40) {
                    }

                    @Override  // android.content.DialogInterface$OnClickListener
                    public void onClick(DialogInterface dialogInterface0, int v) {
                    }
                }

            }

            @Override  // com.dji.active.DeviceCheckViewInterface
            public boolean ew(int v) {
                ActivateUtils.log(("dc fail =" + v));
                this.bNw.Wwwwwwwwwwwwwwwwwwwwwwwww(v, "DC fail");
                return false;
            }
        }

    }

    protected abstract ProductType getProductType();

    protected abstract String getSn();

    protected void initView() {
    }

    protected abstract void n(boolean arg1);

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEvent3MainThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    private void setCC(String s) {

        class com.dji.active.ui.BaseActivateAccountView.7 implements Runnable {
            final String bNF;
            final BaseActivateAccountView bNw;

            com.dji.active.ui.BaseActivateAccountView.7(BaseActivateAccountView baseActivateAccountView0, String s) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.dji.active.ActivateStatusListener
    public void setMainTopViewControl(MainTopViewControl mainTopViewControl0) {
    }

    public void updateView() {
    }

    protected boolean z(boolean z) {
    }

    class com.dji.active.ui.BaseActivateAccountView.1 implements VerifyPhoneCallBack {
        final BaseActivateAccountView bNw;

        com.dji.active.ui.BaseActivateAccountView.1(BaseActivateAccountView baseActivateAccountView0) {
        }

        @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {
        }

        @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
        public void eN(int v) {
        }
    }

}

