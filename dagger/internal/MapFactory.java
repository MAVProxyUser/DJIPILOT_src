package dagger.internal;

import java.util.Map;
import javax.inject.Provider;

public final class MapFactory extends AbstractMapFactory {
    public static final class Builder extends dagger.internal.AbstractMapFactory.Builder {
        private Builder(int v) {
        }

        Builder(int v, dagger.internal.MapFactory.1 mapFactory$10) {
            this(v);
        }

        public Builder Wwwwwwwwwwww(Provider provider0) {
        }

        @Override  // dagger.internal.AbstractMapFactory$Builder
        public dagger.internal.AbstractMapFactory.Builder Wwwwwwwwwwwwwwww(Provider provider0) {
            return this.Wwwwwwwwwwww(provider0);
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Provider provider0) {
        }

        @Override  // dagger.internal.AbstractMapFactory$Builder
        public dagger.internal.AbstractMapFactory.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Provider provider0) {
        }

        public MapFactory cMP() {
        }
    }

    private static final Provider iRE;

    static {
    }

    private MapFactory(Map map0) {
        super(map0);
    }

    MapFactory(Map map0, dagger.internal.MapFactory.1 mapFactory$10) {
    }

    public static Builder Fi(int v) {
        return new Builder(v, null);
    }

    public static Provider cMN() {
    }

    public Map cMO() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }

    class dagger.internal.MapFactory.1 {
    }

}

