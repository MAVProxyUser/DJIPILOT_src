package dji.thirdparty.rx.exceptions;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.List;

public final class CompositeException extends RuntimeException {
    static final class CompositeExceptionCausalChain extends RuntimeException {
        static String MESSAGE;
        private static final long serialVersionUID;

        static {
        }

        @Override
        public String getMessage() {
        }
    }

    static abstract class PrintStreamOrWriter {
        private PrintStreamOrWriter() {
        }

        PrintStreamOrWriter(dji.thirdparty.rx.exceptions.CompositeException.1 compositeException$10) {
        }

        abstract Object lock();

        abstract void println(Object arg1);
    }

    static class WrappedPrintStream extends PrintStreamOrWriter {
        private final PrintStream printStream;

        WrappedPrintStream(PrintStream printStream0) {
        }

        @Override  // dji.thirdparty.rx.exceptions.CompositeException$PrintStreamOrWriter
        Object lock() {
        }

        @Override  // dji.thirdparty.rx.exceptions.CompositeException$PrintStreamOrWriter
        void println(Object object0) {
        }
    }

    static class WrappedPrintWriter extends PrintStreamOrWriter {
        private final PrintWriter printWriter;

        WrappedPrintWriter(PrintWriter printWriter0) {
        }

        @Override  // dji.thirdparty.rx.exceptions.CompositeException$PrintStreamOrWriter
        Object lock() {
        }

        @Override  // dji.thirdparty.rx.exceptions.CompositeException$PrintStreamOrWriter
        void println(Object object0) {
        }
    }

    private Throwable cause;
    private final List exceptions;
    private final String message;
    private static final long serialVersionUID;

    public CompositeException(String s, Collection collection0) {
    }

    public CompositeException(Collection collection0) {
        this(null, collection0);
    }

    public CompositeException(Throwable[] arr_throwable) {
    }

    private void appendStackTrace(StringBuilder stringBuilder0, Throwable throwable0, String s) {
    }

    @Override
    public Throwable getCause() {
    }

    public List getExceptions() {
    }

    private List getListOfCauses(Throwable throwable0) {
    }

    @Override
    public String getMessage() {
    }

    private void printStackTrace(PrintStreamOrWriter compositeException$PrintStreamOrWriter0) {
    }

    @Override
    public void printStackTrace() {
        this.printStackTrace(System.err);
    }

    @Override
    public void printStackTrace(PrintStream printStream0) {
    }

    @Override
    public void printStackTrace(PrintWriter printWriter0) {
    }

    class dji.thirdparty.rx.exceptions.CompositeException.1 {
    }

}

