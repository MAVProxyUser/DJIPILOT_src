package com.dji.industry.pilot.domain.model;

import java.util.Objects;

public class Pair {
    public final Object first;
    public final Object second;

    public Pair(Object object0, Object object1) {
    }

    public static Pair Wwwwwwwwwwwwwwww(Object object0, Object object1) {
    }

    @Override
    public boolean equals(Object object0) {
        return !(object0 instanceof Pair) ? false : (Objects.equals(((Pair)object0).first, this.first)) && (Objects.equals(((Pair)object0).second, this.second));
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return "Pair{" + this.first + " " + this.second + "}";
    }
}

