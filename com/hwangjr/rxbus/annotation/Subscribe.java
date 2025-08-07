package com.hwangjr.rxbus.annotation;

import com.hwangjr.rxbus.thread.EventThread;

public @interface Subscribe {
    Tag[] tags();

    EventThread thread();
}

