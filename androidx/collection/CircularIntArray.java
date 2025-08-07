package androidx.collection;

public final class CircularIntArray {
    private int vP;
    private int vQ;
    private int vR;
    private int[] vS;

    public CircularIntArray() {
    }

    public CircularIntArray(int v) {
    }

    public void Illll(int v) {
    }

    public void Illlll(int v) {
    }

    public void Illllll(int v) {
    }

    public void Illlllll(int v) {
    }

    public int aY() {
    }

    public int aZ() {
    }

    public void clear() {
    }

    private void doubleCapacity() {
        int[] arr_v = this.vS;
        int v = this.vP;
        int v1 = arr_v.length - v;
        int v2 = arr_v.length << 1;
        if(v2 >= 0) {
            int[] arr_v1 = new int[v2];
            System.arraycopy(arr_v, v, arr_v1, 0, v1);
            System.arraycopy(this.vS, 0, arr_v1, v1, this.vP);
            this.vS = arr_v1;
            this.vP = 0;
            this.vQ = arr_v.length;
            this.vR = v2 - 1;
            return;
        }
        throw new RuntimeException("Max array capacity exceeded");
    }

    public int get(int v) {
    }

    public int getFirst() {
    }

    public int getLast() {
    }

    public boolean isEmpty() {
    }

    public int size() {
    }
}

