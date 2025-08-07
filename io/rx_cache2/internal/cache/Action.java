package io.rx_cache2.internal.cache;

import io.rx_cache2.internal.Memory;
import io.rx_cache2.internal.Persistence;
import java.util.ArrayList;
import java.util.List;

abstract class Action {
    private static final String nrY;
    private static final String nrZ;
    protected final Memory nsa;
    protected final Persistence nsb;

    public Action(Memory memory0, Persistence persistence0) {
    }

    protected List CH(String s) {
        List list0 = new ArrayList();
        for(Object object0: this.nsa.keySet()) {
            String s1 = (String)object0;
            if(!s.equals(s1.substring(0, s1.lastIndexOf("$d$d$d$")))) {
                continue;
            }
            list0.add(s1);
        }
        return list0;
    }

    protected String Kkkk(String s, String s1, String s2) {
    }

    protected String Kkkkk(String s, String s1, String s2) {
    }

    protected List ab(String s, String s1) {
    }
}

