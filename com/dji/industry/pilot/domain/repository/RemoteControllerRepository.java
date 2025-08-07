package com.dji.industry.pilot.domain.repository;

import com.dji.industry.pilot.domain.model.CommonPosition;
import com.dji.industry.pilot.domain.model.RCMappingStyle;
import com.dji.industry.pilot.domain.model.RcAuthorizationInfo;
import com.dji.industry.pilot.domain.model.RcResponseForGimbalControl;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import com.dji.industry.pilot.domain.model.SecondaryDisplayMode;
import com.dji.industry.pilot.domain.model.SecondaryVideoFormat;
import io.reactivex.Observable;

public interface RemoteControllerRepository {
    Observable Kk(Integer arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition arg1, int arg2);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMappingStyle arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcAuthorizationInfo arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcResponseForGimbalControl arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryDisplayMode arg1);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, short arg2);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short arg1, short arg2);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short arg1, short arg2, short arg3);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, SecondaryVideoFormat arg2);

    Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arg1, RemoteControllerMode[] arg2);

    Observable Zp();

    Observable Zq();

    Observable Zr();

    Observable Zs();

    Observable aco();

    Observable adg();

    Observable aed();

    Observable agB();

    Observable agC();

    Observable agD();

    Observable agE();

    Observable agF();

    Observable agG();

    Observable agH();

    Observable agI();

    Observable agJ();

    Observable agK();

    Observable agL();

    Observable agM();

    Observable agN();

    Observable agO();

    Observable agP();

    Observable agR();

    Observable agS();

    Observable agT();

    Observable agV();

    Observable agW();

    Observable agX();

    Observable agY();

    Observable agZ();

    Observable agj();

    Observable agk();

    Observable agl();

    Observable agm();

    Observable agn();

    Observable ago();

    Observable agp();

    Observable agq();

    Observable agr();

    Observable ags();

    void agt();

    void agu();

    Observable agw();

    Observable agx();

    RemoteControllerMode agy();

    Observable aha();

    Observable ahb();

    Observable ahc();

    Observable ahd();

    Observable ahe();

    Observable ahf();

    Observable ahg();

    Observable ahh();

    Observable bC(boolean arg1);

    Observable bD(boolean arg1);

    Observable bE(boolean arg1);

    Observable bF(boolean arg1);

    void bG(boolean arg1);

    Observable bH(boolean arg1);

    Observable bI(boolean arg1);

    Observable bJ(boolean arg1);

    Observable eZ(String arg1);

    Observable fa(String arg1);

    Observable fb(String arg1);

    Observable fc(String arg1);

    Observable fd(String arg1);

    String getDisplayName();

    boolean isConnected();

    Observable la(int arg1);
}

