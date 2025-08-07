package dji.common.bus;

import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.subjects.ReplaySubject;
import dji.thirdparty.rx.subjects.Subject;
import java.util.Map;

public class BusFactory {
    static class CachingEventBus extends EventBus {
        private EventCache eventCache;

        CachingEventBus(Subject subject0) {
        }

        @Override  // dji.common.bus.EventBus
        public void post(Object object0) {
        }

        @Override  // dji.common.bus.EventBus
        public Observable register(Class class0) {
        }
    }

    static class EventCache {
        private Map simpleCachingMap;

        public Object get(Class class0) {
        }

        public void put(Object object0) {
        }
    }

    public static EventBus createCaching() {
    }

    public static EventBus createRepeating(int v) {
        return new EventBus(ReplaySubject.createWithSize(v));
    }

    public static EventBus createSimple() {
    }

    public static EventBus createWithLatest() {
    }
}

