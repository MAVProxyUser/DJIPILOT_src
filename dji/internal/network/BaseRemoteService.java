package dji.internal.network;

public abstract class BaseRemoteService {
    public interface SDKRemoteServiceCallback {
        void onFailure();

        void onSuccess(Object arg1);
    }

}

