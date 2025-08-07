package com.dji.industry.pilot.playback.ui;

import android.content.Context;
import android.graphics.Bitmap;
import com.dji.industry.pilot.playback.data.AlbumManager;
import com.dji.industry.pilot.playback.data.model.DataSourceLocation;
import com.dji.industry.pilot.playback.data.model.Media;
import com.dji.industry.pilot.playback.data.model.album.Album;
import com.dji.industry.pilot.playback.data.model.album.AlbumConnectionState.Reason;
import com.dji.industry.pilot.playback.data.model.album.AlbumConnectionState;
import com.dji.industry.pilot.playback.data.repository.CameraRepository;
import com.dji.industry.pilot.playback.data.repository.MediaRepository;
import com.dji.industry.pilot.playback.di.Injection;
import com.dji.industry.pilot.playback.utils.PlaybackPreferencefUtils;
import com.dji.industry.pilot.playback.utils.PlaybackUtils;
import dji.common.camera.SettingsDefinitions.CameraMode;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.Subject;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class BaseMediaPresenter implements BasePresenter {
    private MediaRepository ggB;
    private CameraRepository ggC;
    private BaseView ggE;
    protected AlbumManager ggF;
    private Album ggG;
    private Disposable ggH;
    private AlbumConnectionState ggI;
    private CompositeDisposable mCompositeDisposable;
    private Context mContext;

    public BaseMediaPresenter(Context context0, BaseView baseMediaContract$BaseView0, MediaRepository mediaRepository0, CameraRepository cameraRepository0) {
        this.mContext = context0;
        this.ggE = baseMediaContract$BaseView0;
        this.ggB = mediaRepository0;
        this.ggC = cameraRepository0;
        this.ggF = Injection.Xxxxxx(this.mContext);
    }

    public void Ik() {
        ArrayList arrayList0 = new ArrayList();
        DataSourceLocation[] arr_dataSourceLocation = DataSourceLocation.values();
        for(int v = 0; v < arr_dataSourceLocation.length; ++v) {
            DataSourceLocation dataSourceLocation0 = arr_dataSourceLocation[v];
            if(this.ggF.uR(dataSourceLocation0.value())) {
                arrayList0.add(dataSourceLocation0);
            }
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        for(Object object0: arrayList0) {
            stringBuilder0.append(" " + ((DataSourceLocation)object0));
            stringBuilder0.append(",");
        }
        PlaybackUtils.LOGD(("mAlbumManager.setDataSourceLocationList=" + stringBuilder0.toString()));
        this.ggF.bB(arrayList0);
    }

    private Single Wwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, List list2, int v, Subject subject0) throws Exception {
    }

    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Reason albumConnectionState$Reason0) {
    }

    protected Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, CameraMode settingsDefinitions$CameraMode0) {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, Throwable throwable0) throws Exception {
    }

    private static File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, Bitmap bitmap0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Media media0, File file0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlbumConnectionState albumConnectionState0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, int v, Subject subject0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, int v, Subject subject0, File file0) throws Exception {
        PlaybackUtils.LOGD(("generateShareList getMediaFile " + file0.getAbsolutePath()));
        list0.add(file0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list1, list0, v + 1, subject0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, int v, Subject subject0, Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, int v, Subject subject0, List list2) throws Exception {
        PublishSubject publishSubject0 = PublishSubject.ekT();
        ArrayList arrayList0 = new ArrayList();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list2, arrayList0, 0, publishSubject0);
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(publishSubject0.hide().doOnComplete(new -..Lambda.BaseMediaPresenter.0kvceKwdDlxin19ZPxAn-59q-pc(this, list0, arrayList0, list1, v, subject0)).subscribe());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, List list2, int v, Subject subject0) throws Exception {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AlbumConnectionState albumConnectionState0) {
    }

    protected Single bAV() {
    }

    protected Completable bAW() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void bU(List list0) {
    }

    private List bZ(List list0) throws Exception {
        for(Object object0: list0) {
            ((Album)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlaybackPreferencefUtils.Cccccc(this.mContext));
            ((Album)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlaybackPreferencefUtils.Ccccc(this.mContext));
            ((Album)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlaybackPreferencefUtils.Cccc(this.mContext));
        }
        return list0;
    }

    private static void d(Throwable throwable0) throws Exception {
    }

    private static void e(Throwable throwable0) throws Exception {
    }

    protected String getString(int v) {
    }

    public static void lambda$0kvceKwdDlxin19ZPxAn-59q-pc(BaseMediaPresenter baseMediaPresenter0, List list0, List list1, List list2, int v, Subject subject0) {
    }

    public static void lambda$2zvh5iIw2-80hl2I-nIVu5upTc8(BaseMediaPresenter baseMediaPresenter0, Media media0, File file0) {
    }

    public static void lambda$9_xRP2XY19EoVdUvNOAVRxDABj0(BaseMediaPresenter baseMediaPresenter0, List list0, List list1, int v, Subject subject0, File file0) {
    }

    public static void lambda$McWdCDv1ax5uISivyDHMZqyZ7tc(BaseMediaPresenter baseMediaPresenter0, List list0, List list1, List list2, int v, Subject subject0) {
    }

    public static void lambda$O9OlPENf6jaHcOYywvtG8DElXh8(AlbumConnectionState albumConnectionState0, Boolean boolean0) {
    }

    public static void lambda$QCArPjxvsHiK2_vsF13zOaOcC_I(BaseMediaPresenter baseMediaPresenter0, List list0, List list1, int v, Subject subject0, List list2) {
    }

    public static SingleSource lambda$T2zYBY8RdVtw33MwKlRC7qdiV6k(Media media0, Throwable throwable0) {
    }

    public static void lambda$hzfnVJN-BgwqvODg1I23geZDMXc(Throwable throwable0) {
    }

    public static void lambda$llLhWigylIxZ-NnsfdsFWt-bUTc(Media media0, SingleEmitter singleEmitter0) {
        BaseMediaPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(media0, singleEmitter0);
    }

    public static void lambda$nMGJkQAC1NQTS82hZ6sc8FQXwW8(BaseMediaPresenter baseMediaPresenter0, List list0, List list1, int v, Subject subject0, Throwable throwable0) {
    }

    public static File lambda$oz-BIxxJx1387aYdGU0Y6CiTp9Y(Media media0, Bitmap bitmap0) {
    }

    public static void lambda$pcmzj2wA6M2546zx56T7Yz7zFRM(Throwable throwable0) {
    }

    public static void lambda$t047oNu1Bsk2fc3cvUPs4S7Hb0E(BaseMediaPresenter baseMediaPresenter0, List list0, Boolean boolean0) {
        baseMediaPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, boolean0);
    }

    public static List lambda$viUMYRTXKyagO7eQ1aUPWkWr_aA(BaseMediaPresenter baseMediaPresenter0, List list0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void uJ(int v) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.BaseMediaContract$BasePresenter
    public void vr(int v) {
    }

    private boolean vs(int v) {
    }

    class com.dji.industry.pilot.playback.ui.BaseMediaPresenter.1 {
        static final int[] ggJ;

        static {
            com.dji.industry.pilot.playback.ui.BaseMediaPresenter.1.ggJ = new int[Reason.values().length];
            try {
                com.dji.industry.pilot.playback.ui.BaseMediaPresenter.1.ggJ[Reason.PRODUCT_DISCONNECTED.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.ui.BaseMediaPresenter.1.ggJ[Reason.CAMERA_DISCONNECTION.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.ui.BaseMediaPresenter.1.ggJ[Reason.SDCARD_UNAVAILABLE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.ui.BaseMediaPresenter.1.ggJ[Reason.INTERNAL_STORAGE_UNAVAILABLE.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

