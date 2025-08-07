package io.rx_cache2.internal.cache.memory.apache;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public abstract class AbstractReferenceMap extends AbstractHashedMap {
    static class ReferenceBaseIterator {
        int expectedModCount;
        int index;
        final AbstractReferenceMap nsM;
        ReferenceEntry nsN;
        ReferenceEntry nsO;
        Object nsP;
        Object nsQ;
        Object nsR;
        Object nsS;

        public ReferenceBaseIterator(AbstractReferenceMap abstractReferenceMap0) {
        }

        private void emE() {
            if(this.nsM.modCount == this.expectedModCount) {
                return;
            }
            throw new ConcurrentModificationException();
        }

        private boolean emF() {
        }

        protected ReferenceEntry emG() {
        }

        protected ReferenceEntry emH() {
        }

        public boolean hasNext() {
        }

        public void remove() {
        }
    }

    public static class ReferenceEntry extends HashEntry {
        private final AbstractReferenceMap nsM;

        public ReferenceEntry(AbstractReferenceMap abstractReferenceMap0, HashEntry abstractHashedMap$HashEntry0, int v, Object object0, Object object1) {
        }

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Reference reference0) {
        }

        protected Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStrength abstractReferenceMap$ReferenceStrength0, Object object0, int v) {
        }

        protected ReferenceEntry emI() {
        }

        @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap$HashEntry
        public boolean equals(Object object0) {
        }

        @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap$HashEntry
        public Object getKey() {
        }

        @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap$HashEntry
        public Object getValue() {
            return this.nsM.valueType == ReferenceStrength.HARD ? this.value : ((Reference)this.value).get();
        }

        @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap$HashEntry
        public int hashCode() {
        }

        @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap$HashEntry
        public Object setValue(Object object0) {
            Object object1 = this.getValue();
            if(this.nsM.valueType != ReferenceStrength.HARD) {
                ((Reference)this.value).clear();
            }
            this.value = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nsM.valueType, object0, this.hashCode);
            return object1;
        }
    }

    static class ReferenceEntrySet extends EntrySet {
        protected ReferenceEntrySet(AbstractHashedMap abstractHashedMap0) {
        }

        @Override
        public Object[] toArray() {
        }

        @Override
        public Object[] toArray(Object[] arr_object) {
        }
    }

    static class ReferenceEntrySetIterator extends ReferenceBaseIterator implements Iterator {
        public ReferenceEntrySetIterator(AbstractReferenceMap abstractReferenceMap0) {
        }

        @Override
        public Object next() {
        }

        public Map.Entry next() {
        }
    }

    static class ReferenceKeySet extends KeySet {
        protected ReferenceKeySet(AbstractHashedMap abstractHashedMap0) {
        }

        @Override
        public Object[] toArray() {
        }

        @Override
        public Object[] toArray(Object[] arr_object) {
            ArrayList arrayList0 = new ArrayList(this.size());
            for(Object object0: this) {
                arrayList0.add(object0);
            }
            return arrayList0.toArray(arr_object);
        }
    }

    static class ReferenceKeySetIterator extends ReferenceBaseIterator implements Iterator {
        ReferenceKeySetIterator(AbstractReferenceMap abstractReferenceMap0) {
        }

        @Override
        public Object next() {
        }
    }

    static class ReferenceMapIterator extends ReferenceBaseIterator implements MapIterator {
        protected ReferenceMapIterator(AbstractReferenceMap abstractReferenceMap0) {
        }

        @Override  // io.rx_cache2.internal.cache.memory.apache.MapIterator
        public Object getKey() {
        }

        @Override  // io.rx_cache2.internal.cache.memory.apache.MapIterator
        public Object getValue() {
        }

        @Override  // io.rx_cache2.internal.cache.memory.apache.MapIterator
        public Object next() {
        }

        @Override  // io.rx_cache2.internal.cache.memory.apache.MapIterator
        public Object setValue(Object object0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ReferenceStrength extends Enum {
        public static final enum ReferenceStrength HARD;
        public static final enum ReferenceStrength SOFT;
        public static final enum ReferenceStrength WEAK;
        private static final ReferenceStrength[] nsT;
        public final int value;

        static {
        }

        private ReferenceStrength(String s, int v, int v1) {
        }

        public static ReferenceStrength resolve(int v) {
        }

        public static ReferenceStrength valueOf(String s) {
        }

        public static ReferenceStrength[] values() {
        }
    }

    static class ReferenceValues extends Values {
        protected ReferenceValues(AbstractHashedMap abstractHashedMap0) {
        }

        @Override
        public Object[] toArray() {
            return this.toArray(new Object[this.size()]);
        }

        @Override
        public Object[] toArray(Object[] arr_object) {
            ArrayList arrayList0 = new ArrayList(this.size());
            for(Object object0: this) {
                arrayList0.add(object0);
            }
            return arrayList0.toArray(arr_object);
        }
    }

    static class ReferenceValuesIterator extends ReferenceBaseIterator implements Iterator {
        ReferenceValuesIterator(AbstractReferenceMap abstractReferenceMap0) {
        }

        @Override
        public Object next() {
        }
    }

    static class SoftRef extends SoftReference {
        private final int hash;

        public SoftRef(int v, Object object0, ReferenceQueue referenceQueue0) {
        }

        @Override
        public int hashCode() {
        }
    }

    static class WeakRef extends WeakReference {
        private final int hash;

        public WeakRef(int v, Object object0, ReferenceQueue referenceQueue0) {
        }

        @Override
        public int hashCode() {
        }
    }

    private transient ReferenceQueue bvk;
    private ReferenceStrength keyType;
    private boolean purgeValues;
    private ReferenceStrength valueType;

    protected AbstractReferenceMap() {
    }

    protected AbstractReferenceMap(ReferenceStrength abstractReferenceMap$ReferenceStrength0, ReferenceStrength abstractReferenceMap$ReferenceStrength1, int v, float f, boolean z) {
    }

    protected int Kkkk(Object object0, Object object1) {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    protected boolean Kkkkkk(Object object0, Object object1) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractReferenceMap abstractReferenceMap0) {
        return abstractReferenceMap0.purgeValues;
    }

    static ReferenceQueue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractReferenceMap abstractReferenceMap0) {
    }

    protected ReferenceEntry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashEntry abstractHashedMap$HashEntry0, int v, Object object0, Object object1) {
    }

    static ReferenceStrength Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractReferenceMap abstractReferenceMap0) {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    protected HashEntry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashEntry abstractHashedMap$HashEntry0, int v, Object object0, Object object1) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(abstractHashedMap$HashEntry0, v, object0, object1);
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObjectOutputStream objectOutputStream0) throws IOException {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Reference reference0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStrength abstractReferenceMap$ReferenceStrength0) {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    public void clear() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    public boolean containsKey(Object object0) {
        this.emC();
        HashEntry abstractHashedMap$HashEntry0 = this.gi(object0);
        return abstractHashedMap$HashEntry0 == null ? false : abstractHashedMap$HashEntry0.getValue() != null;
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    public boolean containsValue(Object object0) {
    }

    protected void emC() {
        this.purge();
    }

    protected void emD() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    protected Iterator emw() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    protected Iterator emx() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    protected Iterator emy() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    public Set entrySet() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    public Object get(Object object0) {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    protected HashEntry gi(Object object0) {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    protected void init() {
        this.bvk = new ReferenceQueue();
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    public boolean isEmpty() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    public Set keySet() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    public MapIterator mapIterator() {
    }

    protected void purge() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    public Object put(Object object0, Object object1) {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    public Object remove(Object object0) {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    public int size() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.AbstractHashedMap
    public Collection values() {
    }
}

