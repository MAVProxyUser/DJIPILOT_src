package com.dji.industry.pilot.speaker;

import android.content.Context;
import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.data.repository.object.Speaker.UploadModel;
import com.dji.industry.pilot.data.repository.object.Speaker.UploadState;
import com.dji.industry.pilot.data.repository.object.Speaker;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.filepicker.FilePickerPresenter;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Function;
import java.io.File;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

public class VoiceImportPresenter extends FilePickerPresenter implements Presenter {
    private Speaker cQy;
    AccessoryRepository dMP;
    FlightControllerRepository diO;
    View gnV;
    private static final int gnY;
    private boolean gnZ;
    private long goa;
    private Function gob;
    private CompositeDisposable mCompositeDisposable;

    @Inject
    public VoiceImportPresenter(Context context0) {
        super(context0);
        this.goa = 0L;
        this.gob = new -..Lambda.VoiceImportPresenter.9p_6UZVRBkjzsByUnonSUzGYJlE(this);
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerPresenter, com.dji.industry.pilot.filepicker.FilePickerContract$Presenter
    public void Kkkkkkkkkk(File file0) {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerPresenter, com.dji.industry.pilot.filepicker.FilePickerContract$Presenter
    public void Kkkkkkkkkkk(File file0) {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerPresenter, com.dji.industry.pilot.filepicker.FilePickerContract$Presenter
    public void Kkkkkkkkkkkk(File file0) {
    }

    @Override  // com.dji.industry.pilot.speaker.VoiceImportContract$Presenter
    public void Pg() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, List list1, List list2, Map map0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, List list1, File file0, List list2, Map map0, UploadModel speaker$UploadModel0) throws Exception {
        if(speaker$UploadModel0.cSY == UploadState.START || speaker$UploadModel0.cSY == UploadState.UPLOADING) {
            this.gnV.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(speaker$UploadModel0.cSZ, speaker$UploadModel0.cTa, v + 1, list0.size());
        }
        else if(speaker$UploadModel0.cSY == UploadState.FINISHED) {
            list1.add(file0);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v + 1, list0, list1, list2, map0);
            return;
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, List list1, List list2, Map map0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, List list1, List list2, Map map0, Long long0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, File file0, List list0, int v, List list1, List list2, Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerPresenter, com.dji.industry.pilot.filepicker.FilePickerContract$Presenter
    public Single arP() {
    }

    @Override  // com.dji.industry.pilot.speaker.VoiceImportContract$Presenter
    public void bDa() {
    }

    private List co(List list0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerPresenter, com.dji.industry.pilot.filepicker.FilePickerContract$Presenter
    public Single gJ(String s) {
    }

    private int getRemainingSpace() {
    }

    public static List lambda$9p_6UZVRBkjzsByUnonSUzGYJlE(VoiceImportPresenter voiceImportPresenter0, List list0) {
    }

    public static void lambda$Bu2ZevJL78qMmYmQ0Iy4dM0RVhM(VoiceImportPresenter voiceImportPresenter0, int v, List list0, List list1, List list2, Map map0, Long long0) {
        voiceImportPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, list0, list1, list2, map0, long0);
    }

    public static void lambda$HAmRB6_PhEdSMN345W-8KahZg4w(VoiceImportPresenter voiceImportPresenter0, Map map0, File file0, List list0, int v, List list1, List list2, Throwable throwable0) {
    }

    public static void lambda$WANFn1lLARMulI6gN7lGQLs9q0o(VoiceImportPresenter voiceImportPresenter0, int v, List list0, List list1, File file0, List list2, Map map0, UploadModel speaker$UploadModel0) {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerPresenter, com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
        this.cQy = this.dMP.abt();
        this.mCompositeDisposable = new CompositeDisposable();
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerPresenter, com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

