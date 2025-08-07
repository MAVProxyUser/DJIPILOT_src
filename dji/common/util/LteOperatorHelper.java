package dji.common.util;

import android.util.SparseArray;

public class LteOperatorHelper {
    static class Holder {
        private static LteOperatorHelper INSTANCE;

        static {
            Holder.INSTANCE = new LteOperatorHelper(null);
        }

        static LteOperatorHelper access$000() {
            return Holder.INSTANCE;
        }
    }

    public interface OperatorNameGetter {
        void onGetName(String arg1);
    }

    private SparseArray mOperatorCache;

    private LteOperatorHelper() {
    }

    LteOperatorHelper(dji.common.util.LteOperatorHelper.1 lteOperatorHelper$10) {
    }

    public static LteOperatorHelper getInstance() {
        return Holder.access$000();
    }

    private int getKey(int v, int v1) {
    }

    public String getName(int v, int v1) {
    }

    public String getName(int v, int v1, OperatorNameGetter lteOperatorHelper$OperatorNameGetter0) {
    }

    public void lambda$syncNameFromLocate$0$LteOperatorHelper(int v, int v1, OperatorNameGetter lteOperatorHelper$OperatorNameGetter0) {
        String s = this.readName(v, v1);
        this.mOperatorCache.put(this.getKey(v, v1), s);
        if(lteOperatorHelper$OperatorNameGetter0 != null) {
            lteOperatorHelper$OperatorNameGetter0.onGetName(s);
        }
    }

    private String readName(int v, int v1) {
    }

    private void syncNameFromLocate(int v, int v1, OperatorNameGetter lteOperatorHelper$OperatorNameGetter0) {
    }

    class dji.common.util.LteOperatorHelper.1 {
    }

}

