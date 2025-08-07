package com.dji.industry.pilot.diagnostic.hms.contract;

import androidx.paging.PagedList;
import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.diagnostic.hms.model.HmsModule;
import io.reactivex.Observable;
import java.util.Calendar;
import java.util.List;

public interface HmsExceptionRecordContract {
    public @interface DataSource {
    }

    public interface Presenter extends BasePresenter {
        void OO00000(List arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Calendar arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsModule arg1);

        List alf();

        List alg();

        List alh();

        HmsModule ali();

        int alj();

        Observable go(String arg1);

        void lr(int arg1);
    }

    public interface View extends BaseView {
        void OO0000000(List arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PagedList arg1);

        void Zzzzzzzz(int arg1, int arg2);

        void akU();

        void akV();

        void ln(int arg1);
    }

    public static final int ddE;
    public static final int ddF;

}

