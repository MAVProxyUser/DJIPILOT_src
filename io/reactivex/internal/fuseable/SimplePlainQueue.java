package io.reactivex.internal.fuseable;

public interface SimplePlainQueue extends SimpleQueue {
    @Override  // io.reactivex.internal.fuseable.SimpleQueue
    Object poll();
}

