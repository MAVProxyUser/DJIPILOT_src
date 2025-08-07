package androidx.loader.app;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.loader.content.Loader;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public abstract class LoaderManager {
    public interface LoaderCallbacks {
        Loader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, Bundle arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Loader arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Loader arg1, Object arg2);
    }

    public abstract Loader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, Bundle arg2, LoaderCallbacks arg3);

    public abstract Loader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, Bundle arg2, LoaderCallbacks arg3);

    public abstract Loader ae(int arg1);

    public abstract void destroyLoader(int arg1);

    public abstract void dump(String arg1, FileDescriptor arg2, PrintWriter arg3, String[] arg4);

    public static void enableDebugLogging(boolean z) {
        LoaderManagerImpl.DEBUG = z;
    }

    public static LoaderManager getInstance(LifecycleOwner lifecycleOwner0) {
        return new LoaderManagerImpl(lifecycleOwner0, ((ViewModelStoreOwner)lifecycleOwner0).getViewModelStore());
    }

    public abstract void kY();

    public boolean kZ() {
    }
}

