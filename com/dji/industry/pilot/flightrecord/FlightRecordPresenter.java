package com.dji.industry.pilot.flightrecord;

import android.text.TextUtils;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.utils.PreferencesUtil;
import com.dji.industry.pilot.data.mock.UserLevelModel;
import com.dji.industry.pilot.data.model.AircraftRecord;
import com.dji.industry.pilot.data.model.FlightOverviewModel;
import com.dji.industry.pilot.data.model.FlightRecordPageModel;
import com.dji.industry.pilot.data.repository.FlightRecordRepository.CacheTime;
import com.dji.industry.pilot.data.repository.FlightRecordRepository;
import com.dji.industry.pilot.data.repository.UserDataRepository;
import com.dji.industry.pilot.domain.model.DownloadingModel;
import com.dji.industry.pilot.domain.model.User;
import com.dji.mapkit.core.places.DJIPlacesClient;
import com.dji.mapkit.core.places.DJIRegeocodeResult;
import com.hwangjr.rxbus.RxBus;
import dji.fr.parse.logic.FlightRecordInfoModel.SortByKey;
import dji.fr.parse.logic.FlightRecordInfoModel;
import dji.fr.parse.model.RecordInfo;
import dji.log.DJILog;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;

public class FlightRecordPresenter implements Presenter {
    private String cUb;
    private DJIPlacesClient dKt;
    FlightRecordRepository eAD;
    private static final String eAT;
    private static final String eAU;
    private long eAV;
    private volatile int eAW;
    private boolean eAX;
    private final Object eAY;
    private Disposable eAZ;
    private Disposable eBa;
    private float eBb;
    private List eBc;
    private List eBd;
    private final ArrayList eBe;
    private UserDataRepository eBf;
    View eBg;
    private int eBh;
    private int eBi;
    public static final List ezv;
    private CompositeDisposable mCompositeDisposable;
    private boolean needUpdate;

    static {
        FlightRecordPresenter.ezv = new ArrayList();
    }

    @Inject
    FlightRecordPresenter() {
        this.needUpdate = true;
        this.eAW = 0;
        this.eAX = false;
        this.eAY = new Object();
        this.eBc = new ArrayList();
        this.eBe = new ArrayList();
        this.eBh = 0;
        this.eBi = 0;
        this.eBf = UserDataRepository.getInstance();
        User user0 = this.eBf.ahv();
        if(user0 != null) {
            this.eAV = user0.ZX();
            this.cUb = this.eBf.ahC();
        }
        this.mCompositeDisposable = new CompositeDisposable();
        this.eAX = PreferencesUtil.getBoolean("key_flight_record_sync_wifi", false);
    }

