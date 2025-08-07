package com.dji.industry.pilot.domain.model;

import java.util.List;

public class MultiRcAuthority {
    interface Command {
        void execute(Object arg1);
    }

    public interface MultiRcControlFlightListener {
        void onMultiRcControlFlightStateChanged(MultiRcAuthority arg1);
    }

    public interface MultiRcGimbalStateListener {
        void onMultiRcControlGimbalStateChanged(MultiRcAuthority arg1);
    }

    public interface MultiRcOnlineAppsCountListener {
        void onMultiRcOnlineAppsCountChanged(int arg1);
    }

    public interface MultiRcOnlineRcsCountListener {
        void mo(int arg1);
    }

    public interface MultiRcProhibitListener {
        void onMultiRcProhibitStateChanged();
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RCAuthority extends Enum {
        public static final enum RCAuthority FlightControlAuth;
        public static final enum RCAuthority Gimbal1ControlAuth;
        public static final enum RCAuthority Gimbal2ControlAuth;
        public static final enum RCAuthority Gimbal3ControlAuth;
        public static final enum RCAuthority Unknown;
        private static final RCAuthority[] dnw;
        private int value;

        static {
        }

        private RCAuthority(String s, int v, int v1) {
        }

        private boolean equals(int v) {
        }

        public static RCAuthority find(int v) {
            RCAuthority[] arr_multiRcAuthority$RCAuthority = RCAuthority.values();
            for(int v1 = 0; v1 < arr_multiRcAuthority$RCAuthority.length; ++v1) {
                RCAuthority multiRcAuthority$RCAuthority0 = arr_multiRcAuthority$RCAuthority[v1];
                if(multiRcAuthority$RCAuthority0.equals(v)) {
                    return multiRcAuthority$RCAuthority0;
                }
            }
            return RCAuthority.Unknown;
        }

        public int value() {
        }

        public static RCAuthority valueOf(String s) {
        }

        public static RCAuthority[] values() {
        }
    }

    public static class RemoteControllerAuthorityHolder {
        public static final MultiRcAuthority dnx;

        static {
        }
    }

    private static final String TAG;
    public static final int dne;
    public static final int dnf;
    private int dng;
    private int dnh;
    private Boolean[] dni;
    private Boolean[] dnj;
    private boolean dnk;
    private RemoteControllerMode dnl;
    private boolean dnm;
    private boolean dnn;
    private Boolean[] dno;
    private Boolean[] dnp;
    private final List dnq;
    private MultiRcProhibitListener dnr;
    private final List dnt;
    private final List dnu;
    private final List dnv;

    private MultiRcAuthority() {
    }

    MultiRcAuthority(com.dji.industry.pilot.domain.model.MultiRcAuthority.1 multiRcAuthority$10) {
    }

    public boolean Gz() {
        return this.dnk;
    }

