package dagger.internal;

import dagger.Lazy;
import java.util.Map;
import javax.inject.Provider;

public final class MapProviderFactory extends AbstractMapFactory implements Lazy {
    public static final class Builder extends dagger.internal.AbstractMapFactory.Builder {
        private Builder(int v) {
            super(v);
        }

        Builder(int v, dagger.internal.MapProviderFactory.1 mapProviderFactory$10) {
            this(v);
        }

        public Builder Wwwwwwwwwww(Provider provider0) {
            super.Wwwwwwwwwwwwwwww(provider0);
            return this;
        }

        @Override  // dagger.internal.AbstractMapFactory$Builder
        public dagger.internal.AbstractMapFactory.Builder Wwwwwwwwwwwwwwww(Provider provider0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Provider provider0) {
        }

        @Override  // dagger.internal.AbstractMapFactory$Builder
        public dagger.internal.AbstractMapFactory.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Provider provider0) {
        }

        public MapProviderFactory cMQ() {
        }
    }

    private MapProviderFactory(Map map0) {
    }

    MapProviderFactory(Map map0, dagger.internal.MapProviderFactory.1 mapProviderFactory$10) {
    }

    public static Builder Fj(int v) {
    }

    public Map cMO() {
    }

    @Override  // dagger.Lazy, javax.inject.Provider
    public Object get() {
        return this.cMO();
    }

    class dagger.internal.MapProviderFactory.1 {
    }

}

