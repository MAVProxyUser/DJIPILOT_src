package dji.midware.liveview;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class VideoChannelStream {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Action extends Enum {
        public static final enum Action CLOSE;
        public static final enum Action OPEN;
        private static final Action[] kMg;
        private int mValue;

        static {
        }

        private Action(String s, int v, int v1) {
        }

        public int value() {
            return this.mValue;
        }

        public static Action valueOf(String s) {
            return (Action)Enum.valueOf(Action.class, s);
        }

        public static Action[] values() {
            return (Action[])Action.kMg.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SourceMode extends Enum {
        public static final enum SourceMode MULTI;
        public static final enum SourceMode SINGLE;
        public static final enum SourceMode UNKNOWN;
        private static final SourceMode[] kMh;
        private int mValue;

        static {
        }

        private SourceMode(String s, int v, int v1) {
        }

        public int value() {
            return this.mValue;
        }

        public static SourceMode valueOf(String s) {
        }

        public static SourceMode[] values() {
            return (SourceMode[])SourceMode.kMh.clone();
        }
    }

    private SourceMode kMa;
    private Action kMb;
    private ChannelOptions kMc;
    private MediaOptions kMd;
    private List kMe;

    public VideoChannelStream(Action videoChannelStream$Action0, SourceMode videoChannelStream$SourceMode0) {
    }

    public VideoChannelStream(SourceMode videoChannelStream$SourceMode0) {
        this.kMa = videoChannelStream$SourceMode0;
        this.kMe = new ArrayList();
        this.kMd = new MediaOptions();
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoSource cameraVideoSource0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoSource cameraVideoSource0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChannelOptions channelOptions0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SourceMode videoChannelStream$SourceMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaOptions mediaOptions0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action videoChannelStream$Action0) {
    }

    public List biV() {
    }

    private int dsX() {
        return this.kMe == null ? 0 : this.kMe.size();
    }

    public byte[] dta() {
    }

    public int dzA() {
    }

    private int dzB() {
        return this.kMa == SourceMode.SINGLE ? 21 : 39;
    }

    private void dzC() {

        class dji.midware.liveview.VideoChannelStream.1 implements Comparator {
            final VideoChannelStream kMf;

            dji.midware.liveview.VideoChannelStream.1(VideoChannelStream videoChannelStream0) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoSource cameraVideoSource0, CameraVideoSource cameraVideoSource1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        }

    }

    public ChannelOptions dzw() {
    }

    public MediaOptions dzx() {
    }

    public SourceMode dzy() {
    }

    public Action dzz() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public void fZ(List list0) {
        this.kMe.clear();
        if(list0 != null) {
            this.kMe.addAll(list0);
            this.dzC();
        }
    }

    @Override
    public int hashCode() {
    }
}

