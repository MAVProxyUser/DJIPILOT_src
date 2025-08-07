package djimrtc.natives.receiver;

public class MRTCPlayEvent {
    private int bitRate;
    private int bitRateTolerance;
    private int channels;
    private int codecID;
    private int dpiHeight;
    private int dpiWidth;
    private int frameRate;
    private int playType;
    private int sampleRate;
    private int streamID;

    public int getBitRate() {
        return this.bitRate;
    }

    public int getBitRateTolerance() {
    }

    public int getChannels() {
    }

    public int getCodecID() {
    }

    public int getDpiHeight() {
    }

    public int getDpiWidth() {
    }

    public int getFrameRate() {
    }

    public int getPlayType() {
    }

    public int getSampleRate() {
    }

    public int getStreamID() {
    }

    public void setBitRate(int v) {
    }

    public void setBitRateTolerance(int v) {
    }

    public void setChannels(int v) {
    }

    public void setCodecID(int v) {
    }

    public void setDpiHeight(int v) {
    }

    public void setDpiWidth(int v) {
        this.dpiWidth = v;
    }

    public void setFrameRate(int v) {
    }

    public void setPlayType(int v) {
    }

    public void setSampleRate(int v) {
        this.sampleRate = v;
    }

    public void setStreamID(int v) {
    }

    @Override
    public String toString() {
        return "MRTCPlayEvent{playType=" + this.playType + ", streamID=" + this.streamID + ", codecID=" + this.codecID + ", dpiWidth=" + this.dpiWidth + ", dpiHeight=" + this.dpiHeight + ", frameRate=" + this.frameRate + ", bitRateTolerance=" + this.bitRateTolerance + ", bitRate=" + this.bitRate + ", sampleRate=" + this.sampleRate + ", channels=" + this.channels + '}';
    }
}

