package androidx.appcompat.graphics.drawable;

import android.content.Context;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

class StateListDrawable extends DrawableContainer {
    static class StateListState extends DrawableContainerState {
        int[][] fA;

        StateListState(StateListState stateListDrawable$StateListState0, StateListDrawable stateListDrawable0, Resources resources0) {
        }

        @Override  // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        void IIlllllllll() {
        }

        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
        }

        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, Drawable drawable0) {
            int v = this.addChild(drawable0);
            this.fA[v] = arr_v;
            return v;
        }

        @Override  // androidx.appcompat.graphics.drawable.DrawableContainer$DrawableContainerState
        public void growArray(int v, int v1) {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable() {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable(Resources resources0) {
        }
    }

    private static final boolean DEBUG;
    private static final String TAG;
    private boolean eb;
    private StateListState fz;

    StateListDrawable() {
    }

    StateListDrawable(StateListState stateListDrawable$StateListState0) {
        if(stateListDrawable$StateListState0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stateListDrawable$StateListState0);
        }
    }

    StateListDrawable(StateListState stateListDrawable$StateListState0, Resources resources0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new StateListState(stateListDrawable$StateListState0, this, resources0));
        this.onStateChange(this.getState());
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    DrawableContainerState Il() {
        return this.Ill();
    }

    StateListState Ill() {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    void Illl() {
    }

    StateListState O0000000() {
        return this.fz;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
    }

    int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DrawableContainerState drawableContainer$DrawableContainerState0) {
    }

    int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
    }

    public void addState(int[] arr_v, Drawable drawable0) {
        if(drawable0 != null) {
            this.fz.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v, drawable0);
            this.onStateChange(this.getState());
        }
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public void applyTheme(Resources.Theme resources$Theme0) {
        super.applyTheme(resources$Theme0);
        this.onStateChange(this.getState());
    }

    int getStateCount() {
        return this.fz.getChildCount();
    }

    Drawable getStateDrawable(int v) {
    }

    int[] getStateSet(int v) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public boolean isStateful() {
        return true;
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    public Drawable mutate() {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableContainer
    protected boolean onStateChange(int[] arr_v) {
    }
}

