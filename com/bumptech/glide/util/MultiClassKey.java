package com.bumptech.glide.util;

public class MultiClassKey {
    private Class bBY;
    private Class bBZ;

    public MultiClassKey() {
    }

    public MultiClassKey(Class class0, Class class1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(Class class0, Class class1) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            return !this.bBY.equals(((MultiClassKey)object0).bBY) ? false : this.bBZ.equals(((MultiClassKey)object0).bBZ);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.bBY.hashCode() * 0x1F + this.bBZ.hashCode();
    }

    @Override
    public String toString() {
    }
}

