package dji.midware.liveview;

public class DJIVideoServiceManager {
    static class Holder {
        private static DJIVideoServiceManager kLq;

        static {
            Holder.kLq = new DJIVideoServiceManager(null);
        }

        static DJIVideoServiceManager dzd() {
        }
    }

    private DJIVideoChannelService kLo;
    private DJIVideoMediaService kLp;

    private DJIVideoServiceManager() {
    }

    DJIVideoServiceManager(dji.midware.liveview.DJIVideoServiceManager.1 dJIVideoServiceManager$10) {
    }

    public DJIVideoChannelService dzb() {
    }

    public DJIVideoMediaService dzc() {
        return this.kLp;
    }

    public void eY(Object object0) {
        if((object0 instanceof DJIVideoChannelService)) {
            this.kLo = (DJIVideoChannelService)object0;
        }
        if((object0 instanceof DJIVideoMediaService)) {
            this.kLp = (DJIVideoMediaService)object0;
        }
    }

    public void eZ(Object object0) {
        if(((object0 instanceof DJIVideoMediaService)) && object0 == this.kLp) {
            this.kLp = null;
        }
        if(((object0 instanceof DJIVideoChannelService)) && object0 == this.kLo) {
            this.kLo = null;
        }
    }

    public static DJIVideoServiceManager getInstance() {
    }

    class dji.midware.liveview.DJIVideoServiceManager.1 {
    }

}

