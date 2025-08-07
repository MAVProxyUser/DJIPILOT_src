package dji.thirdparty.rx.internal.util.unsafe;

interface MessagePassingQueue {
    boolean isEmpty();

    boolean offer(Object arg1);

    Object peek();

    Object poll();

    int size();
}

