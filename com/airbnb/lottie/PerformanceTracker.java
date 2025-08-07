package com.airbnb.lottie;

import androidx.core.util.Pair;
import com.airbnb.lottie.utils.MeanCalculator;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class PerformanceTracker {
    public interface FrameListener {
        void Illllllllll(float arg1);
    }

    private final Set bet;
    private final Map beu;
    private final Comparator bev;
    private boolean enabled;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrameListener performanceTracker$FrameListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrameListener performanceTracker$FrameListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, float f) {
        if(!this.enabled) {
            return;
        }
        MeanCalculator meanCalculator0 = (MeanCalculator)this.beu.get(s);
        if(meanCalculator0 == null) {
            meanCalculator0 = new MeanCalculator();
            this.beu.put(s, meanCalculator0);
        }
        meanCalculator0.IIlllllllll(f);
        if(s.equals("__container")) {
            for(Object object0: this.bet) {
                ((FrameListener)object0).Illllllllll(f);
            }
        }
    }

    void setEnabled(boolean z) {
    }

    public void uq() {
    }

    public void ur() {
    }

    public List us() {
    }

    class com.airbnb.lottie.PerformanceTracker.1 implements Comparator {
        final PerformanceTracker bew;

        com.airbnb.lottie.PerformanceTracker.1() {
            PerformanceTracker.this = performanceTracker0;
            super();
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pair pair0, Pair pair1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

}

