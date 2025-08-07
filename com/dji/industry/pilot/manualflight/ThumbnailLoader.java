package com.dji.industry.pilot.manualflight;

import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.PilotApplication;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.media.Album;
import com.dji.industry.pilot.domain.model.media.Media;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import com.dji.industry.pilot.injection.components.DaggerObjectComponent;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class ThumbnailLoader {
    CameraRepository cNe;
    AircraftRepository dJo;
    MediaRepository eTY;
    private List eVB;
    private boolean eVC;
    private boolean eVD;
    private CompositeDisposable mCompositeDisposable;
    private boolean mStarted;

    private boolean IIlllllllll(CameraIndex cameraIndex0) {
    }

    private ObservableSource Illlllllllllllllllllllllllll(Boolean boolean0) throws Exception {
    }

    private static Boolean Llllll(Throwable throwable0) throws Exception {
        LogUtil.e(("getMediaChangedCallback ERROR " + throwable0.getMessage()), new Object[0]);
        return Boolean.valueOf(false);
    }

    private static Boolean Lllllll(Throwable throwable0) throws Exception {
        LogUtil.e(("getMediaChangedCallback ERROR " + throwable0.getMessage()), new Object[0]);
        return Boolean.valueOf(false);
    }

    private void Llllllll(Throwable throwable0) throws Exception {
    }

    private void Lllllllll(Throwable throwable0) throws Exception {
    }

    private void Llllllllll(Throwable throwable0) throws Exception {
    }

    private static void Lllllllllll(Throwable throwable0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, List list0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, List list0, int v, Media media0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Album album0) throws Exception {
    }

    private void aY(Boolean boolean0) throws Exception {
    }

    private void aZ(Boolean boolean0) throws Exception {
    }

    private void atQ() {
        DaggerObjectComponent.aVx().Kkkk(((PilotApplication)Pandora.getContext().getApplicationContext()).getAppComponent()).aVC().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    private void bcm() {
    }

    public static void lambda$-ZSdOnUo5Z2MuSwQXpmybi-p35E(ThumbnailLoader thumbnailLoader0, Album album0) {
        thumbnailLoader0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(album0);
    }

    public static void lambda$F004PI11xjtjFfcOV08dwnBy0XE(ThumbnailLoader thumbnailLoader0, Throwable throwable0) {
    }

    public static void lambda$GcFCE-qvI8i_q1CWfOzv2Z8a3fA(ThumbnailLoader thumbnailLoader0, Boolean boolean0) {
    }

    public static void lambda$JOiM1ZfsZsjg409hIIq0-j6om5g(ThumbnailLoader thumbnailLoader0, Throwable throwable0) {
    }

    public static Boolean lambda$LiVJ1iCah_z-4kGhqXAurgXmX-A(Throwable throwable0) {
    }

    public static ObservableSource lambda$U1xKwmw7AyTAXT0sAOLgLN43svg(ThumbnailLoader thumbnailLoader0, Album album0) {
    }

    public static void lambda$UcE2tsCuL5-DK6j6NN7n4qIuZUQ(Throwable throwable0) {
    }

    public static void lambda$VvxRjKnhTYtH-GfW9zI4wf7xOvY(ThumbnailLoader thumbnailLoader0, CameraIndex cameraIndex0, List list0, int v, Media media0) {
    }

    public static void lambda$aI6nk12O14qk_Hrt-ehVAoQ6vX4(ThumbnailLoader thumbnailLoader0, Boolean boolean0) {
    }

    public static Boolean lambda$eTYKNXysnxhPexcR9t-GSVOBov4(Throwable throwable0) {
    }

    public static ObservableSource lambda$hvI1Xd89BIt885R0VLHaWsETyNA(ThumbnailLoader thumbnailLoader0, Boolean boolean0) {
    }

    public static void lambda$qMTgZfefvdOtCQd6THYRhSYGwYc(ThumbnailLoader thumbnailLoader0, Throwable throwable0) {
    }

    public static void lambda$yyMflx_BMHoMECcFAYFaCIw4tDg(ThumbnailLoader thumbnailLoader0, Album album0) {
    }

    public void start() {
    }

    public void stop() {
        synchronized(this) {
            if(!this.mStarted) {
                return;
            }
            goto label_4;
        }
        return;
        try {
        label_4:
            LogUtil.d("stop", new Object[0]);
            if(this.mCompositeDisposable != null) {
                this.mCompositeDisposable.dispose();
            }
            this.eVD = true;
            this.mStarted = false;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }
}

