package org.apache.commons.net.nntp;

import java.util.Iterator;

class ArticleIterator implements Iterable, Iterator {
    private final Iterator stringIterator;

    public ArticleIterator(Iterable iterable0) {
        this.stringIterator = iterable0.iterator();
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

    public Article next() {
        Object object0 = this.stringIterator.next();
        return NNTPClient.__parseArticleEntry(((String)object0));
    }

    @Override
    public void remove() {
    }
}

