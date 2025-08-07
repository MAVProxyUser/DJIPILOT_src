package dji.internal.logics.whitelist.licenses;

import dji.flysafe.v3.License;
import dji.flysafe.v3.LicenseModel;
import dji.midware.data.forbid.model.FlyfrbLicenseV3Info;
import dji.midware.data.model.P3.DataWhiteListRequestLicense;

public class WhiteListLicense {
    public static final class Builder {
        private String description;
        private boolean enabled;
        private int endTimeStamp;
        private int index;
        private boolean isValid;
        private int jBt;
        private LicenseType jBv;
        private int level;
        private byte[] liscenseAllBytes;
        private int startTimeStamp;

        public Builder GT(int v) {
        }

        public Builder GU(int v) {
        }

        public Builder GV(int v) {
        }

        public Builder GW(int v) {
        }

        public Builder GX(int v) {
        }

        public Builder O00000000(byte[] arr_b) {
            this.liscenseAllBytes = arr_b;
            return this;
        }

        static String Wwwwwwwwwwwwwwwwwwwwwwwwww(Builder whiteListLicense$Builder0) {
        }

        static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwww(Builder whiteListLicense$Builder0) {
            return whiteListLicense$Builder0.liscenseAllBytes;
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder whiteListLicense$Builder0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder whiteListLicense$Builder0) {
            return whiteListLicense$Builder0.enabled;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder whiteListLicense$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder whiteListLicense$Builder0) {
            return whiteListLicense$Builder0.index;
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder whiteListLicense$Builder0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder whiteListLicense$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseType licenseType0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder whiteListLicense$Builder0) {
        }

        public WhiteListLicense dbz() {
        }

        public Builder pW(boolean z) {
        }

        public Builder pX(boolean z) {
        }

        public Builder we(String s) {
        }
    }

    protected String description;
    protected boolean enabled;
    protected long endTimeStamp;
    protected int index;
    protected boolean isValid;
    protected int jBt;
    protected boolean jBu;
    protected LicenseType jBv;
    protected boolean jBw;
    private final long jBx;
    protected int level;
    protected byte[] liscenseAllBytes;
    protected int mHeightLimit;
    protected long startTimeStamp;

    public WhiteListLicense() {
    }

    public WhiteListLicense(License license0) {
    }

    private WhiteListLicense(Builder whiteListLicense$Builder0) {
        this.mHeightLimit = -1;
        this.jBw = false;
        this.jBx = 0xFFFFFFFFL;
        this.startTimeStamp = (long)Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(whiteListLicense$Builder0);
        this.endTimeStamp = (long)Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(whiteListLicense$Builder0);
        this.level = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(whiteListLicense$Builder0);
        this.index = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(whiteListLicense$Builder0);
        this.jBt = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(whiteListLicense$Builder0);
        this.enabled = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(whiteListLicense$Builder0);
        this.isValid = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(whiteListLicense$Builder0);
        this.liscenseAllBytes = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwwww(whiteListLicense$Builder0);
        this.description = Builder.Wwwwwwwwwwwwwwwwwwwwwwwwww(whiteListLicense$Builder0);
        this.jBv = whiteListLicense$Builder0.jBv;
    }

    WhiteListLicense(Builder whiteListLicense$Builder0, dji.internal.logics.whitelist.licenses.WhiteListLicense.1 whiteListLicense$10) {
    }

    public WhiteListLicense(FlyfrbLicenseV3Info flyfrbLicenseV3Info0) {
    }

    public WhiteListLicense(DataWhiteListRequestLicense dataWhiteListRequestLicense0, int v) {
    }

    public void GQ(int v) {
    }

    public void GR(int v) {
    }

    public void GS(int v) {
        this.jBt = v;
    }

    public void O000000000(byte[] arr_b) {
        this.liscenseAllBytes = arr_b;
    }

    public static WhiteListLicense Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(License license0) {
    }

    public static WhiteListLicense Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseModel licenseModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LicenseType licenseType0) {
    }

    public LicenseType dbx() {
        return this.jBv;
    }

    public byte[] dby() {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 != null && ((object0 instanceof WhiteListLicense))) {
            if(this == object0) {
                return true;
            }
            if(this.startTimeStamp != ((WhiteListLicense)object0).startTimeStamp) {
                return false;
            }
            if(this.endTimeStamp != ((WhiteListLicense)object0).endTimeStamp) {
                return false;
            }
            if(this.level != ((WhiteListLicense)object0).level) {
                return false;
            }
            if(this.index != ((WhiteListLicense)object0).index) {
                return false;
            }
            if(this.jBt != ((WhiteListLicense)object0).jBt) {
                return false;
            }
            if(this.enabled != ((WhiteListLicense)object0).enabled) {
                return false;
            }
            if(this.isValid != ((WhiteListLicense)object0).isValid) {
                return false;
            }
            if(this.description != null && ((WhiteListLicense)object0).description != null) {
                return false;
            }
            if(this.jBv != null && ((WhiteListLicense)object0).jBv != null) {
                return false;
            }
            byte[] arr_b = this.liscenseAllBytes;
            if(arr_b != null) {
                byte[] arr_b1 = ((WhiteListLicense)object0).liscenseAllBytes;
                if(arr_b1 == null) {
                    return this.liscenseAllBytes != null && ((WhiteListLicense)object0).liscenseAllBytes != null;
                }
                if(arr_b.length != arr_b1.length) {
                    return false;
                }
                for(int v = 0; true; ++v) {
                    byte[] arr_b2 = this.liscenseAllBytes;
                    if(v >= arr_b2.length) {
                        return true;
                    }
                    if(arr_b2[v] != ((WhiteListLicense)object0).liscenseAllBytes[v]) {
                        return false;
                    }
                }
                return true;
            }
            return this.liscenseAllBytes != null && ((WhiteListLicense)object0).liscenseAllBytes != null;
        }
        return false;
    }

    public String getDescription() {
    }

    public long getEndTime() {
    }

    public int getHeightLimit() {
    }

    public int getIndex() {
    }

    public int getLevel() {
    }

    public int getLicenseId() {
    }

    public long getStartTime() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isEnabled() {
    }

    public boolean isValid() {
        return this.isValid;
    }

    public void setDescription(String s) {
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setIndex(int v) {
    }

    public void setLevel(int v) {
        this.level = v;
    }

    public void setValid(boolean z) {
    }

    class dji.internal.logics.whitelist.licenses.WhiteListLicense.1 {
    }

}

