package com.dji.industry.pilot.filepicker.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.industry.pilot.filepicker.FilePickerContract.Presenter;
import com.dji.industry.pilot.filepicker.FilePickerOptions;
import com.dji.industry.pilot.filepicker.adapter.FileListAdapter;
import com.dji.industry.pilot.filepicker.listener.OnBackPressedListener;
import com.dji.industry.pilot.filepicker.model.FileModel;
import com.dji.industry.pilot.filepicker.view.BreadCrumbs;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class FileListFragment extends BaseFileFragment implements OnBackPressedListener {
    private Stack dqE;
    private List dqF;
    private Map dqG;
    private String dqH;
    private Presenter dqo;
    private FilePickerOptions dqp;
    private FileListAdapter dqy;
    private ItemDecoration dqz;
    BreadCrumbs mBreadCrumbs;
    private CompositeDisposable mCompositeDisposable;
    ImageView mFileNotFoundIv;
    TextView mFileNotFoundTv;
    RecyclerView mRecyclerView;

    @Override  // com.dji.industry.pilot.filepicker.listener.OnBackPressedListener
    public boolean Kkkkkkkkkkk() {
    }

    private void Kkkkkkkkkkkkkkkkkkkkk(String s, int v) {
    }

    private void Oooooooooo(List list0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }

    public static FileListFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilePickerOptions filePickerOptions0, Presenter filePickerContract$Presenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
        for(Object object0: this.dqy.getData()) {
            FileModel fileModel0 = (FileModel)object0;
            if(fileModel0.getFile().isDirectory()) {
                continue;
            }
            if(z) {
                this.dqo.Kkkkkkkkkkkk(fileModel0.getFile());
                continue;
            }
            this.dqo.Kkkkkkkkkkk(fileModel0.getFile());
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, List list0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.filepicker.fragment.BaseFileFragment
    public void arM() {
    }

    private boolean arW() {
    }

    private boolean arX() {
    }

    protected Single gJ(String s) {
    }

    private void gK(String s) {
    }

    private int gL(String s) {
        Integer integer0 = (Integer)this.dqG.get(s);
        return integer0 == null ? 0 : ((int)integer0);
    }

    public static void lambda$3tinhR-l5oegSt4Ru8Cv-5txIiw(FileListFragment fileListFragment0, BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
        fileListFragment0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseQuickAdapter0, view0, v);
    }

    public static void lambda$Wj59l5Vc5TPzI22yaIiRL9Gr6ng(FileListFragment fileListFragment0, List list0) {
    }

    public static void lambda$c400V1gYVX7JiP3jLM98_JYFRVU(FileListFragment fileListFragment0, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$nAxzyk-8bYu2V5bNnese2m3kMj0(FileListFragment fileListFragment0, int v) {
    }

    public static void lambda$xYX_l2NunHL8Q4IsoCKSy0EAGvY(FileListFragment fileListFragment0, String s, int v, List list0) {
    }

    private void mI(int v) {
    }

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }
}

