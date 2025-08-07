package dji.thirdparty.afinal.core;

import java.util.Iterator;

public interface Deque extends Queue {
    @Override  // dji.thirdparty.afinal.core.Queue
    boolean add(Object arg1);

    void addFirst(Object arg1);

    void addLast(Object arg1);

    @Override
    boolean contains(Object arg1);

    Iterator descendingIterator();

    @Override  // dji.thirdparty.afinal.core.Queue
    Object element();

    Object getFirst();

    Object getLast();

    @Override
    Iterator iterator();

    @Override  // dji.thirdparty.afinal.core.Queue
    boolean offer(Object arg1);

    boolean offerFirst(Object arg1);

    boolean offerLast(Object arg1);

    @Override  // dji.thirdparty.afinal.core.Queue
    Object peek();

    Object peekFirst();

    Object peekLast();

    @Override  // dji.thirdparty.afinal.core.Queue
    Object poll();

    Object pollFirst();

    Object pollLast();

    Object pop();

    void push(Object arg1);

    @Override  // dji.thirdparty.afinal.core.Queue
    Object remove();

    @Override
    boolean remove(Object arg1);

    Object removeFirst();

    boolean removeFirstOccurrence(Object arg1);

    Object removeLast();

    boolean removeLastOccurrence(Object arg1);

    @Override
    int size();
}

