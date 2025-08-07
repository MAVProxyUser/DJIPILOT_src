package org.greenrobot.eventbus;

import android.os.Looper;
import android.util.Log;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

public class EventBus {
    interface PostCallback {
        void onPostCompleted(List arg1);
    }

    static final class PostingThreadState {
        boolean canceled;
        Object event;
        final List eventQueue;
        boolean isMainThread;
        boolean isPosting;
        Subscription subscription;

    }

    private static final EventBusBuilder DEFAULT_BUILDER;
    public static String TAG;
    private final AsyncPoster asyncPoster;
    private final BackgroundPoster backgroundPoster;
    private final ThreadLocal currentPostingThreadState;
    static volatile EventBus defaultInstance;
    private final boolean eventInheritance;
    private static final Map eventTypesCache;
    private final ExecutorService executorService;
    private final int indexCount;
    private final boolean logNoSubscriberMessages;
    private final boolean logSubscriberExceptions;
    private final HandlerPoster mainThreadPoster;
    private final boolean sendNoSubscriberEvent;
    private final boolean sendSubscriberExceptionEvent;
    private final Map stickyEvents;
    private final SubscriberMethodFinder subscriberMethodFinder;
    private final Map subscriptionsByEventType;
    private final boolean throwSubscriberException;
    private final Map typesBySubscriber;

    static {
    }

    public EventBus() {
    }

    EventBus(EventBusBuilder eventBusBuilder0) {
        this.currentPostingThreadState = new ThreadLocal() {
            @Override
            protected Object initialValue() {
            }

            protected PostingThreadState initialValue() {
            }
        };
        this.subscriptionsByEventType = new HashMap();
        this.typesBySubscriber = new HashMap();
        this.stickyEvents = new ConcurrentHashMap();
        this.mainThreadPoster = new HandlerPoster(this, Looper.getMainLooper(), 10);
        this.backgroundPoster = new BackgroundPoster(this);
        this.asyncPoster = new AsyncPoster(this);
        this.indexCount = eventBusBuilder0.subscriberInfoIndexes == null ? 0 : eventBusBuilder0.subscriberInfoIndexes.size();
        this.subscriberMethodFinder = new SubscriberMethodFinder(eventBusBuilder0.subscriberInfoIndexes, eventBusBuilder0.strictMethodVerification, eventBusBuilder0.ignoreGeneratedIndex);
        this.logSubscriberExceptions = eventBusBuilder0.logSubscriberExceptions;
        this.logNoSubscriberMessages = eventBusBuilder0.logNoSubscriberMessages;
        this.sendSubscriberExceptionEvent = eventBusBuilder0.sendSubscriberExceptionEvent;
        this.sendNoSubscriberEvent = eventBusBuilder0.sendNoSubscriberEvent;
        this.throwSubscriberException = eventBusBuilder0.throwSubscriberException;
        this.eventInheritance = eventBusBuilder0.eventInheritance;
        this.executorService = eventBusBuilder0.executorService;
    }

    static void addInterfaces(List list0, Class[] arr_class) {
    }

    public static EventBusBuilder builder() {
    }

    public void cancelEventDelivery(Object object0) {
        PostingThreadState eventBus$PostingThreadState0 = (PostingThreadState)this.currentPostingThreadState.get();
        if(eventBus$PostingThreadState0.isPosting) {
            if(object0 != null) {
                if(eventBus$PostingThreadState0.event == object0) {
                    if(eventBus$PostingThreadState0.subscription.subscriberMethod.threadMode == ThreadMode.POSTING) {
                        eventBus$PostingThreadState0.canceled = true;
                        return;
                    }
                    throw new EventBusException(" event handlers may only abort the incoming event");
                }
                throw new EventBusException("Only the currently handled event may be aborted");
            }
            throw new EventBusException("Event may not be null");
        }
        throw new EventBusException("This method may only be called from inside event handling methods on the posting thread");
    }

    private void checkPostStickyEventToSubscription(Subscription subscription0, Object object0) {
        if(object0 != null) {
            this.postToSubscription(subscription0, object0, Looper.getMainLooper() == Looper.myLooper());
        }
    }

    public static void clearCaches() {
    }

    public static EventBus getDefault() {
    }

    ExecutorService getExecutorService() {
        return this.executorService;
    }

    public Object getStickyEvent(Class class0) {
    }

    private void handleSubscriberException(Subscription subscription0, Object object0, Throwable throwable0) {
        if((object0 instanceof SubscriberExceptionEvent)) {
            if(!this.logSubscriberExceptions) {
                return;
            }
            Log.e(EventBus.TAG, "SubscriberExceptionEvent subscriber " + subscription0.subscriber.getClass() + " threw an exception", throwable0);
            Log.e(EventBus.TAG, "Initial event " + ((SubscriberExceptionEvent)object0).causingEvent + " caused exception in " + ((SubscriberExceptionEvent)object0).causingSubscriber, ((SubscriberExceptionEvent)object0).throwable);
            return;
        }
        if(!this.throwSubscriberException) {
            if(this.logSubscriberExceptions) {
                Log.e("EventBus", "Could not dispatch event: " + object0.getClass() + " to subscribing class " + subscription0.subscriber.getClass(), throwable0);
            }
            if(this.sendSubscriberExceptionEvent) {
                this.post(new SubscriberExceptionEvent(this, throwable0, object0, subscription0.subscriber));
            }
            return;
        }
        throw new EventBusException("Invoking subscriber failed", throwable0);
    }

    public boolean hasSubscriberForEvent(Class class0) {
    }

    void invokeSubscriber(PendingPost pendingPost0) {
    }

    void invokeSubscriber(Subscription subscription0, Object object0) {
    }

    public boolean isRegistered(Object object0) {
    }

    private static List lookupAllEventTypes(Class class0) {
    }

    public void post(Object object0) {
    }

    private void postSingleEvent(Object object0, PostingThreadState eventBus$PostingThreadState0) throws Error {
    }

    private boolean postSingleEventForEventType(Object object0, PostingThreadState eventBus$PostingThreadState0, Class class0) {
    }

    public void postSticky(Object object0) {
    }

    private void postToSubscription(Subscription subscription0, Object object0, boolean z) {
    }

    public void register(Object object0) {
    }

    public void removeAllStickyEvents() {
    }

    public Object removeStickyEvent(Class class0) {
    }

    public boolean removeStickyEvent(Object object0) {
        Map map0 = this.stickyEvents;
        synchronized(map0) {
            Class class0 = object0.getClass();
            if(object0.equals(this.stickyEvents.get(class0))) {
                this.stickyEvents.remove(class0);
                return true;
            }
            return false;
        }
    }

    private void subscribe(Object object0, SubscriberMethod subscriberMethod0) {
    }

    @Override
    public String toString() {
    }

    public void unregister(Object object0) {
    }

    private void unsubscribeByEventType(Object object0, Class class0) {
    }

    class org.greenrobot.eventbus.EventBus.2 {
        static final int[] $SwitchMap$org$greenrobot$eventbus$ThreadMode;

        static {
        }
    }

}

