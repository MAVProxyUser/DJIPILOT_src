package androidx.lifecycle;

import android.app.Application;

public class ViewModelProvider {
    public static class AndroidViewModelFactory extends NewInstanceFactory {
        private static AndroidViewModelFactory arZ;
        private Application mApplication;

        public AndroidViewModelFactory(Application application0) {
        }

        @Override  // androidx.lifecycle.ViewModelProvider$NewInstanceFactory
        public ViewModel Wwwwwwwwwwwwwwww(Class class0) {
        }

        public static AndroidViewModelFactory getInstance(Application application0) {
        }
    }

    public interface Factory {
        ViewModel Wwwwwwwwwwwwwwww(Class arg1);
    }

    public static class NewInstanceFactory implements Factory {
        @Override  // androidx.lifecycle.ViewModelProvider$Factory
        public ViewModel Wwwwwwwwwwwwwwww(Class class0) {
            try {
                return (ViewModel)class0.newInstance();
            }
            catch(InstantiationException instantiationException0) {
                throw new RuntimeException("Cannot create an instance of " + class0, instantiationException0);
            }
            catch(IllegalAccessException illegalAccessException0) {
                throw new RuntimeException("Cannot create an instance of " + class0, illegalAccessException0);
            }
        }
    }

    private static final String arX;
    private final Factory arY;
    private final ViewModelStore mViewModelStore;

    public ViewModelProvider(ViewModelStore viewModelStore0, Factory viewModelProvider$Factory0) {
    }

    public ViewModelProvider(ViewModelStoreOwner viewModelStoreOwner0, Factory viewModelProvider$Factory0) {
    }

    public ViewModel Wwwwwwwwwwwwwwwww(Class class0) {
    }

    public ViewModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Class class0) {
        ViewModel viewModel0 = this.mViewModelStore.Illllllllllllllllllllllll(s);
        if(class0.isInstance(viewModel0)) {
            return viewModel0;
        }
        ViewModel viewModel1 = this.arY.Wwwwwwwwwwwwwwww(class0);
        this.mViewModelStore.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, viewModel1);
        return viewModel1;
    }
}

