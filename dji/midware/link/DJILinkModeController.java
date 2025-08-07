package dji.midware.link;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import dji.log.DJILog;
import dji.log.DJILogHelper;
import dji.midware.component.DJIComponentManager.PlatformType;
import dji.midware.component.DJIComponentManager;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataOsdGetPushSdrLinkMode.LinkMode;
import dji.midware.data.model.P3.DataOsdGetPushSdrLinkMode;
import dji.midware.interfaces.DJIDataCallBack;
import java.util.List;

public class DJILinkModeController {
    public interface LinkModeListener {
        void aWW();

        void aWX();
    }

    public static abstract class LinkModeSwitchCallBack implements DJIDataCallBack {
        protected void onLinkModeChanging(LinkMode dataOsdGetPushSdrLinkMode$LinkMode0, LinkMode dataOsdGetPushSdrLinkMode$LinkMode1) {
        }

        protected void onLinkModeSwitchException() {
        }

        protected void onLinkModeSwitchTimeout(int v) {
        }
    }

    class LinkRequestHandler extends Handler {
        final DJILinkModeController kKX;

        public LinkRequestHandler(DJILinkModeController dJILinkModeController0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static final String TAG;
    private static final int jkW;
    private static DJILinkModeController kKG;
    private volatile boolean kKH;
    private volatile boolean kKI;
    private LinkRequestHandler kKJ;
    private LinkMode kKK;
    private LinkMode kKL;
    private LinkModeSwitchCallBack kKM;
    private int kKN;
    private int kKO;
    private static final int kKP;
    private static final int kKQ;
    private static final int kKR;
    private static final int kKS;
    private boolean kKT;
    private List kKU;
    private HandlerThread mHandlerThread;
    private int mReceiverId;
    private int mReceiverType;

    static {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILinkModeController dJILinkModeController0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILinkModeController dJILinkModeController0) {
        return dJILinkModeController0.kKO;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkMode dataOsdGetPushSdrLinkMode$LinkMode0) {
        DJILog.logWriteD(DJILinkModeController.TAG, "checkLinkState platformType = " + DJIComponentManager.getInstance().dmC(), DJILinkModeController.TAG);
        if(DJIComponentManager.getInstance().dmC() == PlatformType.None) {
            return;
        }
        if(dataOsdGetPushSdrLinkMode$LinkMode0 == LinkMode.REVERSE && !this.kKH && !this.kKI && (this.kKT)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LinkModeSwitchCallBack() {
                final DJILinkModeController kKX;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
        }
        for(Object object0: this.kKU) {
            LinkModeListener dJILinkModeController$LinkModeListener0 = (LinkModeListener)object0;
            if(dataOsdGetPushSdrLinkMode$LinkMode0 == LinkMode.NORMAL) {
                dJILinkModeController$LinkModeListener0.aWW();
                continue;
            }
            if(dataOsdGetPushSdrLinkMode$LinkMode0 != LinkMode.REVERSE) {
                continue;
            }
            dJILinkModeController$LinkModeListener0.aWX();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkMode dataOsdGetPushSdrLinkMode$LinkMode0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILinkModeController dJILinkModeController0, LinkMode dataOsdGetPushSdrLinkMode$LinkMode0, int v) {
        dJILinkModeController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataOsdGetPushSdrLinkMode$LinkMode0, v);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkModeListener dJILinkModeController$LinkModeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkModeSwitchCallBack dJILinkModeController$LinkModeSwitchCallBack0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkMode dataOsdGetPushSdrLinkMode$LinkMode0, int v) {

        class dji.midware.link.DJILinkModeController.1 implements DJIDataCallBack {
            final LinkMode kKV;
            final int kKW;
            final DJILinkModeController kKX;

            dji.midware.link.DJILinkModeController.1(DJILinkModeController dJILinkModeController0, LinkMode dataOsdGetPushSdrLinkMode$LinkMode0, int v) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILinkModeController dJILinkModeController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILinkModeController dJILinkModeController0, LinkMode dataOsdGetPushSdrLinkMode$LinkMode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILinkModeController dJILinkModeController0, LinkMode dataOsdGetPushSdrLinkMode$LinkMode0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkModeListener dJILinkModeController$LinkModeListener0) {
        this.kKU.add(dJILinkModeController$LinkModeListener0);
        if(DataOsdGetPushSdrLinkMode.getInstance().getLinkMode() == LinkMode.NORMAL) {
            dJILinkModeController$LinkModeListener0.aWW();
            return;
        }
        if(DataOsdGetPushSdrLinkMode.getInstance().getLinkMode() == LinkMode.REVERSE) {
            dJILinkModeController$LinkModeListener0.aWX();
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkModeSwitchCallBack dJILinkModeController$LinkModeSwitchCallBack0) {
    }

    static String access$300() {
    }

    public void cI(int v, int v1) {
    }

    public DJILinkModeController cJ(int v, int v1) {
    }

    public static void destroy() {
    }

    public boolean dyJ() {
    }

    public boolean dyK() {
    }

    private void dyL() {
    }

    private void dyM() {
        DJILogHelper.getInstance().LOGD(DJILinkModeController.TAG, "翻转超时，当前模式为：" + this.kKK);
        this.kKI = false;
        this.kKL = null;
        LinkModeSwitchCallBack dJILinkModeController$LinkModeSwitchCallBack0 = this.kKM;
        if(dJILinkModeController$LinkModeSwitchCallBack0 != null) {
            dJILinkModeController$LinkModeSwitchCallBack0.onFailure(Ccode.TIMEOUT);
        }
        LinkRequestHandler dJILinkModeController$LinkRequestHandler0 = this.kKJ;
        if(dJILinkModeController$LinkRequestHandler0 != null) {
            dJILinkModeController$LinkRequestHandler0.removeMessages(4);
        }
        this.kKM = null;
    }

    public LinkMode dyN() {
        return this.kKK;
    }

    public boolean dyO() {
        return this.kKI;
    }

    public static DJILinkModeController getInstance() {
    }

    public void onEvent3BackgroundThread(PlatformType dJIComponentManager$PlatformType0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushSdrLinkMode dataOsdGetPushSdrLinkMode0) {
    }

    private void release() {
    }

    public void uD(boolean z) {
    }

    class dji.midware.link.DJILinkModeController.3 {
        static final int[] kKY;

        static {
            dji.midware.link.DJILinkModeController.3.kKY = new int[LinkMode.values().length];
            try {
                dji.midware.link.DJILinkModeController.3.kKY[LinkMode.NORMAL.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.link.DJILinkModeController.3.kKY[LinkMode.REVERSE.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.link.DJILinkModeController.3.kKY[LinkMode.CHANGING.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.link.DJILinkModeController.3.kKY[LinkMode.OTHER.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

