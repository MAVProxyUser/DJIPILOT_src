package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;
import androidx.core.content.res.TypedArrayUtils;
import java.util.ArrayList;
import java.util.List;

public abstract class Transition implements Cloneable {
    static class AnimationInfo {
        TransitionValues aOW;
        WindowIdImpl aOX;
        Transition aOY;
        String mName;
        View mView;

        AnimationInfo(View view0, String s, Transition transition0, WindowIdImpl windowIdImpl0, TransitionValues transitionValues0) {
        }
    }

    static class ArrayListManager {
        static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, Object object0) {
        }

        static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, Object object0) {
        }
    }

    public static abstract class EpicenterCallback {
        public abstract Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition arg1);
    }

    public @interface MatchOrder {
    }

    public interface TransitionListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition arg1);
    }

    static final boolean DBG;
    private static final int[] DEFAULT_MATCH_ORDER;
    private static final String LOG_TAG;
    private static final int MATCH_FIRST;
    public static final int MATCH_ID;
    private static final String MATCH_ID_STR;
    public static final int MATCH_INSTANCE;
    private static final String MATCH_INSTANCE_STR;
    public static final int MATCH_ITEM_ID;
    private static final String MATCH_ITEM_ID_STR;
    private static final int MATCH_LAST;
    public static final int MATCH_NAME;
    private static final String MATCH_NAME_STR;
    private static final PathMotion STRAIGHT_PATH_MOTION;
    private ArrayList mAnimators;
    boolean mCanRemoveViews;
    ArrayList mCurrentAnimators;
    long mDuration;
    private TransitionValuesMaps mEndValues;
    private ArrayList mEndValuesList;
    private boolean mEnded;
    private EpicenterCallback mEpicenterCallback;
    private TimeInterpolator mInterpolator;
    private ArrayList mListeners;
    private int[] mMatchOrder;
    private String mName;
    private ArrayMap mNameOverrides;
    private int mNumInstances;
    TransitionSet mParent;
    private PathMotion mPathMotion;
    private boolean mPaused;
    TransitionPropagation mPropagation;
    private ViewGroup mSceneRoot;
    private long mStartDelay;
    private TransitionValuesMaps mStartValues;
    private ArrayList mStartValuesList;
    private ArrayList mTargetChildExcludes;
    private ArrayList mTargetExcludes;
    private ArrayList mTargetIdChildExcludes;
    private ArrayList mTargetIdExcludes;
    ArrayList mTargetIds;
    private ArrayList mTargetNameExcludes;
    private ArrayList mTargetNames;
    private ArrayList mTargetTypeChildExcludes;
    private ArrayList mTargetTypeExcludes;
    private ArrayList mTargetTypes;
    ArrayList mTargets;
    private static ThreadLocal sRunningAnimators;

    static {
    }

    public Transition() {
    }

    public Transition(Context context0, AttributeSet attributeSet0) {
        this.mName = this.getClass().getName();
        this.mStartDelay = -1L;
        this.mDuration = -1L;
        this.mInterpolator = null;
        this.mTargetIds = new ArrayList();
        this.mTargets = new ArrayList();
        this.mTargetNames = null;
        this.mTargetTypes = null;
        this.mTargetIdExcludes = null;
        this.mTargetExcludes = null;
        this.mTargetTypeExcludes = null;
        this.mTargetNameExcludes = null;
        this.mTargetIdChildExcludes = null;
        this.mTargetChildExcludes = null;
        this.mTargetTypeChildExcludes = null;
        this.mStartValues = new TransitionValuesMaps();
        this.mEndValues = new TransitionValuesMaps();
        this.mParent = null;
        this.mMatchOrder = Transition.DEFAULT_MATCH_ORDER;
        this.mSceneRoot = null;
        this.mCanRemoveViews = false;
        this.mCurrentAnimators = new ArrayList();
        this.mNumInstances = 0;
        this.mPaused = false;
        this.mEnded = false;
        this.mListeners = null;
        this.mAnimators = new ArrayList();
        this.mPathMotion = Transition.STRAIGHT_PATH_MOTION;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, Styleable.aOn);
        long v = (long)TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, ((XmlResourceParser)attributeSet0), "duration", 1, -1);
        if(v >= 0L) {
            this.setDuration(v);
        }
        long v1 = (long)TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, ((XmlResourceParser)attributeSet0), "startDelay", 2, -1);
        if(v1 > 0L) {
            this.setStartDelay(v1);
        }
        int v2 = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, ((XmlResourceParser)attributeSet0), "interpolator", 0, 0);
        if(v2 > 0) {
            this.setInterpolator(AnimationUtils.loadInterpolator(context0, v2));
        }
        String s = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, ((XmlResourceParser)attributeSet0), "matchOrder", 3);
        if(s != null) {
            this.setMatchOrder(Transition.parseMatchOrder(s));
        }
        typedArray0.recycle();
    }

    public Transition addListener(TransitionListener transition$TransitionListener0) {
        if(this.mListeners == null) {
            this.mListeners = new ArrayList();
        }
        this.mListeners.add(transition$TransitionListener0);
        return this;
    }

    public Transition addTarget(int v) {
        if(v != 0) {
            this.mTargetIds.add(Integer.valueOf(v));
        }
        return this;
    }

    public Transition addTarget(View view0) {
    }

    public Transition addTarget(Class class0) {
    }

    public Transition addTarget(String s) {
        if(this.mTargetNames == null) {
            this.mTargetNames = new ArrayList();
        }
        this.mTargetNames.add(s);
        return this;
    }

    private void addUnmatched(ArrayMap arrayMap0, ArrayMap arrayMap1) {
        for(int v1 = 0; v1 < arrayMap0.size(); ++v1) {
            TransitionValues transitionValues0 = (TransitionValues)arrayMap0.valueAt(v1);
            if(this.isValidTarget(transitionValues0.view)) {
                this.mStartValuesList.add(transitionValues0);
                this.mEndValuesList.add(null);
            }
        }
        for(int v = 0; v < arrayMap1.size(); ++v) {
            TransitionValues transitionValues1 = (TransitionValues)arrayMap1.valueAt(v);
            if(this.isValidTarget(transitionValues1.view)) {
                this.mEndValuesList.add(transitionValues1);
                this.mStartValuesList.add(null);
            }
        }
    }

    private static void addViewValues(TransitionValuesMaps transitionValuesMaps0, View view0, TransitionValues transitionValues0) {
    }

    private static boolean alreadyContains(int[] arr_v, int v) {
    }

    protected void animate(Animator animator0) {
        if(animator0 == null) {
            this.end();
            return;
        }
        if(this.getDuration() >= 0L) {
            animator0.setDuration(this.getDuration());
        }
        if(this.getStartDelay() >= 0L) {
            animator0.setStartDelay(this.getStartDelay());
        }
        if(this.getInterpolator() != null) {
            animator0.setInterpolator(this.getInterpolator());
        }
        animator0.addListener(new AnimatorListenerAdapter() {
            final Transition aOV;

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        });
        animator0.start();
    }

    protected void cancel() {
    }

    public abstract void captureEndValues(TransitionValues arg1);

    private void captureHierarchy(View view0, boolean z) {
    }

    void capturePropagationValues(TransitionValues transitionValues0) {
    }

    public abstract void captureStartValues(TransitionValues arg1);

    void captureValues(ViewGroup viewGroup0, boolean z) {
    }

    void clearValues(boolean z) {
    }

    public Transition clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return this.clone();
    }

    public Animator createAnimator(ViewGroup viewGroup0, TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    protected void createAnimators(ViewGroup viewGroup0, TransitionValuesMaps transitionValuesMaps0, TransitionValuesMaps transitionValuesMaps1, ArrayList arrayList0, ArrayList arrayList1) {
    }

    protected void end() {
    }

    public Transition excludeChildren(int v, boolean z) {
    }

    public Transition excludeChildren(View view0, boolean z) {
    }

    public Transition excludeChildren(Class class0, boolean z) {
    }

    private ArrayList excludeId(ArrayList arrayList0, int v, boolean z) {
    }

    private static ArrayList excludeObject(ArrayList arrayList0, Object object0, boolean z) {
    }

    public Transition excludeTarget(int v, boolean z) {
    }

    public Transition excludeTarget(View view0, boolean z) {
        this.mTargetExcludes = this.excludeView(this.mTargetExcludes, view0, z);
        return this;
    }

    public Transition excludeTarget(Class class0, boolean z) {
        this.mTargetTypeExcludes = this.excludeType(this.mTargetTypeExcludes, class0, z);
        return this;
    }

    public Transition excludeTarget(String s, boolean z) {
    }

    private ArrayList excludeType(ArrayList arrayList0, Class class0, boolean z) {
    }

    private ArrayList excludeView(ArrayList arrayList0, View view0, boolean z) {
    }

    void forceToEnd(ViewGroup viewGroup0) {
    }

    public long getDuration() {
    }

    public Rect getEpicenter() {
    }

    public EpicenterCallback getEpicenterCallback() {
    }

    public TimeInterpolator getInterpolator() {
    }

    TransitionValues getMatchedTransitionValues(View view0, boolean z) {
    }

    public String getName() {
        return this.mName;
    }

    public PathMotion getPathMotion() {
    }

    public TransitionPropagation getPropagation() {
        return this.mPropagation;
    }

    private static ArrayMap getRunningAnimators() {
    }

    public long getStartDelay() {
    }

    public List getTargetIds() {
    }

    public List getTargetNames() {
    }

    public List getTargetTypes() {
    }

    public List getTargets() {
    }

    public String[] getTransitionProperties() {
        return null;
    }

    public TransitionValues getTransitionValues(View view0, boolean z) {
    }

    public boolean isTransitionRequired(TransitionValues transitionValues0, TransitionValues transitionValues1) {
    }

    private static boolean isValidMatch(int v) {
    }

    boolean isValidTarget(View view0) {
    }

    private static boolean isValueChanged(TransitionValues transitionValues0, TransitionValues transitionValues1, String s) {
        Object object0 = transitionValues0.values.get(s);
        Object object1 = transitionValues1.values.get(s);
        if(object0 == null && object1 == null) {
            return false;
        }
        return object0 != null && object1 != null ? 1 ^ object0.equals(object1) : true;
    }

    private void matchIds(ArrayMap arrayMap0, ArrayMap arrayMap1, SparseArray sparseArray0, SparseArray sparseArray1) {
    }

    private void matchInstances(ArrayMap arrayMap0, ArrayMap arrayMap1) {
    }

    private void matchItemIds(ArrayMap arrayMap0, ArrayMap arrayMap1, LongSparseArray longSparseArray0, LongSparseArray longSparseArray1) {
    }

    private void matchNames(ArrayMap arrayMap0, ArrayMap arrayMap1, ArrayMap arrayMap2, ArrayMap arrayMap3) {
    }

    private void matchStartAndEnd(TransitionValuesMaps transitionValuesMaps0, TransitionValuesMaps transitionValuesMaps1) {
    }

    private static int[] parseMatchOrder(String s) {
    }

    public void pause(View view0) {
        if(!this.mEnded) {
            ArrayMap arrayMap0 = Transition.getRunningAnimators();
            WindowIdImpl windowIdImpl0 = ViewUtils.i(view0);
            for(int v = arrayMap0.size() - 1; v >= 0; --v) {
                AnimationInfo transition$AnimationInfo0 = (AnimationInfo)arrayMap0.valueAt(v);
                if(transition$AnimationInfo0.mView != null && (windowIdImpl0.equals(transition$AnimationInfo0.aOX))) {
                    AnimatorUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Animator)arrayMap0.keyAt(v)));
                }
            }
            if(this.mListeners != null && this.mListeners.size() > 0) {
                ArrayList arrayList0 = (ArrayList)this.mListeners.clone();
                int v1 = arrayList0.size();
                for(int v2 = 0; v2 < v1; ++v2) {
                    ((TransitionListener)arrayList0.get(v2)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                }
            }
            this.mPaused = true;
        }
    }

    void playTransition(ViewGroup viewGroup0) {
    }

    public Transition removeListener(TransitionListener transition$TransitionListener0) {
    }

    public Transition removeTarget(int v) {
    }

    public Transition removeTarget(View view0) {
    }

    public Transition removeTarget(Class class0) {
    }

    public Transition removeTarget(String s) {
    }

    public void resume(View view0) {
    }

    private void runAnimator(Animator animator0, ArrayMap arrayMap0) {

        class androidx.transition.Transition.2 extends AnimatorListenerAdapter {
            final ArrayMap aOU;
            final Transition aOV;

            androidx.transition.Transition.2(Transition transition0, ArrayMap arrayMap0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
                this.aOV.mCurrentAnimators.add(animator0);
            }
        }

    }

    protected void runAnimators() {
    }

    void setCanRemoveViews(boolean z) {
    }

    public Transition setDuration(long v) {
    }

    public void setEpicenterCallback(EpicenterCallback transition$EpicenterCallback0) {
        this.mEpicenterCallback = transition$EpicenterCallback0;
    }

    public Transition setInterpolator(TimeInterpolator timeInterpolator0) {
    }

    public void setMatchOrder(int[] arr_v) {
    }

    public void setPathMotion(PathMotion pathMotion0) {
    }

    public void setPropagation(TransitionPropagation transitionPropagation0) {
    }

    Transition setSceneRoot(ViewGroup viewGroup0) {
    }

    public Transition setStartDelay(long v) {
    }

    protected void start() {
        if(this.mNumInstances == 0) {
            if(this.mListeners != null && this.mListeners.size() > 0) {
                ArrayList arrayList0 = (ArrayList)this.mListeners.clone();
                int v = arrayList0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    ((TransitionListener)arrayList0.get(v1)).Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                }
            }
            this.mEnded = false;
        }
        ++this.mNumInstances;
    }

    @Override
    public String toString() {
    }

    String toString(String s) {
    }

    final class androidx.transition.Transition.1 extends PathMotion {
        @Override  // androidx.transition.PathMotion
        public Path getPath(float f, float f1, float f2, float f3) {
        }
    }

}

