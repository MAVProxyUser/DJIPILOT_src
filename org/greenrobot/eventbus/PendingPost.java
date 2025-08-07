package org.greenrobot.eventbus;

import java.util.List;

final class PendingPost {
    Object event;
    PendingPost next;
    private static final List pendingPostPool;
    Subscription subscription;

    static {
    }

    private PendingPost(Object object0, Subscription subscription0) {
    }

    static PendingPost obtainPendingPost(Subscription subscription0, Object object0) {
    }

    static void releasePendingPost(PendingPost pendingPost0) {
    }
}

