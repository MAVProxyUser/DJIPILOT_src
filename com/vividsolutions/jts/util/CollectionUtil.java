package com.vividsolutions.jts.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CollectionUtil {
    public interface Function {
        Object execute(Object arg1);
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Function collectionUtil$Function0) {
        List list0 = new ArrayList();
        for(Object object0: collection0) {
            if(!Boolean.TRUE.equals(collectionUtil$Function0.execute(object0))) {
                continue;
            }
            list0.add(object0);
        }
        return list0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Function collectionUtil$Function0) {
        for(Object object0: collection0) {
            collectionUtil$Function0.execute(object0);
        }
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Function collectionUtil$Function0) {
    }
}

