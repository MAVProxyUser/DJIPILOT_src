package dji.midware.data.packages.P3;

public abstract class Pack {
    public byte[] buffer;
    public int cmdId;
    public int cmdSet;
    public int cmdType;
    public byte[] data;
    public int encryptType;
    public int isNeedAck;
    protected byte kIh;
    protected int kIi;
    public int kIj;
    protected int kIk;
    protected int length;
    public int receiverId;
    public int receiverType;
    public int senderId;
    public int senderType;
    public int seq;
    public int version;

    public int getLength() {
    }
}

