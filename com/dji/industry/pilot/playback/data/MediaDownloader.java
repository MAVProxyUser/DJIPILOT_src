package com.dji.industry.pilot.playback.data;

import android.content.Context;
import com.dji.industry.pilot.playback.R.string;
import com.dji.industry.pilot.playback.data.error.DJIErrorException;
import com.dji.industry.pilot.playback.data.model.DataSourceLocation;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.data.model.ProgressModel;
import com.dji.industry.pilot.playback.data.repository.MediaRepository;
import com.dji.industry.pilot.playback.utils.PlaybackUtils;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class MediaDownloader {
    public interface Callback {
        void R(float arg1);

        void bzH();

        void kl(boolean arg1);

        void onDownloadFail(String arg1);

        void uT(int arg1);
    }

    private MediaRepository gee;
    private List gel;
    private int gem;
    private int gep;
    private float geq;
    private DataSourceLocation ger;
    private Callback ges;
    private CompositeDisposable mCompositeDisposable;
    private Context mContext;

    public MediaDownloader(Context context0, MediaRepository mediaRepository0, DataSourceLocation dataSourceLocation0, List list0) {
    }

    private void OO0(ObservableEmitter observableEmitter0) throws Exception {
    }

    public void Ow() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback mediaDownloader$Callback0, ProgressModel progressModel0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback mediaDownloader$Callback0, ProgressModel progressModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback mediaDownloader$Callback0, Throwable throwable0) throws Exception {
        throwable0.printStackTrace();
        if((throwable0 instanceof DJIErrorException)) {
            PlaybackUtils.LOGD(("download throwable " + ((DJIErrorException)throwable0)));
            if(((DJIErrorException)throwable0).getError() == DJIError.MEDIA_REQUEST_CLIENT_ABORT) {
                PlaybackUtils.LOGD("user cancel");
                if(mediaDownloader$Callback0 != null) {
                    mediaDownloader$Callback0.bzH();
                    return;
                }
            }
            else {
                String s = this.mContext.getResources().getString(string.playback_download_fail);
                if(((DJIErrorException)throwable0).getError() == DJICameraError.COMMON_UNSUPPORTED) {
                    s = this.mContext.getResources().getString(string.playback_download_unsupported);
                }
                if(mediaDownloader$Callback0 != null) {
                    mediaDownloader$Callback0.onDownloadFail(s);
                    return;
                }
            }
        }
        else {
            String s1 = this.mContext.getResources().getString(string.playback_download_fail);
            if(mediaDownloader$Callback0 != null) {
                mediaDownloader$Callback0.onDownloadFail(s1);
            }
        }
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProgressModel progressModel0) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback mediaDownloader$Callback0) {
    }

    private void bzF() throws Exception {
    }

    private boolean bzG() throws Exception {
    }

    public static ObservableSource lambda$0KQ-3FwPq9mVwWhOReA24fc2EIQ(MediaDownloader mediaDownloader0, Media media0) {
    }

    public static void lambda$7MTy3TOLjqC3nx4nZpn0KCaNytY(MediaDownloader mediaDownloader0, Callback mediaDownloader$Callback0, ProgressModel progressModel0) {
        mediaDownloader0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaDownloader$Callback0, progressModel0);
    }

    public static void lambda$MF2peyZRmzZiUyUWNw3SskTSat4(MediaDownloader mediaDownloader0) {
    }

    public static boolean lambda$NZD2i0UnHDESgut2cJbFRXL6k1Q(ProgressModel progressModel0) {
    }

    public static void lambda$XP75KeX5bLGrnhjmit0lnHxHRtU(MediaDownloader mediaDownloader0, Callback mediaDownloader$Callback0, ProgressModel progressModel0) {
    }

    public static void lambda$X_g24WJ73PvZ3t99GHPQH2KbXKg(MediaDownloader mediaDownloader0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$uP5xbTBIFajVkqV0lLnBb_U1fCY(MediaDownloader mediaDownloader0, Callback mediaDownloader$Callback0, Throwable throwable0) {
    }

    public static boolean lambda$vy10El0rT21Lx2MGhZkQe7fN5o4(MediaDownloader mediaDownloader0) {
        return mediaDownloader0.bzG();
    }
}

