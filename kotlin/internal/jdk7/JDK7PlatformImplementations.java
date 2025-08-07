package kotlin.internal.jdk7;

import kotlin.internal.PlatformImplementations;
import kotlin.jvm.internal.Intrinsics;

public class JDK7PlatformImplementations extends PlatformImplementations {
    @Override  // kotlin.internal.PlatformImplementations
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Throwable throwable1) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(throwable0, "cause");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(throwable1, "exception");
        throwable0.addSuppressed(throwable1);
    }
}

