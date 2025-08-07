package androidx.transition;

import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.collection.ArrayMap;
import androidx.core.content.res.TypedArrayUtils;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class TransitionInflater {
    private static final Class[] aOZ;
    private static final ArrayMap aPa;
    private final Context mContext;

    static {
    }

    private TransitionInflater(Context context0) {
    }

    public static TransitionInflater Kkkkk(Context context0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Transition transition0) throws XmlPullParserException, IOException {
    }

    private Transition Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Transition transition0) throws XmlPullParserException, IOException {
    }

    private TransitionManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XmlPullParser xmlPullParser0, AttributeSet attributeSet0, ViewGroup viewGroup0) throws XmlPullParserException, IOException {
    }

    private Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0, Class class0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0, XmlPullParser xmlPullParser0, ViewGroup viewGroup0, TransitionManager transitionManager0) throws Resources.NotFoundException {
        TypedArray typedArray0 = this.mContext.obtainStyledAttributes(attributeSet0, Styleable.aOm);
        int v = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "transition", 2, -1);
        int v1 = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "fromScene", 0, -1);
        Scene scene0 = null;
        Scene scene1 = v1 >= 0 ? Scene.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup0, v1, this.mContext) : null;
        int v2 = TypedArrayUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typedArray0, xmlPullParser0, "toScene", 1, -1);
        if(v2 >= 0) {
            scene0 = Scene.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup0, v2, this.mContext);
        }
        if(v >= 0) {
            Transition transition0 = this.cl(v);
            if(transition0 != null) {
                if(scene0 == null) {
                    throw new RuntimeException("No toScene for transition ID " + v);
                }
                if(scene1 == null) {
                    transitionManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(scene0, transition0);
                }
                else {
                    transitionManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(scene1, scene0, transition0);
                }
            }
        }
        typedArray0.recycle();
    }

    public TransitionManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ViewGroup viewGroup0) {
    }

    public Transition cl(int v) {
    }
}

