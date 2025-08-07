package com.amazonaws.util;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

class NamespaceRemovingInputStream extends SdkFilterInputStream {
    static final class StringPrefixSlicer {
        private String s;

        public StringPrefixSlicer(String s) {
        }

        public String getString() {
        }

        public boolean removePrefix(String s) {
            if(!this.s.startsWith(s)) {
                return false;
            }
            this.s = this.s.substring(s.length());
            return true;
        }

        public boolean removePrefixEndingWith(String s) {
        }

        public boolean removeRepeatingPrefix(String s) {
        }
    }

    private static final int BUFFER_SIZE;
    private boolean hasRemovedNamespace;
    private final byte[] lookAheadData;

    public NamespaceRemovingInputStream(InputStream inputStream0) {
    }

    private int matchXmlNamespaceAttribute(String s) {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b) throws IOException {
    }

    @Override  // com.amazonaws.internal.SdkFilterInputStream
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }
}

