package okio;

final class Segment {
    static final int SHARE_MINIMUM;
    static final int SIZE;
    final byte[] data;
    int limit;
    Segment next;
    boolean owner;
    int pos;
    Segment prev;
    boolean shared;

    Segment() {
    }

    Segment(byte[] arr_b, int v, int v1, boolean z, boolean z1) {
    }

    public final void compact() {
    }

    public final Segment pop() {
    }

    public final Segment push(Segment segment0) {
    }

    final Segment sharedCopy() {
    }

    public final Segment split(int v) {
    }

    final Segment unsharedCopy() {
    }

    public final void writeTo(Segment segment0, int v) {
    }
}

