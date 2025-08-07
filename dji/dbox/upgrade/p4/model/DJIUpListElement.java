package dji.dbox.upgrade.p4.model;

public class DJIUpListElement {
    public static class ReleaseNote {
        public String en;
        public String ja;
        public String zh_cn;
        public String zh_tw;

        // String Decryptor: 1 succeeded, 0 failed
        public String get() {
        }
    }

    public DJIUpCfgModel cfgModel;
    public String flow;
    public boolean isAllow;
    public boolean isFromSDCard;
    public boolean isUpEnforce;
    public String product_version;
    public ReleaseNote release_note;
    public String sdTarPath;

    public boolean isDeprecated() {
    }

    @Override
    public String toString() {
    }
}

