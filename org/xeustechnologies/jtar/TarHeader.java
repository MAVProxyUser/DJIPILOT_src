package org.xeustechnologies.jtar;

public class TarHeader {
    public static final int CHKSUMLEN;
    public static final int DEVLEN;
    public static final int GIDLEN;
    public static final int GNAMELEN;
    public static final String GNU_TMAGIC;
    public static final byte LF_BLK;
    public static final byte LF_CHR;
    public static final byte LF_CONTIG;
    public static final byte LF_DIR;
    public static final byte LF_FIFO;
    public static final byte LF_LINK;
    public static final byte LF_NORMAL;
    public static final byte LF_OLDNORM;
    public static final byte LF_SYMLINK;
    public static final int MAGICLEN;
    public static final int MODELEN;
    public static final int MODTIMELEN;
    public static final int NAMELEN;
    public static final int SIZELEN;
    public static final String TMAGIC;
    public static final int UIDLEN;
    public static final int UNAMELEN;
    public int checkSum;
    public int devMajor;
    public int devMinor;
    public int groupId;
    public StringBuffer groupName;
    public byte linkFlag;
    public StringBuffer linkName;
    public StringBuffer magic;
    public long modTime;
    public int mode;
    public StringBuffer name;
    public long size;
    public int userId;
    public StringBuffer userName;

    public TarHeader() {
        this.magic = new StringBuffer("ustar");
        this.name = new StringBuffer();
        this.linkName = new StringBuffer();
        this.userId = 0;
        this.groupId = 0;
        this.userName = new StringBuffer("root");
        this.groupName = new StringBuffer("");
    }

    public static int getNameBytes(StringBuffer stringBuffer0, byte[] arr_b, int v, int v1) {
    }

    public static StringBuffer parseName(byte[] arr_b, int v, int v1) {
        StringBuffer stringBuffer0 = new StringBuffer(v1);
        while(v < v1 + v && arr_b[v] != 0) {
            stringBuffer0.append(((char)arr_b[v]));
            ++v;
        }
        return stringBuffer0;
    }
}

