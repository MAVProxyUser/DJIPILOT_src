package com.google.android.datatransport.runtime.time;

import java.util.concurrent.atomic.AtomicLong;

public class TestClock implements Clock {
    private final AtomicLong timestamp;

    public TestClock(long v) {
    }

    public void advance(long v) {
    }

    @Override  // com.google.android.datatransport.runtime.time.Clock
    public long getTime() {
    }

    public void tick() {
    }
}

