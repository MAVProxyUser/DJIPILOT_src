package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater.Factory2;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import androidx.collection.ArraySet;
import androidx.core.util.DebugUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

final class FragmentManagerImpl extends FragmentManager implements LayoutInflater.Factory2 {
    static class AnimateOnHWLayerIfNeededListener extends AnimationListenerWrapper {
        View mView;

        AnimateOnHWLayerIfNeededListener(View view0, Animation.AnimationListener animation$AnimationListener0) {
        }

        @Override  // androidx.fragment.app.FragmentManagerImpl$AnimationListenerWrapper
        public void onAnimationEnd(Animation animation0) {

            class androidx.fragment.app.FragmentManagerImpl.AnimateOnHWLayerIfNeededListener.1 implements Runnable {
                final AnimateOnHWLayerIfNeededListener aos;

                androidx.fragment.app.FragmentManagerImpl.AnimateOnHWLayerIfNeededListener.1(AnimateOnHWLayerIfNeededListener fragmentManagerImpl$AnimateOnHWLayerIfNeededListener0) {
                }

                @Override
                public void run() {
                    this.aos.mView.setLayerType(0, null);
                }
            }

        }
    }

    static class AnimationListenerWrapper implements Animation.AnimationListener {
        private final Animation.AnimationListener aot;

        AnimationListenerWrapper(Animation.AnimationListener animation$AnimationListener0) {
        }

        @Override  // android.view.animation.Animation$AnimationListener
        public void onAnimationEnd(Animation animation0) {
        }

        @Override  // android.view.animation.Animation$AnimationListener
        public void onAnimationRepeat(Animation animation0) {
        }

        @Override  // android.view.animation.Animation$AnimationListener
        public void onAnimationStart(Animation animation0) {
        }
    }

    static class AnimationOrAnimator {
        public final Animation animation;
        public final Animator aou;

        AnimationOrAnimator(Animator animator0) {
        }

        AnimationOrAnimator(Animation animation0) {
        }
    }

    static class AnimatorOnHWLayerIfNeededListener extends AnimatorListenerAdapter {
        View mView;

        AnimatorOnHWLayerIfNeededListener(View view0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationStart(Animator animator0) {
        }
    }

    static class EndViewTransitionAnimator extends AnimationSet implements Runnable {
        private boolean abw;
        private final ViewGroup aov;
        private final View aow;
        private boolean aox;
        private boolean mEnded;

        EndViewTransitionAnimator(Animation animation0, ViewGroup viewGroup0, View view0) {
        }

        @Override  // android.view.animation.AnimationSet
        public boolean getTransformation(long v, Transformation transformation0) {
        }

        @Override  // android.view.animation.Animation
        public boolean getTransformation(long v, Transformation transformation0, float f) {
        }

        @Override
        public void run() {
        }
    }

    static final class FragmentLifecycleCallbacksHolder {
        final FragmentLifecycleCallbacks aoy;
        final boolean aoz;

        FragmentLifecycleCallbacksHolder(FragmentLifecycleCallbacks fragmentManager$FragmentLifecycleCallbacks0, boolean z) {
            this.aoy = fragmentManager$FragmentLifecycleCallbacks0;
            this.aoz = z;
        }
    }

    static class FragmentTag {
        public static final int[] aoA;
        public static final int aoB;
        public static final int aoC;
        public static final int aoD;

        static {
        }
    }

    interface OpGenerator {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arg1, ArrayList arg2);
    }

    class PopBackStackState implements OpGenerator {
        final FragmentManagerImpl aoo;
        final int mFlags;
        final int mId;
        final String mName;

        PopBackStackState(FragmentManagerImpl fragmentManagerImpl0, String s, int v, int v1) {
        }

