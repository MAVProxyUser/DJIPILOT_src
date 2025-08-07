package com.dji.industry.pilot.diagnostic.log.contract;

import android.content.Context;
import com.dji.diagnostic.log.manager.model.LogRecord;
import com.dji.diagnostic.log.manager.model.UploadStatus;
import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import java.util.List;

public interface LogLocalRecordContract {
    public interface Presenter extends BasePresenter {
        void QQO(List arg1);

        void Sssssssssss(List arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context arg1, List arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord arg1);

        void amF();

        void amG();

        boolean amH();
    }

    public interface View extends BaseView {
        void Ssssssssss(List arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, List arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord arg1, int arg2, int arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord arg1, UploadStatus arg2);

        void amI();

        void amJ();

        void ca(boolean arg1);
    }

}

