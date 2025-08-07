package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.Log;

class DecodedStreamBuffer {
    private byte[] bufferArray;
    private boolean bufferSizeOverflow;
    private int byteBuffered;
    private static final Log log;
    private int maxBufferSize;
    private int pos;

    static {
    }

    public DecodedStreamBuffer(int v) {
    }

    public void buffer(byte b) {
        this.pos = -1;
        int v = this.byteBuffered;
        if(v >= this.maxBufferSize) {
            if(DecodedStreamBuffer.log.isDebugEnabled()) {
                DecodedStreamBuffer.log.debug("Buffer size " + this.maxBufferSize + " has been exceeded and the input stream will not be repeatable. Freeing buffer memory");
            }
            this.bufferSizeOverflow = true;
            return;
        }
        this.byteBuffered = v + 1;
        this.bufferArray[v] = b;
    }

    public void buffer(byte[] arr_b, int v, int v1) {
    }

    public boolean hasNext() {
        return this.pos != -1 && this.pos < this.byteBuffered;
    }

    public byte next() {
    }

    public void startReadBuffer() {
        if(!this.bufferSizeOverflow) {
            this.pos = 0;
            return;
        }
        throw new AmazonClientException("The input stream is not repeatable since the buffer size " + this.maxBufferSize + " has been exceeded.");
    }
}