        @Override  // androidx.fragment.app.FragmentManagerImpl$OpGenerator
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayList arrayList1) {
        }
    }

    static class StartEnterTransitionListener implements OnStartEnterTransitionListener {
        final boolean aoE;
        final BackStackRecord aoF;
        private int aoG;

        StartEnterTransitionListener(BackStackRecord backStackRecord0, boolean z) {
            this.aoE = z;
            this.aoF = backStackRecord0;
        }

        public boolean isReady() {
        }

        @Override  // androidx.fragment.app.Fragment$OnStartEnterTransitionListener
        public void jP() {
        }

        public void kp() {
        }

        public void kq() {
        }

        @Override  // androidx.fragment.app.Fragment$OnStartEnterTransitionListener
        public void startListening() {
        }
    }

    static boolean DEBUG;
    static final String TAG;
    static final String anA;
    static final String anB;
    ArrayList anC;
    boolean anD;
    int anE;
    final ArrayList anF;
    SparseArray anG;
    ArrayList anH;
    ArrayList anI;
    ArrayList anJ;
    ArrayList anK;
    ArrayList anL;
    private final CopyOnWriteArrayList anM;
    int anN;
    FragmentContainer anO;
    Fragment anP;
    Fragment anQ;
    static Field anR;
    boolean anS;
    String anT;
    boolean anU;
    ArrayList anV;
    ArrayList anW;
    ArrayList anX;
    Bundle anY;
    SparseArray anZ;
    static final String any;
    static final String anz;
    ArrayList aoa;
    FragmentManagerNonConfig aob;
    Runnable aoc;
    static final Interpolator aod;
    static final Interpolator aoe;
    static final Interpolator aof;
    static final Interpolator aog;
    static final int aoh;
    public static final int aoi;
    public static final int aoj;
    public static final int aok;
    public static final int aol;
    public static final int aom;
    public static final int aon;
    boolean mDestroyed;
    FragmentHostCallback mHost;
    boolean mStateSaved;
    boolean mStopped;

    static {
        FragmentManagerImpl.aod = new DecelerateInterpolator(2.5f);
        FragmentManagerImpl.aoe = new DecelerateInterpolator(1.5f);
        FragmentManagerImpl.aof = new AccelerateInterpolator(2.5f);
        FragmentManagerImpl.aog = new AccelerateInterpolator(1.5f);
    }

    @Override  // androidx.fragment.app.FragmentManager
    public Fragment Illllllllllllllllllllllllllll(String s) {
        if(s != null) {
            for(int v = this.anF.size() - 1; v >= 0; --v) {
                Fragment fragment0 = (Fragment)this.anF.get(v);
                if(fragment0 != null && (s.equals(fragment0.mTag))) {
                    return fragment0;
                }
            }
        }
        SparseArray sparseArray0 = this.anG;
        if(sparseArray0 != null && s != null) {
            for(int v1 = sparseArray0.size() - 1; v1 >= 0; --v1) {
                Fragment fragment1 = (Fragment)this.anG.valueAt(v1);
                if(fragment1 != null && (s.equals(fragment1.mTag))) {
                    return fragment1;
                }
            }
        }
        return null;
    }

    private void O0000000000(boolean z) {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public Fragment S(int v) {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public BackStackEntry U(int v) {
    }

    boolean V(int v) {
    }

    public void W(int v) {
    }

    public void Wwwwwwwwww(Fragment fragment0) {
    }

    Bundle Wwwwwwwwwww(Fragment fragment0) {
        Bundle bundle0;
        if(this.anY == null) {
            this.anY = new Bundle();
        }
        fragment0.performSaveInstanceState(this.anY);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fragment0, this.anY, false);
        if(this.anY.isEmpty()) {
            bundle0 = null;
        }
        else {
            bundle0 = this.anY;
            this.anY = null;
        }
        if(fragment0.mView != null) {
            this.Wwwwwwwwwwww(fragment0);
        }
        if(fragment0.mSavedViewState != null) {
            if(bundle0 == null) {
                bundle0 = new Bundle();
            }
            bundle0.putSparseParcelableArray("android:view_state", fragment0.mSavedViewState);
        }
        if(!fragment0.mUserVisibleHint) {
            if(bundle0 == null) {
                bundle0 = new Bundle();
            }
            bundle0.putBoolean("android:user_visible_hint", fragment0.mUserVisibleHint);
        }
        return bundle0;
    }

    void Wwwwwwwwwwww(Fragment fragment0) {
    }

    private Fragment Wwwwwwwwwwwww(Fragment fragment0) {
        ViewGroup viewGroup0 = fragment0.mContainer;
        if(viewGroup0 != null && fragment0.mView != null) {
            for(int v = this.anF.indexOf(fragment0) - 1; v >= 0; --v) {
                Fragment fragment1 = (Fragment)this.anF.get(v);
                if(fragment1.mContainer == viewGroup0 && fragment1.mView != null) {
                    return fragment1;
                }
            }
        }
        return null;
    }

    public void Wwwwwwwwwwwwww(Fragment fragment0) {
        if(FragmentManagerImpl.DEBUG) {
            Log.v("FragmentManager", "attach: " + fragment0);
        }
        if(fragment0.mDetached) {
            fragment0.mDetached = false;
            if(!fragment0.mAdded) {
                if(this.anF.contains(fragment0)) {
                    throw new IllegalStateException("Fragment already added: " + fragment0);
                }
                if(FragmentManagerImpl.DEBUG) {
                    Log.v("FragmentManager", "add from attach: " + fragment0);
                }
                ArrayList arrayList0 = this.anF;
                synchronized(arrayList0) {
                    this.anF.add(fragment0);
                }
                fragment0.mAdded = true;
                if((fragment0.mHasMenu) && (fragment0.mMenuVisible)) {
                    this.anS = true;
                    return;
                }
            }
        }
    }

    public void Wwwwwwwwwwwwwww(Fragment fragment0) {
    }

    public void Wwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    public void Wwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    public void Wwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    void Wwwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    void Wwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    void Wwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {

        class androidx.fragment.app.FragmentManagerImpl.4 extends AnimatorListenerAdapter {
            final FragmentManagerImpl aoo;
            final View aor;
            final ViewGroup val$container;
            final Fragment val$fragment;

            androidx.fragment.app.FragmentManagerImpl.4(FragmentManagerImpl fragmentManagerImpl0, ViewGroup viewGroup0, View view0, Fragment fragment0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                this.val$container.endViewTransition(this.aor);
                animator0.removeListener(this);
                if(this.val$fragment.mView != null) {
                    this.val$fragment.mView.setVisibility(8);
                }
            }
        }

    }

    void Wwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
        if((fragment0.mFromLayout) && !fragment0.mPerformedCreateView) {
            fragment0.performCreateView(fragment0.performGetLayoutInflater(fragment0.mSavedFragmentState), null, fragment0.mSavedFragmentState);
            if(fragment0.mView != null) {
                fragment0.mInnerView = fragment0.mView;
                fragment0.mView.setSaveFromParentEnabled(false);
                if(fragment0.mHidden) {
                    fragment0.mView.setVisibility(8);
                }
                fragment0.onViewCreated(fragment0.mView, fragment0.mSavedFragmentState);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fragment0, fragment0.mView, fragment0.mSavedFragmentState, false);
                return;
            }
            fragment0.mInnerView = null;
        }
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public SavedState Wwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArraySet arraySet0) {
        int v = this.anN;
        if(v < 1) {
            return;
        }
        int v1 = Math.min(v, 3);
        int v2 = this.anF.size();
        for(int v3 = 0; v3 < v2; ++v3) {
            Fragment fragment0 = (Fragment)this.anF.get(v3);
            if(fragment0.mState < v1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fragment0, v1, fragment0.getNextAnim(), fragment0.getNextTransition(), false);
                if(fragment0.mView != null && !fragment0.mHidden && (fragment0.mIsNewlyAdded)) {
                    arraySet0.add(fragment0);
                }
            }
        }
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayList arrayList1) {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public Fragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, String s) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, Bundle bundle0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArraySet arraySet0) {
        int v = arraySet0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Fragment fragment0 = (Fragment)arraySet0.valueAt(v1);
            if(!fragment0.mAdded) {
                View view0 = fragment0.getView();
                fragment0.mPostponedAlpha = view0.getAlpha();
                view0.setAlpha(0.0f);
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayList arrayList1) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, Bundle bundle0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, boolean z) {
        Fragment fragment1 = this.anP;
        if(fragment1 != null) {
            FragmentManager fragmentManager0 = fragment1.getFragmentManager();
            if((fragmentManager0 instanceof FragmentManagerImpl)) {
                ((FragmentManagerImpl)fragmentManager0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fragment0, true);
            }
        }
        for(Object object0: this.anM) {
            FragmentLifecycleCallbacksHolder fragmentManagerImpl$FragmentLifecycleCallbacksHolder0 = (FragmentLifecycleCallbacksHolder)object0;
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, AnimationOrAnimator fragmentManagerImpl$AnimationOrAnimator0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayList arrayList1) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayList arrayList1, int v, int v1) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BackStackRecord backStackRecord0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, Context context0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, Bundle bundle0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, boolean z) {
        Fragment fragment1 = this.anP;
        if(fragment1 != null) {
            FragmentManager fragmentManager0 = fragment1.getFragmentManager();
            if((fragmentManager0 instanceof FragmentManagerImpl)) {
                ((FragmentManagerImpl)fragmentManager0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fragment0, true);
            }
        }
        for(Object object0: this.anM) {
            FragmentLifecycleCallbacksHolder fragmentManagerImpl$FragmentLifecycleCallbacksHolder0 = (FragmentLifecycleCallbacksHolder)object0;
        }
    }

    @Override  // androidx.fragment.app.FragmentManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBackStackChangedListener fragmentManager$OnBackStackChangedListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OpGenerator fragmentManagerImpl$OpGenerator0, boolean z) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayList arrayList1, int v, int v1, ArraySet arraySet0) {
    }

    private static Animation.AnimationListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animation animation0) {
    }

    static AnimationOrAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, float f, float f1) {
    }

    static AnimationOrAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, float f, float f1, float f2, float f3) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, AnimationOrAnimator fragmentManagerImpl$AnimationOrAnimator0, int v) {

        class androidx.fragment.app.FragmentManagerImpl.3 extends AnimatorListenerAdapter {
            final FragmentManagerImpl aoo;
            final View aoq;
            final ViewGroup val$container;
            final Fragment val$fragment;

            androidx.fragment.app.FragmentManagerImpl.3(FragmentManagerImpl fragmentManagerImpl0, ViewGroup viewGroup0, View view0, Fragment fragment0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        }


        class androidx.fragment.app.FragmentManagerImpl.2 extends AnimationListenerWrapper {
            final FragmentManagerImpl aoo;
            final ViewGroup val$container;
            final Fragment val$fragment;

            androidx.fragment.app.FragmentManagerImpl.2(FragmentManagerImpl fragmentManagerImpl0, Animation.AnimationListener animation$AnimationListener0, ViewGroup viewGroup0, Fragment fragment0) {
            }

            @Override  // androidx.fragment.app.FragmentManagerImpl$AnimationListenerWrapper
            public void onAnimationEnd(Animation animation0) {

                class androidx.fragment.app.FragmentManagerImpl.2.1 implements Runnable {
                    final androidx.fragment.app.FragmentManagerImpl.2 aop;

                    androidx.fragment.app.FragmentManagerImpl.2.1() {
                        androidx.fragment.app.FragmentManagerImpl.2.this = fragmentManagerImpl$20;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentManagerNonConfig fragmentManagerNonConfig0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RuntimeException runtimeException0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayList arrayList1, int v, int v1) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, AnimationOrAnimator fragmentManagerImpl$AnimationOrAnimator0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnimationOrAnimator fragmentManagerImpl$AnimationOrAnimator0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BackStackRecord backStackRecord0) {
    }

    AnimationOrAnimator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, int v, boolean z, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, BackStackRecord backStackRecord0) {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, String s, Fragment fragment0) {
        if(fragment0.mIndex < 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new IllegalStateException("Fragment " + fragment0 + " is not currently in the FragmentManager"));
        }
        bundle0.putInt(s, fragment0.mIndex);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcelable parcelable0, FragmentManagerNonConfig fragmentManagerNonConfig0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BackStackRecord backStackRecord0, boolean z, boolean z1, boolean z2) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, int v, int v1, int v2, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, Context context0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, Bundle bundle0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, View view0, Bundle bundle0, boolean z) {
        Fragment fragment1 = this.anP;
        if(fragment1 != null) {
            FragmentManager fragmentManager0 = fragment1.getFragmentManager();
            if((fragmentManager0 instanceof FragmentManagerImpl)) {
                ((FragmentManagerImpl)fragmentManager0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fragment0, view0, bundle0, true);
            }
        }
        for(Object object0: this.anM) {
            FragmentLifecycleCallbacksHolder fragmentManagerImpl$FragmentLifecycleCallbacksHolder0 = (FragmentLifecycleCallbacksHolder)object0;
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Fragment fragment0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentHostCallback fragmentHostCallback0, FragmentContainer fragmentContainer0, Fragment fragment0) {
        if(this.mHost == null) {
            this.mHost = fragmentHostCallback0;
            this.anO = fragmentContainer0;
            this.anP = fragment0;
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    @Override  // androidx.fragment.app.FragmentManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentLifecycleCallbacks fragmentManager$FragmentLifecycleCallbacks0) {
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.anM;
        synchronized(copyOnWriteArrayList0) {
            int v1 = this.anM.size();
            for(int v = 0; v < v1; ++v) {
                if(((FragmentLifecycleCallbacksHolder)this.anM.get(v)).aoy == fragmentManager$FragmentLifecycleCallbacks0) {
                    this.anM.remove(v);
                    break;
                }
            }
            return;
        }
    }

    @Override  // androidx.fragment.app.FragmentManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FragmentLifecycleCallbacks fragmentManager$FragmentLifecycleCallbacks0, boolean z) {
        FragmentLifecycleCallbacksHolder fragmentManagerImpl$FragmentLifecycleCallbacksHolder0 = new FragmentLifecycleCallbacksHolder(fragmentManager$FragmentLifecycleCallbacks0, z);
        this.anM.add(fragmentManagerImpl$FragmentLifecycleCallbacksHolder0);
    }

    @Override  // androidx.fragment.app.FragmentManager
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBackStackChangedListener fragmentManager$OnBackStackChangedListener0) {
        if(this.anL == null) {
            this.anL = new ArrayList();
        }
        this.anL.add(fragmentManager$OnBackStackChangedListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OpGenerator fragmentManagerImpl$OpGenerator0, boolean z) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, ArrayList arrayList1, String s, int v, int v1) {
    }

    private void X(int v) {
    }

    public static int Y(int v) {
    }

    public void dispatchActivityCreated() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.X(2);
    }

    public void dispatchConfigurationChanged(Configuration configuration0) {
        for(int v = 0; v < this.anF.size(); ++v) {
            Fragment fragment0 = (Fragment)this.anF.get(v);
            if(fragment0 != null) {
                fragment0.performConfigurationChanged(configuration0);
            }
        }
    }

    public boolean dispatchContextItemSelected(MenuItem menuItem0) {
    }

    public void dispatchCreate() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.X(1);
    }

    public boolean dispatchCreateOptionsMenu(Menu menu0, MenuInflater menuInflater0) {
    }

    public void dispatchDestroy() {
        this.mDestroyed = true;
        this.execPendingActions();
        this.X(0);
        this.mHost = null;
        this.anO = null;
        this.anP = null;
    }

    public void dispatchDestroyView() {
    }

    public void dispatchLowMemory() {
    }

    public void dispatchMultiWindowModeChanged(boolean z) {
    }

    public boolean dispatchOptionsItemSelected(MenuItem menuItem0) {
    }

    public void dispatchOptionsMenuClosed(Menu menu0) {
    }

    public void dispatchPause() {
    }

    public void dispatchPictureInPictureModeChanged(boolean z) {
    }

    public boolean dispatchPrepareOptionsMenu(Menu menu0) {
    }

    public void dispatchResume() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.X(4);
    }

    public void dispatchStart() {
    }

    public void dispatchStop() {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
        SparseArray sparseArray0 = this.anG;
        if(sparseArray0 != null) {
            int v1 = sparseArray0.size();
            if(v1 > 0) {
                printWriter0.print(s);
                printWriter0.print("Active Fragments in ");
                printWriter0.print(Integer.toHexString(System.identityHashCode(this)));
                printWriter0.println(":");
                for(int v2 = 0; v2 < v1; ++v2) {
                    Fragment fragment0 = (Fragment)this.anG.valueAt(v2);
                    printWriter0.print(s);
                    printWriter0.print("  #");
                    printWriter0.print(v2);
                    printWriter0.print(": ");
                    printWriter0.println(fragment0);
                    if(fragment0 != null) {
                        fragment0.dump(s + "    ", fileDescriptor0, printWriter0, arr_s);
                    }
                }
            }
        }
        int v3 = this.anF.size();
        if(v3 > 0) {
            printWriter0.print(s);
            printWriter0.println("Added Fragments:");
            for(int v4 = 0; v4 < v3; ++v4) {
                Fragment fragment1 = (Fragment)this.anF.get(v4);
                printWriter0.print(s);
                printWriter0.print("  #");
                printWriter0.print(v4);
                printWriter0.print(": ");
                printWriter0.println(fragment1.toString());
            }
        }
        ArrayList arrayList0 = this.anI;
        if(arrayList0 != null) {
            int v5 = arrayList0.size();
            if(v5 > 0) {
                printWriter0.print(s);
                printWriter0.println("Fragments Created Menus:");
                for(int v6 = 0; v6 < v5; ++v6) {
                    Fragment fragment2 = (Fragment)this.anI.get(v6);
                    printWriter0.print(s);
                    printWriter0.print("  #");
                    printWriter0.print(v6);
                    printWriter0.print(": ");
                    printWriter0.println(fragment2.toString());
                }
            }
        }
        ArrayList arrayList1 = this.anH;
        if(arrayList1 != null) {
            int v7 = arrayList1.size();
            if(v7 > 0) {
                printWriter0.print(s);
                printWriter0.println("Back Stack:");
                for(int v8 = 0; v8 < v7; ++v8) {
                    BackStackRecord backStackRecord0 = (BackStackRecord)this.anH.get(v8);
                    printWriter0.print(s);
                    printWriter0.print("  #");
                    printWriter0.print(v8);
                    printWriter0.print(": ");
                    printWriter0.println(backStackRecord0.toString());
                    backStackRecord0.dump(s + "    ", fileDescriptor0, printWriter0, arr_s);
                }
            }
        }
        synchronized(this) {
            if(this.anJ != null) {
                int v9 = this.anJ.size();
                if(v9 > 0) {
                    printWriter0.print(s);
                    printWriter0.println("Back Stack Indices:");
                    for(int v10 = 0; v10 < v9; ++v10) {
                        BackStackRecord backStackRecord1 = (BackStackRecord)this.anJ.get(v10);
                        printWriter0.print(s);
                        printWriter0.print("  #");
                        printWriter0.print(v10);
                        printWriter0.print(": ");
                        printWriter0.println(backStackRecord1);
                    }
                }
            }
            if(this.anK != null && this.anK.size() > 0) {
                printWriter0.print(s);
                printWriter0.print("mAvailBackStackIndices: ");
                printWriter0.println(Arrays.toString(this.anK.toArray()));
            }
        }
        ArrayList arrayList2 = this.anC;
        if(arrayList2 != null) {
            int v11 = arrayList2.size();
            if(v11 > 0) {
                printWriter0.print(s);
                printWriter0.println("Pending Actions:");
                for(int v = 0; v < v11; ++v) {
                    OpGenerator fragmentManagerImpl$OpGenerator0 = (OpGenerator)this.anC.get(v);
                    printWriter0.print(s);
                    printWriter0.print("  #");
                    printWriter0.print(v);
                    printWriter0.print(": ");
                    printWriter0.println(fragmentManagerImpl$OpGenerator0);
                }
            }
        }
        printWriter0.print(s);
        printWriter0.println("FragmentManager misc state:");
        printWriter0.print(s);
        printWriter0.print("  mHost=");
        printWriter0.println(this.mHost);
        printWriter0.print(s);
        printWriter0.print("  mContainer=");
        printWriter0.println(this.anO);
        if(this.anP != null) {
            printWriter0.print(s);
            printWriter0.print("  mParent=");
            printWriter0.println(this.anP);
        }
        printWriter0.print(s);
        printWriter0.print("  mCurState=");
        printWriter0.print(this.anN);
        printWriter0.print(" mStateSaved=");
        printWriter0.print(this.mStateSaved);
        printWriter0.print(" mStopped=");
        printWriter0.print(this.mStopped);
        printWriter0.print(" mDestroyed=");
        printWriter0.println(this.mDestroyed);
        if(this.anS) {
            printWriter0.print(s);
            printWriter0.print("  mNeedMenuInvalidate=");
            printWriter0.println(this.anS);
        }
        if(this.anT != null) {
            printWriter0.print(s);
            printWriter0.print("  mNoTransactionsBecause=");
            printWriter0.println(this.anT);
        }
    }

    public boolean execPendingActions() {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public boolean executePendingTransactions() {
    }

    public Fragment findFragmentByWho(String s) {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public int getBackStackEntryCount() {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public List getFragments() {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public boolean isDestroyed() {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public boolean isStateSaved() {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public FragmentTransaction jY() {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public Fragment ka() {
    }

    List kb() {
    }

    int kc() {
    }

    void kd() {
    }

    private void ke() {
    }

    void kf() {
    }

    private void kg() {
    }

    private void kh() {
    }

    private void ki() {
    }

    void kj() {
    }

    void kk() {
    }

    FragmentManagerNonConfig kl() {
    }

    void km() {
    }

    private void kn() {
    }

    LayoutInflater.Factory2 ko() {
    }

    public void noteStateNotSaved() {
    }

    @Override  // android.view.LayoutInflater$Factory2
    public View onCreateView(View view0, String s, Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.view.LayoutInflater$Factory
    public View onCreateView(String s, Context context0, AttributeSet attributeSet0) {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public void popBackStack() {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public void popBackStack(int v, int v1) {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public void popBackStack(String s, int v) {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public boolean popBackStackImmediate() {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public boolean popBackStackImmediate(int v, int v1) {
    }

    @Override  // androidx.fragment.app.FragmentManager
    public boolean popBackStackImmediate(String s, int v) {
    }

    Parcelable saveAllState() {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(0x80);
        stringBuilder0.append("FragmentManager{");
        stringBuilder0.append(Integer.toHexString(System.identityHashCode(this)));
        stringBuilder0.append(" in ");
        Fragment fragment0 = this.anP;
        if(fragment0 == null) {
            DebugUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mHost, stringBuilder0);
        }
        else {
            DebugUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fragment0, stringBuilder0);
        }
        stringBuilder0.append("}}");
        return stringBuilder0.toString();
    }

    class androidx.fragment.app.FragmentManagerImpl.1 implements Runnable {
        final FragmentManagerImpl aoo;

        androidx.fragment.app.FragmentManagerImpl.1(FragmentManagerImpl fragmentManagerImpl0) {
        }

        @Override
        public void run() {
        }
    }

}

