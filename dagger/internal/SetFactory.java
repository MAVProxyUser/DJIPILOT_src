package dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.inject.Provider;

public final class SetFactory implements Factory {
    public static final class Builder {
        static final boolean $assertionsDisabled;
        private final List iRK;
        private final List iRL;

        static {
        }

        private Builder(int v, int v1) {
        }

        Builder(int v, int v1, dagger.internal.SetFactory.1 setFactory$10) {
            this(v, v1);
        }

        public Builder Wwwwwwww(Provider provider0) {
            this.iRL.add(provider0);
            return this;
        }

        public Builder Wwwwwwwww(Provider provider0) {
        }

        public SetFactory cMV() {
            return new SetFactory(this.iRK, this.iRL, null);
        }
    }

    private static final Factory iRJ;
    private final List iRK;
    private final List iRL;

    static {
    }

    private SetFactory(List list0, List list1) {
    }

    SetFactory(List list0, List list1, dagger.internal.SetFactory.1 setFactory$10) {
    }

    public static Builder bW(int v, int v1) {
    }

    public static Factory cMT() {
    }

    public Set cMU() {
        ArrayList arrayList0 = new ArrayList(this.iRL.size());
        int v = this.iRL.size();
        int v2 = this.iRK.size();
        for(int v3 = 0; v3 < v; ++v3) {
            Collection collection0 = (Collection)((Provider)this.iRL.get(v3)).get();
            v2 += collection0.size();
            arrayList0.add(collection0);
        }
        HashSet hashSet0 = DaggerCollections.Fe(v2);
        int v4 = this.iRK.size();
        for(int v5 = 0; v5 < v4; ++v5) {
            hashSet0.add(Preconditions.checkNotNull(((Provider)this.iRK.get(v5)).get()));
        }
        int v6 = arrayList0.size();
        for(int v1 = 0; v1 < v6; ++v1) {
            for(Object object0: ((Collection)arrayList0.get(v1))) {
                hashSet0.add(Preconditions.checkNotNull(object0));
            }
        }
        return Collections.unmodifiableSet(hashSet0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }

    class dagger.internal.SetFactory.1 {
    }

}

