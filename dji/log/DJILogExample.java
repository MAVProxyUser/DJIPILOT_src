package dji.log;

import android.content.Context;
import android.text.TextUtils;

class DJILogExample {
    private static final String DIR;
    private static final String TAG;
    private String example;

    private DJILogExample(String s) {
        this.example = s;
    }

    static void access$000(Context context0) {
        DJILogExample.execute(context0);
    }

    static void access$100() {
    }

    public static void example(Context context0) {
        new Thread(new Runnable(context0) {
            final Context val$context;

            @Override
            public void run() {
            }
        }).start();
    }

    private static void execute(Context context0) {

        final class dji.log.DJILogExample.2 implements Callback {
            @Override  // dji.log.DJILog$Callback
            public void doMethod() {
            }
        }


        final class dji.log.DJILogExample.3 implements Interceptor {
            dji.log.DJILogExample.3() {
                super();
            }

            @Override  // dji.log.Interceptor
            public void interceptor(DJILogEntry dJILogEntry0) {
                dJILogEntry0.msg = TextUtils.concat(new CharSequence[]{dJILogEntry0.msg, "fairy tail"}).toString();
            }
        }

    }

    private static void method() {
    }

    @Override
    public String toString() {
    }
}

