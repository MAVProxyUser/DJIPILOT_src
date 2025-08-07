package com.dji.industry.pilot.data.repository.impl;

import android.graphics.Bitmap;
import android.util.Log;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pilot.data.cache.dao.DaoSession;
import com.dji.industry.pilot.data.mock.UserLevelModel;
import com.dji.industry.pilot.data.model.FlightOverviewModel;
import com.dji.industry.pilot.data.model.FlightRecordPageModel;
import com.dji.industry.pilot.data.repository.FlightRecordRepository.CacheTime;
import com.dji.industry.pilot.data.repository.FlightRecordRepository;
import com.dji.industry.pilot.data.service.FlightRecordService;
import com.dji.industry.pilot.data.service.dto.FlightLevelObject;
import com.dji.industry.pilot.data.service.dto.FlightOverviewListObject;
import com.dji.industry.pilot.data.service.dto.FlightOverviewRangeObject;
import com.dji.industry.pilot.data.service.dto.FlightRecordPageObject;
import com.dji.industry.pilot.domain.model.Diagnostics;
import com.dji.industry.pilot.domain.model.DownloadingModel;
import dji.fr.logic.FREngine;
import dji.fr.model.PopViewItem.ErrorModel;
import dji.fr.model.PopViewItem.MessageType;
import dji.fr.parse.logic.FlightRecordInfoModel.SortByKey;
import dji.fr.parse.logic.FlightRecordInfoModel;
import dji.fr.parse.logic.FlightRecordModelParser;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.Scheduler;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.List;
import okhttp3.ResponseBody;

public class FlightRecordDataRepository extends NetworkDataRepository implements FlightRecordRepository {
    private DaoSession cCK;
    private static final String cQV;
    private static final String cQW;
    private static final String cQX;
    private static final String cQY;
    private static final String cQZ;
    private static final String cRa;
    private String cRb;
    private String cRc;
    private FilenameFilter cRd;
    private CacheTime cRe;
    private FlightRecordService cRf;
    private Scheduler cRg;

    private static boolean IIllllllll(List list0) throws Exception {
        return list0.isEmpty() ^ 1;
    }

    private List IIlllllllll(List list0) throws Exception {
    }

    private static List Il(List list0) throws Exception {
    }

