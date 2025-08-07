package io.rx_cache2;

import java.util.concurrent.TimeUnit;

public @interface LifeCache {
    long duration();

    TimeUnit timeUnit();
}

