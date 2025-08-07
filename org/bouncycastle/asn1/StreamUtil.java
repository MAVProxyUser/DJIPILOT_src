package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

class StreamUtil {
    private static final long MAX_MEMORY;

    static {
    }

    static int calculateBodyLength(int v) {
    }

    static int calculateTagLength(int v) throws IOException {
    }

    static int findLimit(InputStream inputStream0) {
        if((inputStream0 instanceof LimitedInputStream)) {
            return ((LimitedInputStream)inputStream0).getRemaining();
        }
        if((inputStream0 instanceof ASN1InputStream)) {
            return ((ASN1InputStream)inputStream0).getLimit();
        }
        if((inputStream0 instanceof ByteArrayInputStream)) {
            return ((ByteArrayInputStream)inputStream0).available();
        }
        if((inputStream0 instanceof FileInputStream)) {
            try {
                FileChannel fileChannel0 = ((FileInputStream)inputStream0).getChannel();
                long v = fileChannel0 == null ? 0x7FFFFFFFL : fileChannel0.size();
                if(v < 0x7FFFFFFFL) {
                    return (int)v;
                }
            }
            catch(IOException unused_ex) {
                return StreamUtil.MAX_MEMORY <= 0x7FFFFFFFL ? ((int)StreamUtil.MAX_MEMORY) : 0x7FFFFFFF;
            }
        }
        return StreamUtil.MAX_MEMORY <= 0x7FFFFFFFL ? ((int)StreamUtil.MAX_MEMORY) : 0x7FFFFFFF;
    }
}

