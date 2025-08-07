package com.loc;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public final class cd {
    private List a;
    private dg b;
    private ArrayList c;

    private void a(List list0, List list1) {
    }

    final List a(dg dg0, List list0, boolean z, long v, long v1) {
        List list2;
        int v2 = 0;
        if(z) {
            int v3 = 3500;
            float f = 10.0f;
            if((dg0.g >= 10.0f)) {
                v3 = 2000;
            }
            if(v > 0L && v1 - v < ((long)v3) && list0 != null && list0.size() > 0) {
                if(this.b == null) {
                    v2 = 1;
                }
                else {
                    if((dg0.g > 10.0f)) {
                        f = 200.0f;
                    }
                    else if((dg0.g > 2.0f)) {
                        f = 50.0f;
                    }
                    int v4 = dg0.a(this.b) > ((double)f) ? 1 : 0;
                    if(v4 == 0) {
                        List list1 = this.a;
                        if(list0 != null && list1 != null) {
                            int v5 = list0.size();
                            int v6 = list1.size();
                            if(v5 > v6) {
                                list2 = list1;
                                list1 = list0;
                            }
                            else {
                                list2 = list0;
                            }
                            HashMap hashMap0 = new HashMap(list1.size());
                            for(Object object0: list1) {
                                hashMap0.put(Long.valueOf(((dh)object0).a), Integer.valueOf(1));
                            }
                            int v7 = 0;
                            for(Object object1: list2) {
                                if(((Integer)hashMap0.get(Long.valueOf(((dh)object1).a))) == null) {
                                    continue;
                                }
                                ++v7;
                            }
                            if((((double)v7) * 2.0 >= ((double)(v5 + v6)) * 0.5)) {
                                v2 = 1;
                            }
                        }
                        v2 ^= 1;
                    }
                    else {
                        v2 = v4;
                    }
                }
            }
        }
        if(v2 != 0) {
            this.a(this.c, list0);
            this.a.clear();
            this.a.addAll(list0);
            this.b = dg0;
            return this.c;
        }
        return null;
    }

    final class com.loc.cd.1 implements Comparator {
        final cd a;

        com.loc.cd.1(cd cd0) {
        }

        @Override
        public final int compare(Object object0, Object object1) {
        }
    }

}

