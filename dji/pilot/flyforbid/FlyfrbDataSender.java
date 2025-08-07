package dji.pilot.flyforbid;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.forbid.util.NFZLogUtil;
import dji.midware.data.model.P3.DataFlycGetPushRequestLimitUpdate;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.pilot.flyforbid.update.state.FlyfrbDataSendStateMachine;
import java.util.List;
import java.util.concurrent.BlockingQueue;

public class FlyfrbDataSender {
    public interface FrbDataSentListener {
        void onFailure();

        void onSuccess();
    }

    public static class SentDataWrapper {
        public List lwh;
        public FrbDataSentListener lwi;

        public SentDataWrapper() {
        }

        public SentDataWrapper(List list0, FrbDataSentListener flyfrbDataSender$FrbDataSentListener0) {
        }

        public void dKL() {
        }

        public void dKM() {
        }
    }

    private static final String jBI;
    private BlockingQueue lvW;
    private Handler lvX;
    private int lvY;
    private SentDataWrapper lvZ;
    private List lwa;
    private FlyfrbDataSendStateMachine lwb;
    private static final int lwc;
    private static final int lwd;
    private Context mContext;

    public FlyfrbDataSender(Context context0, HandlerThread handlerThread0) {

        class dji.pilot.flyforbid.FlyfrbDataSender.1 implements Handler.Callback {
            final FlyfrbDataSender lwe;

            dji.pilot.flyforbid.FlyfrbDataSender.1(FlyfrbDataSender flyfrbDataSender0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        }

    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbDataSender flyfrbDataSender0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbDataSender flyfrbDataSender0) {
    }

    static SentDataWrapper Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbDataSender flyfrbDataSender0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrbDataSentListener flyfrbDataSender$FrbDataSentListener0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbDataSender flyfrbDataSender0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbDataSender flyfrbDataSender0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, FrbDataSentListener flyfrbDataSender$FrbDataSentListener0) {

        class dji.pilot.flyforbid.FlyfrbDataSender.2 implements DJIDataCallBack {
            final FlyfrbDataSender lwe;
            final FrbDataSentListener lwf;
            final List lwg;
            final int val$index;

            dji.pilot.flyforbid.FlyfrbDataSender.2(int v, FrbDataSentListener flyfrbDataSender$FrbDataSentListener0, List list0) {
                FlyfrbDataSender.this = flyfrbDataSender0;
                this.val$index = v;
                this.lwf = flyfrbDataSender$FrbDataSentListener0;
                this.lwg = list0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                NFZLogUtil.LOGD(("sendFlyForbidDataToMc fail,index=" + this.val$index));
                DJIEventBusUtil.getDefault().post(DataFlycGetPushRequestLimitUpdate.getInstance());
                FrbDataSentListener flyfrbDataSender$FrbDataSentListener0 = this.lwf;
                if(flyfrbDataSender$FrbDataSentListener0 != null) {
                    flyfrbDataSender$FrbDataSentListener0.onFailure();
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, FrbDataSentListener flyfrbDataSender$FrbDataSentListener0) {
    }

    public void dKJ() {
    }

    public void dKK() {
        if(this.lvW != null && !this.lvW.isEmpty()) {
            this.lvZ = (SentDataWrapper)this.lvW.poll();
            this.lwb.sendMessage(0);
        }
    }

    public void onDisconnect() {
    }
}

