package com.google.protobuf;

import java.util.Iterator;
import java.util.Map.Entry;

public class LazyField extends LazyFieldLite {
    static class LazyEntry implements Map.Entry {
        private Map.Entry entry;

        private LazyEntry(Map.Entry map$Entry0) {
        }

        LazyEntry(Map.Entry map$Entry0, com.google.protobuf.LazyField.1 lazyField$10) {
        }

        public LazyField getField() {
        }

        @Override
        public Object getKey() {
            return this.entry.getKey();
        }

        @Override
        public Object getValue() {
        }

        @Override
        public Object setValue(Object object0) {
        }
    }

    static class LazyIterator implements Iterator {
        private Iterator iterator;

        public LazyIterator(Iterator iterator0) {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        public Map.Entry next() {
        }

        @Override
        public void remove() {
            this.iterator.remove();
        }
    }

    private final MessageLite defaultInstance;

    public LazyField(MessageLite messageLite0, ExtensionRegistryLite extensionRegistryLite0, ByteString byteString0) {
        super(extensionRegistryLite0, byteString0);
        this.defaultInstance = messageLite0;
    }

    @Override  // com.google.protobuf.LazyFieldLite
    public boolean containsDefaultInstance() {
    }

    @Override  // com.google.protobuf.LazyFieldLite
    public boolean equals(Object object0) {
    }

    public MessageLite getValue() {
    }

    @Override  // com.google.protobuf.LazyFieldLite
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    class com.google.protobuf.LazyField.1 {
    }

}

