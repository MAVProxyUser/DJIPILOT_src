package com.dji.industry.pilot.manualflight;

import android.widget.FrameLayout.LayoutParams;
import com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract.View;
import com.dji.industry.pilot.flightbase.livevideo.LiveVideoStream;
import com.dji.industry.pilot.view.SwappableLayout.SwapListener;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class ManualVideoPanelManager {
    public interface ShowVideoCallback {
        void onComplete();
    }

    public static class VideoPanelState {
        View eUW;
        VideoType eUX;
        int eUY;
        LiveVideoStream eUZ;

        public VideoPanelState(int v, View baseLiveVideoContract$View0, VideoType manualVideoPanelManager$VideoType0) {
            this.eUY = v;
            this.eUX = manualVideoPanelManager$VideoType0;
            this.eUW = baseLiveVideoContract$View0;
        }

        public void Wwwwwwwww(BaseFpvActivity baseFpvActivity0) {
        }

        public void dv(boolean z) {
        }

        @Override
        public boolean equals(Object object0) {
            if(object0 == this) {
                return true;
            }
            return !(object0 instanceof VideoPanelState) ? false : ((VideoPanelState)object0).eUY == this.eUY;
        }

        @Override
        public int hashCode() {
        }

        public void hide() {
            View baseLiveVideoContract$View0 = this.eUW;
            if(baseLiveVideoContract$View0 != null) {
                baseLiveVideoContract$View0.setVisible(false);
                this.eUW.setLiveVideoStream(null);
            }
        }

        public boolean isVisible() {
        }

        public void setLiveVideoStream(LiveVideoStream liveVideoStream0) {
        }

        public void setVisible(boolean z) {
            View baseLiveVideoContract$View0 = this.eUW;
            if(baseLiveVideoContract$View0 != null) {
                baseLiveVideoContract$View0.setVisible(z);
            }
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoType extends Enum {
        public static final enum VideoType CAMERA;
        public static final enum VideoType FPV;
        private static final VideoType[] eVa;

        static {
            VideoType.FPV = new VideoType("FPV", 0);
            VideoType.CAMERA = new VideoType("CAMERA", 1);
            VideoType.eVa = new VideoType[]{VideoType.FPV, VideoType.CAMERA};
        }

        private VideoType(String s, int v) {
        }

        public static VideoType valueOf(String s) {
        }

        public static VideoType[] values() {
        }
    }

    private static final String TAG;
    private BaseFpvActivity eUQ;
    private VideoPanelState eUR;
    private VideoPanelState eUS;
    private List eUT;
    private ShowVideoCallback eUU;

    public ManualVideoPanelManager(BaseFpvActivity baseFpvActivity0) {

        class com.dji.industry.pilot.manualflight.ManualVideoPanelManager.1 implements SwapListener {
            final ManualVideoPanelManager eUV;

            com.dji.industry.pilot.manualflight.ManualVideoPanelManager.1(ManualVideoPanelManager manualVideoPanelManager0) {
            }

            @Override  // com.dji.industry.pilot.view.SwappableLayout$SwapListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
            }

            @Override  // com.dji.industry.pilot.view.SwappableLayout$SwapListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
            }
        }

    }

    private void Kkkkkkk(android.view.View view0, int v) {
        if(view0 != null) {
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
            frameLayout$LayoutParams0.gravity = v;
            view0.setLayoutParams(frameLayout$LayoutParams0);
        }
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1) {
    }

    public VideoType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream liveVideoStream0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPanelState manualVideoPanelManager$VideoPanelState0) {
    }

    static ShowVideoCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualVideoPanelManager manualVideoPanelManager0) {
    }

    static ShowVideoCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualVideoPanelManager manualVideoPanelManager0, ShowVideoCallback manualVideoPanelManager$ShowVideoCallback0) {
        manualVideoPanelManager0.eUU = manualVideoPanelManager$ShowVideoCallback0;
        return manualVideoPanelManager$ShowVideoCallback0;
    }

    private VideoPanelState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream liveVideoStream0, VideoPanelState manualVideoPanelManager$VideoPanelState0) {
    }

    private VideoPanelState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoType manualVideoPanelManager$VideoType0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShowVideoCallback manualVideoPanelManager$ShowVideoCallback0) {
        manualVideoPanelManager$ShowVideoCallback0.onComplete();
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoPanelState manualVideoPanelManager$VideoPanelState0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, View baseLiveVideoContract$View0, VideoType manualVideoPanelManager$VideoType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoStream liveVideoStream0, LiveVideoStream liveVideoStream1, ShowVideoCallback manualVideoPanelManager$ShowVideoCallback0) {
        if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveVideoStream0, liveVideoStream1)) {
            if(this.eUQ.aYa()) {
                this.bbS();
            }
            else {
                this.bbR();
            }
            this.eUU = manualVideoPanelManager$ShowVideoCallback0;
            return;
        }
        if(liveVideoStream0 == null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eUR);
            this.eUR = null;
        }
        if(liveVideoStream1 == null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eUS);
            this.eUS = null;
        }
        this.eUR = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveVideoStream0, this.eUR);
        VideoPanelState manualVideoPanelManager$VideoPanelState0 = this.eUR;
        if(manualVideoPanelManager$VideoPanelState0 != null) {
            manualVideoPanelManager$VideoPanelState0.setVisible(true);
        }
        this.eUS = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveVideoStream1, this.eUS);
        VideoPanelState manualVideoPanelManager$VideoPanelState1 = this.eUS;
        if(manualVideoPanelManager$VideoPanelState1 != null) {
            manualVideoPanelManager$VideoPanelState1.setVisible(true);
        }
        if(this.eUQ.aYa()) {
            if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eUR)) {
                this.eUQ.eQB.Illlllllllllllllllllllllllll(((android.view.View)this.eUR.eUW), 0x800053);
            }
            if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eUS)) {
                this.eUQ.eQB.Illlllllllllllllllllllllllll(((android.view.View)this.eUS.eUW), 0x800055);
            }
        }
        else {
            if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eUR)) {
                this.eUQ.eQB.setMaximalDisplayPanel(((android.view.View)this.eUR.eUW));
            }
            if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eUS)) {
                this.eUQ.eQB.Illlllllllllllllllllllllllll(((android.view.View)this.eUS.eUW), 0x800055);
            }
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveVideoStream0, liveVideoStream1);
        if(manualVideoPanelManager$ShowVideoCallback0 != null) {
            AndroidSchedulers.eiu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.ManualVideoPanelManager.JIBILqRFFMHSOA5HaYjogEH9TeQ(manualVideoPanelManager$ShowVideoCallback0), 1000L, TimeUnit.MILLISECONDS);
        }
    }

    private boolean aN(android.view.View view0) {
    }

    private boolean aO(android.view.View view0) {
    }

    public void bbR() {
    }

    public void bbS() {
    }

    public void bbT() {
    }

    public VideoPanelState bbU() {
    }

    public VideoPanelState bbV() {
    }

    public boolean bbW() {
        return this.eUS != null && (this.eUS.isVisible()) && this.eUS.eUZ != null && this.eUS.eUZ.getCameraIndex() != null && (this.eUS.eUZ.getCameraIndex().isCamera());
    }

    public static void lambda$JIBILqRFFMHSOA5HaYjogEH9TeQ(ShowVideoCallback manualVideoPanelManager$ShowVideoCallback0) {
    }

    public void qA(int v) {
    }

    public void register() {
    }

    public void switchViewStateMaximal(android.view.View view0) {
    }

    public void unregister() {
    }
}

