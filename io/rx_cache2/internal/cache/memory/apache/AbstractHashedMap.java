package io.rx_cache2.internal.cache.memory.apache;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public class AbstractHashedMap extends AbstractMap implements IterableMap {
    public static class EntrySet extends AbstractSet {
        private final AbstractHashedMap nsI;

        protected EntrySet(AbstractHashedMap abstractHashedMap0) {
        }

        @Override
        public void clear() {
        }

        @Override
        public boolean contains(Object object0) {
        }

        @Override
        public Iterator iterator() {
        }

        @Override
        public boolean remove(Object object0) {
        }

        @Override
        public int size() {
        }
    }

    public static class EntrySetIterator extends HashIterator implements Iterator {
        protected EntrySetIterator(AbstractHashedMap abstractHashedMap0) {
        }

        @Override
        public Object next() {
        }

        public Map.Entry next() {
        }
    }

    public static class HashEntry implements KeyValue, Map.Entry {
        protected int hashCode;
        protected Object key;
        protected HashEntry nsJ;
        protected Object value;

        protected HashEntry(HashEntry abstractHashedMap$HashEntry0, int v, Object object0, Object object1) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override  // io.rx_cache2.internal.cache.memory.apache.KeyValue
        public Object getKey() {
        }

        @Override  // io.rx_cache2.internal.cache.memory.apache.KeyValue
        public Object getValue() {
            return this.value;
        }

        @Override
        public int hashCode() {
        }

        @Override
        public Object setValue(Object object0) {
            Object object1 = this.value;
            this.value = object0;
            return object1;
        }

        @Override
        public String toString() {
            return this.getKey() + '=' + this.getValue();
        }
    }

    public static abstract class HashIterator {
        private int expectedModCount;
        private final AbstractHashedMap nsI;
        private HashEntry nsJ;
        private int nsK;
        private HashEntry nsL;

        protected HashIterator(AbstractHashedMap abstractHashedMap0) {
        }

        protected HashEntry emA() {
        }

        protected HashEntry emB() {
        }

        public boolean hasNext() {
        }

        public void remove() {
        }

        @Override
        public String toString() {
        }
    }

    public static class HashMapIterator extends HashIterator implements MapIterator {
        protected HashMapIterator(AbstractHashedMap abstractHashedMap0) {
        }

        @Override  // io.rx_cache2.internal.cache.memory.apache.MapIterator
        public Object getKey() {
        }

        @Override  // io.rx_cache2.internal.cache.memory.apache.MapIterator
        public Object getValue() {
        }

        @Override  // io.rx_cache2.internal.cache.memory.apache.MapIterator
        public Object next() {
            return super.emA().getKey();
        }

        @Override  // io.rx_cache2.internal.cache.memory.apache.MapIterator
        public Object setValue(Object object0) {
            HashEntry abstractHashedMap$HashEntry0 = this.emB();
            if(abstractHashedMap$HashEntry0 != null) {
                return abstractHashedMap$HashEntry0.setValue(object0);
            }
            throw new IllegalStateException("setValue() can only be called after next() and before remove()");
        }
    }

    public static class KeySet extends AbstractSet {
        private final AbstractHashedMap nsI;

        protected KeySet(AbstractHashedMap abstractHashedMap0) {
        }

        @Override
        public void clear() {
            this.nsI.clear();
        }

        @Override
        public boolean contains(Object object0) {
            return this.nsI.containsKey(object0);
        }

        @Override
        public Iterator iterator() {
            return this.nsI.emx();
        }

        @Override
        public boolean remove(Object object0) {
        }

        @Override
        public int size() {
        }
    }

    public static class KeySetIterator extends HashIterator implements Iterator {
        protected KeySetIterator(AbstractHashedMap abstractHashedMap0) {
        }

        @Override
        public Object next() {
        }
    }

    public static class Values extends AbstractCollection {
        private final AbstractHashedMap nsI;

        protected Values(AbstractHashedMap abstractHashedMap0) {
        }

        @Override
        public void clear() {
        }

        @Override
        public boolean contains(Object object0) {
        }

        @Override
        public Iterator iterator() {
        }

        @Override
        public int size() {
        }
    }

    public static class ValuesIterator extends HashIterator implements Iterator {
        protected ValuesIterator(AbstractHashedMap abstractHashedMap0) {
        }

        @Override
        public Object next() {
        }
    }

    protected static final int DEFAULT_CAPACITY;
    protected static final Object NULL;
    protected static final int gjA;
    transient float loadFactor;
    transient int modCount;
    protected static final String nsA;
    protected static final String nsB;
    protected static final float nsC;
    protected static final int nsD;
    transient HashEntry[] nsE;
    transient EntrySet nsF;
    transient KeySet nsG;
    transient Values nsH;
    protected static final String nsw;
    protected static final String nsx;
    protected static final String nsy;
    protected static final String nsz;
    transient int size;
    transient int threshold;

    static {
    }

    protected AbstractHashedMap() {
    }

    protected AbstractHashedMap(int v) {
    }

    protected AbstractHashedMap(int v, float f) {
    }

    protected AbstractHashedMap(int v, float f, int v1) {
    }

    protected AbstractHashedMap(Map map0) {
    }

    protected boolean Kkkkk(Object object0, Object object1) {
    }

    protected boolean Kkkkkk(Object object0, Object object1) {
    }

    protected int Kkkkkkkkkkkkkkkkkkk(int v, float f) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(Map map0) {
    }

    protected int WO(int v) {
    }

    protected Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashEntry abstractHashedMap$HashEntry0) {
    }

    protected Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashEntry abstractHashedMap$HashEntry0) {
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashEntry abstractHashedMap$HashEntry0) {
    }

    protected HashEntry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashEntry abstractHashedMap$HashEntry0) {
        return abstractHashedMap$HashEntry0.nsJ;
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashEntry abstractHashedMap$HashEntry0, int v, HashEntry abstractHashedMap$HashEntry1) {
    }

    protected HashEntry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashEntry abstractHashedMap$HashEntry0, int v, Object object0, Object object1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0, Object object1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashEntry abstractHashedMap$HashEntry0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashEntry abstractHashedMap$HashEntry0, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashEntry abstractHashedMap$HashEntry0, int v, int v1, Object object0, Object object1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashEntry abstractHashedMap$HashEntry0, int v, HashEntry abstractHashedMap$HashEntry1) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashEntry abstractHashedMap$HashEntry0, Object object0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObjectOutputStream objectOutputStream0) throws IOException {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.Put
    public void clear() {
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.Get
    public boolean containsKey(Object object0) {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.Get
    public boolean containsValue(Object object0) {
    }

    protected int dH(int v, int v1) {
    }

    protected void emv() {
    }

    protected Iterator emw() {
        return this.size() == 0 ? EmptyIterator.emptyIterator() : new EntrySetIterator(this);
    }

    protected Iterator emx() {
    }

    protected Iterator emy() {
    }

    protected AbstractHashedMap emz() {
    }

    protected void ensureCapacity(int v) {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.Get
    public Set entrySet() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.Get
    public Object get(Object object0) {
    }

    protected Object gg(Object object0) {
    }

    protected int gh(Object object0) {
    }

    protected HashEntry gi(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    protected void init() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.Get
    public boolean isEmpty() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.Get
    public Set keySet() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.IterableGet
    public MapIterator mapIterator() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.Put
    public Object put(Object object0, Object object1) {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.Put
    public void putAll(Map map0) {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.Get
    public Object remove(Object object0) {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.Get
    public int size() {
    }

    @Override
    public String toString() {
        if(this.size() == 0) {
            return "{}";
        }
        StringBuilder stringBuilder0 = new StringBuilder(this.size() * 0x20);
        stringBuilder0.append('{');
        MapIterator mapIterator0 = this.mapIterator();
        boolean z = mapIterator0.hasNext();
        while(z) {
            Object object0 = mapIterator0.next();
            Object object1 = mapIterator0.getValue();
            if(object0 == this) {
                object0 = "(this Map)";
            }
            stringBuilder0.append(object0);
            stringBuilder0.append('=');
            if(object1 == this) {
                object1 = "(this Map)";
            }
            stringBuilder0.append(object1);
            z = mapIterator0.hasNext();
            if(!z) {
                continue;
            }
            stringBuilder0.append(',');
            stringBuilder0.append(' ');
        }
        stringBuilder0.append('}');
        return stringBuilder0.toString();
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.Get
    public Collection values() {
    }
}

