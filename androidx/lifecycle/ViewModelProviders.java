package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

public class ViewModelProviders {
    public static class DefaultFactory extends AndroidViewModelFactory {
        public DefaultFactory(Application application0) {
        }
    }

    public static ViewModelProvider Wwwwwwww(Fragment fragment0) {
    }

    private static Activity Wwwwwwwww(Fragment fragment0) {
        Activity activity0 = fragment0.getActivity();
        if(activity0 != null) {
            return activity0;
        }
        throw new IllegalStateException("Can\'t create ViewModelProvider for detached fragment");
    }

    private static Application Wwwwwwwwwwwww(Activity activity0) {
    }

    public static ViewModelProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, Factory viewModelProvider$Factory0) {
    }

    public static ViewModelProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentActivity fragmentActivity0) {
    }

    public static ViewModelProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentActivity fragmentActivity0, Factory viewModelProvider$Factory0) {
    }
}

