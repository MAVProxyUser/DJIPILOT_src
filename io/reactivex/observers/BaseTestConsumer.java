package io.reactivex.observers;

import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public abstract class BaseTestConsumer implements Disposable {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static abstract class TestWaitStrategy extends Enum implements Runnable {
        public static final enum TestWaitStrategy SLEEP_1000MS;
        public static final enum TestWaitStrategy SLEEP_100MS;
        public static final enum TestWaitStrategy SLEEP_10MS;
        public static final enum TestWaitStrategy SLEEP_1MS;
        public static final enum TestWaitStrategy SPIN;
        public static final enum TestWaitStrategy YIELD;
        private static final TestWaitStrategy[] noI;

        static {
        }

        private TestWaitStrategy(String s, int v) {
        }

        TestWaitStrategy(String s, int v, io.reactivex.observers.BaseTestConsumer.1 baseTestConsumer$10) {
            this(s, v);
        }

        static void Wu(int v) {
        }

        @Override
        public abstract void run();

        public static TestWaitStrategy valueOf(String s) {
        }

        public static TestWaitStrategy[] values() {
            return (TestWaitStrategy[])TestWaitStrategy.noI.clone();
        }

        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.1 extends TestWaitStrategy {
            io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.1(String s, int v) {
            }

            @Override  // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
            public void run() {
            }
        }


        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.2 extends TestWaitStrategy {
            io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.2(String s, int v) {
            }

            @Override  // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
            public void run() {
            }
        }


        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.3 extends TestWaitStrategy {
            io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.3(String s, int v) {
            }

            @Override  // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
            public void run() {
            }
        }


        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.4 extends TestWaitStrategy {
            io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.4(String s, int v) {
            }

            @Override  // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
            public void run() {
            }
        }


        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.5 extends TestWaitStrategy {
            io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.5(String s, int v) {
            }

            @Override  // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
            public void run() {
            }
        }


        // PARTIAL FAILURE: ENUM SUGARING
        // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
        final class io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.6 extends TestWaitStrategy {
            io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.6(String s, int v) {
            }

            @Override  // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
            public void run() {
                io.reactivex.observers.BaseTestConsumer.TestWaitStrategy.6.Wu(1000);
            }
        }

    }

    protected boolean checkSubscriptionOnce;
    protected long completions;
    protected final CountDownLatch done;
    protected final List errors;
    protected int establishedFusionMode;
    protected int initialFusionMode;
    protected Thread lastThread;
    protected CharSequence noG;
    protected boolean noH;
    protected final List values;

    public final BaseTestConsumer CD(String s) {
    }

    public final BaseTestConsumer Illlllllllllllll(CharSequence charSequence0) {
    }

    public final BaseTestConsumer Illlllllllllllllll(Class class0) {
    }

    public final BaseTestConsumer Kkkkkkkkkkkkkkk(Object[] arr_object) {
    }

    public final BaseTestConsumer Kkkkkkkkkkkkkkkk(Object[] arr_object) {
    }

    public final BaseTestConsumer Kkkkkkkkkkkkkkkkk(Object[] arr_object) {
    }

    public final BaseTestConsumer Kkkkkkkkkkkkkkkkkkkkk(long v, TimeUnit timeUnit0) {
    }

    public final BaseTestConsumer Kkkkkkkkkkkkkkkkkkkkkkkkk(Collection collection0) {
    }

    public final BaseTestConsumer Kkkkkkkkkkkkkkkkkkkkkkkkkk(Collection collection0) {
    }

    public final BaseTestConsumer Ws(int v) {
    }

    public final BaseTestConsumer Wt(int v) {
    }

    public final BaseTestConsumer Wwwwwwwwwwwww(Iterable iterable0) {
    }

    public final BaseTestConsumer Wwwwwwwwwwwwww(Iterable iterable0) {
        Iterator iterator0 = this.values.iterator();
        Iterator iterator1 = iterable0.iterator();
        int v = 0;
        while(true) {
        label_3:
            boolean z = iterator1.hasNext();
            boolean z1 = iterator0.hasNext();
            if(!z1 || !z) {
                break;
            }
            Object object0 = iterator1.next();
            Object object1 = iterator0.next();
            if(ObjectHelper.equals(object0, object1)) {
                ++v;
                goto label_3;
            }
            throw this.fail("Values at position " + v + " differ; expected: " + BaseTestConsumer.valueAndClass(object0) + " but was: " + BaseTestConsumer.valueAndClass(object1));
        }
        if(!z1) {
            if(!z) {
                return this;
            }
            throw this.fail("Fewer values received than expected (" + v + ")");
        }
        throw this.fail("More values received than expected (" + v + ")");
    }

    public final BaseTestConsumer Wwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
    }

    public final BaseTestConsumer Wwwwwwwwwwwwwwwwwwwww(Predicate predicate0) {
    }

    public final BaseTestConsumer Wwwwwwwwwwwwwwwwwwwwww(Predicate predicate0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, predicate0);
        if(this.values.size() <= 1) {
            return this;
        }
        throw this.fail("Value present but other values as well");
    }

    public final BaseTestConsumer Wwwwwwwwwwwwwwwwwwwwwww(Predicate predicate0) {
    }

    public final BaseTestConsumer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Runnable runnable0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, runnable0, 5000L);
    }

    public final BaseTestConsumer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Predicate predicate0) {
    }

    public final BaseTestConsumer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Runnable runnable0, long v1) {
    }

    public final BaseTestConsumer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Predicate predicate0, Object[] arr_object) {
        return this.ejL().Kkkkkkkkkkkkkkkkk(arr_object).Wwwwwwwwwwwwwwwwwwwwwww(predicate0).ejG();
    }

    public final BaseTestConsumer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s, Object[] arr_object) {
    }

    public final BaseTestConsumer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, Object[] arr_object) {
        return this.ejL().Kkkkkkkkkkkkkkkkk(arr_object).Illlllllllllllllll(class0).ejG();
    }

    public final BaseTestConsumer aq(Throwable throwable0) {
    }

    public final boolean await(long v, TimeUnit timeUnit0) throws InterruptedException {
    }

    public final boolean awaitTerminalEvent() {
    }

    public final boolean awaitTerminalEvent(long v, TimeUnit timeUnit0) {
    }

    public final long completions() {
    }

    public final BaseTestConsumer ejE() throws InterruptedException {
        if(this.done.getCount() == 0L) {
            return this;
        }
        this.done.await();
        return this;
    }

    public final BaseTestConsumer ejF() {
    }

    public final BaseTestConsumer ejG() {
    }

    public final BaseTestConsumer ejH() {
        if(this.errors.size() == 0) {
            return this;
        }
        throw this.fail("Error(s) present: " + this.errors);
    }

    public final BaseTestConsumer ejI() {
    }

    public final BaseTestConsumer ejJ() {
    }

    public final BaseTestConsumer ejK() {
    }

    public abstract BaseTestConsumer ejL();

    public abstract BaseTestConsumer ejM();

    public final BaseTestConsumer ejN() {
    }

    public final boolean ejO() {
    }

    public final BaseTestConsumer ejP() {
    }

    public final BaseTestConsumer ejQ() {
    }

    public final BaseTestConsumer ejR() {
    }

    public final int errorCount() {
    }

    public final List errors() {
    }

    public final BaseTestConsumer fP(Object object0) {
    }

    public final BaseTestConsumer fQ(Object object0) {
    }

    protected final AssertionError fail(String s) {
        StringBuilder stringBuilder0 = new StringBuilder(s.length() + 0x40);
        stringBuilder0.append(s);
        stringBuilder0.append(" (");
        stringBuilder0.append("latch = ");
        stringBuilder0.append(this.done.getCount());
        stringBuilder0.append(", ");
        stringBuilder0.append("values = ");
        stringBuilder0.append(this.values.size());
        stringBuilder0.append(", ");
        stringBuilder0.append("errors = ");
        stringBuilder0.append(this.errors.size());
        stringBuilder0.append(", ");
        stringBuilder0.append("completions = ");
        stringBuilder0.append(this.completions);
        if(this.noH) {
            stringBuilder0.append(", timeout!");
        }
        if(this.isDisposed()) {
            stringBuilder0.append(", disposed!");
        }
        CharSequence charSequence0 = this.noG;
        if(charSequence0 != null) {
            stringBuilder0.append(", tag = ");
            stringBuilder0.append(charSequence0);
        }
        stringBuilder0.append(')');
        AssertionError assertionError0 = new AssertionError(stringBuilder0.toString());
        if(!this.errors.isEmpty()) {
            if(this.errors.size() == 1) {
                assertionError0.initCause(((Throwable)this.errors.get(0)));
                return assertionError0;
            }
            assertionError0.initCause(new CompositeException(this.errors));
        }
        return assertionError0;
    }

    public final List getEvents() {
    }

    public final boolean isTerminated() {
    }

    public final Thread lastThread() {
    }

    public static String valueAndClass(Object object0) {
    }

    public final int valueCount() {
    }

    public final List values() {
        return this.values;
    }

    class io.reactivex.observers.BaseTestConsumer.1 {
    }

}

