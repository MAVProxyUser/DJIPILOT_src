package com.dji.industry.pilot.homepage.dpad;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.dji.industry.pilot.homepage.dpad.contract.DpadAppListContract.Presenter;
import com.dji.industry.pilot.homepage.dpad.models.AppInfo;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.Subject;
import java.util.ArrayList;
import java.util.Collections;

public class DpadAppListPresenter implements Presenter {
    class InstallBroadcastReceiver extends BroadcastReceiver {
        final DpadAppListPresenter eGu;

        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
            String s = intent0.getAction();
            if(s == null) {
                return;
            }
            if((s.equals("android.intent.action.PACKAGE_ADDED")) || (s.equals("android.intent.action.PACKAGE_REMOVED"))) {
                DpadAppListPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DpadAppListPresenter.this);
            }
        }
    }

    private Subject eGr;
    private IntentFilter eGs;
    private InstallBroadcastReceiver eGt;
    private Context mContext;

    public DpadAppListPresenter(Context context0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppInfo appInfo0, AppInfo appInfo1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DpadAppListPresenter dpadAppListPresenter0) {
    }

    private void aSD() {
        ArrayList arrayList0 = new ArrayList();
        Intent intent0 = new Intent("android.intent.action.MAIN", null);
        intent0.addCategory("android.intent.category.LAUNCHER");
        PackageManager packageManager0 = this.mContext.getPackageManager();
        for(Object object0: packageManager0.queryIntentActivities(intent0, 0)) {
            ResolveInfo resolveInfo0 = (ResolveInfo)object0;
            String s = resolveInfo0.activityInfo.packageName;
            if((s.contains("com.dji.industry.pilot")) || (s.equals("dji.pilot.pad"))) {
                continue;
            }
            AppInfo appInfo0 = new AppInfo();
            appInfo0.eGx = resolveInfo0.loadLabel(packageManager0).toString();
            appInfo0.packageName = resolveInfo0.activityInfo.packageName;
            appInfo0.eGy = resolveInfo0.loadIcon(packageManager0);
            arrayList0.add(appInfo0);
        }
        Collections.sort(arrayList0, -..Lambda.DpadAppListPresenter.FUb-1iEKK_9fD3QAlc610TWwBdY.INSTANCE);
        this.eGr.onNext(arrayList0);
    }

    @Override  // com.dji.industry.pilot.homepage.dpad.contract.DpadAppListContract$Presenter
    public Observable aSE() {
    }

    public static int lambda$FUb-1iEKK_9fD3QAlc610TWwBdY(AppInfo appInfo0, AppInfo appInfo1) {
    }

    public static void lambda$pwelYoqdz6TCP8EAVX73-bM_zFI(DpadAppListPresenter dpadAppListPresenter0) {
        dpadAppListPresenter0.aSD();
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
        this.eGr = BehaviorSubject.ekQ();
        Schedulers.ekL().Wwwwwwwwwwwwww(new -..Lambda.DpadAppListPresenter.pwelYoqdz6TCP8EAVX73-bM_zFI(this));
        this.eGs = new IntentFilter();
        this.eGs.addAction("android.intent.action.PACKAGE_ADDED");
        this.eGs.addAction("android.intent.action.PACKAGE_REMOVED");
        this.eGs.addDataScheme("package");
        this.eGt = new InstallBroadcastReceiver(this);
        this.mContext.registerReceiver(this.eGt, this.eGs);
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

