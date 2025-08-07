package org.bouncycastle.util;

import java.security.PrivilegedAction;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Properties {
    public static Set asKeySet(String s) {
        HashSet hashSet0 = new HashSet();
        String s1 = System.getProperty(s);
        if(s1 != null) {
            StringTokenizer stringTokenizer0 = new StringTokenizer(s1, ",");
            while(stringTokenizer0.hasMoreElements()) {
                hashSet0.add(Strings.toLowerCase(stringTokenizer0.nextToken()).trim());
            }
        }
        return Collections.unmodifiableSet(hashSet0);
    }

    public static boolean isOverrideSet(String s) {

        final class org.bouncycastle.util.Properties.1 implements PrivilegedAction {
            final String val$propertyName;

            org.bouncycastle.util.Properties.1(String s) {
            }

            @Override
            public Object run() {
            }
        }

    }
}

