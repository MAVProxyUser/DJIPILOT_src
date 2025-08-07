package dji.waypointv2.natives.util;

public class NativeCallbackUtils {
    public interface CommonCallback {
        void onFailure(int arg1);

        void onSuccess();
    }

    public interface CommonCallbackWith {
        void onFailure(int arg1);

        void onSuccess(Object arg1);
    }

    public interface CommonCallbackWithTwoParam {
        void onFailure(int arg1);

        void onSuccess(Object arg1, Object arg2);
    }

}

