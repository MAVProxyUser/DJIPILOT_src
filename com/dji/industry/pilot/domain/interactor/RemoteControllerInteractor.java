package com.dji.industry.pilot.domain.interactor;

import com.dji.industry.pilot.domain.model.CommonPosition;
import com.dji.industry.pilot.domain.model.RCMappingStyle;
import com.dji.industry.pilot.domain.model.RcAuthorizationInfo;
import com.dji.industry.pilot.domain.model.RcResponseForGimbalControl;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import com.dji.industry.pilot.domain.model.SecondaryDisplayMode;
import com.dji.industry.pilot.domain.model.SecondaryVideoFormat;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import javax.inject.Inject;

public class RemoteControllerInteractor extends UseCase {
    private RemoteControllerRepository dky;

    @Inject
    public RemoteControllerInteractor(RemoteControllerRepository remoteControllerRepository0) {
        this.dky = remoteControllerRepository0;
    }

    public Observable Kk(Integer integer0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition commonPosition0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition commonPosition0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition commonPosition0, int v) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMappingStyle rCMappingStyle0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcAuthorizationInfo rcAuthorizationInfo0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcResponseForGimbalControl rcResponseForGimbalControl0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
        return this.dky.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteControllerMode0);
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryDisplayMode secondaryDisplayMode0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, short v) {
        return this.dky.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v);
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, short v1) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, SecondaryVideoFormat secondaryVideoFormat0) {
    }

    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, RemoteControllerMode[] arr_remoteControllerMode) {
    }

    public Observable Zp() {
    }

    public Observable Zq() {
    }

    public Observable Zr() {
        return this.dky.Zr();
    }

    public Observable Zs() {
    }

    static String access$000(String s) {
        return RemoteControllerInteractor.gs(s);
    }

    public Observable aco() {
    }

    public Observable adg() {
    }

    public Observable aed() {
        return this.dky.aed().zipWith(this.dky.agr().onErrorReturnItem(""), new BiFunction() {
            final RemoteControllerInteractor dkz;

            public String Sssssss(String s, String s1) throws Exception {
            }

            @Override  // io.reactivex.functions.BiFunction
            public Object apply(Object object0, Object object1) throws Exception {
            }
        });
    }

    public Observable agB() {
    }

    public Observable agC() {
    }

    public Observable agD() {
    }

    public Observable agE() {
    }

    public Observable agF() {
    }

    public Observable agG() {
    }

    public Observable agH() {
        return this.dky.agH();
    }

    public Observable agI() {
    }

    public Observable agJ() {
    }

    public Observable agK() {
        return this.dky.agK();
    }

    public Observable agL() {
    }

    public Observable agM() {
    }

    public Observable agN() {
        return this.dky.agN();
    }

    public Observable agO() {
    }

    public Observable agP() {
    }

    public Observable agR() {
    }

    public Observable agS() {
    }

    public Observable agT() {
    }

    public Observable agV() {
        return this.dky.agV();
    }

    public Observable agW() {
    }

    public Observable agY() {
    }

    public Observable agZ() {
    }

    public Observable agj() {
    }

    public Observable agk() {
        return this.dky.agk();
    }

    public Observable agl() {
        return this.dky.agl();
    }

    public Observable agm() {
    }

    public Observable agn() {
    }

    public Observable ago() {
        return this.dky.ago();
    }

    public Observable agp() {
    }

    public Observable agq() {
    }

    public void agt() {
    }

    public Observable agw() {
    }

    public Observable agx() {
        return this.dky.agx();
    }

    public RemoteControllerMode agy() {
    }

    public Observable aha() {
    }

    public Observable ahb() {
    }

    public Observable ahc() {
    }

    public Observable ahd() {
    }

    public Observable ahe() {
    }

    public Observable ahg() {
    }

    public Observable ahh() {
    }

    @Override  // com.dji.industry.pilot.domain.interactor.UseCase
    protected Observable aoO() {
    }

    public Observable bC(boolean z) {
    }

    public Observable bE(boolean z) {
    }

    public Observable bF(boolean z) {
        return this.dky.bF(z);
    }

    public Observable bH(boolean z) {
    }

    public Observable bI(boolean z) {
    }

    public Observable bJ(boolean z) {
    }

    public Observable eZ(String s) {
        return this.dky.eZ(s);
    }

    public Observable fa(String s) {
    }

    public Observable fb(String s) {
    }

    public Observable fc(String s) {
    }

    public Observable fd(String s) {
    }

    public String getDisplayName() {
    }

    private static String gs(String s) {
    }

    public boolean isConnected() {
    }

    public Observable la(int v) {
    }
}

