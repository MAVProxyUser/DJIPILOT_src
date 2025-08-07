package dji.midware.media.mp4;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MP4BoxType extends Enum {
    public static final enum MP4BoxType OTHER;
    public static final enum MP4BoxType avc1;
    public static final enum MP4BoxType avcC;
    public static final enum MP4BoxType ctts;
    public static final enum MP4BoxType dinf;
    public static final enum MP4BoxType edts;
    public static final enum MP4BoxType ftyp;
    public static final enum MP4BoxType hdlr;
    private static final MP4BoxType[] kVt;
    public static final enum MP4BoxType mdat;
    public static final enum MP4BoxType mdhd;
    public static final enum MP4BoxType mdia;
    public static final enum MP4BoxType minf;
    public static final enum MP4BoxType moov;
    public static final enum MP4BoxType mvhd;
    public static final enum MP4BoxType stbl;
    public static final enum MP4BoxType stco;
    public static final enum MP4BoxType stsc;
    public static final enum MP4BoxType stsd;
    public static final enum MP4BoxType stss;
    public static final enum MP4BoxType stsz;
    public static final enum MP4BoxType stts;
    public static final enum MP4BoxType tkhd;
    public static final enum MP4BoxType trak;
    public static final enum MP4BoxType udta;
    private String value;
    public static final enum MP4BoxType vmhd;
    public static final enum MP4BoxType wide;

    static {
    }

    private MP4BoxType(String s, int v, String s1) {
        super(s, v);
        this.value = "";
        this.value = s1;
    }

    public boolean _equals(String s) {
        return this.value.equals(s);
    }

    public static MP4BoxType find(String s) {
    }

    public String value() {
    }

    public static MP4BoxType valueOf(String s) {
    }

    public static MP4BoxType[] values() {
        return (MP4BoxType[])MP4BoxType.kVt.clone();
    }
}

