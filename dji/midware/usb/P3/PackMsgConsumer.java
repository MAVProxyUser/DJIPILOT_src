package dji.midware.usb.P3;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import com.lmax.disruptor.EventHandler;
import dji.midware.data.config.P3.DJICmdSetBase;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.manager.P3.DataBaseProcessor;
import dji.midware.data.packages.P3.RecvPack;
import dji.midware.interfaces.DJIDataAsyncListener;
import dji.midware.reflect.MidwareToP3Injectable;
import java.lang.reflect.Method;

public class PackMsgConsumer implements EventHandler {
    private static final int MSG_EVENTBUS_POST_TOO_LONG;
    private DataBaseProcessor dataBaseProcessor;
    private static final int kSh;
    private Thread lof;
    private Handler mHandler;
    private MidwareToP3Injectable mToP3Injectable;

    static Thread Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PackMsgConsumer packMsgConsumer0) {
        return packMsgConsumer0.lof;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PackMsgEvent packMsgEvent0, long v, boolean z) throws Exception {
    }

    private boolean isInnerOrDebug() {
        return this.mToP3Injectable != null && ((this.mToP3Injectable.bCN()) || (this.mToP3Injectable.bCQ()));
    }

    @Override  // com.lmax.disruptor.EventHandler
    public void onEvent(Object object0, long v, boolean z) throws Exception {
    }

    private void setMsg(RecvPack recvPack0) {
        if(recvPack0.kIm != null && recvPack0.kIm.cmdIdClass() != null) {
            DJICmdSetBase dJICmdSetBase0 = recvPack0.kIm.cmdIdClass();
            boolean z = dJICmdSetBase0.ID(recvPack0.cmdId);
            if((z) || (dJICmdSetBase0.IC(recvPack0.cmdId))) {
                this.dataBaseProcessor.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recvPack0);
            }
            if(!z) {
                try {
                    DataBase dataBase0 = dJICmdSetBase0.IG(recvPack0.cmdId);
                    if(dataBase0 == null) {
                        Class class0 = dJICmdSetBase0.IF(recvPack0.cmdId);
                        if(class0 == null) {
                            class0 = Class.forName(dJICmdSetBase0.Illllllllllllllllllll(recvPack0.senderType, recvPack0.senderId, recvPack0.cmdId));
                        }
                        Method method0 = class0.getMethod("getInstance");
                        method0.setAccessible(true);
                        dataBase0 = (DataBase)method0.invoke(class0);
                    }
                    if((dataBase0 instanceof DJIDataAsyncListener)) {
                        ((DJIDataAsyncListener)dataBase0).stop();
                        return;
                    }
                    if(this.isInnerOrDebug()) {
                        this.mHandler.sendEmptyMessageDelayed(1, 100L);
                    }
                    dataBase0.outerSetPushRecPack(recvPack0);
                    if(this.isInnerOrDebug()) {
                        this.mHandler.removeMessages(1);
                    }
                }
                catch(Exception unused_ex) {
                }
            }
        }
    }

    class dji.midware.usb.P3.PackMsgConsumer.1 implements Handler.Callback {
        final PackMsgConsumer loh;

        dji.midware.usb.P3.PackMsgConsumer.1(PackMsgConsumer packMsgConsumer0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }

}

