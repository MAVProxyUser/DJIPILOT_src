package com.google.protobuf;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MapField implements MutabilityOracle {
    interface Converter {
        Message convertKeyAndValueToMessage(Object arg1, Object arg2);

        void convertMessageToKeyAndValue(Message arg1, Map arg2);

        Message getMessageDefaultInstance();
    }

    static class ImmutableMessageConverter implements Converter {
        private final MapEntry defaultEntry;

        public ImmutableMessageConverter(MapEntry mapEntry0) {
        }

        @Override  // com.google.protobuf.MapField$Converter
        public Message convertKeyAndValueToMessage(Object object0, Object object1) {
        }

        @Override  // com.google.protobuf.MapField$Converter
        public void convertMessageToKeyAndValue(Message message0, Map map0) {
        }

        @Override  // com.google.protobuf.MapField$Converter
        public Message getMessageDefaultInstance() {
        }
    }

    static class MutatabilityAwareMap implements Map {
        static class MutatabilityAwareCollection implements Collection {
            private final Collection delegate;
            private final MutabilityOracle mutabilityOracle;

            MutatabilityAwareCollection(MutabilityOracle mutabilityOracle0, Collection collection0) {
            }

            @Override
            public boolean add(Object object0) {
            }

            @Override
            public boolean addAll(Collection collection0) {
            }

            @Override
            public void clear() {
            }

            @Override
            public boolean contains(Object object0) {
            }

            @Override
            public boolean containsAll(Collection collection0) {
            }

            @Override
            public boolean equals(Object object0) {
            }

            @Override
            public int hashCode() {
            }

            @Override
            public boolean isEmpty() {
                return this.delegate.isEmpty();
            }

            @Override
            public Iterator iterator() {
            }

            @Override
            public boolean remove(Object object0) {
            }

            @Override
            public boolean removeAll(Collection collection0) {
            }

            @Override
            public boolean retainAll(Collection collection0) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.retainAll(collection0);
            }

            @Override
            public int size() {
            }

            @Override
            public Object[] toArray() {
                return this.delegate.toArray();
            }

            @Override
            public Object[] toArray(Object[] arr_object) {
            }

            @Override
            public String toString() {
                return this.delegate.toString();
            }
        }

        static class MutatabilityAwareIterator implements Iterator {
            private final Iterator delegate;
            private final MutabilityOracle mutabilityOracle;

            MutatabilityAwareIterator(MutabilityOracle mutabilityOracle0, Iterator iterator0) {
            }

            @Override
            public boolean equals(Object object0) {
            }

            @Override
            public boolean hasNext() {
            }

            @Override
            public int hashCode() {
            }

            @Override
            public Object next() {
            }

            @Override
            public void remove() {
            }

            @Override
            public String toString() {
                return this.delegate.toString();
            }
        }

        static class MutatabilityAwareSet implements Set {
            private final Set delegate;
            private final MutabilityOracle mutabilityOracle;

            MutatabilityAwareSet(MutabilityOracle mutabilityOracle0, Set set0) {
            }

            @Override
            public boolean add(Object object0) {
            }

            @Override
            public boolean addAll(Collection collection0) {
            }

            @Override
            public void clear() {
            }

            @Override
            public boolean contains(Object object0) {
            }

            @Override
            public boolean containsAll(Collection collection0) {
            }

            @Override
            public boolean equals(Object object0) {
                return this.delegate.equals(object0);
            }

            @Override
            public int hashCode() {
            }

            @Override
            public boolean isEmpty() {
            }

            @Override
            public Iterator iterator() {
                Iterator iterator0 = this.delegate.iterator();
                return new MutatabilityAwareIterator(this.mutabilityOracle, iterator0);
            }

            @Override
            public boolean remove(Object object0) {
                this.mutabilityOracle.ensureMutable();
                return this.delegate.remove(object0);
            }

            @Override
            public boolean removeAll(Collection collection0) {
            }

            @Override
            public boolean retainAll(Collection collection0) {
            }

            @Override
            public int size() {
            }

            @Override
            public Object[] toArray() {
                return this.delegate.toArray();
            }

            @Override
            public Object[] toArray(Object[] arr_object) {
                return this.delegate.toArray(arr_object);
            }

            @Override
            public String toString() {
            }
        }

        private final Map delegate;
        private final MutabilityOracle mutabilityOracle;

        MutatabilityAwareMap(MutabilityOracle mutabilityOracle0, Map map0) {
            this.mutabilityOracle = mutabilityOracle0;
            this.delegate = map0;
        }

        @Override
        public void clear() {
            this.mutabilityOracle.ensureMutable();
            this.delegate.clear();
        }

        @Override
        public boolean containsKey(Object object0) {
        }

        @Override
        public boolean containsValue(Object object0) {
        }

        @Override
        public Set entrySet() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public Object get(Object object0) {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public boolean isEmpty() {
            return this.delegate.isEmpty();
        }

        @Override
        public Set keySet() {
        }

        @Override
        public Object put(Object object0, Object object1) {
            this.mutabilityOracle.ensureMutable();
            Internal.checkNotNull(object0);
            Internal.checkNotNull(object1);
            return this.delegate.put(object0, object1);
        }

        @Override
        public void putAll(Map map0) {
        }

        @Override
        public Object remove(Object object0) {
        }

        @Override
        public int size() {
        }

        @Override
        public String toString() {
        }

        @Override
        public Collection values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class StorageMode extends Enum {
        private static final StorageMode[] $VALUES;
        public static final enum StorageMode BOTH;
        public static final enum StorageMode LIST;
        public static final enum StorageMode MAP;

        static {
        }

        private StorageMode(String s, int v) {
        }

        public static StorageMode valueOf(String s) {
        }

        public static StorageMode[] values() {
        }
    }

    private final Converter converter;
    private volatile boolean isMutable;
    private List listData;
    private MutatabilityAwareMap mapData;
    private volatile StorageMode mode;

    private MapField(MapEntry mapEntry0, StorageMode mapField$StorageMode0, Map map0) {
    }

    private MapField(Converter mapField$Converter0, StorageMode mapField$StorageMode0, Map map0) {
    }

    public void clear() {
    }

    private Message convertKeyAndValueToMessage(Object object0, Object object1) {
    }

    private MutatabilityAwareMap convertListToMap(List list0) {
    }

    private List convertMapToList(MutatabilityAwareMap mapField$MutatabilityAwareMap0) {
    }

    private void convertMessageToKeyAndValue(Message message0, Map map0) {
        this.converter.convertMessageToKeyAndValue(message0, map0);
    }

    public MapField copy() {
    }

    public static MapField emptyMapField(MapEntry mapEntry0) {
    }

    @Override  // com.google.protobuf.MutabilityOracle
    public void ensureMutable() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    List getList() {
    }

    public Map getMap() {
        if(this.mode == StorageMode.LIST) {
            synchronized(this) {
                if(this.mode == StorageMode.LIST) {
                    this.mapData = this.convertListToMap(this.listData);
                    this.mode = StorageMode.BOTH;
                }
                return Collections.unmodifiableMap(this.mapData);
            }
        }
        return Collections.unmodifiableMap(this.mapData);
    }

    Message getMapEntryMessageDefaultInstance() {
    }

    List getMutableList() {
    }

    public Map getMutableMap() {
        if(this.mode != StorageMode.MAP) {
            if(this.mode == StorageMode.LIST) {
                this.mapData = this.convertListToMap(this.listData);
            }
            this.listData = null;
            this.mode = StorageMode.MAP;
        }
        return this.mapData;
    }

    @Override
    public int hashCode() {
    }

    public boolean isMutable() {
    }

    public void makeImmutable() {
    }

    public void mergeFrom(MapField mapField0) {
    }

    public static MapField newMapField(MapEntry mapEntry0) {
    }
}

