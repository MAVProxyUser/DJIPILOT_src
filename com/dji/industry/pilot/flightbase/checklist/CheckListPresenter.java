package com.dji.industry.pilot.flightbase.checklist;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.AircraftModel;
import com.dji.industry.pilot.domain.model.CompassCalibrationStatus;
import com.dji.industry.pilot.domain.model.IMUState;
import com.dji.industry.pilot.domain.model.LogicMessage.Type;
import com.dji.industry.pilot.domain.model.LogicMessage;
import com.dji.industry.pilot.domain.model.RCMappingStyle;
import dji.keysdk.DJIKey;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.List;

public class CheckListPresenter implements KeyView, Presenter {
    protected FlightControllerInteractor csP;
    private KeyPresenter drg;
    private View dsO;
    protected RemoteControllerInteractor dsQ;
    protected GimbalInteractor dsR;
    private int dsS;
    private DJIKey dsT;
    protected AircraftInteractor mAircraftInteractor;
    private CompositeDisposable mCompositeDisposable;

    public CheckListPresenter(View checkListContract$View0, FlightControllerInteractor flightControllerInteractor0, RemoteControllerInteractor remoteControllerInteractor0, AircraftInteractor aircraftInteractor0, GimbalInteractor gimbalInteractor0) {
    }

    private void Illlllllllllll(Integer integer0) throws Exception {
    }

    private static boolean Illllllllllllll(Integer integer0) throws Exception {
    }

    private static Integer Illlllllllllllll(Integer integer0) throws Exception {
    }

    private static LogicMessage Ooooooooo(List list0) throws Exception {
        return list0.isEmpty() ? new LogicMessage(Type.GOOD, "", null) : new LogicMessage(Type.ERROR, "", null);
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CheckListPresenter checkListPresenter0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogicMessage logicMessage0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CheckListPresenter checkListPresenter0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CheckListPresenter checkListPresenter0, LogicMessage logicMessage0) {
        return checkListPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logicMessage0);
    }

    private static LogicMessage Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogicMessage logicMessage0, LogicMessage logicMessage1) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public AircraftModel acj() {
    }

    private Observable acl() {

        class com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.13 implements Function {
            final CheckListPresenter dsU;

            com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.13() {
                CheckListPresenter.this = checkListPresenter0;
                super();
            }

            public LogicMessage Wwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    private Observable acm() {

        class com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.14 implements Function {
            final CheckListPresenter dsU;

            com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.14() {
                CheckListPresenter.this = checkListPresenter0;
                super();
            }

            public LogicMessage Wwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public boolean acq() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public Observable adA() {
        return this.csP.adA().observeOn(AndroidSchedulers.eiu()).onErrorReturn(new Function() {
            final CheckListPresenter dsU;

            {
                CheckListPresenter.this = checkListPresenter0;
                super();
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        });
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public Observable adk() {
        return this.csP.adk().observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(Integer.valueOf(120));
    }

    private Observable adr() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public Observable adv() {

        class com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.8 implements Function {
            final CheckListPresenter dsU;

            com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.8(CheckListPresenter checkListPresenter0) {
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
                LogUtil.e(("startCompassCalibration " + throwable0.getMessage()), new Object[0]);
                return Boolean.valueOf(false);
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public Observable adw() {
        return this.csP.adw().observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(Boolean.valueOf(false));
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public Observable adx() {

        class com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.15 implements Function {
            final CheckListPresenter dsU;

            com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.15(CheckListPresenter checkListPresenter0) {
            }

            public CompassCalibrationStatus Wwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public boolean ady() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public Observable adz() {

        class com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.9 implements Function {
            final CheckListPresenter dsU;

            com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.9(CheckListPresenter checkListPresenter0) {
            }

            public Boolean Wwwwwwwww(Throwable throwable0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwww(((Throwable)object0));
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public Observable aen() {
        return this.csP.aen().observeOn(AndroidSchedulers.eiu());
    }

    public Observable aoK() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public boolean aok() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public boolean aol() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public boolean aom() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public float ash() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public Observable asi() {

        class com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.6 implements Function {
            final CheckListPresenter dsU;

            com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.6(CheckListPresenter checkListPresenter0) {
            }

            public Integer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMappingStyle rCMappingStyle0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((RCMappingStyle)object0));
            }
        }


        class com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.7 implements Predicate {
            final CheckListPresenter dsU;

            com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.7(CheckListPresenter checkListPresenter0) {
            }

            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMappingStyle rCMappingStyle0) throws Exception {
            }

            @Override  // io.reactivex.functions.Predicate
            public boolean test(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public Observable asj() {

        class com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.11 implements Function {
            final CheckListPresenter dsU;

            com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.11(CheckListPresenter checkListPresenter0) {
            }

            public Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMUState iMUState0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public Observable ask() {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public void asl() {

        class com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.12 implements Consumer {
            final CheckListPresenter dsU;

            com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.12(CheckListPresenter checkListPresenter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public boolean asm() {
    }

    private Observable asq() {
    }

    private BiFunction asr() {
        return -..Lambda.CheckListPresenter.pYeGMflkK8MVOm7l_FTWAJlhdow.INSTANCE;
    }

    private Observable gn(String s) {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public Observable kH(int v) {
    }

    public static LogicMessage lambda$P0AxOLmVSZNeA_iZh6QdXb9b934(List list0) {
    }

    public static boolean lambda$aYkFUseBKmE5AFiQqAT60wHfTc8(Integer integer0) {
        return CheckListPresenter.Illllllllllllll(integer0);
    }

    public static Integer lambda$gHnRXGjPVgU0Y_7vKBz2f4NBcVI(Integer integer0) {
    }

    public static LogicMessage lambda$pYeGMflkK8MVOm7l_FTWAJlhdow(LogicMessage logicMessage0, LogicMessage logicMessage1) {
    }

    public static void lambda$swWWvOaLENyp6R55ZZ5cU5JJ0KM(CheckListPresenter checkListPresenter0, Integer integer0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public Observable mL(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.CheckListContract$Presenter
    public Observable mM(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {

        class com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.1 implements Consumer {
            final CheckListPresenter dsU;

            com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.1(CheckListPresenter checkListPresenter0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.2 implements Consumer {
            final CheckListPresenter dsU;

            com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.2(CheckListPresenter checkListPresenter0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.3 implements Consumer {
            final CheckListPresenter dsU;

            com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.3(CheckListPresenter checkListPresenter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogicMessage logicMessage0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.4 implements Consumer {
            final CheckListPresenter dsU;

            com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.4(CheckListPresenter checkListPresenter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogicMessage logicMessage0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LogicMessage)object0));
            }
        }


        class com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.5 implements Consumer {
            final CheckListPresenter dsU;

            com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.5(CheckListPresenter checkListPresenter0) {
            }

            public void Illllllllllll(Integer integer0) throws Exception {
            }

            @Override  // io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
                this.Illllllllllll(((Integer)object0));
            }
        }

    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if((this.dsT.equals(dJIKey0)) && (((Boolean)object0).booleanValue())) {
            this.mAircraftInteractor.acn();
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.checklist.CheckListPresenter.16 {
        static final int[] dsV;

        static {
        }
    }

}

