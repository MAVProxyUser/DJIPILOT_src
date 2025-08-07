package dji.internal.network;

import dji.internal.gdpr.DJIPrivacyManager;
import dji.midware.util.NetworkUtils;
import java.util.List;

public class RemoteServerController {
    static class LazyHolder {
        private static final RemoteServerController jGH;

        static {
            LazyHolder.jGH = new RemoteServerController();
        }

        static RemoteServerController deK() {
        }
    }

    private static final String TAG;
    private static RemoteService jGG;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0) {
        if((NetworkUtils.isOnline()) && (DJIPrivacyManager.getInstance().cZO())) {
            RemoteServerController.jGG.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, s1, baseRemoteService$SDKRemoteServiceCallback0);
            return;
        }
        baseRemoteService$SDKRemoteServiceCallback0.onFailure();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0) {
        if(NetworkUtils.isOnline()) {
            RemoteServerController.jGG.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, s2, baseRemoteService$SDKRemoteServiceCallback0);
            return;
        }
        baseRemoteService$SDKRemoteServiceCallback0.onFailure();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, String s4, SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, SDKRemoteServiceCallback baseRemoteService$SDKRemoteServiceCallback0) {
    }

    public void destroy() {
    }

    public static RemoteServerController getInstance() {
    }
}

