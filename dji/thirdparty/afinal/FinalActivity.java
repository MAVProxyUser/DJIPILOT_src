package dji.thirdparty.afinal;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import java.lang.reflect.Field;

public abstract class FinalActivity extends Activity {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class Method extends Enum {
        private static final Method[] $VALUES;
        public static final enum Method Click;
        public static final enum Method ItemClick;
        public static final enum Method LongClick;
        public static final enum Method itemLongClick;

        static {
        }

        private Method(String s, int v) {
            super(s, v);
        }

        public static Method valueOf(String s) {
        }

        public static Method[] values() {
        }
    }

    public final String TAG;

    public FinalActivity() {
        this.TAG = this.getClass().getSimpleName();
    }

    @Override  // android.app.Activity
    public void finish() {
    }

    private void initView() {
    }

    @Override  // android.app.Activity
    public void setContentView(int v) {
        super.setContentView(v);
        this.initView();
    }

    @Override  // android.app.Activity
    public void setContentView(View view0) {
    }

    @Override  // android.app.Activity
    public void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    private void setListener(Field field0, String s, Method finalActivity$Method0) throws Exception {
    }

    private void setViewSelectListener(Field field0, String s, String s1) throws Exception {
    }

    class dji.thirdparty.afinal.FinalActivity.1 {
        static final int[] $SwitchMap$dji$thirdparty$afinal$FinalActivity$Method;

        static {
        }
    }

}

