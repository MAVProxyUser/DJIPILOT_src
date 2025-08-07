package com.drew.lang;

import java.io.Serializable;

public class Rational extends Number implements Serializable, Comparable {
    private final long _denominator;
    private final long _numerator;
    private static final long serialVersionUID;

    public Rational(long v, long v1) {
    }

    private static long Wwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
    }

    @Override
    public final byte byteValue() {
    }

    public int compareTo(Rational rational0) {
    }

    @Override
    public int compareTo(Object object0) {
    }

    @Override
    public double doubleValue() {
    }

    public boolean equals(Rational rational0) {
    }

    @Override
    public boolean equals(Object object0) {
        return object0 != null && ((object0 instanceof Rational)) && this.doubleValue() == ((Rational)object0).doubleValue();
    }

    public boolean equalsExact(Rational rational0) {
    }

    @Override
    public float floatValue() {
    }

    public final long getDenominator() {
    }

    public final long getNumerator() {
        return this._numerator;
    }

    public Rational getReciprocal() {
    }

    public Rational getSimplifiedInstance() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public final int intValue() {
    }

    public boolean isInteger() {
        return this._denominator == 1L || this._denominator != 0L && this._numerator % this._denominator == 0L || this._denominator == 0L && this._numerator == 0L;
    }

    public boolean isZero() {
    }

    @Override
    public final long longValue() {
    }

    @Override
    public final short shortValue() {
    }

    public String toSimpleString(boolean z) {
    }

    @Override
    public String toString() {
        return this._numerator + "/" + this._denominator;
    }
}

