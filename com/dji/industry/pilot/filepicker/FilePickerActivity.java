package com.dji.industry.pilot.filepicker;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.dji.industry.pilot.common.AppActivity;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class FilePickerActivity extends AppActivity implements View {
    protected static final String dqn;
    Presenter dqo;
    private FilePickerOptions dqp;
    private CompositeDisposable mCompositeDisposable;
    protected FrameLayout mContainer;
    protected TextView mSelectBtn;
    protected Toolbar mToolbar;
    protected TextView mToolbarTitleView;

    protected void EC() {
    }

    protected void Kkkkkkkkkkkkkkkkkkkkkkkkk(Fragment fragment0) {
    }

    protected void Kkkkkkkkkkkkkkkkkkkkkkkkkk(Fragment fragment0) {
        FragmentTransaction fragmentTransaction0 = this.getSupportFragmentManager().jY();
        fragmentTransaction0.Wwwwwwwwwwwwwwwwwwww(0x7F010036, 0x7F010032, 0x7F010031, 0x7F010037);  // anim:push_right_in
        fragmentTransaction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F0A02D0, fragment0, fragment0.getClass().getSimpleName());  // id:container
        fragmentTransaction0.Kkk(fragment0.getClass().getSimpleName());
        fragmentTransaction0.commitAllowingStateLoss();
    }

    private void Ss(List list0) throws Exception {
    }

    protected void Sss(List list0) {
    }

    private void Vm() {
    }

    private void W(android.view.View view0) {
        this.onBackPressed();
    }

    protected void Www(Fragment fragment0) {
    }

    public static Intent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FilePickerOptions filePickerOptions0) {
        Intent intent0 = new Intent(context0, FilePickerActivity.class);
        intent0.putExtra("extra_options", filePickerOptions0);
        return intent0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Presenter filePickerContract$Presenter0) {
    }

    public Presenter arI() {
    }

    protected FilePickerOptions arJ() {
    }

    private Fragment arK() {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerContract$View
    public void arL() {
    }

    @Override  // com.dji.industry.pilot.filepicker.FilePickerContract$View
    public void arM() {
    }

    protected void gI(String s) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseActivity
    public int getLayoutId() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void initializeInjector() {
    }

    public static void lambda$RV123OwRISFgAjh-z6C4QS4mETY(FilePickerActivity filePickerActivity0, List list0) {
        filePickerActivity0.Ss(list0);
    }

    public static void lambda$UO5DKdtg-cCso1oqmTxLRzNBfKU(FilePickerActivity filePickerActivity0, android.view.View view0) {
    }

    protected void mH(int v) {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onBackPressed() {
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.dqp = (FilePickerOptions)this.getIntent().getSerializableExtra("extra_options");
        if(this.dqp == null) {
            this.dqp = this.arJ();
        }
        this.Vm();
        this.mH(0x7F1106BE);  // string:filepicker_default_title "Select File"
        this.EC();
        this.dqo.onStart();
        this.dqo.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dqp);
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.dqo.arN().subscribe(new -..Lambda.FilePickerActivity.RV123OwRISFgAjh-z6C4QS4mETY(this)));
    }

    @Override  // com.dji.industry.pilot.common.AppActivity
    public void onDestroy() {
    }
}

