package com.dji.industry.pilot.homepage.setting.clearcache;

import com.dji.industry.pilot.data.repository.ClearCacheRepository;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class ClearCachePresenter implements Presenter {
    private CompositeDisposable cCd;
    ClearCacheRepository eLB;
    View eLw;

    private static List Wwwwwwwwwwwwwww(Object[] arr_object) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheTypeMode clearCacheTypeMode0) throws Exception {
    }

    private static ClearCacheTypeMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheType clearCacheType0, String s, Long long0) throws Exception {
        ClearCacheTypeMode clearCacheTypeMode0 = new ClearCacheTypeMode(clearCacheType0);
        clearCacheTypeMode0.iX(s);
        clearCacheTypeMode0.Ssss(long0.longValue());
        return clearCacheTypeMode0;
    }

    private Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheType clearCacheType0, String s) {
        return this.eLB.eI(s).Kkkkkkk(new -..Lambda.ClearCachePresenter.HKRDK4_PkL7fP_JzVun0WMfL4OY(clearCacheType0, s));
    }

    @Override  // com.dji.industry.pilot.homepage.setting.clearcache.ClearCacheContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheTypeMode clearCacheTypeMode0) {
        String s = clearCacheTypeMode0.aUs();
        Disposable disposable0 = this.eLB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(clearCacheTypeMode0.aUq(), s).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.ClearCachePresenter.iwjfms_VRXASskMFH5rrfhKbIJU(this, clearCacheTypeMode0));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private void aUk() {
    }

    private void g(List list0) throws Exception {
    }

    public static ClearCacheTypeMode lambda$HKRDK4_PkL7fP_JzVun0WMfL4OY(ClearCacheType clearCacheType0, String s, Long long0) {
    }

    public static List lambda$eUzM_xk2UsfV91-2WHDvoXPUY3A(Object[] arr_object) {
        return ClearCachePresenter.Wwwwwwwwwwwwwww(arr_object);
    }

    public static void lambda$iwjfms_VRXASskMFH5rrfhKbIJU(ClearCachePresenter clearCachePresenter0, ClearCacheTypeMode clearCacheTypeMode0) {
    }

    public static void lambda$qdi2zlMJYZTl_Ml4SB-i9QUirOA(ClearCachePresenter clearCachePresenter0, List list0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

