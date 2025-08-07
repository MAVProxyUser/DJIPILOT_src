package com.hwangjr.rxbus.annotation;

import com.hwangjr.rxbus.thread.EventThread;

public @interface Produce {
    Tag[] tags();

    EventThread thread();
}

