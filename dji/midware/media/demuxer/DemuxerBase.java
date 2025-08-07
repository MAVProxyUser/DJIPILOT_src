package dji.midware.media.demuxer;

import android.media.MediaFormat;

public abstract class DemuxerBase {
    protected int kTo;
    protected int kTp;

    public int dBr() {
    }

    public int dBs() {
        if(this.kTp < 0) {
            for(int v = 0; v < this.getTrackCount(); ++v) {
                String s = this.getTrackFormat(v).getString("mime");
                if(s != null) {
                    String s1 = s.split("/")[0];
                    if(s1 != null && (s1.equalsIgnoreCase("video"))) {
                        this.kTp = v;
                        return this.kTp;
                    }
                }
            }
        }
        return this.kTp;
    }

    public abstract int getTrackCount();

    public abstract MediaFormat getTrackFormat(int arg1);

    public int yR(String s) {
        for(int v = 0; v < this.getTrackCount(); ++v) {
            String s1 = this.getTrackFormat(v).getString("mime");
            if(s1 != null && (s1.equals(s))) {
                return v;
            }
        }
        return -1;
    }
}

