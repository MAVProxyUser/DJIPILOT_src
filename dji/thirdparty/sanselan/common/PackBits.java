package dji.thirdparty.sanselan.common;

import dji.thirdparty.sanselan.ImageReadException;
import java.io.IOException;

public class PackBits {
    public byte[] compress(byte[] arr_b) throws IOException {
    }

    public byte[] decompress(byte[] arr_b, int v) throws ImageReadException, IOException {
    }

    private int findNextDuplicate(byte[] arr_b, int v) {
    }

    private int findRunLength(byte[] arr_b, int v) {
        int v1 = arr_b[v];
        int v2;
        for(v2 = v + 1; v2 < arr_b.length && arr_b[v2] == v1; ++v2) {
        }
        return v2 - v;
    }
}

