package androidx.collection;

public final class CircularArray {
    private Object[] vO;
    private int vP;
    private int vQ;
    private int vR;

    public CircularArray() {
    }

    public CircularArray(int v) {
    }

    public void Illllll(int v) {
    }

    public void Illlllll(int v) {
    }

    public Object aW() {
    }

    public Object aX() {
    }

    public void addFirst(Object object0) {
        this.vP = this.vP - 1 & this.vR;
        int v = this.vP;
        this.vO[v] = object0;
        if(v == this.vQ) {
            this.doubleCapacity();
        }
    }

    public void addLast(Object object0) {
        int v = this.vQ;
        this.vO[v] = object0;
        this.vQ = this.vR & v + 1;
        if(this.vQ == this.vP) {
            this.doubleCapacity();
        }
    }

    public void clear() {
    }

    private void doubleCapacity() {
    }

    public Object get(int v) {
    }

    public Object getFirst() {
    }

    public Object getLast() {
    }

    public boolean isEmpty() {
    }

    public int size() {
    }
}

