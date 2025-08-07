package androidx.fragment.app;

import android.animation.Animator;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender.SendIntentException;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View.OnCreateContextMenuListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.collection.SimpleArrayMap;
import androidx.core.app.SharedElementCallback;
import androidx.core.util.DebugUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.loader.app.LoaderManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, LifecycleOwner, ViewModelStoreOwner {
    static class AnimationInfo {
        View amZ;
        Animator ana;
        int anb;
        int anc;
        int and;
        int ane;
        Object anf;
        Object ang;
        Object anh;
        Object ani;
        Object anj;
        Object ank;
        Boolean anl;
        Boolean anm;
        SharedElementCallback ann;
        SharedElementCallback ano;
        boolean anp;
        OnStartEnterTransitionListener anq;
        boolean anr;

    }

    public static class InstantiationException extends RuntimeException {
        public InstantiationException(String s, Exception exception0) {
        }
    }

    interface OnStartEnterTransitionListener {
        void jP();

        void startListening();
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator CREATOR;
        final Bundle ans;

        static {
            SavedState.CREATOR = new Parcelable.ClassLoaderCreator() {
                public SavedState[] R(int v) {
                }

                public SavedState Wwwwwwwwwwwwwwwwwwwwww(Parcel parcel0) {
                }

                public SavedState Wwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0, ClassLoader classLoader0) {
                }

                @Override  // android.os.Parcelable$Creator
                public Object createFromParcel(Parcel parcel0) {
                }

                @Override  // android.os.Parcelable$ClassLoaderCreator
                public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
                }

                @Override  // android.os.Parcelable$Creator
                public Object[] newArray(int v) {
                }
            };
        }

        SavedState(Bundle bundle0) {
            this.ans = bundle0;
        }

        SavedState(Parcel parcel0, ClassLoader classLoader0) {
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            parcel0.writeBundle(this.ans);
        }
    }

    static final int ACTIVITY_CREATED;
    static final int CREATED;
    static final int INITIALIZING;
    static final int RESUMED;
    static final int STARTED;
    static final Object USE_DEFAULT_TRANSITION;
    boolean mAdded;
    AnimationInfo mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mCalled;
    FragmentManagerImpl mChildFragmentManager;
    FragmentManagerNonConfig mChildNonConfig;
    ViewGroup mContainer;
    int mContainerId;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    FragmentManagerImpl mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    FragmentHostCallback mHost;
    boolean mInLayout;
    int mIndex;
    View mInnerView;
    boolean mIsCreated;
    boolean mIsNewlyAdded;
    LayoutInflater mLayoutInflater;
    LifecycleRegistry mLifecycleRegistry;
    boolean mMenuVisible;
    Fragment mParentFragment;
    boolean mPerformedCreateView;
    float mPostponedAlpha;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetaining;
    Bundle mSavedFragmentState;
    Boolean mSavedUserVisibleHint;
    SparseArray mSavedViewState;
    int mState;
    String mTag;
    Fragment mTarget;
    int mTargetIndex;
    int mTargetRequestCode;
    boolean mUserVisibleHint;
    View mView;
    LifecycleOwner mViewLifecycleOwner;
    MutableLiveData mViewLifecycleOwnerLiveData;
    LifecycleRegistry mViewLifecycleRegistry;
    ViewModelStore mViewModelStore;
    String mWho;
    private static final SimpleArrayMap sClassMap;

    static {
        Fragment.sClassMap = new SimpleArrayMap();
        Fragment.USE_DEFAULT_TRANSITION = new Object();
    }

    void callStartTransitionListener() {
    }

    public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    private AnimationInfo ensureAnimationInfo() {
        if(this.mAnimationInfo == null) {
            this.mAnimationInfo = new AnimationInfo();
        }
        return this.mAnimationInfo;
    }

    @Override
    public final boolean equals(Object object0) {
    }

    Fragment findFragmentByWho(String s) {
    }

    public final FragmentActivity getActivity() {
    }

    public boolean getAllowEnterTransitionOverlap() {
        return this.mAnimationInfo == null || this.mAnimationInfo.anm == null ? true : this.mAnimationInfo.anm.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
    }

    View getAnimatingAway() {
    }

    Animator getAnimator() {
        return this.mAnimationInfo == null ? null : this.mAnimationInfo.ana;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final FragmentManager getChildFragmentManager() {
    }

    public Context getContext() {
    }

    public Object getEnterTransition() {
    }

    SharedElementCallback getEnterTransitionCallback() {
    }

    public Object getExitTransition() {
    }

    SharedElementCallback getExitTransitionCallback() {
    }

    public final FragmentManager getFragmentManager() {
    }

    public final Object getHost() {
    }

    public final int getId() {
        return this.mFragmentId;
    }

    public final LayoutInflater getLayoutInflater() {
    }

    public LayoutInflater getLayoutInflater(Bundle bundle0) {
    }

    @Override  // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
    }

    public LoaderManager getLoaderManager() {
    }

    int getNextAnim() {
        return this.mAnimationInfo == null ? 0 : this.mAnimationInfo.anc;
    }

    int getNextTransition() {
    }

    int getNextTransitionStyle() {
    }

    public final Fragment getParentFragment() {
    }

    public Object getReenterTransition() {
    }

    public final Resources getResources() {
    }

    public final boolean getRetainInstance() {
    }

    public Object getReturnTransition() {
        AnimationInfo fragment$AnimationInfo0 = this.mAnimationInfo;
        if(fragment$AnimationInfo0 == null) {
            return null;
        }
        return fragment$AnimationInfo0.ang == Fragment.USE_DEFAULT_TRANSITION ? this.getEnterTransition() : this.mAnimationInfo.ang;
    }

    public Object getSharedElementEnterTransition() {
    }

    public Object getSharedElementReturnTransition() {
    }

    int getStateAfterAnimating() {
    }

    public final String getString(int v) {
    }

    public final String getString(int v, Object[] arr_object) {
        return this.getResources().getString(v, arr_object);
    }

    public final String getTag() {
    }

    public final Fragment getTargetFragment() {
    }

    public final int getTargetRequestCode() {
    }

    public final CharSequence getText(int v) {
        return this.getResources().getText(v);
    }

    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public LifecycleOwner getViewLifecycleOwner() {
    }

    public LiveData getViewLifecycleOwnerLiveData() {
    }

    @Override  // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
    }

    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    @Override
    public final int hashCode() {
    }

    void initState() {
    }

    public static Fragment instantiate(Context context0, String s) {
    }

    public static Fragment instantiate(Context context0, String s, Bundle bundle0) {
    }

    void instantiateChildFragmentManager() {

        class androidx.fragment.app.Fragment.2 extends FragmentContainer {
            final Fragment amY;

            androidx.fragment.app.Fragment.2(Fragment fragment0) {
            }

            @Override  // androidx.fragment.app.FragmentContainer
            public Fragment instantiate(Context context0, String s, Bundle bundle0) {
            }

            @Override  // androidx.fragment.app.FragmentContainer
            public View onFindViewById(int v) {
            }

            @Override  // androidx.fragment.app.FragmentContainer
            public boolean onHasView() {
            }
        }

    }

    public final boolean isAdded() {
    }

    public final boolean isDetached() {
    }

    public final boolean isHidden() {
    }

    boolean isHideReplaced() {
        return this.mAnimationInfo == null ? false : this.mAnimationInfo.anr;
    }

    final boolean isInBackStack() {
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
    }

    boolean isPostponed() {
    }

    public final boolean isRemoving() {
    }

    public final boolean isResumed() {
    }

    public final boolean isStateSaved() {
        return this.mFragmentManager == null ? false : this.mFragmentManager.isStateSaved();
    }

    static boolean isSupportFragmentClass(Context context0, String s) {
        Class class0;
        try {
            class0 = (Class)Fragment.sClassMap.get(s);
            if(class0 == null) {
                class0 = context0.getClassLoader().loadClass(s);
                Fragment.sClassMap.put(s, class0);
                return Fragment.class.isAssignableFrom(class0);
            }
        }
        catch(ClassNotFoundException unused_ex) {
            return false;
        }
        return Fragment.class.isAssignableFrom(class0);
    }

    public final boolean isVisible() {
    }

    void noteStateNotSaved() {
    }

    public void onActivityCreated(Bundle bundle0) {
    }

    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    public void onAttach(Activity activity0) {
    }

    public void onAttach(Context context0) {
    }

    public void onAttachFragment(Fragment fragment0) {
    }

    @Override  // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration0) {
    }

    public boolean onContextItemSelected(MenuItem menuItem0) {
    }

    public void onCreate(Bundle bundle0) {
    }

    public Animation onCreateAnimation(int v, boolean z, int v1) {
    }

    public Animator onCreateAnimator(int v, boolean z, int v1) {
    }

    @Override  // android.view.View$OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu0, View view0, ContextMenu.ContextMenuInfo contextMenu$ContextMenuInfo0) {
        this.getActivity().onCreateContextMenu(contextMenu0, view0, contextMenu$ContextMenuInfo0);
    }

    public void onCreateOptionsMenu(Menu menu0, MenuInflater menuInflater0) {
    }

    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    public void onDestroy() {
    }

    public void onDestroyOptionsMenu() {
    }

    public void onDestroyView() {
    }

    public void onDetach() {
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle0) {
    }

    public void onHiddenChanged(boolean z) {
    }

    @Deprecated
    public void onInflate(Activity activity0, AttributeSet attributeSet0, Bundle bundle0) {
        this.mCalled = true;
    }

    public void onInflate(Context context0, AttributeSet attributeSet0, Bundle bundle0) {
    }

    @Override  // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    public void onMultiWindowModeChanged(boolean z) {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem0) {
    }

    public void onOptionsMenuClosed(Menu menu0) {
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onPictureInPictureModeChanged(boolean z) {
    }

    public void onPrepareOptionsMenu(Menu menu0) {
    }

    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
    }

    public void onResume() {
    }

    public void onSaveInstanceState(Bundle bundle0) {
    }

    public void onStart() {
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewCreated(View view0, Bundle bundle0) {
    }

    public void onViewStateRestored(Bundle bundle0) {
    }

    FragmentManager peekChildFragmentManager() {
        return this.mChildFragmentManager;
    }

    void performActivityCreated(Bundle bundle0) {
    }

    void performConfigurationChanged(Configuration configuration0) {
    }

    boolean performContextItemSelected(MenuItem menuItem0) {
    }

    void performCreate(Bundle bundle0) {
    }

    boolean performCreateOptionsMenu(Menu menu0, MenuInflater menuInflater0) {
    }

    void performCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {

        class androidx.fragment.app.Fragment.3 implements LifecycleOwner {
            final Fragment amY;

            androidx.fragment.app.Fragment.3(Fragment fragment0) {
            }

            @Override  // androidx.lifecycle.LifecycleOwner
            public Lifecycle getLifecycle() {
            }
        }

    }

    void performDestroy() {
    }

    void performDestroyView() {
    }

    void performDetach() {
    }

    LayoutInflater performGetLayoutInflater(Bundle bundle0) {
    }

    void performLowMemory() {
    }

    void performMultiWindowModeChanged(boolean z) {
    }

    boolean performOptionsItemSelected(MenuItem menuItem0) {
    }

    void performOptionsMenuClosed(Menu menu0) {
    }

    void performPause() {
    }

    void performPictureInPictureModeChanged(boolean z) {
        FragmentManagerImpl fragmentManagerImpl0 = this.mChildFragmentManager;
        if(fragmentManagerImpl0 != null) {
            fragmentManagerImpl0.dispatchPictureInPictureModeChanged(z);
        }
    }

    boolean performPrepareOptionsMenu(Menu menu0) {
    }

    void performResume() {
    }

    void performSaveInstanceState(Bundle bundle0) {
    }

    void performStart() {
    }

    void performStop() {
    }

    public void postponeEnterTransition() {
    }

    public void registerForContextMenu(View view0) {
    }

    public final void requestPermissions(String[] arr_s, int v) {
    }

    public final FragmentActivity requireActivity() {
    }

    public final Context requireContext() {
    }

    public final FragmentManager requireFragmentManager() {
    }

    public final Object requireHost() {
    }

    void restoreChildFragmentState(Bundle bundle0) {
    }

    final void restoreViewState(Bundle bundle0) {
    }

    public void setAllowEnterTransitionOverlap(boolean z) {
    }

    public void setAllowReturnTransitionOverlap(boolean z) {
    }

    void setAnimatingAway(View view0) {
    }

    void setAnimator(Animator animator0) {
    }

    public void setArguments(Bundle bundle0) {
    }

    public void setEnterSharedElementCallback(SharedElementCallback sharedElementCallback0) {
    }

    public void setEnterTransition(Object object0) {
    }

    public void setExitSharedElementCallback(SharedElementCallback sharedElementCallback0) {
    }

    public void setExitTransition(Object object0) {
    }

    public void setHasOptionsMenu(boolean z) {
    }

    void setHideReplaced(boolean z) {
    }

    final void setIndex(int v, Fragment fragment0) {
    }

    public void setInitialSavedState(SavedState fragment$SavedState0) {
    }

    public void setMenuVisibility(boolean z) {
    }

    void setNextAnim(int v) {
    }

    void setNextTransition(int v, int v1) {
    }

    void setOnStartEnterTransitionListener(OnStartEnterTransitionListener fragment$OnStartEnterTransitionListener0) {
    }

    public void setReenterTransition(Object object0) {
    }

    public void setRetainInstance(boolean z) {
    }

    public void setReturnTransition(Object object0) {
    }

    public void setSharedElementEnterTransition(Object object0) {
    }

    public void setSharedElementReturnTransition(Object object0) {
    }

    void setStateAfterAnimating(int v) {
    }

    public void setTargetFragment(Fragment fragment0, int v) {
    }

    public void setUserVisibleHint(boolean z) {
    }

    public boolean shouldShowRequestPermissionRationale(String s) {
        return this.mHost == null ? false : this.mHost.Kk(s);
    }

    public void startActivity(Intent intent0) {
        this.startActivity(intent0, null);
    }

    public void startActivity(Intent intent0, Bundle bundle0) {
        FragmentHostCallback fragmentHostCallback0 = this.mHost;
        if(fragmentHostCallback0 != null) {
            fragmentHostCallback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, intent0, -1, bundle0);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public void startActivityForResult(Intent intent0, int v) {
        this.startActivityForResult(intent0, v, null);
    }

    public void startActivityForResult(Intent intent0, int v, Bundle bundle0) {
    }

    public void startIntentSenderForResult(IntentSender intentSender0, int v, Intent intent0, int v1, int v2, int v3, Bundle bundle0) throws IntentSender.SendIntentException {
    }

    public void startPostponedEnterTransition() {

        class androidx.fragment.app.Fragment.1 implements Runnable {
            final Fragment amY;

            androidx.fragment.app.Fragment.1() {
                Fragment.this = fragment0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(0x80);
        DebugUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, stringBuilder0);
        if(this.mIndex >= 0) {
            stringBuilder0.append(" #");
            stringBuilder0.append(this.mIndex);
        }
        if(this.mFragmentId != 0) {
            stringBuilder0.append(" id=0x");
            stringBuilder0.append(Integer.toHexString(this.mFragmentId));
        }
        if(this.mTag != null) {
            stringBuilder0.append(" ");
            stringBuilder0.append(this.mTag);
        }
        stringBuilder0.append('}');
        return stringBuilder0.toString();
    }

    public void unregisterForContextMenu(View view0) {
    }
}

