package com.dji.industry.pilot.diagnostic.hms.presenter;

import androidx.paging.DataSource.Factory;
import androidx.paging.DataSource;
import androidx.paging.PageKeyedDataSource.LoadCallback;
import androidx.paging.PageKeyedDataSource.LoadInitialCallback;
import androidx.paging.PageKeyedDataSource.LoadInitialParams;
import androidx.paging.PageKeyedDataSource.LoadParams;
import androidx.paging.PageKeyedDataSource;
import androidx.paging.PagedList.BoundaryCallback;
import androidx.paging.PagedList;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.hms.Config;
import com.dji.industry.pilot.diagnostic.hms.HealthManagerService;
import com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract.Presenter;
import com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract.View;
import com.dji.industry.pilot.diagnostic.hms.helper.ExceptionRecordsObserver.Filter;
import com.dji.industry.pilot.diagnostic.hms.helper.ExceptionRecordsObserver;
import com.dji.industry.pilot.diagnostic.hms.model.ExceptionRecord;
import com.dji.industry.pilot.diagnostic.hms.model.HMSDiagnostics;
import com.dji.industry.pilot.diagnostic.hms.model.HmsModule;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class HmsExceptionRecordPresenter implements Presenter {
    static final class ExceptionRecordsDataSource extends PageKeyedDataSource {
        private int deo;
        private final ExceptionRecordsObserver det;
        private CompositeDisposable mCompositeDisposable;

        public ExceptionRecordsDataSource(int v, BehaviorSubject behaviorSubject0, Filter exceptionRecordsObserver$Filter0) {
        }

        private List QQOOOOO(List list0) throws Exception {
        }

        private List QQOOOOOO(List list0) throws Exception {
        }

        private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicInteger atomicInteger0, Observable observable0) throws Exception {
        }

        private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicInteger atomicInteger0, Throwable throwable0) throws Exception {
        }

        @Override  // androidx.paging.PageKeyedDataSource
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadParams pageKeyedDataSource$LoadParams0, LoadCallback pageKeyedDataSource$LoadCallback0) {
        }

        private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicInteger atomicInteger0, Observable observable0) throws Exception {
        }

        private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicInteger atomicInteger0, Throwable throwable0) throws Exception {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadCallback pageKeyedDataSource$LoadCallback0, AtomicInteger atomicInteger0, List list0) throws Exception {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadInitialCallback pageKeyedDataSource$LoadInitialCallback0, AtomicInteger atomicInteger0, List list0) throws Exception {
        }

        @Override  // androidx.paging.PageKeyedDataSource
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadInitialParams pageKeyedDataSource$LoadInitialParams0, LoadInitialCallback pageKeyedDataSource$LoadInitialCallback0) {
        }

        @Override  // androidx.paging.PageKeyedDataSource
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LoadParams pageKeyedDataSource$LoadParams0, LoadCallback pageKeyedDataSource$LoadCallback0) {
        }

        public void destroy() {
        }

        public static ObservableSource lambda$-14y0TbU_o3W4YSg6Z-4dSaKg9Y(ExceptionRecordsDataSource hmsExceptionRecordPresenter$ExceptionRecordsDataSource0, AtomicInteger atomicInteger0, Observable observable0) {
        }

        public static ObservableSource lambda$8HCo5_YCby0kDq4re7iCE5ReyxE(ExceptionRecordsDataSource hmsExceptionRecordPresenter$ExceptionRecordsDataSource0, AtomicInteger atomicInteger0, Throwable throwable0) {
        }

        public static void lambda$HKdjyQWhi3l91f04-yryjuJVujU(LoadCallback pageKeyedDataSource$LoadCallback0, AtomicInteger atomicInteger0, List list0) {
        }

        public static List lambda$HvUcaCusXX6tUbcEYrvwz0g8b9k(ExceptionRecordsDataSource hmsExceptionRecordPresenter$ExceptionRecordsDataSource0, List list0) {
        }

        public static List lambda$_2uHWUaMlC8Fv_ZuJlpOuf6WQ-4(ExceptionRecordsDataSource hmsExceptionRecordPresenter$ExceptionRecordsDataSource0, List list0) {
        }

        public static void lambda$ccuhvHUw1qKGjXzrpLmjY9FWbV0(LoadInitialCallback pageKeyedDataSource$LoadInitialCallback0, AtomicInteger atomicInteger0, List list0) {
        }

        public static ObservableSource lambda$n3yhAvI3VGO9Nxtf9vpfh-YGR1g(ExceptionRecordsDataSource hmsExceptionRecordPresenter$ExceptionRecordsDataSource0, AtomicInteger atomicInteger0, Throwable throwable0) {
        }

        public static ObservableSource lambda$nEL1iQASapStvN6FvD5ZkRH7Rks(ExceptionRecordsDataSource hmsExceptionRecordPresenter$ExceptionRecordsDataSource0, AtomicInteger atomicInteger0, Observable observable0) {
        }
    }

    private Disposable csu;
    DiagnosticRepository dct;
    private final BehaviorSubject dcv;
    View dec;
    private final List deg;
    private final List deh;
    private Disposable dei;
    private HmsModule dej;
    private ExceptionRecordsDataSource dek;
    private Calendar del;
    private List den;
    private int deo;
    private static final Comparator dep;
    private static final Comparator deq;
    private boolean gI;
    private CompositeDisposable mCompositeDisposable;

    static {
    }

    private void OO0(List list0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$Presenter
    public void OO00000(List list0) {
    }

    private void QQOOOOOOO(List list0) throws Exception {
    }

    private List QQOOOOOOOO(List list0) throws Exception {
        List list1 = new ArrayList(list0.size());
        for(Object object0: list0) {
            list1.add(ExceptionRecord.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((HMSDiagnostics)object0)));
        }
        Collections.sort(list1, HmsExceptionRecordPresenter.lt(this.deo));
        return list1;
    }

    private List QQOOOOOOOOO(List list0) throws Exception {
        this.dcv.onNext(list0);
        return list0;
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0) {
    }

    static Calendar Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExceptionRecord exceptionRecord0, ExceptionRecord exceptionRecord1) {
    }

    static HmsModule Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0) {
        return hmsExceptionRecordPresenter0.dej;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList pagedList0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Disposable disposable0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Calendar calendar0) {
        this.del = calendar0;
        if(!this.gI) {
            return;
        }
        this.alL();
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExceptionRecord exceptionRecord0, ExceptionRecord exceptionRecord1) {
        int v = Integer.compare(exceptionRecord1.getLevel(), exceptionRecord0.getLevel());
        return v == 0 ? Integer.compare(exceptionRecord1.NF().hashCode(), exceptionRecord0.NF().hashCode()) : v;
    }

    static BehaviorSubject Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0) {
    }

    static ExceptionRecordsDataSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0, ExceptionRecordsDataSource hmsExceptionRecordPresenter$ExceptionRecordsDataSource0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsModule hmsModule0) {
    }

    private void alI() {
    }

    private Function alJ() {
    }

    private Observable alK() {
        if(this.deo == 1) {
            return HealthManagerService.Wwwwwwwwwwwwwwwwwwwwww(true, true).observeOn(Schedulers.ekK()).map(this.alJ()).map(new -..Lambda.HmsExceptionRecordPresenter.XZJDdyrIPg0gtEhGvcfP4i_4v-8(this));
        }
        Scheduler scheduler0 = Schedulers.ekK();
        return HealthManagerService.getInstance().akR().observeOn(scheduler0).observeOn(Schedulers.ekK()).map(this.alJ()).map(new -..Lambda.HmsExceptionRecordPresenter.XZJDdyrIPg0gtEhGvcfP4i_4v-8(this));
    }

    private void alL() {

        class com.dji.industry.pilot.diagnostic.hms.presenter.HmsExceptionRecordPresenter.1 extends BoundaryCallback {
            final HmsExceptionRecordPresenter der;

            com.dji.industry.pilot.diagnostic.hms.presenter.HmsExceptionRecordPresenter.1(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0) {
            }

            @Override  // androidx.paging.PagedList$BoundaryCallback
            public void Kkkkkkkkkkkk(Object object0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExceptionRecord exceptionRecord0) {
            }

            @Override  // androidx.paging.PagedList$BoundaryCallback
            public void lR() {
            }
        }


        class com.dji.industry.pilot.diagnostic.hms.presenter.HmsExceptionRecordPresenter.2 extends Factory {
            final HmsExceptionRecordPresenter der;

            com.dji.industry.pilot.diagnostic.hms.presenter.HmsExceptionRecordPresenter.2(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0) {
            }

            private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExceptionRecord exceptionRecord0) {
            }

            @Override  // androidx.paging.DataSource$Factory
            public DataSource lG() {
            }

            public static boolean lambda$ZjBw5ACMIU7Y37IS-DULJuAXj_0(com.dji.industry.pilot.diagnostic.hms.presenter.HmsExceptionRecordPresenter.2 hmsExceptionRecordPresenter$20, ExceptionRecord exceptionRecord0) {
            }
        }

    }

    private void alM() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$Presenter
    public List alf() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$Presenter
    public List alg() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$Presenter
    public List alh() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$Presenter
    public HmsModule ali() {
        return this.dej;
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$Presenter
    public int alj() {
        return this.deo;
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$Presenter
    public Observable go(String s) {
    }

    public static int lambda$NXZJAtIeyh3gkd_HCYMFKsfmgis(ExceptionRecord exceptionRecord0, ExceptionRecord exceptionRecord1) {
    }

    public static List lambda$XZJDdyrIPg0gtEhGvcfP4i_4v-8(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0, List list0) {
    }

    public static List lambda$ZRpq6zzv6Su0Bcogf-ovsgZjraU(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0, List list0) {
    }

    public static int lambda$bTMrO_mzO6ffHn5EFW0YWrZhSBU(ExceptionRecord exceptionRecord0, ExceptionRecord exceptionRecord1) {
        return HmsExceptionRecordPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(exceptionRecord0, exceptionRecord1);
    }

    public static void lambda$dtW8UOO0gkdprWay28h5hDg5UMI(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0, PagedList pagedList0) {
        hmsExceptionRecordPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pagedList0);
    }

    public static void lambda$nYzqWfhI41G7UwvwA6ZUf_guGeg(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0, List list0) {
        hmsExceptionRecordPresenter0.QQOOOOOOO(list0);
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract$Presenter
    public void lr(int v) {
    }

    private static Comparator lt(int v) {
    }

    static Comparator lu(int v) {
        return HmsExceptionRecordPresenter.lt(v);
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
        this.gI = true;
        this.deh.addAll(Arrays.asList(Config.akM()));
        Integer integer0 = (int)4;
        Integer integer1 = (int)3;
        this.den.addAll((this.deo == 1 ? Arrays.asList(new Integer[]{((int)1), ((int)2), integer1, integer0}) : Arrays.asList(new Integer[]{integer1, integer0})));
        this.alM();
        this.alI();
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
        this.gI = false;
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
            this.mCompositeDisposable = null;
        }
        ExceptionRecordsDataSource hmsExceptionRecordPresenter$ExceptionRecordsDataSource0 = this.dek;
        if(hmsExceptionRecordPresenter$ExceptionRecordsDataSource0 != null) {
            hmsExceptionRecordPresenter$ExceptionRecordsDataSource0.destroy();
            this.dek = null;
        }
    }
}

