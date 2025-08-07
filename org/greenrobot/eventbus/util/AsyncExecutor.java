package org.greenrobot.eventbus.util;

import android.app.Activity;
import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;
import org.greenrobot.eventbus.EventBus;

public class AsyncExecutor {
    public static class Builder {
        private EventBus eventBus;
        private Class failureEventType;
        private Executor threadPool;

        private Builder() {
        }

        Builder(org.greenrobot.eventbus.util.AsyncExecutor.1 asyncExecutor$10) {
        }

        public AsyncExecutor build() {
        }

        public AsyncExecutor buildForActivityScope(Activity activity0) {
        }

        public AsyncExecutor buildForScope(Object object0) {
        }

        public Builder eventBus(EventBus eventBus0) {
        }

        public Builder failureEventType(Class class0) {
        }

        public Builder threadPool(Executor executor0) {
        }
    }

    public interface RunnableEx {
        void run() throws Exception;
    }

    private final EventBus eventBus;
    private final Constructor failureEventConstructor;
    private final Object scope;
    private final Executor threadPool;

    private AsyncExecutor(Executor executor0, EventBus eventBus0, Class class0, Object object0) {
    }

    AsyncExecutor(Executor executor0, EventBus eventBus0, Class class0, Object object0, org.greenrobot.eventbus.util.AsyncExecutor.1 asyncExecutor$10) {
    }

    static Constructor access$200(AsyncExecutor asyncExecutor0) {
    }

    static Object access$300(AsyncExecutor asyncExecutor0) {
    }

    static EventBus access$400(AsyncExecutor asyncExecutor0) {
    }

    public static Builder builder() {
        return new Builder(null);
    }

    public static AsyncExecutor create() {
    }

    public void execute(RunnableEx asyncExecutor$RunnableEx0) {
        org.greenrobot.eventbus.util.AsyncExecutor.1 asyncExecutor$10 = new Runnable(asyncExecutor$RunnableEx0) {
            final RunnableEx val$runnable;

            @Override
            public void run() {
            }
        };
        this.threadPool.execute(asyncExecutor$10);
    }
}

