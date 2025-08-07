package dji.thirdparty.io.reactivex.internal.subscribers;

import java.util.concurrent.atomic.AtomicInteger;

class QueueDrainSubscriberWip extends QueueDrainSubscriberPad0 {
    final AtomicInteger wip;

    QueueDrainSubscriberWip() {
        this.wip = new AtomicInteger();
    }
}

