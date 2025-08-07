package kotlin.concurrent;

import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.functions.Function1;

public final class TimersKt {
    public static final Timer Kkkkkkkkkkkkkkkkkkkk(String s, boolean z) {
    }

    private static final TimerTask Wwwwwwwwwwwwwwwwwwwwwww(Function1 function10) {
    }

    private static final Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, long v, long v1, Function1 function10) {
    }

    static Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, long v, long v1, Function1 function10, int v2, Object object0) {
        if((v2 & 1) != 0) {
            s = (String)0;
        }
        if((v2 & 2) != 0) {
            z = false;
        }
        if((v2 & 4) != 0) {
            v = 0L;
        }
        Timer timer0 = TimersKt.Kkkkkkkkkkkkkkkkkkkk(s, z);
        timer0.scheduleAtFixedRate(new TimersKt.timerTask.1(function10), v, v1);
        return timer0;
    }

    private static final Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, Date date0, long v, Function1 function10) {
    }

    static Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, Date date0, long v, Function1 function10, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = (String)0;
        }
        if((v1 & 2) != 0) {
            z = false;
        }
        Timer timer0 = TimersKt.Kkkkkkkkkkkkkkkkkkkk(s, z);
        timer0.scheduleAtFixedRate(new TimersKt.timerTask.1(function10), date0, v);
        return timer0;
    }

    private static final TimerTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Timer timer0, long v, long v1, Function1 function10) {
    }

    private static final TimerTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Timer timer0, Date date0, long v, Function1 function10) {
    }

    private static final Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, long v, long v1, Function1 function10) {
    }

    static Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, long v, long v1, Function1 function10, int v2, Object object0) {
    }

    private static final Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, Date date0, long v, Function1 function10) {
    }

    static Timer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, Date date0, long v, Function1 function10, int v1, Object object0) {
    }

    private static final TimerTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Timer timer0, long v, long v1, Function1 function10) {
        TimerTask timerTask0 = new TimersKt.timerTask.1(function10);
        timer0.schedule(timerTask0, v, v1);
        return timerTask0;
    }

    private static final TimerTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Timer timer0, long v, Function1 function10) {
        TimerTask timerTask0 = new TimersKt.timerTask.1(function10);
        timer0.schedule(timerTask0, v);
        return timerTask0;
    }

    private static final TimerTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Timer timer0, Date date0, long v, Function1 function10) {
    }

    private static final TimerTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Timer timer0, Date date0, Function1 function10) {
    }
}

