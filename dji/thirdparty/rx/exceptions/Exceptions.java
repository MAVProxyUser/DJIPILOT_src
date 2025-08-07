package dji.thirdparty.rx.exceptions;

import dji.thirdparty.rx.Observer;
import dji.thirdparty.rx.SingleSubscriber;
import java.util.List;

public final class Exceptions {
    private static final int MAX_DEPTH;

    public static void addCause(Throwable throwable0, Throwable throwable1) {
    }

    public static Throwable getFinalCause(Throwable throwable0) {
    }

    public static RuntimeException propagate(Throwable throwable0) {
    }

    public static void throwIfAny(List list0) {
    }

    public static void throwIfFatal(Throwable throwable0) {
        if(!(throwable0 instanceof OnErrorNotImplementedException)) {
            if(!(throwable0 instanceof OnErrorFailedException)) {
                if(!(throwable0 instanceof StackOverflowError)) {
                    if(!(throwable0 instanceof VirtualMachineError)) {
                        if(!(throwable0 instanceof ThreadDeath)) {
                            if(!(throwable0 instanceof LinkageError)) {
                                return;
                            }
                            throw (LinkageError)throwable0;
                        }
                        throw (ThreadDeath)throwable0;
                    }
                    throw (VirtualMachineError)throwable0;
                }
                throw (StackOverflowError)throwable0;
            }
            throw (OnErrorFailedException)throwable0;
        }
        throw (OnErrorNotImplementedException)throwable0;
    }

    public static void throwOrReport(Throwable throwable0, Observer observer0) {
        Exceptions.throwIfFatal(throwable0);
        observer0.onError(throwable0);
    }

    public static void throwOrReport(Throwable throwable0, Observer observer0, Object object0) {
    }

    public static void throwOrReport(Throwable throwable0, SingleSubscriber singleSubscriber0) {
    }
}