    private void Ill(List list0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public void Illll(List list0) {
    }

    private static void Illlllllllllllllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    private String Kkkkkkkkkkkkkkkk(byte[] arr_b) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public Observable Kkkkkkkkkkkkkkkkkkkkkkkkk(String s, int v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public Observable O0000(String s, String s1) {

        class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.10 implements Function {
            final FlightRecordDataRepository cRh;

            com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.10(FlightRecordDataRepository flightRecordDataRepository0) {
            }

            public DownloadingModel Wwwwwwwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwwwwwwww(((Throwable)object0));
            }
        }


        class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.11 implements Function {
            final String bcR;
            final FlightRecordDataRepository cRh;

            com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.11(String s) {
                FlightRecordDataRepository.this = flightRecordDataRepository0;
                this.bcR = s;
                super();
            }

            public ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResponseBody responseBody0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.9 implements Consumer {
            final FlightRecordDataRepository cRh;

            com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.9(FlightRecordDataRepository flightRecordDataRepository0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DownloadingModel downloadingModel0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DownloadingModel)object0));
            }
        }

    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public Observable O000000(long v) {

        class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.7 implements Function {
            final FlightRecordDataRepository cRh;

            com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.7(FlightRecordDataRepository flightRecordDataRepository0) {
            }

            public UserLevelModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightLevelObject flightLevelObject0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public List O0000000(long v) {
        Throwable throwable1;
        Exception exception1;
        BufferedReader bufferedReader0;
        List list0 = new ArrayList();
        File file0 = new File(this.OO0000000(v));
        if(file0.exists()) {
            try {
                bufferedReader0 = new BufferedReader(new FileReader(file0));
            }
            catch(Exception exception0) {
                bufferedReader0 = null;
                exception1 = exception0;
                goto label_19;
            }
            catch(Throwable throwable0) {
                bufferedReader0 = null;
                throwable1 = throwable0;
                goto label_23;
            }
            try {
                while(true) {
                    String s = bufferedReader0.readLine();
                    if(s == null) {
                        goto label_27;
                    }
                    list0.add(s.replace('\n', ' ').trim());
                }
            }
            catch(Exception exception1) {
                try {
                label_19:
                    exception1.printStackTrace();
                    if(bufferedReader0 == null) {
                        return list0;
                    }
                    goto label_27;
                }
                catch(Throwable throwable1) {
                }
            }
            catch(Throwable throwable1) {
            }
        label_23:
            if(bufferedReader0 != null) {
                try {
                    bufferedReader0.close();
                }
                catch(Exception unused_ex) {
                }
            }
            throw throwable1;
            try {
            label_27:
                bufferedReader0.close();
            }
            catch(Exception unused_ex) {
            }
            return list0;
        }
        return list0;
    }

    private void OO000000(long v) {
    }

    private String OO0000000(long v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public void Www(Bitmap bitmap0) {
    }

    public Observable Wwwwwwwwwwwwwwwww(String s, String s1, String s2) {
    }

    public Observable Wwwwwwwwwwwwwwwwww(String s, String s1, String s2) {
    }

    private Observable Wwwwwwwwwwwwwwwwwww(String s, String s1, String s2) {

        class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.8 implements ObservableOnSubscribe {
            final String bcR;
            final FlightRecordDataRepository cRh;
            final String cRq;
            final String val$filePath;

            com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.8(FlightRecordDataRepository flightRecordDataRepository0, String s, String s1, String s2) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {

                class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.8.1 implements Consumer {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.8 cRr;

                    com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.8.1(ObservableEmitter observableEmitter0) {
                        com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.8.this = flightRecordDataRepository$80;
                        this.cBN = observableEmitter0;
                        super();
                    }

                    @Override  // io.reactivex.functions.Consumer
                    public void accept(Object object0) throws Exception {
                    }
                }


                class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.8.2 implements Consumer {
                    final ObservableEmitter cBN;
                    final com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.8 cRr;

                    com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.8.2(com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.8 flightRecordDataRepository$80, ObservableEmitter observableEmitter0) {
                    }

                    @Override  // io.reactivex.functions.Consumer
                    public void accept(Object object0) throws Exception {
                    }

                    public void accept(Throwable throwable0) throws Exception {
                        Log.e("upload", "uploadZip error:" + throwable0.getMessage());
                        if(!this.cBN.isDisposed()) {
                            this.cBN.onError(throwable0);
                        }
                    }
                }

            }
        }

    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwww(double f, double f1) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) {

        class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.14 implements ObservableOnSubscribe {
            final FlightRecordDataRepository cRh;
            final ArrayList cRk;

            com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.14(FlightRecordDataRepository flightRecordDataRepository0, ArrayList arrayList0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, ObservableEmitter observableEmitter0) throws Exception {
        DownloadingModel downloadingModel0 = new DownloadingModel();
        if(FlightRecordDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, new -..Lambda.FlightRecordDataRepository.ped6PBBjKDyrEbOeFqUOrC3Pc4Q(observableEmitter0, downloadingModel0)) == null) {
            downloadingModel0.cB(false);
            downloadingModel0.cS("File not found");
            observableEmitter0.onNext(downloadingModel0);
            observableEmitter0.onComplete();
        }
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, String s) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightOverviewModel flightOverviewModel0) {

        class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.4 implements ObservableOnSubscribe {
            final FlightRecordDataRepository cRh;
            final FlightOverviewModel cRm;

            com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.4(FlightRecordDataRepository flightRecordDataRepository0, FlightOverviewModel flightOverviewModel0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, String s) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, List list0) throws Exception {
        return list0 == null || (list0.isEmpty()) ? Observable.just(Boolean.valueOf(false)) : this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, list0);
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordDataRepository flightRecordDataRepository0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, String s) {

        class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.13 implements ObservableOnSubscribe {
            final FlightRecordDataRepository cRh;
            final long cRj;

            com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.13(FlightRecordDataRepository flightRecordDataRepository0, long v) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {

        class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.12 implements ObservableOnSubscribe {
            final FlightRecordDataRepository cRh;
            final FlightRecordInfoModel cRi;

            com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.12(FlightRecordDataRepository flightRecordDataRepository0, FlightRecordInfoModel flightRecordInfoModel0) {
            }

            @Override  // io.reactivex.ObservableOnSubscribe
            public void subscribe(ObservableEmitter observableEmitter0) throws Exception {
            }
        }

    }

    static FlightRecordService Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordDataRepository flightRecordDataRepository0) {
        return flightRecordDataRepository0.cRf;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DownloadingModel downloadingModel0, long v, long v1, boolean z) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, List list0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0) {
        FlightRecordModelParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pandora.getContext(), flightRecordInfoModel0);
    }

    static DaoSession Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordDataRepository flightRecordDataRepository0) {
    }

    private static FlightRecordPageModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPageObject flightRecordPageObject0) throws Exception {
        return flightRecordPageObject0.toModel();
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, Boolean boolean0) throws Exception {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightOverviewListObject flightOverviewListObject0) throws Exception {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightOverviewRangeObject flightOverviewRangeObject0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel flightRecordInfoModel0, ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0, DownloadingModel downloadingModel0, long v, long v1, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, ObservableEmitter observableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, FlightRecordInfoModel flightRecordInfoModel0) {

        class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.5 implements Consumer {
            final FlightRecordDataRepository cRh;
            final FlightRecordInfoModel cRn;
            final int cRo;

            com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.5(FlightRecordDataRepository flightRecordDataRepository0, FlightRecordInfoModel flightRecordInfoModel0, int v) {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
                this.cRn.FH(this.cRo);
                FlightRecordModelParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pandora.getContext(), this.cRn);
            }
        }


