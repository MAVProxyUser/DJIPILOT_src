package dji.pilot.flyunlimit.interfaces;

import dji.common.DJIFlyForbidError;

public class FlyfrbCommonCallbacks {
    public interface CompletionCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIFlyForbidError arg1);
    }

    public interface CompletionCallbackWith {
        void onFailure(DJIFlyForbidError arg1);

        void onSuccess(Object arg1);
    }

    public interface CompletionCallbackWithTwoParam {
        void onFailure(DJIFlyForbidError arg1);

        void onSuccess(Object arg1, Object arg2);
    }

}

