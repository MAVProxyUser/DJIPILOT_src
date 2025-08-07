package org.parboiled.common;

public class IntArrayStack {
    public static class UnderflowException extends RuntimeException {
        public UnderflowException(String s) {
        }
    }

    private static final int INITIAL_CAPACITY;
    private int[] array;
    private int top;

    public void clear() {
        this.top = -1;
    }

    private void expandCapacity() {
    }

    public void getElements(int[] arr_v, int v) {
    }

    public boolean isEmpty() {
        return this.top == -1;
    }

    public int peek() {
    }

    public int pop() {
    }

    public void push(int v) {
    }

    public int size() {
    }

    public int[] toArray() {
        int[] arr_v = new int[this.size()];
        this.getElements(arr_v, 0);
        return arr_v;
    }
}

