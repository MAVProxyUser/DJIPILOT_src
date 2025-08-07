package com.loc;

import java.nio.charset.Charset;

public class ew {
    public static final ThreadLocal a;
    private static final ThreadLocal b;
    private static final ThreadLocal c;

    static {
    }

    final class com.loc.ew.1 extends ThreadLocal {
        @Override
        protected final Object initialValue() {
            return Charset.forName("UTF-8").newDecoder();
        }
    }


    final class com.loc.ew.2 extends ThreadLocal {
        @Override
        protected final Object initialValue() {
        }
    }

}

