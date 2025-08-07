package dji.internal.cache.base;

import dji.common.error.DJIError;
import java.util.Set;

public abstract class SdkBaseCache {
    public interface OnChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, Object arg2, Object arg3);
    }

    public interface ReadResultCallback {
        void onFails(DJIError arg1);

        void onSuccess();
    }

    public interface WriteResultCallback {
        void onFails(DJIError arg1);

        void onSuccess();
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, OnChangeListener arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnChangeListener arg1);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, OnChangeListener arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, ReadResultCallback arg2);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, Object arg2, WriteResultCallback arg3);

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arg1, OnChangeListener arg2);

    public abstract Set eO(Object arg1);

    public abstract Object getValue(Object arg1);
}

