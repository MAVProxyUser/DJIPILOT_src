package kotlin.io;

import java.io.BufferedInputStream;
import java.util.NoSuchElementException;
import kotlin.collections.ByteIterator;

public final class ByteStreamsKt.iterator.1 extends ByteIterator {
    private boolean finished;
    private int nyv;
    private boolean nyw;
    final BufferedInputStream nyx;

    ByteStreamsKt.iterator.1(BufferedInputStream bufferedInputStream0) {
        this.nyx = bufferedInputStream0;
        this.nyv = -1;
    }

    public final void Yt(int v) {
    }

    public final int epY() {
        return this.nyv;
    }

    public final boolean epZ() {
    }

    public final boolean eqa() {
        return this.finished;
    }

    private final void eqb() {
    }

    @Override
    public boolean hasNext() {
    }

    @Override  // kotlin.collections.ByteIterator
    public byte nextByte() {
        this.eqb();
        if(!this.finished) {
            this.nyw = false;
            return (byte)this.nyv;
        }
        throw new NoSuchElementException("Input stream is over.");
    }

    public final void xu(boolean z) {
        this.nyw = z;
    }

    public final void xv(boolean z) {
    }
}

