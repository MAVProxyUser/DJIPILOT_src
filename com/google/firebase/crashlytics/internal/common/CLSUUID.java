package com.google.firebase.crashlytics.internal.common;

import java.util.concurrent.atomic.AtomicLong;

class CLSUUID {
    private static String _clsId;
    private static final AtomicLong _sequenceNumber;

    static {
    }

    CLSUUID(IdManager idManager0) {
    }

    private static byte[] convertLongToFourByteBuffer(long v) {
    }

    private static byte[] convertLongToTwoByteBuffer(long v) {
    }

    private void populatePID(byte[] arr_b) {
    }

    private void populateSequenceNumber(byte[] arr_b) {
    }

    private void populateTime(byte[] arr_b) {
    }

    @Override
    public String toString() {
    }
}

