package dji.midware.liveview;

public class VideoSubscriber {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Role extends Enum {
        public static final enum Role MASTER_RC;
        public static final enum Role OSDK;
        public static final enum Role OTHER;
        public static final enum Role SLAVE_RC;
        private static final Role[] kMo;
        private int mValue;

        static {
        }

        private Role(String s, int v, int v1) {
        }

        public static Role find(int v) {
        }

        public int value() {
        }

        public static Role valueOf(String s) {
        }

        public static Role[] values() {
            return (Role[])Role.kMo.clone();
        }
    }

    private BlendingOptions kLi;
    private ChannelOptions kMc;
    private Role kMn;

    public VideoSubscriber(Role videoSubscriber$Role0, ChannelOptions channelOptions0, BlendingOptions blendingOptions0) {
    }

    public static VideoSubscriber Kkkkkkkkkkkkkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    public Role dan() {
    }

    public BlendingOptions dyU() {
    }

    public ChannelOptions dzw() {
        return this.kMc;
    }

    public int getDataLen() {
        return this.kLi == null ? 5 : 6;
    }

    @Override
    public String toString() {
        return "Role: " + this.dan() + " ChannelId: " + this.kMc.dxX() + " Bandwidth: " + this.kMc.getBandwidth();
    }
}

