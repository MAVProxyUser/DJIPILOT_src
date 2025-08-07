package dji.thirdparty.io.reactivex.observers;

import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.exceptions.CompositeException;
import dji.thirdparty.io.reactivex.functions.Predicate;
import dji.thirdparty.io.reactivex.internal.functions.ObjectHelper;
import dji.thirdparty.io.reactivex.internal.util.ExceptionHelper;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public abstract class BaseTestConsumer implements Disposable {
    protected boolean checkSubscriptionOnce;
    protected long completions;
    protected final CountDownLatch done;
    protected final List errors;
    protected int establishedFusionMode;
    protected int initialFusionMode;
    protected Thread lastThread;
    protected final List values;

    public final BaseTestConsumer assertComplete() {
    }

    public final BaseTestConsumer assertEmpty() {
    }

    public final BaseTestConsumer assertError(Predicate predicate0) {
        int v = this.errors.size();
        if(v != 0) {
            int v1 = 0;
            for(Object object0: this.errors) {
                Throwable throwable0 = (Throwable)object0;
                try {
                    boolean z = predicate0.test(throwable0);
                }
                catch(Exception exception0) {
                    throw ExceptionHelper.wrapOrThrow(exception0);
                }
                if(!z) {
                    continue;
                }
                v1 = 1;
                break;
            }
            if(v1 != 0) {
                if(v == 1) {
                    return this;
                }
                throw this.fail("Error present but other errors as well");
            }
            throw this.fail("Error not present");
        }
        throw this.fail("No errors");
    }

    public final BaseTestConsumer assertError(Class class0) {
    }

    public final BaseTestConsumer assertError(Throwable throwable0) {
    }

    public final BaseTestConsumer assertErrorMessage(String s) {
    }

    public final BaseTestConsumer assertFailure(Predicate predicate0, Object[] arr_object) {
        return this.assertSubscribed().assertValues(arr_object).assertError(predicate0).assertNotComplete();
    }

    public final BaseTestConsumer assertFailure(Class class0, Object[] arr_object) {
    }

    public final BaseTestConsumer assertFailureAndMessage(Class class0, String s, Object[] arr_object) {
    }

    public final BaseTestConsumer assertNoErrors() {
    }

    public final BaseTestConsumer assertNoValues() {
    }

    public final BaseTestConsumer assertNotComplete() {
    }

    public abstract BaseTestConsumer assertNotSubscribed();

    public final BaseTestConsumer assertNotTerminated() {
        if(this.done.getCount() != 0L) {
            return this;
        }
        throw this.fail("Subscriber terminated!");
    }

    public final BaseTestConsumer assertResult(Object[] arr_object) {
    }

    public abstract BaseTestConsumer assertSubscribed();

    public final BaseTestConsumer assertTerminated() {
    }

    public final BaseTestConsumer assertValue(Predicate predicate0) {
    }

    public final BaseTestConsumer assertValue(Object object0) {
        if(this.values.size() == 1) {
            Object object1 = this.values.get(0);
            if(ObjectHelper.equals(object0, object1)) {
                return this;
            }
            throw this.fail("Expected: " + BaseTestConsumer.valueAndClass(object0) + ", Actual: " + BaseTestConsumer.valueAndClass(object1));
        }
        throw this.fail("Expected: " + BaseTestConsumer.valueAndClass(object0) + ", Actual: " + this.values);
    }

    public final BaseTestConsumer assertValueAt(int v, Predicate predicate0) {
    }

    public final BaseTestConsumer assertValueCount(int v) {
    }

    public final BaseTestConsumer assertValueSequence(Iterable iterable0) {
    }

    public final BaseTestConsumer assertValueSet(Collection collection0) {
    }

    public final BaseTestConsumer assertValues(Object[] arr_object) {
    }

    public final BaseTestConsumer await() throws InterruptedException {
    }

    public final boolean await(long v, TimeUnit timeUnit0) throws InterruptedException {
    }

    public final BaseTestConsumer awaitDone(long v, TimeUnit timeUnit0) {
    }

    public final boolean awaitTerminalEvent() {
    }

    public final boolean awaitTerminalEvent(long v, TimeUnit timeUnit0) {
    }

    public final long completions() {
    }

    public final int errorCount() {
    }

    public final List errors() {
        return this.errors;
    }

    protected final AssertionError fail(String s) {
        AssertionError assertionError0 = new AssertionError(s + " (" + "latch = " + this.done.getCount() + ", " + "values = " + this.values.size() + ", " + "errors = " + this.errors.size() + ", " + "completions = " + this.completions + ')');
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
        return this.done.getCount() == 0L;
    }

    public final Thread lastThread() {
    }

    public static String valueAndClass(Object object0) {
    }

    public final int valueCount() {
    }

    public final List values() {
    }
}

