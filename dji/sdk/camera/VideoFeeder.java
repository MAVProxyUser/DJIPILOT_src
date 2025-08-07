package dji.sdk.camera;

import dji.common.airlink.PhysicalSource;
import dji.common.airlink.VideoFeedPriority;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import java.util.Set;

public abstract class VideoFeeder {
    static class HOLDER {
        private static final VideoFeeder videoFeeder;

        static {
        }

        static VideoFeeder access$000() {
        }
    }

    public interface PhysicalSourceListener {
        void onChange(VideoFeed arg1, PhysicalSource arg2);
    }

    public interface VideoActiveStatusListener {
        void onUpdate(boolean arg1);
    }

    public interface VideoDataListener {
        void onReceive(byte[] arg1, int arg2);
    }

    public interface VideoFeed {
        boolean addVideoActiveStatusListener(VideoActiveStatusListener arg1);

        boolean addVideoDataListener(VideoDataListener arg1);

        boolean addVideoDataListener(VideoDataListener arg1, boolean arg2);

        void destroy();

        Set getListeners();

        void getPriority(CompletionCallbackWith arg1);

        PhysicalSource getVideoSource();

        boolean removeVideoActiveStatusListener(VideoActiveStatusListener arg1);

        boolean removeVideoDataListener(VideoDataListener arg1);

        void setPriority(VideoFeedPriority arg1, CompletionCallback arg2);
    }

    public VideoFeed primaryVideoFeed;
    public VideoFeed secondaryVideoFeed;

    public abstract void addPhysicalSourceListener(PhysicalSourceListener arg1);

    public abstract void destroy();

    public static VideoFeeder getInstance() {
    }

    public VideoFeed getPrimaryVideoFeed() {
    }

    public VideoFeed getSecondaryVideoFeed() {
        return this.secondaryVideoFeed;
    }

    public abstract float getTranscodingDataRate();

    public abstract boolean isFetchKeyFrameNeeded();

    public abstract boolean isLensDistortionCalibrationNeeded();

    public abstract VideoFeed provideTranscodedVideoFeed();

    public abstract void removePhysicalSourceListener(PhysicalSourceListener arg1);

    public abstract void setTranscodingDataRate(float arg1);
}

