package org.bouncycastle.util;

public interface Selector extends Cloneable {
    @Override
    Object clone();

    boolean match(Object arg1);
}

