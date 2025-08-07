package io.rx_cache2.internal.migration;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import io.rx_cache2.internal.Persistence;
import java.util.List;

public final class DoMigrations {
    private final List nrU;
    private final GetCacheVersion ntf;
    private final GetPendingMigrations ntg;
    private final DeleteRecordMatchingClassName nth;
    private final UpgradeCacheVersion nti;
    private final GetClassesToEvictFromMigrations ntj;

    public DoMigrations(Persistence persistence0, List list0, String s) {
    }

    static GetPendingMigrations Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DoMigrations doMigrations0) {
    }

    static GetClassesToEvictFromMigrations Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DoMigrations doMigrations0) {
    }

    static DeleteRecordMatchingClassName Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DoMigrations doMigrations0) {
    }

    static UpgradeCacheVersion Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DoMigrations doMigrations0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DoMigrations doMigrations0) {
        return doMigrations0.nrU;
    }

    public Observable emM() {

        class io.rx_cache2.internal.migration.DoMigrations.1 implements Function {
            final DoMigrations ntk;

            io.rx_cache2.internal.migration.DoMigrations.1(DoMigrations doMigrations0) {
            }

            public ObservableSource Kkkkkk(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class io.rx_cache2.internal.migration.DoMigrations.2 implements Function {
            final DoMigrations ntk;

            io.rx_cache2.internal.migration.DoMigrations.2(DoMigrations doMigrations0) {
            }

            public ObservableSource Illl(List list0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class io.rx_cache2.internal.migration.DoMigrations.3 implements Function {
            final DoMigrations ntk;

            io.rx_cache2.internal.migration.DoMigrations.3() {
                DoMigrations.this = doMigrations0;
                super();
            }

            public ObservableSource Illl(List list0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Illl(((List)object0));
            }
        }


        class io.rx_cache2.internal.migration.DoMigrations.4 implements Function {
            final DoMigrations ntk;

            io.rx_cache2.internal.migration.DoMigrations.4(DoMigrations doMigrations0) {
            }

            public ObservableSource Kkkkkk(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }
}

