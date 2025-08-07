package dji.sdk.realname.aircraftbinding;

import com.dji.service.areacode.DJIAreaCodeManger.DJIAreaCodeEvent;
import dji.common.error.DJIError;
import dji.common.realname.AircraftBindingState;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.logics.realname.BindingStateResponse;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.util.NetworkUtils;
import dji.thirdparty.rx.Subscription;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class ServerHandler {
    public interface CachedObjectUpdateListener {
        void onUpdate(String arg1);
    }

    static class SingletonHolder {
        private static final ServerHandler lKz;

        static {
        }

        static ServerHandler dQm() {
        }
    }

    private static final String TAG;
    private Subscription jAa;
    private FlycHandlerListener lKa;
    private ServerInteractor lKf;
    private boolean lKv;
    private CachedObjectUpdateListener lKw;

    private ServerHandler() {
    }

    ServerHandler(dji.sdk.realname.aircraftbinding.ServerHandler.1 serverHandler$10) {
    }

    private void HB() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CachedObject cachedObject0) {
        CachedObjectUpdateListener serverHandler$CachedObjectUpdateListener0 = this.lKw;
        if(serverHandler$CachedObjectUpdateListener0 != null) {
            serverHandler$CachedObjectUpdateListener0.onUpdate(cachedObject0.sn);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CachedObject cachedObject0) {

        class dji.sdk.realname.aircraftbinding.ServerHandler.1 implements CompletionCallbackWith {
            final CachedObject lKx;
            final ServerHandler lKy;

            dji.sdk.realname.aircraftbinding.ServerHandler.1(CachedObject cachedObject0) {
                ServerHandler.this = serverHandler0;
                this.lKx = cachedObject0;
                super();
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CachedObject cachedObject0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BindingStateResponse bindingStateResponse0) {
            }

            public static void lambda$8gGh4ZmTkcPw6QHMjab88N0bgYE(dji.sdk.realname.aircraftbinding.ServerHandler.1 serverHandler$10, CachedObject cachedObject0) {
                serverHandler$10.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cachedObject0);
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, long v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Runnable runnable0, Long long0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftBindingState aircraftBindingState0, String s, CachedObject cachedObject0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServerHandler serverHandler0, AircraftBindingState aircraftBindingState0, String s, CachedObject cachedObject0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServerHandler serverHandler0, CachedObject cachedObject0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServerHandler serverHandler0, Runnable runnable0, long v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CachedObjectUpdateListener serverHandler$CachedObjectUpdateListener0) {
    }

    private void bZu() {
    }

    private boolean dQk() {
        boolean z = NetworkUtils.isOnline();
        if(this.lKv != z) {
            this.lKv = z;
            return true;
        }
        return false;
    }

    private void dQl() {
    }

    public void destroy() {
        this.bZu();
        FlycHandler.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
        this.stopTimer();
    }

    public static ServerHandler getInstance() {
    }

    public void init() {
        if(this.lKf == null) {
            this.lKf = new ServerInteractor();
        }
        FlycHandler.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lKa);
        this.HB();
        this.dQk();
        CacheObjectManager.getInstance().dPT();
        this.dQl();
    }

    public static void lambda$CRprMs4ZJc-41fGMmnRHPEhanBo(ServerHandler serverHandler0, CachedObject cachedObject0) {
    }

    public static void lambda$UaKPLsYkEJen1-dwWE0y6KqZanM(Runnable runnable0, Long long0) {
    }

    public static void lambda$nQlmPV6zvrOT9GIyi2eWpV1QoF8(ServerHandler serverHandler0, String s) {
    }

    private void lh(String s) {
        CachedObject cachedObject0 = CacheObjectManager.getInstance().Ax(s);
        if(cachedObject0 == null) {
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(cachedObject0);
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public void onEvent3BackgroundThread(DJIAreaCodeEvent dJIAreaCodeManger$DJIAreaCodeEvent0) {
        CacheObjectManager.getInstance().dPT();
        this.dQl();
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    private void stopTimer() {
    }
}

