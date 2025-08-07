package io.reactivex.exceptions;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.List;

public final class CompositeException extends RuntimeException {
    static final class CompositeExceptionCausalChain extends RuntimeException {
        static final String MESSAGE;
        private static final long serialVersionUID;

        @Override
        public String getMessage() {
        }
    }

    static abstract class PrintStreamOrWriter {
        abstract void println(Object arg1);
    }

    static final class WrappedPrintStream extends PrintStreamOrWriter {
        private final PrintStream printStream;

        WrappedPrintStream(PrintStream printStream0) {
            this.printStream = printStream0;
        }

        @Override  // io.reactivex.exceptions.CompositeException$PrintStreamOrWriter
        void println(Object object0) {
        }
    }

    static final class WrappedPrintWriter extends PrintStreamOrWriter {
        private final PrintWriter printWriter;

        WrappedPrintWriter(PrintWriter printWriter0) {
        }

        @Override  // io.reactivex.exceptions.CompositeException$PrintStreamOrWriter
        void println(Object object0) {
            this.printWriter.println(object0);
        }
    }

    private Throwable cause;
    private final List exceptions;
    private final String message;
    private static final long serialVersionUID;

    public CompositeException(Iterable iterable0) {
    }

    public CompositeException(Throwable[] arr_throwable) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStreamOrWriter compositeException$PrintStreamOrWriter0) {
        StringBuilder stringBuilder0 = new StringBuilder(0x80);
        stringBuilder0.append(this);
        stringBuilder0.append('\n');
        StackTraceElement[] arr_stackTraceElement = this.getStackTrace();
        for(int v = 0; v < arr_stackTraceElement.length; ++v) {
            StackTraceElement stackTraceElement0 = arr_stackTraceElement[v];
            stringBuilder0.append("\tat ");
            stringBuilder0.append(stackTraceElement0);
            stringBuilder0.append('\n');
        }
        Iterator iterator0 = this.exceptions.iterator();
        for(int v1 = 1; iterator0.hasNext(); ++v1) {
            Object object0 = iterator0.next();
            stringBuilder0.append("  ComposedException ");
            stringBuilder0.append(v1);
            stringBuilder0.append(" :\n");
            this.appendStackTrace(stringBuilder0, ((Throwable)object0), "\t");
        }
        compositeException$PrintStreamOrWriter0.println(stringBuilder0.toString());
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

    Throwable getRootCause(Throwable throwable0) {
    }

    @Override
    public void printStackTrace() {
    }

    @Override
    public void printStackTrace(PrintStream printStream0) {
    }

    @Override
    public void printStackTrace(PrintWriter printWriter0) {
    }

    public int size() {
        return this.exceptions.size();
    }
}

