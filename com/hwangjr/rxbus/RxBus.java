package com.hwangjr.rxbus;

import com.hwangjr.rxbus.thread.ThreadEnforcer;

public class RxBus {
    private static Bus hUN;

    public static Bus aWN() {
        Bus bus0;
        Class class0 = RxBus.class;
        synchronized(class0) {
            if(RxBus.hUN == null) {
                RxBus.hUN = new Bus(ThreadEnforcer.hUZ);
            }
            bus0 = RxBus.hUN;
        }
        return bus0;
    }
}