    private Observable Cc(List list0) {

        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.12 implements BooleanSupplier {
            final FlightRecordPresenter eBj;
            final List eBl;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.12(FlightRecordPresenter flightRecordPresenter0, List list0) {
            }

            @Override  // io.reactivex.functions.BooleanSupplier
            public boolean getAsBoolean() throws Exception {
                return this.eBl.isEmpty();
            }
        }


        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.13 implements Predicate {
            final FlightRecordPresenter eBj;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.13(FlightRecordPresenter flightRecordPresenter0) {
            }

            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadingModel downloadingModel0) throws Exception {
            }

            @Override  // io.reactivex.functions.Predicate
            public boolean test(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.14 implements Consumer {
            final FlightRecordPresenter eBj;
            final List eBl;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.14(FlightRecordPresenter flightRecordPresenter0, List list0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadingModel downloadingModel0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DownloadingModel)object0));
            }
        }


        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.15 implements Function {
            final FlightRecordPresenter eBj;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.15(FlightRecordPresenter flightRecordPresenter0) {
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecordInfo recordInfo0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((RecordInfo)object0));
            }
        }


        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.16 implements ObservableOnSubscribe {
            final FlightRecordPresenter eBj;
            final List eBl;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.16(FlightRecordPresenter flightRecordPresenter0, List list0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    private void IIlllll(Integer integer0) throws Exception {
    }

    private static boolean IIllllll(Integer integer0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public void Illll(List list0) {
    }

    private void Mmmm(List list0) throws Exception {
    }

    private void Mmmmm(List list0) throws Exception {
    }

    private void Mmmmmm(List list0) throws Exception {
        this.eBg.i(70, 100);
    }

    private ObservableSource Mmmmmmm(List list0) throws Exception {
    }

    private Observable Mmmmmmmm(List list0) {
        return Observable.create(new -..Lambda.FlightRecordPresenter.8-aFutj_5m3DcOEs2egrwj1Qvos(this, list0)).flatMap(new -..Lambda.FlightRecordPresenter.uGyjQBRw7sQZJCf2MkOA04ZqWBE(this)).subscribeOn(Schedulers.ekL());
    }

    private Observable Mmmmmmmmm(List list0) {
    }

    private Observable Mmmmmmmmmm(List list0) {
        return this.eAD.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.eBe).map(new -..Lambda.FlightRecordPresenter.7OLvq6I11uRykOvVC1QUvwUKMBY(this, list0));
    }

    private Observable Mmmmmmmmmmm(List list0) {

        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.17 implements BooleanSupplier {
            final FlightRecordPresenter eBj;
            final List eBm;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.17(FlightRecordPresenter flightRecordPresenter0, List list0) {
            }

            @Override  // io.reactivex.functions.BooleanSupplier
            public boolean getAsBoolean() throws Exception {
            }
        }


        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.18 implements Predicate {
            final FlightRecordPresenter eBj;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.18(FlightRecordPresenter flightRecordPresenter0) {
            }

            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadingModel downloadingModel0) throws Exception {
            }

            @Override  // io.reactivex.functions.Predicate
            public boolean test(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.19 implements Consumer {
            final FlightRecordPresenter eBj;
            final List eBm;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.19(FlightRecordPresenter flightRecordPresenter0, List list0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadingModel downloadingModel0) throws Exception {
                int v = FlightRecordPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eBj) - this.eBm.size();
                int v1 = FlightRecordPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eBj);
                this.eBj.eBg.k(v, v1);
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.20 implements Function {
            final FlightRecordPresenter eBj;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.20(FlightRecordPresenter flightRecordPresenter0) {
            }

            public ObservableSource Wwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.21 implements ObservableOnSubscribe {
            final FlightRecordPresenter eBj;
            final List eBm;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.21(FlightRecordPresenter flightRecordPresenter0, List list0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    private static UserLevelModel QQOOOOOOOOO(Throwable throwable0) throws Exception {
    }

    private FlightOverviewModel Wwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    private AircraftRecord Wwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) throws Exception {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPresenter flightRecordPresenter0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPresenter flightRecordPresenter0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {

        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.7 implements Consumer {
            final FlightRecordPresenter eBj;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.7() {
                FlightRecordPresenter.this = flightRecordPresenter0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                Boolean boolean0 = (Boolean)object0;
            }
        }


        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.8 implements SingleOnSubscribe {
            final FlightRecordPresenter eBj;
            final FlightRecordInfoModel eBo;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.8(FlightRecordPresenter flightRecordPresenter0, FlightRecordInfoModel flightRecordInfoModel0) {
            }

            @Override  // io.reactivex.SingleOnSubscribe
            public void subscribe(SingleEmitter singleEmitter0) throws Exception {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPresenter flightRecordPresenter0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPresenter flightRecordPresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, ObservableEmitter observableEmitter0) throws Exception {
        long v3;
        if(this.eBe != null && !this.eBe.isEmpty()) {
            int v = this.eAD.afh().timeInSeconds();
            long v1 = System.currentTimeMillis();
            SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat("yyyy-MM-dd_[HH-mm-ss]", Locale.US);
            int v2 = this.eBd == null || (this.eBd.isEmpty()) ? 0 : 1;
            List list1 = this.eAD.O0000000(this.eAV);
            for(Object object0: this.eBe) {
                RecordInfo recordInfo0 = (RecordInfo)object0;
                if(list1 == null || (list1.contains(recordInfo0.mFileName)) || v2 != 0 && (this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(recordInfo0))) {
                    continue;
                }
                if(v == 0) {
                    list0.add(recordInfo0);
                    continue;
                }
                try {
                    String s = recordInfo0.mFileName.substring(16);
                    v3 = simpleDateFormat0.parse(s.substring(0, s.indexOf(".txt"))).getTime();
                }
                catch(Exception unused_ex) {
                    v3 = v1;
                }
                if((v1 - v3) / 1000L > ((long)v)) {
                    continue;
                }
                list0.add(recordInfo0);
            }
        }
        observableEmitter0.onNext(list0);
        observableEmitter0.onComplete();
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPresenter flightRecordPresenter0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
        List list1 = this.eBd;
        if(list1 != null) {
            list1.clear();
        }
        if(list0 != null && !list0.isEmpty()) {
            this.eAW = list0.size();
            int v = this.eAD.afh().timeInSeconds();
            long v1 = System.currentTimeMillis();
            for(Object object0: list0) {
                FlightRecordInfoModel flightRecordInfoModel0 = (FlightRecordInfoModel)object0;
                if(flightRecordInfoModel0 == null || flightRecordInfoModel0.jfb == 0L) {
                    continue;
                }
                if((z) && flightRecordInfoModel0.cTE() == 0 && v != 0 && (v1 - flightRecordInfoModel0.jfb) / 1000L > ((long)v)) {
                    this.eAD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightRecordInfoModel0);
                    continue;
                }
                Object object1 = this.eAY;
                synchronized(object1) {
                    this.eBd.add(flightRecordInfoModel0);
                }
                this.Wwwwwwwwwwwwwwwwwwww(flightRecordInfoModel0);
                continue;
            }
        }
        return FlightRecordPresenter.ezv;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserLevelModel userLevelModel0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPresenter flightRecordPresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0, DJIRegeocodeResult dJIRegeocodeResult0) {
        if(dJIRegeocodeResult0 != null && !TextUtils.isEmpty(dJIRegeocodeResult0.getCity())) {
            flightRecordInfoModel0.area = dJIRegeocodeResult0.getCountry();
            flightRecordInfoModel0.city = dJIRegeocodeResult0.getCity();
            flightRecordInfoModel0.street = dJIRegeocodeResult0.getStreet();
            flightRecordInfoModel0.jeU = dJIRegeocodeResult0.getSubStreet();
            LogUtil.e((flightRecordInfoModel0.area + " " + flightRecordInfoModel0.city + " " + flightRecordInfoModel0.street + " " + flightRecordInfoModel0.jeU), new Object[0]);
            RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_flight_record_location_update", flightRecordInfoModel0);
            this.eAD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightRecordInfoModel0).subscribe();
        }
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicInteger atomicInteger0) throws Exception {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPresenter flightRecordPresenter0, int v) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Integer integer0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, Boolean boolean0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicInteger atomicInteger0, Boolean boolean0) throws Exception {
    }

    private Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AtomicInteger atomicInteger0, FlightRecordPageModel flightRecordPageModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPageModel flightRecordPageModel0) {
        List list0 = flightRecordPageModel0.getFileList();
        if(list0 != null && !list0.isEmpty()) {
            for(Object object0: list0) {
                RecordInfo recordInfo0 = (RecordInfo)object0;
                if(recordInfo0.mFileName == null || !recordInfo0.mFileName.startsWith("DJIFlightRecord_")) {
                    continue;
                }
                this.eBe.add(recordInfo0);
            }
        }
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecordInfo recordInfo0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftRecord aircraftRecord0, FlightRecordInfoModel flightRecordInfoModel0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheTime flightRecordRepository$CacheTime0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPlacesClient dJIPlacesClient0) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, SortByKey flightRecordInfoModel$SortByKey0, boolean z, boolean z1) {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public List aPA() {
        return FlightRecordPresenter.ezv;
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public void aPB() {

        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.10 implements Consumer {
            final FlightRecordPresenter eBj;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.10(FlightRecordPresenter flightRecordPresenter0) {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.accept(((Throwable)object0));
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.11 implements Action {
            final FlightRecordPresenter eBj;
            final AtomicInteger eBk;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.11(FlightRecordPresenter flightRecordPresenter0, AtomicInteger atomicInteger0) {
            }

            @Override  // io.reactivex.functions.Action
            public void run() throws Exception {
            }
        }


        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.9 implements Consumer {
            final FlightRecordPresenter eBj;
            final AtomicInteger eBk;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.9(FlightRecordPresenter flightRecordPresenter0, AtomicInteger atomicInteger0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadingModel downloadingModel0) throws Exception {
                DJILog.save("upload1", "onConsumer=" + downloadingModel0.isSuccess());
                if(downloadingModel0.isSuccess()) {
                    int v = this.eBk.get() + 1;
                    this.eBk.set(v);
                }
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public boolean aPC() {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public void aPD() {

        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.5 implements ObservableOnSubscribe {
            final FlightRecordPresenter eBj;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.5(FlightRecordPresenter flightRecordPresenter0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public void aPE() {

        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.6 implements ObservableOnSubscribe {
            final FlightRecordPresenter eBj;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.6(FlightRecordPresenter flightRecordPresenter0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public boolean aPF() {
        return this.eAZ != null && !this.eAZ.isDisposed();
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public boolean aPG() {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public void aPH() {
    }

    private void aQk() {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.eAD.O000000(this.eBf.ahv().ZX()).observeOn(AndroidSchedulers.eiu()).onErrorReturn(-..Lambda.FlightRecordPresenter.-DwRc9nhL7AuopS_xwXxsz2nTxY.INSTANCE).subscribe(new -..Lambda.FlightRecordPresenter.o4IScLFroKWglnXCIVEB5aa7Q9c(this)));
    }

    private void aQl() {
    }

    private Observable aQm() {
    }

    private Observable aQn() {
    }

    private Observable aQo() {
    }

    private void aQp() {
    }

    private Observable aQq() {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public CacheTime afh() {
    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public void fZ(boolean z) {

        class com.dji.industry.pilot.flightrecord.FlightRecordPresenter.1 implements Consumer {
            final FlightRecordPresenter eBj;

            com.dji.industry.pilot.flightrecord.FlightRecordPresenter.1(FlightRecordPresenter flightRecordPresenter0) {
            }

            public void Mmm(List list0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightrecord.FlightRecordContract$Presenter
    public void ga(boolean z) {
    }

    private Observable gf(boolean z) {
        return Observable.combineLatest(this.aQo().doOnNext(new Consumer() {
            final FlightRecordPresenter eBj;

            public void Mmm(List list0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Mmm(((List)object0));
            }
        }).map(new Function(z) {
            final FlightRecordPresenter eBj;
            final boolean eBn;

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.apply(((List)object0));
            }

            public List apply(List list0) throws Exception {
                return this.eBj.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, this.eBn);
            }
        }).map(new Function() {
            final FlightRecordPresenter eBj;

            {
                FlightRecordPresenter.this = flightRecordPresenter0;
                super();
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public List apply(List list0) throws Exception {
                return FlightRecordPresenter.this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(list0, null);
            }
        }), this.aQn(), new -..Lambda.FlightRecordPresenter.qL9QgWURdxEhO0OQF22Yty3YPDQ(this)).observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(FlightRecordPresenter.ezv);
    }

    private void ix(String s) throws Exception {
    }

    public static UserLevelModel lambda$-DwRc9nhL7AuopS_xwXxsz2nTxY(Throwable throwable0) {
        return FlightRecordPresenter.QQOOOOOOOOO(throwable0);
    }

    public static ObservableSource lambda$18lGEwHiQn9wA3pZ9NMJAyskxRU(FlightRecordPresenter flightRecordPresenter0, List list0, List list1, Boolean boolean0) {
    }

    public static void lambda$2mOU8A0EIaouG0SYwvlk--GJgZo(FlightRecordPresenter flightRecordPresenter0, String s) {
    }

    public static boolean lambda$37NVLF2Cq0gv6iXRSHM2BoSpcD8(Integer integer0) {
    }

    public static List lambda$7OLvq6I11uRykOvVC1QUvwUKMBY(FlightRecordPresenter flightRecordPresenter0, List list0, List list1) {
    }

    public static void lambda$7kmJXJWeRbRUHpWENJmSXDt2WTM(FlightRecordPresenter flightRecordPresenter0, List list0) {
    }

    public static void lambda$8-aFutj_5m3DcOEs2egrwj1Qvos(FlightRecordPresenter flightRecordPresenter0, List list0, ObservableEmitter observableEmitter0) {
        flightRecordPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, observableEmitter0);
    }

    public static ObservableSource lambda$HyoYAQ0oGVl1atuIO-UQlHtxoUk(FlightRecordPresenter flightRecordPresenter0, List list0, Integer integer0) {
    }

    public static ObservableSource lambda$Iav7okXXk5cIiFu57RQr6esXIss(FlightRecordPresenter flightRecordPresenter0, List list0, List list1) {
    }

    public static void lambda$M12OvkbEM6xcTtGRtXkPrDTnf6I(FlightRecordPresenter flightRecordPresenter0, List list0) {
    }

    public static void lambda$QgNMwI_6_-J5OQbBXkBtjh9We7o(FlightRecordPresenter flightRecordPresenter0, Integer integer0) {
    }

    public static void lambda$XIIiRbGCQnN7xONzjeD72peLq9c(FlightRecordPresenter flightRecordPresenter0, Boolean boolean0) {
    }

    public static ObservableSource lambda$bk0cH-wEnVhcJd7Gv1w-ej4fvc8(FlightRecordPresenter flightRecordPresenter0, AtomicInteger atomicInteger0, Boolean boolean0) {
    }

    public static void lambda$dA_MB2rxZHlxdI4x-2D01xxBVtM(FlightRecordPresenter flightRecordPresenter0, FlightRecordInfoModel flightRecordInfoModel0, DJIRegeocodeResult dJIRegeocodeResult0) {
    }

    public static void lambda$dNaukhqWRnqpb6lMvs_Nyx0gGT0(FlightRecordPresenter flightRecordPresenter0, List list0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$gp68D-4eoS4QJjxfe8vylIYmFGA(FlightRecordPresenter flightRecordPresenter0, Boolean boolean0) {
    }

    public static void lambda$iFAEL7NRiQtKF-GWYzf_3DL53oU(FlightRecordPresenter flightRecordPresenter0, List list0) {
    }

    public static Integer lambda$iiP_Hng_Y__ai2SRgYsYwcKUs2k(FlightRecordPresenter flightRecordPresenter0, AtomicInteger atomicInteger0, FlightRecordPageModel flightRecordPageModel0) {
    }

    public static ObservableSource lambda$mikO2wDJPNFgG0ZbxMAKvIWqyUg(FlightRecordPresenter flightRecordPresenter0, List list0) {
    }

    public static void lambda$o4IScLFroKWglnXCIVEB5aa7Q9c(FlightRecordPresenter flightRecordPresenter0, UserLevelModel userLevelModel0) {
    }

    public static List lambda$qL9QgWURdxEhO0OQF22Yty3YPDQ(FlightRecordPresenter flightRecordPresenter0, List list0, List list1) {
    }

    public static Observable lambda$uGyjQBRw7sQZJCf2MkOA04ZqWBE(FlightRecordPresenter flightRecordPresenter0, List list0) {
    }

    public static boolean lambda$vz2h0zL-LZPzdHvE84BK7qEpcps(AtomicInteger atomicInteger0) {
    }

    public static void lambda$zoJkZIXuxath1x6pV-2qm5I_Qcw(FlightRecordPresenter flightRecordPresenter0, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    private void sometimesNaive(Boolean boolean0) throws Exception {
    }

    private void tooSimple(Boolean boolean0) throws Exception {
    }

    private void tooYoung(Boolean boolean0) throws Exception {
    }
}

