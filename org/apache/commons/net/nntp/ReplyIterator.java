package org.apache.commons.net.nntp;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

class ReplyIterator implements Iterable, Iterator {
    private String line;
    private final BufferedReader reader;
    private Exception savedException;

    ReplyIterator(BufferedReader bufferedReader0) throws IOException {
    }

    ReplyIterator(BufferedReader bufferedReader0, boolean z) throws IOException {
    }

    @Override
    public boolean hasNext() {
    }

    @Override
    public Iterator iterator() {
    }

    @Override
    public Object next() {
        return this.next();
    }

    public String next() throws NoSuchElementException {
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}

