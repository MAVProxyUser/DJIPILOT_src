package kotlin.coroutines;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public interface ContinuationInterceptor extends Element {
    public static final class DefaultImpls {
        public static CoroutineContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ContinuationInterceptor continuationInterceptor0, Key coroutineContext$Key0) {
        }

        public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ContinuationInterceptor continuationInterceptor0, Object object0, Function2 function20) {
        }

        public static Element Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ContinuationInterceptor continuationInterceptor0, Key coroutineContext$Key0) {
        }

        public static CoroutineContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ContinuationInterceptor continuationInterceptor0, CoroutineContext coroutineContext0) {
            Intrinsics.Wwwwwwwwwwwwwwwwwwwww(coroutineContext0, "context");
            return kotlin.coroutines.CoroutineContext.Element.DefaultImpls.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(continuationInterceptor0, coroutineContext0);
        }

        public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ContinuationInterceptor continuationInterceptor0, Continuation continuation0) {
        }
    }

    public static final class kotlin.coroutines.ContinuationInterceptor.Key implements Key {
        static final kotlin.coroutines.ContinuationInterceptor.Key nxZ;

        static {
        }
    }

    public static final kotlin.coroutines.ContinuationInterceptor.Key nxY;

    static {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Continuation arg1);

    Continuation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Continuation arg1);

    @Override  // kotlin.coroutines.CoroutineContext$Element
    Element get(Key arg1);

    @Override  // kotlin.coroutines.CoroutineContext$Element
    CoroutineContext minusKey(Key arg1);
}

