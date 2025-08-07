package com.dji.industry.pilot.flightbase.checklist;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.domain.model.AircraftModel;
import io.reactivex.Observable;

public interface CheckListContract {
    public interface Presenter extends BasePresenter {
        AircraftModel acj();

        boolean acq();

        Observable adA();

        Observable adk();

        Observable adv();

        Observable adw();

        Observable adx();

        boolean ady();

        Observable adz();

        Observable aen();

        boolean aok();

        boolean aol();

        boolean aom();

        float ash();

        Observable asi();

        Observable asj();

        Observable ask();

        void asl();

        boolean asm();

        Observable kH(int arg1);

        Observable mL(int arg1);

        Observable mM(int arg1);
    }

    public interface View extends BaseView {
        void Kkkkkkkkkkkkkkkkkkk(String arg1, int arg2);

        void Kkkkkkkkkkkkkkkkkkkk(String arg1, int arg2);

        void mN(int arg1);

        void mO(int arg1);

        void mP(int arg1);
    }

}

