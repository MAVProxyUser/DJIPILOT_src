package org.bouncycastle.util;

public interface StringList extends Iterable {
    boolean add(String arg1);

    String get(int arg1);

    int size();

    String[] toStringArray();

    String[] toStringArray(int arg1, int arg2);
}

