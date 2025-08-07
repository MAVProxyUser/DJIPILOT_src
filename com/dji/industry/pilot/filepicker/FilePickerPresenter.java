package com.dji.industry.pilot.filepicker;

import android.content.Context;
import com.dji.industry.pilot.filepicker.model.FileModel;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.subjects.Subject;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FilePickerPresenter implements Presenter {
    View dqr;
    protected List dqv;
    protected Subject dqw;
    private FilePickerOptions dqx;
    private Context mContext;

    public FilePickerPresenter(Context context0) {
    }

    private boolean Kkkkkkk(File file0) {
        if(file0.isDirectory()) {
            return !file0.getName().startsWith(".");
        }
        return this.dqx.getFileSuffix() == null ? true : file0.getName().toLowerCase().endsWith(this.dqx.getFileSuffix());
    }

    private File[] Kkkkkkkk(File file0) {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerContract$Presenter
    public boolean Kkkkkkkkk(File file0) {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerContract$Presenter
    public void Kkkkkkkkkk(File file0) {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerContract$Presenter
    public void Kkkkkkkkkkk(File file0) {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerContract$Presenter
    public void Kkkkkkkkkkkk(File file0) {
        if(!this.Kkkkkkkkk(file0)) {
            this.dqv.add(file0);
            this.dqw.onNext(new ArrayList(this.dqv));
        }
    }

    private void Wwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, SingleEmitter singleEmitter0) throws Exception {
        File file0 = new File(s);
        if(!file0.isDirectory()) {
            singleEmitter0.onError(new Throwable("file is not a directory."));
            return;
        }
        ArrayList arrayList0 = new ArrayList();
        File[] arr_file = this.Kkkkkkkk(file0);
        for(int v = 0; v < arr_file.length; ++v) {
            File file1 = arr_file[v];
            if(file1.isFile()) {
                arrayList0.add(new FileModel(file1, this.Kkkkkkkkk(file1)));
            }
            else if(this.Kkkkkkkk(file1).length > 0) {
                arrayList0.add(new FileModel(file1, false));
            }
        }
        Collections.sort(arrayList0, -..Lambda.FilePickerPresenter.IuSgLO8jxXxMk95pUtwKmBcYs2E.INSTANCE);
        singleEmitter0.onSuccess(arrayList0);
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileModel fileModel0, FileModel fileModel1) {
        if((fileModel0.getFile().isDirectory()) && !fileModel1.getFile().isDirectory()) {
            return -1;
        }
        return !fileModel1.getFile().isDirectory() || (fileModel0.getFile().isDirectory()) ? fileModel0.getFile().getName().compareTo(fileModel1.getFile().getName()) : 1;
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilePickerOptions filePickerOptions0) {
    }

    private static List an(Object object0) throws Exception {
        return (List)object0;
    }

    private static List ao(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerContract$Presenter
    public void arL() {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerContract$Presenter
    public Observable arN() {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerContract$Presenter
    public List arO() {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerContract$Presenter
    public Single arP() {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerContract$Presenter
    public Single gJ(String s) {
    }

    public static List lambda$2jUaOLL2YLV5jM_F2bRprBo-8kc(Object object0) {
    }

    public static List lambda$BZeoIf9Ky0SkWym7xdAc2ORmGZw(Object object0) {
        return (List)object0;
    }

    public static int lambda$IuSgLO8jxXxMk95pUtwKmBcYs2E(FileModel fileModel0, FileModel fileModel1) {
    }

    public static void lambda$KECQJ8WbnZKVJ2X3MsO_IaX7ruQ(FilePickerPresenter filePickerPresenter0, String s, SingleEmitter singleEmitter0) {
        filePickerPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, singleEmitter0);
    }

    public static boolean lambda$S4o8-Hx-Qs6oQaCTH6TNjXG_aR0(FilePickerPresenter filePickerPresenter0, File file0) {
    }

    public static void lambda$sqt95A4BdqVAm1joJz64lX7PhnI(FilePickerPresenter filePickerPresenter0, SingleEmitter singleEmitter0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

