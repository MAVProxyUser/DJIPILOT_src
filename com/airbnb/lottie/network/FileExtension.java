package com.airbnb.lottie.network;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FileExtension extends Enum {
    public static final enum FileExtension JSON;
    public static final enum FileExtension ZIP;
    private static final FileExtension[] bjn;
    public final String extension;

    static {
    }

    private FileExtension(String s, int v, String s1) {
    }

    public static FileExtension forFile(String s) {
    }

    public String tempExtension() {
    }

    @Override
    public String toString() {
    }

    public static FileExtension valueOf(String s) {
    }

    public static FileExtension[] values() {
    }
}

