package com.google.zxing;

public final class ChecksumException extends ReaderException {
    private static final ChecksumException INSTANCE;

    static {
        ChecksumException checksumException0 = new ChecksumException();
        ChecksumException.INSTANCE = checksumException0;
        checksumException0.setStackTrace(ChecksumException.NO_TRACE);
    }

    private ChecksumException() {
    }

    private ChecksumException(Throwable throwable0) {
    }

    public static ChecksumException getChecksumInstance() {
    }

    public static ChecksumException getChecksumInstance(Throwable throwable0) {
        return ChecksumException.isStackTrace ? new ChecksumException(throwable0) : ChecksumException.INSTANCE;
    }
}

