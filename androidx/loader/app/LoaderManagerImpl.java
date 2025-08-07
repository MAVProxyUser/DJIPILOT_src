package androidx.loader.app;

import android.os.Bundle;
import android.util.Log;
import androidx.collection.SparseArrayCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider.Factory;
import androidx.lifecycle.ViewModelStore;
import androidx.loader.content.Loader.OnLoadCompleteListener;
import androidx.loader.content.Loader;
import java.io.FileDescriptor;
import java.io.PrintWriter;

class LoaderManagerImpl extends LoaderManager {
    public static class LoaderInfo extends MutableLiveData implements OnLoadCompleteListener {
        private LifecycleOwner asb;
        private final Bundle asd;
        private final Loader asf;
        private LoaderObserver asg;
        private Loader ash;
        private final int mId;

        LoaderInfo(int v, Bundle bundle0, Loader loader0, Loader loader1) {
        }

        Loader O00000000(boolean z) {
            if(LoaderManagerImpl.DEBUG) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.asf.cancelLoad();
            this.asf.abandon();
            LoaderObserver loaderManagerImpl$LoaderObserver0 = this.asg;
            if(loaderManagerImpl$LoaderObserver0 != null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(loaderManagerImpl$LoaderObserver0);
                if(z) {
                    loaderManagerImpl$LoaderObserver0.reset();
                }
            }
            this.asf.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            if(loaderManagerImpl$LoaderObserver0 != null && !loaderManagerImpl$LoaderObserver0.lc() || (z)) {
                this.asf.reset();
                return this.ash;
            }
            return this.asf;
        }

        @Override  // androidx.lifecycle.LiveData
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observer observer0) {
            super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observer0);
            this.asb = null;
            this.asg = null;
        }

        @Override  // androidx.loader.content.Loader$OnLoadCompleteListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Loader loader0, Object object0) {
        }

        Loader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LifecycleOwner lifecycleOwner0, LoaderCallbacks loaderManager$LoaderCallbacks0) {
        }

        public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
        }

        @Override  // androidx.lifecycle.LiveData
        public void kG() {
        }

        void kY() {
            LifecycleOwner lifecycleOwner0 = this.asb;
            LoaderObserver loaderManagerImpl$LoaderObserver0 = this.asg;
            if(lifecycleOwner0 != null && loaderManagerImpl$LoaderObserver0 != null) {
                super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(loaderManagerImpl$LoaderObserver0);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lifecycleOwner0, loaderManagerImpl$LoaderObserver0);
            }
        }

        Loader la() {
        }

        boolean lb() {
        }

        @Override  // androidx.lifecycle.LiveData
        public void onActive() {
            if(LoaderManagerImpl.DEBUG) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.asf.startLoading();
        }

        @Override  // androidx.lifecycle.MutableLiveData
        public void setValue(Object object0) {
        }

        @Override
        public String toString() {
        }
    }

    static class LoaderObserver implements Observer {
        private final Loader asf;
        private final LoaderCallbacks asi;
        private boolean asj;

        LoaderObserver(Loader loader0, LoaderCallbacks loaderManager$LoaderCallbacks0) {
        }

        public void dump(String s, PrintWriter printWriter0) {
        }

        boolean lc() {
            return this.asj;
        }

        @Override  // androidx.lifecycle.Observer
        public void onChanged(Object object0) {
        }

        void reset() {
            if(this.asj) {
                if(LoaderManagerImpl.DEBUG) {
                    Log.v("LoaderManager", "  Resetting: " + this.asf);
                }
                this.asi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.asf);
            }
        }

        @Override
        public String toString() {
        }
    }

    static class LoaderViewModel extends ViewModel {
        private static final Factory ask;
        private SparseArrayCompat asl;
        private boolean asm;

        static {
        }

        static LoaderViewModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModelStore viewModelStore0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, LoaderInfo loaderManagerImpl$LoaderInfo0) {
        }

        LoaderInfo af(int v) {
        }

        void ag(int v) {
        }

        public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
            if(this.asl.size() > 0) {
                printWriter0.print(s);
                printWriter0.println("Loaders:");
                for(int v = 0; v < this.asl.size(); ++v) {
                    LoaderInfo loaderManagerImpl$LoaderInfo0 = (LoaderInfo)this.asl.valueAt(v);
                    printWriter0.print(s);
                    printWriter0.print("  #");
                    printWriter0.print(this.asl.keyAt(v));
                    printWriter0.print(": ");
                    printWriter0.println(loaderManagerImpl$LoaderInfo0.toString());
                    loaderManagerImpl$LoaderInfo0.dump(s + "    ", fileDescriptor0, printWriter0, arr_s);
                }
            }
        }

        @Override  // androidx.lifecycle.ViewModel
        public void kX() {
        }

        void kY() {
        }

        boolean kZ() {
        }

        void ld() {
        }

        boolean le() {
        }

        void lf() {
        }

        final class androidx.loader.app.LoaderManagerImpl.LoaderViewModel.1 implements Factory {
            @Override  // androidx.lifecycle.ViewModelProvider$Factory
            public ViewModel Wwwwwwwwwwwwwwww(Class class0) {
            }
        }

    }

    static boolean DEBUG;
    static final String TAG;
    private final LifecycleOwner asb;
    private final LoaderViewModel asc;

    static {
    }

    LoaderManagerImpl(LifecycleOwner lifecycleOwner0, ViewModelStore viewModelStore0) {
    }

    @Override  // androidx.loader.app.LoaderManager
    public Loader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Bundle bundle0, LoaderCallbacks loaderManager$LoaderCallbacks0) {
    }

    private Loader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Bundle bundle0, LoaderCallbacks loaderManager$LoaderCallbacks0, Loader loader0) {
    }

    @Override  // androidx.loader.app.LoaderManager
    public Loader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Bundle bundle0, LoaderCallbacks loaderManager$LoaderCallbacks0) {
    }

    @Override  // androidx.loader.app.LoaderManager
    public Loader ae(int v) {
    }

    @Override  // androidx.loader.app.LoaderManager
    public void destroyLoader(int v) {
    }

    @Override  // androidx.loader.app.LoaderManager
    public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    @Override  // androidx.loader.app.LoaderManager
    public void kY() {
    }

    @Override  // androidx.loader.app.LoaderManager
    public boolean kZ() {
    }

    @Override
    public String toString() {
    }
}

