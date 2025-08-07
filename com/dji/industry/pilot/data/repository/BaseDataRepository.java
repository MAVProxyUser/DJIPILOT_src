package com.dji.industry.pilot.data.repository;

import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import java.io.File;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;

public class BaseDataRepository {
    private static final String cNl;

    protected Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, TimeUnit timeUnit0) {

        class com.dji.industry.pilot.data.repository.BaseDataRepository.2 implements Function {
            final int cNm;
            final int cNn;
            final BaseDataRepository cNo;
            final TimeUnit val$unit;

            com.dji.industry.pilot.data.repository.BaseDataRepository.2(BaseDataRepository baseDataRepository0, int v, int v1, TimeUnit timeUnit0) {
            }

            public Publisher Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable flowable0) throws Exception {
                return flowable0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Flowable.dD(1, this.cNm), new BiFunction() {
                    final com.dji.industry.pilot.data.repository.BaseDataRepository.2 cNq;

                    public Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Integer integer0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.BiFunction
                    public Object apply(Object object0, Object object1) throws Exception {
                        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Throwable)object0), ((Integer)object1));
                    }
                }).Wwwwwwwwwwwwwwwwww(new Function() {
                    final com.dji.industry.pilot.data.repository.BaseDataRepository.2 cNq;

                    public Publisher Kkkkk(Integer integer0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.Function
                    public Object apply(Object object0) throws Exception {
                    }
                });
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Flowable)object0));
            }
        }

    }

    protected Function Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, TimeUnit timeUnit0) {

        class com.dji.industry.pilot.data.repository.BaseDataRepository.1 implements Function {
            final int cNm;
            final int cNn;
            final BaseDataRepository cNo;
            final TimeUnit val$unit;

            com.dji.industry.pilot.data.repository.BaseDataRepository.1(int v, int v1, TimeUnit timeUnit0) {
                BaseDataRepository.this = baseDataRepository0;
                this.cNm = v;
                this.cNn = v1;
                this.val$unit = timeUnit0;
                super();
            }

            public ObservableSource apply(Observable observable0) throws Exception {
                return observable0.zipWith(Observable.range(1, this.cNm), new BiFunction() {
                    final com.dji.industry.pilot.data.repository.BaseDataRepository.1 cNp;

                    public Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0, Integer integer0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.BiFunction
                    public Object apply(Object object0, Object object1) throws Exception {
                        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Throwable)object0), ((Integer)object1));
                    }
                }).flatMap(new Function() {
                    final com.dji.industry.pilot.data.repository.BaseDataRepository.1 cNp;

                    public ObservableSource Kkkkkk(Integer integer0) throws Exception {
                    }

                    @Override  // io.reactivex.functions.Function
                    public Object apply(Object object0) throws Exception {
                    }
                });
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.apply(((Observable)object0));
            }
        }

    }

    protected Function acv() {
    }

    protected Function acw() {
        return this.ks(3);
    }

    public File getCacheDir() {
    }

    protected Function ks(int v) {
    }

    protected Function kt(int v) {
    }
}