        class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.6 implements Action {
            final FlightRecordDataRepository cRh;
            final String cRp;

            com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.6(String s) {
                FlightRecordDataRepository.this = flightRecordDataRepository0;
                this.cRp = s;
                super();
            }

            @Override  // io.reactivex.functions.Action
            public void run() throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheTime flightRecordRepository$CacheTime0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Diagnostics diagnostics0) {
        FREngine fREngine0 = FREngine.getInstance();
        if(fREngine0 != null && (FREngine.cTt())) {
            ErrorModel popViewItem$ErrorModel0 = new ErrorModel();
            switch(com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.15.cRl[diagnostics0.apg().ordinal()]) {
                case 1: {
                    popViewItem$ErrorModel0.jeh = MessageType.NOTIFY;
                    break;
                }
                case 2: 
                case 3: {
                    popViewItem$ErrorModel0.jeh = MessageType.WARNING;
                    break;
                }
                case 4: {
                    popViewItem$ErrorModel0.jeh = MessageType.DANGEROUS;
                    break;
                }
                default: {
                    popViewItem$ErrorModel0.jeh = MessageType.NONE;
                }
            }
            if(diagnostics0.getReason() != null) {
                popViewItem$ErrorModel0.jel = diagnostics0.getReason();
            }
            if(diagnostics0.getSolution() != null) {
                popViewItem$ErrorModel0.jen = diagnostics0.getSolution();
            }
            fREngine0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(popViewItem$ErrorModel0);
        }
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, SortByKey flightRecordInfoModel$SortByKey0) {
        FlightRecordModelParser.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, flightRecordInfoModel$SortByKey0);
        FlightRecordModelParser.fh(list0);
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, SortByKey flightRecordInfoModel$SortByKey0, boolean z, boolean z1) {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public CacheTime afh() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public Observable afi() {

        class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.1 implements SingleOnSubscribe {
            final FlightRecordDataRepository cRh;

            com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.1(FlightRecordDataRepository flightRecordDataRepository0) {
            }

            @Override  // io.reactivex.SingleOnSubscribe
            public void subscribe(SingleEmitter singleEmitter0) throws Exception {
            }
        }


        class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.2 implements Predicate {
            final FlightRecordDataRepository cRh;

            com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.2(FlightRecordDataRepository flightRecordDataRepository0) {
            }

            public boolean IIlllllll(List list0) throws Exception {
            }

            @Override  // io.reactivex.functions.Predicate
            public boolean test(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public Observable afj() {
        return Observable.create(-..Lambda.FlightRecordDataRepository.MGBOv9Yyrme1yk52kKJsZHTFkRI.INSTANCE).subscribeOn(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public int afk() {
    }

    @Override  // com.dji.industry.pilot.data.repository.FlightRecordRepository
    public Observable eU(String s) {

        class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.3 implements SingleOnSubscribe {
            final FlightRecordDataRepository cRh;

            com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.3(FlightRecordDataRepository flightRecordDataRepository0) {
            }

            @Override  // io.reactivex.SingleOnSubscribe
            public void subscribe(SingleEmitter singleEmitter0) throws Exception {
            }
        }

    }

    public static void lambda$5FRMz0M_rRlw4MSh-csVVjiMwpM(FlightRecordDataRepository flightRecordDataRepository0, String s, String s1, ObservableEmitter observableEmitter0) {
    }

    public static List lambda$Bugs3ANR431QMoHqW8E64j48PUw(FlightRecordDataRepository flightRecordDataRepository0, List list0) {
        return flightRecordDataRepository0.IIlllllllll(list0);
    }

    public static void lambda$MGBOv9Yyrme1yk52kKJsZHTFkRI(ObservableEmitter observableEmitter0) {
    }

    public static boolean lambda$PPG-EeI7cVltTUWVMVkqudkGibQ(List list0) {
    }

    public static List lambda$WheOPXlA4oWGvC22nAfFB-FbQ28(FlightRecordDataRepository flightRecordDataRepository0, FlightOverviewListObject flightOverviewListObject0) {
    }

    public static boolean lambda$XOeCwKENFChzwgZmqQk1Zxy9MNo(File file0, String s) {
    }

    public static void lambda$_zQ-PyFX8ZJU7Bm-MSBTnn1Bmw4(ObservableEmitter observableEmitter0, DownloadingModel downloadingModel0, long v, long v1, boolean z) {
    }

    public static FlightRecordPageModel lambda$aAnZ7Y37R2t0tpipIR4wHLt5myc(FlightRecordPageObject flightRecordPageObject0) {
    }

    public static ObservableSource lambda$kaL3QM4P3BbD23tXBFD56Hs4q9A(FlightRecordDataRepository flightRecordDataRepository0, long v, Boolean boolean0) {
        return flightRecordDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, boolean0);
    }

    public static List lambda$pVXJDD7UytYEx9kVzZhHLhWLgzw(List list0) {
    }

    public static void lambda$ped6PBBjKDyrEbOeFqUOrC3Pc4Q(ObservableEmitter observableEmitter0, DownloadingModel downloadingModel0, long v, long v1, boolean z) {
    }

    public static void lambda$rf8Wbfv89KlqYbXfEErs8wkvN6w(FlightRecordInfoModel flightRecordInfoModel0, ObservableEmitter observableEmitter0) {
    }

    public static ObservableSource lambda$ruF401TBe317lD_t8b1A4DKrfzY(FlightRecordDataRepository flightRecordDataRepository0, String s, List list0) {
    }

    public static List lambda$tClqGL656Gf_fZbE5X0z96jKY6s(FlightRecordDataRepository flightRecordDataRepository0, FlightOverviewRangeObject flightOverviewRangeObject0) {
    }

    class com.dji.industry.pilot.data.repository.impl.FlightRecordDataRepository.15 {
        static final int[] cRl;

        static {
        }
    }

}

