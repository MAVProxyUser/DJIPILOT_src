package dji.publics.DJIObject;

import android.content.Context;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.concurrent.atomic.AtomicBoolean;

public class DJICrashHandler implements Thread.UncaughtExceptionHandler {
    public interface CrashCallback {
        void onCallback(String arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJICrashEvent extends Enum {
        public static final enum DJICrashEvent Crashed;
        private static final DJICrashEvent[] lAM;

        static {
        }

        private DJICrashEvent(String s, int v) {
        }

        public static DJICrashEvent valueOf(String s) {
        }

        public static DJICrashEvent[] values() {
        }
    }

    private String bdI;
    private Context context;
    private Thread.UncaughtExceptionHandler gEF;
    private static DJICrashHandler lAG;
    private SimpleDateFormat lAH;
    private CrashCallback lAI;
    private AtomicBoolean lAJ;
    String lAK;
    String lAL;

    private String Af(String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Throwable throwable0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Closeable closeable0) {
    }

    private StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Thread thread0, Throwable throwable0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Thread thread0, Throwable throwable0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CrashCallback dJICrashHandler$CrashCallback0) {
    }

    private void ah(Throwable throwable0) {
    }

    private void dMy() {
    }

    private int dMz() {
        BufferedReader bufferedReader1;
        Process process1;
        InputStreamReader inputStreamReader0;
        Process process0;
        BufferedReader bufferedReader0 = null;
        try {
            process0 = Runtime.getRuntime().exec("ls /proc/" + android.os.Process.myPid() + "/fd");
        }
        catch(IOException iOException0) {
            inputStreamReader0 = null;
            process1 = null;
            goto label_37;
        }
        catch(Throwable throwable0) {
            process0 = null;
            inputStreamReader0 = null;
            goto label_62;
        }
        try {
            inputStreamReader0 = new InputStreamReader(process0.getInputStream());
        }
        catch(IOException iOException1) {
            process1 = process0;
            iOException0 = iOException1;
            inputStreamReader0 = null;
            goto label_37;
        }
        catch(Throwable throwable0) {
            inputStreamReader0 = null;
            goto label_62;
        }
        try {
            bufferedReader1 = new BufferedReader(inputStreamReader0);
        }
        catch(IOException iOException2) {
            process1 = process0;
            iOException0 = iOException2;
            goto label_37;
        }
        catch(Throwable throwable0) {
            goto label_62;
        }
        int v = 0;
        try {
            while(true) {
            label_30:
                String s = bufferedReader1.readLine();
                goto label_79;
            }
        }
        catch(IOException iOException3) {
            iOException0 = iOException3;
            bufferedReader0 = bufferedReader1;
            process1 = process0;
            try {
            label_37:
                iOException0.printStackTrace();
            }
            catch(Throwable throwable0) {
                process0 = process1;
                goto label_62;
            }
            if(bufferedReader0 != null) {
                try {
                    bufferedReader0.close();
                }
                catch(IOException iOException4) {
                    iOException4.printStackTrace();
                }
            }
            if(inputStreamReader0 != null) {
                try {
                    inputStreamReader0.close();
                }
                catch(IOException iOException5) {
                    iOException5.printStackTrace();
                }
            }
            if(process1 != null) {
                process1.destroy();
            }
            return 0;
        }
        catch(Throwable throwable0) {
            bufferedReader0 = bufferedReader1;
        }
    label_62:
        if(bufferedReader0 != null) {
            try {
                bufferedReader0.close();
            }
            catch(IOException iOException6) {
                iOException6.printStackTrace();
            }
        }
        if(inputStreamReader0 != null) {
            try {
                inputStreamReader0.close();
            }
            catch(IOException iOException7) {
                iOException7.printStackTrace();
            }
        }
        if(process0 != null) {
            process0.destroy();
        }
        throw throwable0;
    label_79:
        if(s != null) {
            ++v;
            goto label_30;
        }
        try {
            bufferedReader1.close();
        }
        catch(IOException iOException8) {
            iOException8.printStackTrace();
        }
        try {
            inputStreamReader0.close();
        }
        catch(IOException iOException9) {
            iOException9.printStackTrace();
        }
        if(process0 != null) {
            process0.destroy();
        }
        return v;
    }

    private String df(Context context0) {
    }

    private void dg(Context context0) {
        BufferedReader bufferedReader0;
        InputStream inputStream0;
        try {
            inputStream0 = context0.getAssets().open("build");
        }
        catch(Exception unused_ex) {
            inputStream0 = null;
            bufferedReader0 = null;
            DJICrashHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bufferedReader0);
            DJICrashHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0);
            return;
        }
        catch(Throwable throwable0) {
            inputStream0 = null;
            bufferedReader0 = null;
            DJICrashHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bufferedReader0);
            DJICrashHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0);
            throw throwable0;
        }
        try {
            bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0));
        }
        catch(Exception unused_ex) {
            bufferedReader0 = null;
            DJICrashHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bufferedReader0);
            DJICrashHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0);
            return;
        }
        catch(Throwable throwable0) {
            bufferedReader0 = null;
            DJICrashHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bufferedReader0);
            DJICrashHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0);
            throw throwable0;
        }
        try {
            String s = bufferedReader0.readLine();
            if(s != null) {
                int v = s.length();
                if(v > 0 && (s.substring(v - 1, v).equals(" "))) {
                    s = s.substring(0, v - 1);
                }
                this.lAL = s;
                this.lAK = s.contains("-") ? s.split("-")[1] : s;
            }
            goto label_35;
        }
        catch(Exception unused_ex) {
            DJICrashHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bufferedReader0);
            DJICrashHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0);
            return;
        }
        catch(Throwable throwable0) {
        }
        DJICrashHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bufferedReader0);
        DJICrashHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0);
        throw throwable0;
    label_35:
        DJICrashHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bufferedReader0);
        DJICrashHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(inputStream0);
    }

    public static DJICrashHandler getInstance() {
    }

    public void init(Context context0) {
    }

    @Override
    public void uncaughtException(Thread thread0, Throwable throwable0) {
    }
}

