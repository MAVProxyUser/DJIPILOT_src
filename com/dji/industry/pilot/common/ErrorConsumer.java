package com.dji.industry.pilot.common;

import io.reactivex.functions.Consumer;

public class ErrorConsumer implements Consumer {
    private String tag;

    public ErrorConsumer() {
    }

    public ErrorConsumer(String s) {
    }

    @Override  // io.reactivex.functions.Consumer
    public void accept(Object object0) throws Exception {
    }

    public void accept(Throwable throwable0) throws Exception {
    }
}

