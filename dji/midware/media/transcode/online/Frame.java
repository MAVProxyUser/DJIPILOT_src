package dji.midware.media.transcode.online;

import dji.midware.media.datacontainer.DynamicByteBuffer;

public class Frame {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FrameType extends Enum {
        public static final enum FrameType H264;
        public static final enum FrameType YUV;
        private static final FrameType[] lfE;

        static {
        }

        private FrameType(String s, int v) {
        }

        public static FrameType valueOf(String s) {
        }

        public static FrameType[] values() {
        }
    }

    int height;
    private boolean kOs;
    private long kOt;
    private final DynamicByteBuffer lfB;
    public final FrameType lfC;
    int width;

    public Frame(FrameType frame$FrameType0, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1, int v, int v1) {
        int v2 = v * v1;
        int v3 = 0;
        int v4 = 0;
        int v5 = 0;
        while(v3 < v1) {
            int v6 = v2;
            int v7 = v4;
            int v8 = 0;
            while(v8 < v) {
                int v9 = arr_b1[(v5 << 2) + 2];
                int v10 = arr_b1[(v5 << 2) + 1];
                int v11 = arr_b1[v5 << 2];
                int v12 = v9 * 76 + v10 * 150 + v11 * 29 + 0x80 >> 8;
                int v13 = (v9 * -43 - v10 * 84 + v11 * 0x7F + 0x80 >> 8) + 0x80;
                int v14 = (v9 * 0x7F - v10 * 106 - v11 * 21 + 0x80 >> 8) + 0x80;
                if(v12 < 0) {
                    v12 = 0;
                }
                else if(v12 > 0xFF) {
                    v12 = 0xFF;
                }
                arr_b[v7] = (byte)v12;
                if(v3 % 2 == 0 && v5 % 2 == 0) {
                    int v15 = v6 + 1;
                    if(v14 < 0) {
                        v14 = 0;
                    }
                    else if(v14 > 0xFF) {
                        v14 = 0xFF;
                    }
                    arr_b[v6] = (byte)v14;
                    v6 = v15 + 1;
                    if(v13 < 0) {
                        v13 = 0;
                    }
                    else if(v13 > 0xFF) {
                        v13 = 0xFF;
                    }
                    arr_b[v15] = (byte)v13;
                }
                ++v5;
                ++v8;
                ++v7;
            }
            ++v3;
            v4 = v7;
            v2 = v6;
        }
    }

    public void aq(long v) {
    }

    public DynamicByteBuffer dFr() {
    }

    public boolean dFs() {
    }

    public void db(int v, int v1) {
    }

    @Override
    public boolean equals(Object object0) {
        return !(object0 instanceof Frame) ? false : this.kOt == ((Frame)object0).kOt && this.lfC == ((Frame)object0).lfC;
    }

    public int getHeight() {
        return this.height;
    }

    public long getIndex() {
    }

    public int getSize() {
        return this.lfB.size();
    }

    public int getWidth() {
    }

    public void uX(boolean z) {
    }

    class dji.midware.media.transcode.online.Frame.1 {
        static final int[] lfD;

        static {
        }
    }

}

