package dji.common.util;

import dji.common.error.DJIError;

public class CommonCallbacks {
    public interface CompletionCallback {
        void onResult(DJIError arg1);
    }

    public interface CompletionCallbackWith {
        void onFailure(DJIError arg1);

        void onSuccess(Object arg1);
    }

    public interface CompletionCallbackWithTwoParam {
        void onFailure(DJIError arg1);

        void onSuccess(Object arg1, Object arg2);
    }

}

