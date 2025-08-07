package com.airbnb.lottie.model;

import androidx.core.util.Pair;

public class MutablePair {
    Object first;
    Object second;

    private static boolean Wwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1) {
    }

    @Override
    public boolean equals(Object object0) {
        return !(object0 instanceof Pair) ? false : (MutablePair.Wwwwwwwwwwwwwwwwwwwwwww(((Pair)object0).first, this.first)) && (MutablePair.Wwwwwwwwwwwwwwwwwwwwwww(((Pair)object0).second, this.second));
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.first == null ? 0 : this.first.hashCode();
        Object object0 = this.second;
        if(object0 != null) {
            v = object0.hashCode();
        }
        return v1 ^ v;
    }

    public void set(Object object0, Object object1) {
        this.first = object0;
        this.second = object1;
    }

    @Override
    public String toString() {
    }
}

