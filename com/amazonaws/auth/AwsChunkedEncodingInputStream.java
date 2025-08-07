package com.amazonaws.auth;

import com.amazonaws.internal.SdkInputStream;
import com.amazonaws.logging.Log;
import java.io.IOException;
import java.io.InputStream;

public final class AwsChunkedEncodingInputStream extends SdkInputStream {
    private static final int BIT_MASK;
    private static final String CHUNK_SIGNATURE_HEADER;
    private static final String CHUNK_STRING_TO_SIGN_PREFIX;
    private static final String CLRF;
    private static final int DEFAULT_BUFFER_SIZE;
    private static final int DEFAULT_CHUNK_SIZE;
    protected static final String DEFAULT_ENCODING;
    private static final byte[] FINAL_CHUNK;
    private static final int SIGNATURE_LENGTH;
    private final AWS4Signer aws4Signer;
    private ChunkContentIterator currentChunkIterator;
    private final String dateTime;
    private DecodedStreamBuffer decodedStreamBuffer;
    private final String headerSignature;
    private InputStream is;
    private boolean isAtStart;
    private boolean isTerminating;
    private final byte[] kSigning;
    private final String keyPath;
    private static final Log log;
    private final int maxBufferSize;
    private String priorChunkSignature;

    static {
    }

    public AwsChunkedEncodingInputStream(InputStream inputStream0, int v, byte[] arr_b, String s, String s1, String s2, AWS4Signer aWS4Signer0) {
    }

    public AwsChunkedEncodingInputStream(InputStream inputStream0, byte[] arr_b, String s, String s1, String s2, AWS4Signer aWS4Signer0) {
    }

    private static long calculateSignedChunkLength(long v) {
        return ((long)(Long.toHexString(v).length() + 83)) + v + 2L;
    }

    public static long calculateStreamContentLength(long v) {
    }

    private byte[] createSignedChunk(byte[] arr_b) {
    }

    @Override  // com.amazonaws.internal.SdkInputStream
    public InputStream getWrappedInputStream() {
    }

    @Override
    public void mark(int v) {
        synchronized(this) {
            this.abortIfNeeded();
            if(!this.isAtStart) {
                throw new UnsupportedOperationException("Chunk-encoded stream only supports mark() at the start of the stream.");
            }
            if(this.is.markSupported()) {
                if(AwsChunkedEncodingInputStream.log.isDebugEnabled()) {
                    AwsChunkedEncodingInputStream.log.debug("AwsChunkedEncodingInputStream marked at the start of the stream (will directly mark the wrapped stream since it\'s mark-supported).");
                }
                this.is.mark(0x7FFFFFFF);
            }
            else {
                if(AwsChunkedEncodingInputStream.log.isDebugEnabled()) {
                    AwsChunkedEncodingInputStream.log.debug("AwsChunkedEncodingInputStream marked at the start of the stream (initializing the buffer since the wrapped stream is not mark-supported).");
                }
                this.decodedStreamBuffer = new DecodedStreamBuffer(this.maxBufferSize);
            }
        }
    }

    @Override
    public boolean markSupported() {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    @Override
    public void reset() throws IOException {
    }

    private boolean setUpNextChunk() throws IOException {
        byte[] arr_b1;
        byte[] arr_b = new byte[0x20000];
        int v = 0;
        while(v < 0x20000) {
            if(this.decodedStreamBuffer != null && (this.decodedStreamBuffer.hasNext())) {
                arr_b[v] = this.decodedStreamBuffer.next();
                ++v;
                continue;
            }
            int v1 = this.is.read(arr_b, v, 0x20000 - v);
            if(v1 == -1) {
                break;
            }
            DecodedStreamBuffer decodedStreamBuffer0 = this.decodedStreamBuffer;
            if(decodedStreamBuffer0 != null) {
                decodedStreamBuffer0.buffer(arr_b, v, v1);
            }
            v += v1;
        }
        if(v == 0) {
            this.currentChunkIterator = new ChunkContentIterator(this.createSignedChunk(AwsChunkedEncodingInputStream.FINAL_CHUNK));
            return true;
        }
        if(v < 0x20000) {
            arr_b1 = new byte[v];
            System.arraycopy(arr_b, 0, arr_b1, 0, v);
        }
        else {
            arr_b1 = arr_b;
        }
        this.currentChunkIterator = new ChunkContentIterator(this.createSignedChunk(arr_b1));
        return false;
    }

    @Override
    public long skip(long v) throws IOException {
        if(v <= 0L) {
            return 0L;
        }
        int v1 = (int)Math.min(0x40000L, v);
        byte[] arr_b = new byte[v1];
        long v2;
        for(v2 = v; v2 > 0L; v2 -= (long)v3) {
            int v3 = this.read(arr_b, 0, v1);
            if(v3 < 0) {
                break;
            }
        }
        return v - v2;
    }
}

