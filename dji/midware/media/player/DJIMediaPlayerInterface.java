package dji.midware.media.player;

public interface DJIMediaPlayerInterface {
    public interface OnCompletionListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayerInterface arg1);
    }

    public interface OnSeekCompleteListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMediaPlayerInterface arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class STATE extends Enum {
        public static final enum STATE PAUSE;
        public static final enum STATE PLAY;
        public static final enum STATE READY;
        public static final enum STATE STOP;
        private static final STATE[] lbM;

        static {
        }

        private STATE(String s, int v) {
        }

        public static STATE valueOf(String s) {
        }

        public static STATE[] values() {
        }
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCompletionListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSeekCompleteListener arg1);

    void fi(Object arg1);

    int getCurrentPosition();

    int getDuration();

    boolean isPaused();

    boolean isPlaying();

    void pause();

    void prepare();

    void release();

    void reset();

    void seekTo(long arg1);

    void setAudioStreamType(int arg1);

    void setDataSource(String arg1);

    void start();

    void stop();
}

