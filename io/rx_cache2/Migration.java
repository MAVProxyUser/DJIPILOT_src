package io.rx_cache2;

public @interface Migration {
    Class[] evictClasses();

    int version();
}

