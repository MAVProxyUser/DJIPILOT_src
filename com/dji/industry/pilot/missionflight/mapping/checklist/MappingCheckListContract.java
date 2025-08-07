package com.dji.industry.pilot.missionflight.mapping.checklist;

import com.dji.industry.pilot.missionflight.common.checklist.MissionCheckListItemModel;
import dji.common.flightcontroller.LocationCoordinate3D;
import java.util.List;

public interface MappingCheckListContract {
    public interface Presenter {
        void L(int arg1, int arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1);

        void onStart();

        void onStop();

        void sy(int arg1);

        void sz(int arg1);
    }

    public interface View {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionCheckListItemModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionCheckListItemModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionCheckListItemModel arg1);

        void ab(List arg1);

        void bpa();

        void bpb();

        void bpc();

        void bpd();

        void bpe();

        void bpf();

        void iW(boolean arg1);

        void iX(boolean arg1);

        void sA(int arg1);
    }

}

