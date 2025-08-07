package com.bumptech.glide.load.engine.bitmap_recycle;

import java.util.List;
import java.util.Map;

class GroupedLinkedMap {
    static class LinkedEntry {
        LinkedEntry bvX;
        LinkedEntry bvY;
        private final Object key;
        private List values;

        public LinkedEntry() {
            this(null);
        }

        public LinkedEntry(Object object0) {
            this.bvY = this;
            this.bvX = this;
            this.key = object0;
        }

        static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkedEntry groupedLinkedMap$LinkedEntry0) {
        }

        public void add(Object object0) {
        }

        public Object removeLast() {
        }

        public int size() {
            return this.values == null ? 0 : this.values.size();
        }
    }

    private final LinkedEntry bvV;
    private final Map bvW;

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkedEntry groupedLinkedMap$LinkedEntry0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkedEntry groupedLinkedMap$LinkedEntry0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkedEntry groupedLinkedMap$LinkedEntry0) {
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Poolable poolable0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinkedEntry groupedLinkedMap$LinkedEntry0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Poolable poolable0, Object object0) {
    }

    public Object removeLast() {
        for(LinkedEntry groupedLinkedMap$LinkedEntry0 = this.bvV.bvY; !groupedLinkedMap$LinkedEntry0.equals(this.bvV); groupedLinkedMap$LinkedEntry0 = groupedLinkedMap$LinkedEntry0.bvY) {
            Object object0 = groupedLinkedMap$LinkedEntry0.removeLast();
            if(object0 != null) {
                return object0;
            }
            GroupedLinkedMap.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(groupedLinkedMap$LinkedEntry0);
            this.bvW.remove(LinkedEntry.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(groupedLinkedMap$LinkedEntry0));
            ((Poolable)LinkedEntry.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(groupedLinkedMap$LinkedEntry0)).BM();
        }
        return null;
    }

    @Override
    public String toString() {
    }
}

