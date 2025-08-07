package dji.midware.util.save;

import java.text.DateFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class StreamDataLogHelper implements IStreamDataObserverGlobalListener {
    private int interval;
    private DateFormat kSf;
    private static boolean khD;
    private boolean lqP;
    private int lqQ;
    private boolean lqR;
    private int lqS;
    private int lqT;
    private StringBuffer lqU;
    private Object lqV;
    private List lqW;
    private List lqX;
    private boolean lqY;
    private int lqr;

    static {
    }

    @Override  // dji.midware.util.save.StreamDataObserver$IStreamDataObserverGlobalListener
    public void Wwwww(Map map0) {
    }

    private boolean Wwwwwwwwwwwww(List list0, List list1) {
        if(list0 == null && list1 == null) {
            return true;
        }
        return list0 == null || list1 == null ? false : Arrays.equals(list0.toArray(), list1.toArray());
    }

    private void ga(List list0) {
    }

    private String getTimeString() {
    }

    private void log2File(String s) {
    }

    public void start() {
    }

    public void stop() {
    }
}

