package kotlin.coroutines;

import kotlin.jvm.functions.Function2;

public interface CoroutineContext {
    public static final class DefaultImpls {
        public static CoroutineContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoroutineContext coroutineContext0, CoroutineContext coroutineContext1) {
        }
    }

    public interface Element extends CoroutineContext {
        public static final class kotlin.coroutines.CoroutineContext.Element.DefaultImpls {
            public static CoroutineContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element coroutineContext$Element0, Key coroutineContext$Key0) {
            }

            public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element coroutineContext$Element0, Object object0, Function2 function20) {
            }

            public static Element Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element coroutineContext$Element0, Key coroutineContext$Key0) {
            }

            public static CoroutineContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element coroutineContext$Element0, CoroutineContext coroutineContext0) {
            }
        }

        Key epL();

        @Override  // kotlin.coroutines.CoroutineContext
        Object fold(Object arg1, Function2 arg2);

        @Override  // kotlin.coroutines.CoroutineContext
        Element get(Key arg1);

        @Override  // kotlin.coroutines.CoroutineContext
        CoroutineContext minusKey(Key arg1);
    }

    public interface Key {
    }

    Object fold(Object arg1, Function2 arg2);

    Element get(Key arg1);

    CoroutineContext minusKey(Key arg1);

    CoroutineContext plus(CoroutineContext arg1);
}

