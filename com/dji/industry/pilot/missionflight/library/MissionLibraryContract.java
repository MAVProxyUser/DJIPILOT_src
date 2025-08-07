package com.dji.industry.pilot.missionflight.library;

import androidx.lifecycle.DefaultLifecycleObserver;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionDialogUtil.DialogCompletionCallback;
import java.util.List;

public interface MissionLibraryContract {
    public interface Presenter extends DefaultLifecycleObserver {
        void D(List arg1);

        void E(List arg1);

        void F(List arg1);

        void G(int arg1, int arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, String arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType arg1, String arg2);

        void bme();

        void bmf();

        void bmg();

        void jD(String arg1);

        void jE(String arg1);
    }

    public interface View {
        void A(List arg1);

        void B(List arg1);

        void C(List arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogCompletionCallback arg1, DialogCompletionCallback arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, DialogCompletionCallback arg2, DialogCompletionCallback arg3);

        void blW();

        void jA(String arg1);

        void jz(String arg1);
    }

}

