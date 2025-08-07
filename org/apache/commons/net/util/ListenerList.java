package org.apache.commons.net.util;

import java.io.Serializable;
import java.util.EventListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class ListenerList implements Serializable, Iterable {
    private final CopyOnWriteArrayList __listeners;
    private static final long serialVersionUID;

    public void addListener(EventListener eventListener0) {
    }

    public int getListenerCount() {
    }

    @Override
    public Iterator iterator() {
    }

    public void removeListener(EventListener eventListener0) {
    }
}

