package dji.thirdparty.rx;

import dji.thirdparty.rx.functions.Func0;
import java.util.Map;

public final class Statement {
    static final class Func0True implements Func0 {
        private Func0True() {
        }

        Func0True(dji.thirdparty.rx.Statement.1 statement$10) {
        }

        public Boolean call() {
        }

        @Override  // dji.thirdparty.rx.functions.Func0
        public Object call() {
        }
    }

    private static final Func0True TRUE;

    static {
    }

    private Statement() {
        throw new IllegalStateException("No instances!");
    }

    public static Observable doWhile(Observable observable0, Func0 func00) {
    }

    public static Observable ifThen(Func0 func00, Observable observable0) {
    }

    public static Observable ifThen(Func0 func00, Observable observable0, Observable observable1) {
    }

    public static Observable ifThen(Func0 func00, Observable observable0, Scheduler scheduler0) {
    }

    public static Observable switchCase(Func0 func00, Map map0) {
    }

    public static Observable switchCase(Func0 func00, Map map0, Observable observable0) {
    }

    public static Observable switchCase(Func0 func00, Map map0, Scheduler scheduler0) {
    }

    public static Observable whileDo(Observable observable0, Func0 func00) {
    }

    class dji.thirdparty.rx.Statement.1 {
    }

}

