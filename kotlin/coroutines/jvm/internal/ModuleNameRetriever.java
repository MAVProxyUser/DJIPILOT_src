package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

final class ModuleNameRetriever {
    static final class Cache {
        public final Method nym;
        public final Method nyn;
        public final Method nyo;

        public Cache(Method method0, Method method1, Method method2) {
        }
    }

    private static final Cache nyj;
    public static Cache nyk;
    public static final ModuleNameRetriever nyl;

    static {
    }

    private final Cache Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseContinuationImpl baseContinuationImpl0) {
    }

    public final String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseContinuationImpl baseContinuationImpl0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwww(baseContinuationImpl0, "continuation");
        Cache moduleNameRetriever$Cache0 = ModuleNameRetriever.nyk == null ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseContinuationImpl0) : ModuleNameRetriever.nyk;
        if(moduleNameRetriever$Cache0 == ModuleNameRetriever.nyj) {
            return null;
        }
        Method method0 = moduleNameRetriever$Cache0.nym;
        if(method0 != null) {
            Object object0 = method0.invoke(baseContinuationImpl0.getClass());
            if(object0 != null) {
                Method method1 = moduleNameRetriever$Cache0.nyn;
                if(method1 != null) {
                    Object object1 = method1.invoke(object0);
                    if(object1 != null) {
                        Object object2 = moduleNameRetriever$Cache0.nyo == null ? null : moduleNameRetriever$Cache0.nyo.invoke(object1);
                        if(!(object2 instanceof String)) {
                            object2 = null;
                        }
                        return (String)object2;
                    }
                }
            }
        }
        return null;
    }
}

