package com.google.firebase.installations;

import java.util.UUID;

public class RandomFidGenerator {
    private static final byte FID_4BIT_PREFIX;
    private static final int FID_LENGTH;
    private static final byte REMOVE_PREFIX_MASK;

    static {
        RandomFidGenerator.FID_4BIT_PREFIX = 0x70;
        RandomFidGenerator.REMOVE_PREFIX_MASK = 15;
    }

    public String createRandomFid() {
    }

    private static String encodeFidBase64UrlSafe(byte[] arr_b) {
    }

    private static byte[] getBytesFromUUID(UUID uUID0, byte[] arr_b) {
    }
}

