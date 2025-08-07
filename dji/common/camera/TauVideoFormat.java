package dji.common.camera;

public class TauVideoFormat {
    private int fps;
    private int ratio;

    public TauVideoFormat(int v, int v1) {
        this.ratio = 0;
        this.fps = 0;
        this.ratio = v;
        this.fps = v1;
    }

    public int getRatio() {
        return this.ratio;
    }

    public int getVideoFps() {
        return this.fps;
    }
}

