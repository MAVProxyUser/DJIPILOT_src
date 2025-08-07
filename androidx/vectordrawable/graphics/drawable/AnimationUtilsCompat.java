package androidx.vectordrawable.graphics.drawable;

import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.CycleInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class AnimationUtilsCompat {
    private static Interpolator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, Resources.Theme resources$Theme0, XmlPullParser xmlPullParser0) throws XmlPullParserException, IOException {
        AccelerateInterpolator accelerateInterpolator0;
        int v = xmlPullParser0.getDepth();
        Interpolator interpolator0 = null;
        while(true) {
        label_2:
            int v1 = xmlPullParser0.next();
            if(v1 == 3 && xmlPullParser0.getDepth() <= v) {
                return interpolator0;
            }
            switch(v1) {
                case 1: {
                    return interpolator0;
                }
                case 2: {
                    goto label_6;
                }
            }
            goto label_2;
        label_6:
            AttributeSet attributeSet0 = Xml.asAttributeSet(xmlPullParser0);
            String s = xmlPullParser0.getName();
            if(s.equals("linearInterpolator")) {
                interpolator0 = new LinearInterpolator();
                goto label_2;
            }
            if(s.equals("accelerateInterpolator")) {
                accelerateInterpolator0 = new AccelerateInterpolator(context0, attributeSet0);
                interpolator0 = accelerateInterpolator0;
                goto label_2;
            }
            if(s.equals("decelerateInterpolator")) {
                accelerateInterpolator0 = new DecelerateInterpolator(context0, attributeSet0);
                interpolator0 = accelerateInterpolator0;
                goto label_2;
            }
            if(s.equals("accelerateDecelerateInterpolator")) {
                interpolator0 = new AccelerateDecelerateInterpolator();
                goto label_2;
            }
            if(s.equals("cycleInterpolator")) {
                accelerateInterpolator0 = new CycleInterpolator(context0, attributeSet0);
                interpolator0 = accelerateInterpolator0;
                goto label_2;
            }
            if(s.equals("anticipateInterpolator")) {
                accelerateInterpolator0 = new AnticipateInterpolator(context0, attributeSet0);
                interpolator0 = accelerateInterpolator0;
                goto label_2;
            }
            if(s.equals("overshootInterpolator")) {
                accelerateInterpolator0 = new OvershootInterpolator(context0, attributeSet0);
                interpolator0 = accelerateInterpolator0;
                goto label_2;
            }
            if(s.equals("anticipateOvershootInterpolator")) {
                accelerateInterpolator0 = new AnticipateOvershootInterpolator(context0, attributeSet0);
                interpolator0 = accelerateInterpolator0;
                goto label_2;
            }
            if(s.equals("bounceInterpolator")) {
                interpolator0 = new BounceInterpolator();
                goto label_2;
            }
            if(s.equals("pathInterpolator")) {
                accelerateInterpolator0 = new PathInterpolatorCompat(context0, attributeSet0, xmlPullParser0);
                interpolator0 = accelerateInterpolator0;
                goto label_2;
            }
            throw new RuntimeException("Unknown interpolator name: " + xmlPullParser0.getName());
        }
        return interpolator0;
    }

    public static Interpolator loadInterpolator(Context context0, int v) throws Resources.NotFoundException {
        Interpolator interpolator0;
        if(Build.VERSION.SDK_INT >= 21) {
            return AnimationUtils.loadInterpolator(context0, v);
        }
        XmlResourceParser xmlResourceParser0 = null;
        if(v != 0x10C000F) {
            goto label_5;
        }
        try {
            return new FastOutLinearInInterpolator();
        label_5:
            switch(v) {
                case 0x10C000D: {
                    return new FastOutSlowInInterpolator();
                }
                case 0x10C000E: {
                    return new LinearOutSlowInInterpolator();
                }
                default: {
                    xmlResourceParser0 = context0.getResources().getAnimation(v);
                    interpolator0 = AnimationUtilsCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, context0.getResources(), context0.getTheme(), xmlResourceParser0);
                }
            }
        }
        catch(XmlPullParserException xmlPullParserException0) {
            goto label_20;
        }
        catch(IOException iOException0) {
            goto label_23;
        }
        catch(Throwable throwable0) {
            goto label_26;
        }
        if(xmlResourceParser0 != null) {
            xmlResourceParser0.close();
        }
        return interpolator0;
        try {
            try {
                goto label_26;
            }
            catch(XmlPullParserException xmlPullParserException0) {
            }
            catch(IOException iOException0) {
                goto label_23;
            }
        label_20:
            Resources.NotFoundException resources$NotFoundException0 = new Resources.NotFoundException("Can\'t load animation resource ID #0x" + Integer.toHexString(v));
            resources$NotFoundException0.initCause(xmlPullParserException0);
            throw resources$NotFoundException0;
        label_23:
            Resources.NotFoundException resources$NotFoundException1 = new Resources.NotFoundException("Can\'t load animation resource ID #0x" + Integer.toHexString(v));
            resources$NotFoundException1.initCause(iOException0);
            throw resources$NotFoundException1;
        }
        catch(Throwable throwable0) {
        }
    label_26:
        if(xmlResourceParser0 != null) {
            xmlResourceParser0.close();
        }
        throw throwable0;
    }
}

