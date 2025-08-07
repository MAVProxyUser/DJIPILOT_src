package io.rx_cache2.internal.cache.memory.apache;

public abstract class AbstractKeyValue implements KeyValue {
    private Object key;
    private Object value;

    protected AbstractKeyValue(Object object0, Object object1) {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.KeyValue
    public Object getKey() {
    }

    @Override  // io.rx_cache2.internal.cache.memory.apache.KeyValue
    public Object getValue() {
    }

    protected Object setKey(Object object0) {
    }

    protected Object setValue(Object object0) {
        Object object1 = this.value;
        this.value = object0;
        return object1;
    }

    @Override
    public String toString() {
        return this.getKey() + '=' + this.getValue();
    }
}

