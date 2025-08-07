package com.google.firebase.crashlytics.internal.model;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public final class ImmutableList implements List, RandomAccess {
    private final List immutableList;

    private ImmutableList(List list0) {
    }

    @Override
    public void add(int v, Object object0) {
        this.immutableList.add(v, object0);
    }

    @Override
    public boolean add(Object object0) {
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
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
        return this.immutableList.containsAll(collection0);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static ImmutableList from(List list0) {
    }

    public static ImmutableList from(Object[] arr_object) {
    }

    @Override
    public Object get(int v) {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public int indexOf(Object object0) {
    }

    @Override
    public boolean isEmpty() {
        return this.immutableList.isEmpty();
    }

    @Override
    public Iterator iterator() {
    }

    @Override
    public int lastIndexOf(Object object0) {
    }

    @Override
    public ListIterator listIterator() {
    }

    @Override
    public ListIterator listIterator(int v) {
    }

    @Override
    public Object remove(int v) {
    }

    @Override
    public boolean remove(Object object0) {
    }

    @Override
    public boolean removeAll(Collection collection0) {
    }

    @Override
    public boolean retainAll(Collection collection0) {
    }

    @Override
    public Object set(int v, Object object0) {
    }

    @Override
    public int size() {
    }

    @Override
    public List subList(int v, int v1) {
        return this.immutableList.subList(v, v1);
    }

    @Override
    public Object[] toArray() {
        return this.immutableList.toArray();
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
    }
}

