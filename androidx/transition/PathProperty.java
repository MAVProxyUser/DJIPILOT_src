package androidx.transition;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

class PathProperty extends Property {
    private final Property aNO;
    private final PathMeasure aNP;
    private final float aNQ;
    private final float[] aNR;
    private final PointF aNS;
    private float aNT;

    PathProperty(Property property0, Path path0) {
    }

    public Float Kkkkkkk(Object object0) {
    }

    @Override  // android.util.Property
    public Object get(Object object0) {
        return this.Kkkkkkk(object0);
    }

    public void set(Object object0, Float float0) {
        this.aNT = (float)float0;
        this.aNP.getPosTan(this.aNQ * ((float)float0), this.aNR, null);
        this.aNS.x = this.aNR[0];
        this.aNS.y = this.aNR[1];
        this.aNO.set(object0, this.aNS);
    }

    @Override  // android.util.Property
    public void set(Object object0, Object object1) {
        this.set(object0, ((Float)object1));
    }
}

