package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender.SendIntentException;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.collection.SparseArrayCompat;
import androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback;
import androidx.core.app.ActivityCompat.PermissionCompatDelegate;
import androidx.core.app.ActivityCompat.RequestPermissionsRequestCodeValidator;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ComponentActivity;
import androidx.core.app.SharedElementCallback;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.loader.app.LoaderManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class FragmentActivity extends ComponentActivity implements OnRequestPermissionsResultCallback, RequestPermissionsRequestCodeValidator, ViewModelStoreOwner {
    class HostCallbacks extends FragmentHostCallback {
        final FragmentActivity ant;

        @Override  // androidx.fragment.app.FragmentHostCallback
        public boolean Kk(String s) {
        }

        @Override  // androidx.fragment.app.FragmentHostCallback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
        }

        @Override  // androidx.fragment.app.FragmentHostCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, Intent intent0, int v) {
        }

        @Override  // androidx.fragment.app.FragmentHostCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, Intent intent0, int v, Bundle bundle0) {
        }

        @Override  // androidx.fragment.app.FragmentHostCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, IntentSender intentSender0, int v, Intent intent0, int v1, int v2, int v3, Bundle bundle0) throws IntentSender.SendIntentException {
        }

        @Override  // androidx.fragment.app.FragmentHostCallback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, String[] arr_s, int v) {
        }

        public FragmentActivity jQ() {
        }

        @Override  // androidx.fragment.app.FragmentHostCallback
        public void jR() {
        }

        @Override  // androidx.fragment.app.FragmentHostCallback
        public void onAttachFragment(Fragment fragment0) {
        }

        @Override  // androidx.fragment.app.FragmentHostCallback
        public void onDump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
        }

        @Override  // androidx.fragment.app.FragmentHostCallback
        public View onFindViewById(int v) {
        }

        @Override  // androidx.fragment.app.FragmentHostCallback
        public Object onGetHost() {
        }

        @Override  // androidx.fragment.app.FragmentHostCallback
        public LayoutInflater onGetLayoutInflater() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        @Override  // androidx.fragment.app.FragmentHostCallback
        public int onGetWindowAnimations() {
        }

        @Override  // androidx.fragment.app.FragmentHostCallback
        public boolean onHasView() {
        }

        @Override  // androidx.fragment.app.FragmentHostCallback
        public boolean onHasWindowAnimations() {
        }
    }

    static final class NonConfigurationInstances {
        Object anu;
        ViewModelStore anv;
        FragmentManagerNonConfig anw;

    }

    static final String ALLOCATED_REQUEST_INDICIES_TAG;
    static final String FRAGMENTS_TAG;
    static final int MAX_NUM_PENDING_FRAGMENT_ACTIVITY_RESULTS;
    static final int MSG_RESUME_PENDING;
    static final String NEXT_CANDIDATE_REQUEST_INDEX_TAG;
    static final String REQUEST_FRAGMENT_WHO_TAG;
    private static final String TAG;
    boolean mCreated;
    final FragmentController mFragments;
    final Handler mHandler;
    int mNextCandidateRequestIndex;
    SparseArrayCompat mPendingFragmentActivityResults;
    boolean mRequestedPermissionsFromFragment;
    boolean mResumed;
    boolean mStartedActivityFromFragment;
    boolean mStartedIntentSenderFromFragment;
    boolean mStopped;
    private ViewModelStore mViewModelStore;

    private int allocateRequestIndex(Fragment fragment0) {
    }

    static void checkForValidRequestCode(int v) {
    }

    final View dispatchFragmentsOnCreateView(View view0, String s, Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.app.Activity
    public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    public Object getLastCustomNonConfigurationInstance() {
    }

    @Override  // androidx.core.app.ComponentActivity
    public Lifecycle getLifecycle() {
    }

    public FragmentManager getSupportFragmentManager() {
    }

    public LoaderManager getSupportLoaderManager() {
    }

    @Override  // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
    }

    private void markFragmentsCreated() {
        while(FragmentActivity.markState(this.getSupportFragmentManager(), State.CREATED)) {
        }
    }

    private static boolean markState(FragmentManager fragmentManager0, State lifecycle$State0) {
    }

    @Override  // android.app.Activity
    protected void onActivityResult(int v, int v1, Intent intent0) {
        this.mFragments.noteStateNotSaved();
        if(v >> 16 != 0) {
            int v2 = (v >> 16) - 1;
            String s = (String)this.mPendingFragmentActivityResults.get(v2);
            this.mPendingFragmentActivityResults.remove(v2);
            if(s == null) {
                Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
                return;
            }
            Fragment fragment0 = this.mFragments.findFragmentByWho(s);
            if(fragment0 == null) {
                Log.w("FragmentActivity", "Activity result no fragment exists for who: " + s);
                return;
            }
            fragment0.onActivityResult(v & 0xFFFF, v1, intent0);
            return;
        }
        PermissionCompatDelegate activityCompat$PermissionCompatDelegate0 = ActivityCompat.et();
        if(activityCompat$PermissionCompatDelegate0 != null && (activityCompat$PermissionCompatDelegate0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, v, v1, intent0))) {
            return;
        }
        super.onActivityResult(v, v1, intent0);
    }

    public void onAttachFragment(Fragment fragment0) {
    }

    @Override  // android.app.Activity
    public void onBackPressed() {
    }

    @Override  // android.app.Activity
    public void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // androidx.core.app.ComponentActivity
    public void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    public boolean onCreatePanelMenu(int v, Menu menu0) {
    }

    @Override  // android.app.Activity
    public View onCreateView(View view0, String s, Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.app.Activity
    public View onCreateView(String s, Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.app.Activity
    protected void onDestroy() {
    }

    @Override  // android.app.Activity
    public void onLowMemory() {
    }

    @Override  // android.app.Activity
    public boolean onMenuItemSelected(int v, MenuItem menuItem0) {
        if(super.onMenuItemSelected(v, menuItem0)) {
            return true;
        }
        switch(v) {
            case 0: {
                return this.mFragments.dispatchOptionsItemSelected(menuItem0);
            }
            case 6: {
                return this.mFragments.dispatchContextItemSelected(menuItem0);
            }
            default: {
                return false;
            }
        }
    }

    @Override  // android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
    }

    @Override  // android.app.Activity
    protected void onNewIntent(Intent intent0) {
    }

    @Override  // android.app.Activity
    public void onPanelClosed(int v, Menu menu0) {
    }

    @Override  // android.app.Activity
    protected void onPause() {
    }

    @Override  // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
    }

    @Override  // android.app.Activity
    protected void onPostResume() {
    }

    protected boolean onPrepareOptionsPanel(View view0, Menu menu0) {
    }

    @Override  // android.app.Activity
    public boolean onPreparePanel(int v, View view0, Menu menu0) {
    }

    @Override  // androidx.core.app.ActivityCompat$OnRequestPermissionsResultCallback, android.app.Activity
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
    }

    @Override  // android.app.Activity
    protected void onResume() {
    }

    protected void onResumeFragments() {
    }

    public Object onRetainCustomNonConfigurationInstance() {
    }

    @Override  // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        FragmentManagerNonConfig fragmentManagerNonConfig0 = this.mFragments.jT();
        if(fragmentManagerNonConfig0 == null && this.mViewModelStore == null) {
            return null;
        }
        Object object0 = new NonConfigurationInstances();
        object0.anu = null;
        object0.anv = this.mViewModelStore;
        object0.anw = fragmentManagerNonConfig0;
        return object0;
    }

    @Override  // androidx.core.app.ComponentActivity
    public void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    protected void onStart() {
    }

    @Override  // android.app.Activity
    public void onStateNotSaved() {
    }

    @Override  // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.mStopped = true;
        this.markFragmentsCreated();
        this.mFragments.dispatchStop();
    }

    void requestPermissionsFromFragment(Fragment fragment0, String[] arr_s, int v) {
    }

    public void setEnterSharedElementCallback(SharedElementCallback sharedElementCallback0) {
    }

    public void setExitSharedElementCallback(SharedElementCallback sharedElementCallback0) {
    }

    @Override  // android.app.Activity
    public void startActivityForResult(Intent intent0, int v) {
    }

    @Override  // android.app.Activity
    public void startActivityForResult(Intent intent0, int v, Bundle bundle0) {
        if(!this.mStartedActivityFromFragment && v != -1) {
            FragmentActivity.checkForValidRequestCode(v);
        }
        super.startActivityForResult(intent0, v, bundle0);
    }

    public void startActivityFromFragment(Fragment fragment0, Intent intent0, int v) {
    }

    public void startActivityFromFragment(Fragment fragment0, Intent intent0, int v, Bundle bundle0) {
    }

    @Override  // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender0, int v, Intent intent0, int v1, int v2, int v3) throws IntentSender.SendIntentException {
    }

    @Override  // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender0, int v, Intent intent0, int v1, int v2, int v3, Bundle bundle0) throws IntentSender.SendIntentException {
    }

    public void startIntentSenderFromFragment(Fragment fragment0, IntentSender intentSender0, int v, Intent intent0, int v1, int v2, int v3, Bundle bundle0) throws IntentSender.SendIntentException {
    }

    public void supportFinishAfterTransition() {
    }

    public void supportInvalidateOptionsMenu() {
    }

    public void supportPostponeEnterTransition() {
    }

    public void supportStartPostponedEnterTransition() {
    }

    @Override  // androidx.core.app.ActivityCompat$RequestPermissionsRequestCodeValidator
    public final void validateRequestPermissionsRequestCode(int v) {
    }

    class androidx.fragment.app.FragmentActivity.1 extends Handler {
        final FragmentActivity ant;

        androidx.fragment.app.FragmentActivity.1(FragmentActivity fragmentActivity0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

}