    public boolean Mm(CameraIndex cameraIndex0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode remoteControllerMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcControlFlightListener multiRcAuthority$MultiRcControlFlightListener0) {
        multiRcAuthority$MultiRcControlFlightListener0.onMultiRcControlFlightStateChanged(this);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcGimbalStateListener multiRcAuthority$MultiRcGimbalStateListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcOnlineAppsCountListener multiRcAuthority$MultiRcOnlineAppsCountListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcOnlineRcsCountListener multiRcAuthority$MultiRcOnlineRcsCountListener0) {
        multiRcAuthority$MultiRcOnlineRcsCountListener0.mo(this.dng);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean[] arr_boolean) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcControlFlightListener multiRcAuthority$MultiRcControlFlightListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcGimbalStateListener multiRcAuthority$MultiRcGimbalStateListener0) {
        multiRcAuthority$MultiRcGimbalStateListener0.onMultiRcControlGimbalStateChanged(this);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcOnlineAppsCountListener multiRcAuthority$MultiRcOnlineAppsCountListener0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcOnlineRcsCountListener multiRcAuthority$MultiRcOnlineRcsCountListener0) {
        multiRcAuthority$MultiRcOnlineRcsCountListener0.mo(this.dng);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean[] arr_boolean) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Command multiRcAuthority$Command0, Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcControlFlightListener multiRcAuthority$MultiRcControlFlightListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcGimbalStateListener multiRcAuthority$MultiRcGimbalStateListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcOnlineAppsCountListener multiRcAuthority$MultiRcOnlineAppsCountListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcOnlineRcsCountListener multiRcAuthority$MultiRcOnlineRcsCountListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean[] arr_boolean) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcIndex multiRcIndex0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Command multiRcAuthority$Command0, Object object0) {
        multiRcAuthority$Command0.execute(object0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Command multiRcAuthority$Command0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Command multiRcAuthority$Command0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcControlFlightListener multiRcAuthority$MultiRcControlFlightListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcGimbalStateListener multiRcAuthority$MultiRcGimbalStateListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcOnlineAppsCountListener multiRcAuthority$MultiRcOnlineAppsCountListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcOnlineRcsCountListener multiRcAuthority$MultiRcOnlineRcsCountListener0) {
        if(multiRcAuthority$MultiRcOnlineRcsCountListener0 != null && !this.dnu.contains(multiRcAuthority$MultiRcOnlineRcsCountListener0)) {
            this.dnu.add(multiRcAuthority$MultiRcOnlineRcsCountListener0);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(multiRcAuthority$MultiRcOnlineRcsCountListener0, new -..Lambda.MultiRcAuthority.EYiOH4PgjA6OlgrmP9U6lAJfqjM(this));
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcProhibitListener multiRcAuthority$MultiRcProhibitListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean[] arr_boolean) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcIndex multiRcIndex0) {
    }

    private void aqe() {
    }

    public int aqf() {
        return this.dng;
    }

    public RemoteControllerMode aqg() {
    }

    public boolean aqh() {
    }

    public boolean aqi() {
    }

    public boolean aqj() {
    }

    public Boolean[] aqk() {
    }

    public Boolean[] aql() {
        return this.dnp;
    }

    public boolean aqm() {
    }

    private void aqn() {
    }

    private void aqo() {
    }

    private void aqp() {
    }

    private void aqq() {
    }

    private void aqr() {
    }

    public static MultiRcAuthority getInstance() {
    }

    public int getMultiRcAppsCount() {
    }

    public static void lambda$1BmdlSo1zk3vUVYSyUNiQMREL84(MultiRcAuthority multiRcAuthority0, MultiRcGimbalStateListener multiRcAuthority$MultiRcGimbalStateListener0) {
    }

    public static void lambda$2DtmaWVA44gFxLAFTlWDOq7tHBA(MultiRcAuthority multiRcAuthority0, MultiRcControlFlightListener multiRcAuthority$MultiRcControlFlightListener0) {
        multiRcAuthority0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(multiRcAuthority$MultiRcControlFlightListener0);
    }

    public static void lambda$3KOMQGHh45zV2u58iEuz902Dl28(MultiRcAuthority multiRcAuthority0, MultiRcControlFlightListener multiRcAuthority$MultiRcControlFlightListener0) {
    }

    public static void lambda$6HM3DE5_c479j2XY5pQ0_oij_NA(Command multiRcAuthority$Command0, Object object0) {
        MultiRcAuthority.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(multiRcAuthority$Command0, object0);
    }

    public static void lambda$EYiOH4PgjA6OlgrmP9U6lAJfqjM(MultiRcAuthority multiRcAuthority0, MultiRcOnlineRcsCountListener multiRcAuthority$MultiRcOnlineRcsCountListener0) {
    }

    public static void lambda$OwT_NY1HNLXPilU1OUWJcm8--9g(MultiRcAuthority multiRcAuthority0, MultiRcOnlineRcsCountListener multiRcAuthority$MultiRcOnlineRcsCountListener0) {
    }

    public static void lambda$QAQln8jBgay0Q5N1VuvxaUa70OQ(MultiRcAuthority multiRcAuthority0, MultiRcOnlineAppsCountListener multiRcAuthority$MultiRcOnlineAppsCountListener0) {
        multiRcAuthority0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(multiRcAuthority$MultiRcOnlineAppsCountListener0);
    }

    public static void lambda$bI8_w-YHCX2UTMOrqhg17sRww6k(Command multiRcAuthority$Command0, Object object0) {
    }

    public static void lambda$pzdKthY5wi65u7Q4kTdhyMIRniw(MultiRcAuthority multiRcAuthority0, MultiRcGimbalStateListener multiRcAuthority$MultiRcGimbalStateListener0) {
    }

    public static void lambda$zXj5v1OF1wz4-el3jrNSE6zg3pA(MultiRcAuthority multiRcAuthority0, MultiRcOnlineAppsCountListener multiRcAuthority$MultiRcOnlineAppsCountListener0) {
    }

    public void mm(int v) {
    }

    public void mn(int v) {
    }

    public void setControlFlight(boolean z) {
    }

    public void setLockControlFlight(boolean z) {
    }

    public void setProhibitControlFlight(boolean z) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    @Override
    public String toString() {
    }

    public boolean tooYoung(CameraIndex cameraIndex0) {
    }

    class com.dji.industry.pilot.domain.model.MultiRcAuthority.1 {
        static final int[] dfs;

        static {
        }
    }

}

