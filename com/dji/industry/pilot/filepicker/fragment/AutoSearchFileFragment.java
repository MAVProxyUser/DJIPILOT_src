package com.dji.industry.pilot.filepicker.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.ButterKnife;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.filepicker.FilePickerContract.Presenter;
import com.dji.industry.pilot.filepicker.FilePickerOptions;
import com.dji.industry.pilot.filepicker.adapter.FileListAdapter;
import com.dji.industry.pilot.filepicker.itemdecoration.FileGridItemDecoration;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class AutoSearchFileFragment extends BaseFileFragment {
    private Presenter dqo;
    private FilePickerOptions dqp;
    private FileListAdapter dqy;
    private ItemDecoration dqz;
    TextView mAutoSearchTv;
    private CompositeDisposable mCompositeDisposable;
    ImageView mFileNotFoundIv;
    TextView mFileNotFoundTv;
    RecyclerView mRecyclerView;

    private void Oooooooooo(List list0) throws Exception {
    }

    private void Ooooooooooo(List list0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }

    public static AutoSearchFileFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FilePickerOptions filePickerOptions0, Presenter filePickerContract$Presenter0) {
    }

    @Override  // com.dji.industry.pilot.filepicker.fragment.BaseFileFragment
    public void arM() {
    }

    protected void arU() {
    }

    protected Single arV() {
    }

    public static void lambda$VWVv2hnN7-n21z630PWarNbc85U(AutoSearchFileFragment autoSearchFileFragment0, List list0) {
    }

    public static void lambda$n1QJ72CAU7YDEcoMKPipxFloMYc(AutoSearchFileFragment autoSearchFileFragment0, BaseQuickAdapter baseQuickAdapter0, View view0, int v) {
    }

    public static void lambda$rA6ATqWIRoC1g9P5_WAh5bkMbGc(AutoSearchFileFragment autoSearchFileFragment0, List list0) {
    }

    public void onClickInternalStorageItem(View view0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        View view0 = LayoutInflater.from(this.getContext()).inflate(0x7F0D0121, null, false);  // layout:fragment_auto_search_file
        ButterKnife.bind(this, view0);
        int v = 2;
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.getContext(), (AndUtil.TE() ? 2 : 3)));
        this.mRecyclerView.setItemAnimator(new DefaultItemAnimator());
        if(!AndUtil.TE()) {
            v = 3;
        }
        this.dqz = new FileGridItemDecoration(v, AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 14.0f), AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 4.0f), AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), 4.0f));
        this.mRecyclerView.addItemDecoration(this.dqz);
        this.mCompositeDisposable = new CompositeDisposable();
        this.arM();
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dqo.arN().subscribe(new -..Lambda.AutoSearchFileFragment.rA6ATqWIRoC1g9P5_WAh5bkMbGc(this)));
        return view0;
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroyView() {
    }
}

