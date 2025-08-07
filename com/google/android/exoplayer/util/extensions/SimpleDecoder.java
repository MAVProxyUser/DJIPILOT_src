package com.google.android.exoplayer.util.extensions;

import com.google.android.exoplayer.util.Assertions;
import java.util.LinkedList;

public abstract class SimpleDecoder extends Thread implements Decoder {
    public interface EventListener {
        void onDecoderError(Object arg1);
    }

    private int availableInputBufferCount;
    private final InputBuffer[] availableInputBuffers;
    private int availableOutputBufferCount;
    private final OutputBuffer[] availableOutputBuffers;
    private InputBuffer dequeuedInputBuffer;
    private Exception exception;
    private boolean flushDecodedOutputBuffer;
    private final Object lock;
    private final LinkedList queuedInputBuffers;
    private final LinkedList queuedOutputBuffers;
    private boolean released;

    protected SimpleDecoder(InputBuffer[] arr_inputBuffer, OutputBuffer[] arr_outputBuffer) {
    }

    private boolean canDecodeBuffer() {
    }

    protected abstract InputBuffer createInputBuffer();

    protected abstract OutputBuffer createOutputBuffer();

    private boolean decode() throws InterruptedException {
    }

    protected abstract Exception decode(InputBuffer arg1, OutputBuffer arg2);

    public final InputBuffer dequeueInputBuffer() throws Exception {
    }

    @Override  // com.google.android.exoplayer.util.extensions.Decoder
    public Object dequeueInputBuffer() throws Exception {
    }

    public final OutputBuffer dequeueOutputBuffer() throws Exception {
        Object object0 = this.lock;
        synchronized(object0) {
            this.maybeThrowException();
            return this.queuedOutputBuffers.isEmpty() ? null : ((OutputBuffer)this.queuedOutputBuffers.removeFirst());
        }
    }

    @Override  // com.google.android.exoplayer.util.extensions.Decoder
    public Object dequeueOutputBuffer() throws Exception {
    }

    @Override  // com.google.android.exoplayer.util.extensions.Decoder
    public final void flush() {
    }

    private void maybeNotifyDecodeLoop() {
    }

    private void maybeThrowException() throws Exception {
    }

    public final void queueInputBuffer(InputBuffer inputBuffer0) throws Exception {
        Object object0 = this.lock;
        synchronized(object0) {
            this.maybeThrowException();
            Assertions.checkArgument(inputBuffer0 == this.dequeuedInputBuffer);
            this.queuedInputBuffers.addLast(inputBuffer0);
            this.maybeNotifyDecodeLoop();
            this.dequeuedInputBuffer = null;
            return;
        }
    }

    @Override  // com.google.android.exoplayer.util.extensions.Decoder
    public void queueInputBuffer(Object object0) throws Exception {
        this.queueInputBuffer(((InputBuffer)object0));
    }

    @Override  // com.google.android.exoplayer.util.extensions.Decoder
    public void release() {
    }

    protected void releaseOutputBuffer(OutputBuffer outputBuffer0) {
    }

    @Override
    public final void run() {
        try {
            do {
            label_0:
                boolean z = this.decode();
                break;
            }
            while(true);
        }
        catch(InterruptedException interruptedException0) {
            throw new IllegalStateException(interruptedException0);
        }
        if(z) {
            goto label_0;
        }
    }

    protected final void setInitialInputBufferSize(int v) {
    }
}

