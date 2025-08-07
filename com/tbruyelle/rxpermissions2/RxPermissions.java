package com.tbruyelle.rxpermissions2;

import android.app.Activity;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Function;
import java.util.List;

public class RxPermissions {
    static final String TAG;
    static final Object iAX;
    RxPermissionsFragment iAY;

    static {
    }

    public RxPermissions(Activity activity0) {
        this.iAY = this.Kkkkkkkkkkkk(activity0);
    }

    private RxPermissionsFragment Kkkkkkkkkkk(Activity activity0) {
    }

    private RxPermissionsFragment Kkkkkkkkkkkk(Activity activity0) {
    }

    void Kkkkkkkkkkkkkkk(String[] arr_s) {
    }

    private Observable Kkkkkkkkkkkkkkkk(String[] arr_s) {
    }

    private Observable Kkkkkkkkkkkkkkkkk(String[] arr_s) {
    }

    public Observable Kkkkkkkkkkkkkkkkkk(String[] arr_s) {
    }

    public Observable Kkkkkkkkkkkkkkkkkkk(String[] arr_s) {
    }

    public ObservableTransformer Kkkkkkkkkkkkkkkkkkkk(String[] arr_s) {
        return new ObservableTransformer(arr_s) {
            final String[] Jc;
            final RxPermissions iAZ;

            @Override  // io.reactivex.ObservableTransformer
            public ObservableSource apply(Observable observable0) {
            }
        };
    }

    public ObservableTransformer Kkkkkkkkkkkkkkkkkkkkk(String[] arr_s) {
        return new ObservableTransformer(arr_s) {
            final String[] Jc;
            final RxPermissions iAZ;

            {
                RxPermissions.this = rxPermissions0;
                this.Jc = arr_s;
                super();
            }

            @Override  // io.reactivex.ObservableTransformer
            public ObservableSource apply(Observable observable0) {

                class com.tbruyelle.rxpermissions2.RxPermissions.1.1 implements Function {
                    final com.tbruyelle.rxpermissions2.RxPermissions.1 iBa;

                    com.tbruyelle.rxpermissions2.RxPermissions.1.1(com.tbruyelle.rxpermissions2.RxPermissions.1 rxPermissions$10) {
                    }

                    public ObservableSource Illl(List list0) throws Exception {
                        if(list0.isEmpty()) {
                            return Observable.empty();
                        }
                        for(Object object0: list0) {
                            if(((Permission)object0).iAV) {
                                continue;
                            }
                            return Observable.just(Boolean.valueOf(false));
                        }
                        return Observable.just(Boolean.valueOf(true));
                    }

                    @Override  // io.reactivex.functions.Function
                    public Object apply(Object object0) throws Exception {
                    }
                }

            }
        };
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, String[] arr_s) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, String[] arr_s) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s, int[] arr_v) {
    }

    static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RxPermissions rxPermissions0, Observable observable0, String[] arr_s) {
    }

    static Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RxPermissions rxPermissions0, String[] arr_s) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0, Observable observable1) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Observable observable0, String[] arr_s) {
        if(arr_s != null && arr_s.length != 0) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observable0, this.Kkkkkkkkkkkkkkkkk(arr_s)).flatMap(new Function(arr_s) {
                final String[] Jc;
                final RxPermissions iAZ;

                {
                    RxPermissions.this = rxPermissions0;
                    this.Jc = arr_s;
                    super();
                }

                @Override  // io.reactivex.functions.Function
                public Object apply(Object object0) throws Exception {
                }

                public Observable ex(Object object0) throws Exception {
                }
            });
        }
        throw new IllegalArgumentException("RxPermissions.request/requestEach requires at least one input permission");
    }

    boolean cFz() {
    }

    public void oQ(boolean z) {
    }

    public boolean sN(String s) {
    }

    public boolean sO(String s) {
    }
}

