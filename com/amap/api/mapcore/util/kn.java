package com.amap.api.mapcore.util;

import java.util.ArrayList;
import java.util.List;

public final class kn {
    public static final class a implements kl {
        private int a;
        private int b;
        private int c;

        a(int v, int v1, int v2) {
        }

        @Override  // com.amap.api.mapcore.util.kl
        public final long a() {
        }

        @Override  // com.amap.api.mapcore.util.kl
        public final int b() {
            return this.c;
        }
    }

    public static long a(int v, int v1) {
    }

    public static void a(List list0) {
        a kn$a0;
        Class class0 = kn.class;
        __monitor_enter(class0);
        if(list0 != null) {
            try {
                if(!list0.isEmpty()) {
                    ArrayList arrayList0 = new ArrayList(list0.size());
                    for(Object object0: list0) {
                        kp kp0 = (kp)object0;
                        if((kp0 instanceof kr)) {
                            kn$a0 = new a(((kr)kp0).j, ((kr)kp0).k, ((kr)kp0).c);
                        }
                        else {
                            if((kp0 instanceof ks)) {
                                kn$a0 = new a(((ks)kp0).j, ((ks)kp0).k, ((ks)kp0).c);
                                goto label_21;
                            }
                            if((kp0 instanceof kt)) {
                                kn$a0 = new a(((kt)kp0).j, ((kt)kp0).k, ((kt)kp0).c);
                                goto label_21;
                            }
                            if(!(kp0 instanceof kq)) {
                                continue;
                            }
                            kn$a0 = new a(((kq)kp0).k, ((kq)kp0).l, ((kq)kp0).c);
                        }
                    label_21:
                        arrayList0.add(kn$a0);
                    }
                    km.a().a(arrayList0);
                    goto label_28;
                }
                goto label_30;
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
        label_28:
            __monitor_exit(class0);
            return;
        }
    label_30:
        __monitor_exit(class0);
    }
}

