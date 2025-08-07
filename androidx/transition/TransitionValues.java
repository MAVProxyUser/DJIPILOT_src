package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;

public class TransitionValues {
    final ArrayList aPy;
    public final Map values;
    public View view;

    @Override
    public boolean equals(Object object0) {
        return ((object0 instanceof TransitionValues)) && this.view == ((TransitionValues)object0).view && (this.values.equals(((TransitionValues)object0).values));
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

