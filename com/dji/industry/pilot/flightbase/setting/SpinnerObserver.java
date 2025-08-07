package com.dji.industry.pilot.flightbase.setting;

import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

public class SpinnerObserver implements Observer {
    private OnItemSelectedListener cpT;
    private SpinnerCell dMi;
    private int dMj;

    public SpinnerObserver(SpinnerCell spinnerCell0, int v, OnItemSelectedListener spinnerCell$OnItemSelectedListener0) {
        this.dMi = spinnerCell0;
        this.dMj = v;
        this.cpT = spinnerCell$OnItemSelectedListener0;
    }

    static SpinnerCell Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerObserver spinnerObserver0) {
    }

    static OnItemSelectedListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerObserver spinnerObserver0) {
    }

    private void aAv() {

        class com.dji.industry.pilot.flightbase.setting.SpinnerObserver.1 implements Runnable {
            final SpinnerObserver dMk;

            com.dji.industry.pilot.flightbase.setting.SpinnerObserver.1() {
                SpinnerObserver.this = spinnerObserver0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // io.reactivex.Observer
    public void onComplete() {
    }

    @Override  // io.reactivex.Observer
    public void onError(Throwable throwable0) {
    }

    public void onNext(Boolean boolean0) {
    }

    @Override  // io.reactivex.Observer
    public void onNext(Object object0) {
    }

    @Override  // io.reactivex.Observer
    public void onSubscribe(Disposable disposable0) {
    }
}

