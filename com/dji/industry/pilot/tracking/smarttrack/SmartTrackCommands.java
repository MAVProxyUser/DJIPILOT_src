package com.dji.industry.pilot.tracking.smarttrack;

import android.graphics.RectF;
import dji.common.error.DJIError;
import dji.common.flightcontroller.flightassistant.SmartTrackBoundInfo;
import dji.common.flightcontroller.flightassistant.SmartTrackPositionInfo;
import dji.common.flightcontroller.flightassistant.SmartTrackSubMode;
import dji.sdk.mission.smarttrack.SmartTrackOperator;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;

public class SmartTrackCommands {
    public static class ConfirmManualTarget implements SmartTrackCommand {
        private SmartTrackSubMode mode;

        public ConfirmManualTarget(SmartTrackSubMode smartTrackSubMode0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) throws Exception {
        }

        @Override  // com.dji.industry.pilot.tracking.smarttrack.SmartTrackCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0) {
        }

        public static void lambda$40t6kyOTuwGkiW4PY9zaqY_NhLw(ConfirmManualTarget smartTrackCommands$ConfirmManualTarget0, SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) {
        }

        public static void lambda$_A0naa8tNuqvt6QtK9YUoRaWNIs(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        @Override
        public String toString() {
            return "SmartTrack ConfirmTarget " + this.mode;
        }
    }

    public static class Enter implements SmartTrackCommand {
        private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) throws Exception {
        }

        @Override  // com.dji.industry.pilot.tracking.smarttrack.SmartTrackCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0) {
        }

        public static void lambda$63LyCAHP7-IEAnG9yVw926ZV1zM(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        public static void lambda$Mpf0EAzlyjESiqDxQFYjaP5KxY0(SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) {
            Enter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(smartTrackOperator0, completableEmitter0);
        }

        @Override
        public String toString() {
        }
    }

    public static class Exit implements SmartTrackCommand {
        private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
            if(dJIError0 == null) {
                completableEmitter0.onComplete();
                return;
            }
            completableEmitter0.onError(new SmartTrackException(dJIError0));
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) throws Exception {
            smartTrackOperator0.exitSmartTrack(new -..Lambda.SmartTrackCommands.Exit.0-CVHGxZKU_4lOWLcdFWDf77vrc(completableEmitter0));
        }

        @Override  // com.dji.industry.pilot.tracking.smarttrack.SmartTrackCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0) {
        }

        public static void lambda$0-CVHGxZKU_4lOWLcdFWDf77vrc(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        public static void lambda$36_w-I_Xmd20zhARGK4uTKfU11w(SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) {
        }

        @Override
        public String toString() {
        }
    }

    public static class LookAtGpsTarget implements SmartTrackCommand {
        private SmartTrackPositionInfo gqM;
        private SmartTrackSubMode mode;

        public LookAtGpsTarget(SmartTrackPositionInfo smartTrackPositionInfo0, SmartTrackSubMode smartTrackSubMode0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) throws Exception {
        }

        @Override  // com.dji.industry.pilot.tracking.smarttrack.SmartTrackCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0) {
            return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.SmartTrackCommands.LookAtGpsTarget.njzpEsTJQJIh4fQuFInbhWuNMSU(this, smartTrackOperator0));
        }

        public static void lambda$B9YTWu5HJBrThJz9-fv24vyAeDU(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        public static void lambda$njzpEsTJQJIh4fQuFInbhWuNMSU(LookAtGpsTarget smartTrackCommands$LookAtGpsTarget0, SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) {
            smartTrackCommands$LookAtGpsTarget0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(smartTrackOperator0, completableEmitter0);
        }

        @Override
        public String toString() {
        }
    }

    public static class SelectAutoTarget implements SmartTrackCommand {
        private int index;
        private SmartTrackSubMode mode;

        public SelectAutoTarget(int v, SmartTrackSubMode smartTrackSubMode0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
            if(dJIError0 == null) {
                completableEmitter0.onComplete();
                return;
            }
            completableEmitter0.onError(new SmartTrackException(dJIError0));
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) throws Exception {
        }

        @Override  // com.dji.industry.pilot.tracking.smarttrack.SmartTrackCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0) {
        }

        public static void lambda$Sm_XDDA4F24Uo97CzVnwdoeJNBE(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        public static void lambda$nh7uWiJ5IDgdZOeuKlYNF2IgUKI(SelectAutoTarget smartTrackCommands$SelectAutoTarget0, SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) {
        }

        @Override
        public String toString() {
        }
    }

    public static class SelectGpsTarget implements SmartTrackCommand {
        private SmartTrackPositionInfo gqM;
        private SmartTrackSubMode mode;

        public SelectGpsTarget(SmartTrackPositionInfo smartTrackPositionInfo0, SmartTrackSubMode smartTrackSubMode0) {
            this.gqM = smartTrackPositionInfo0;
            this.mode = smartTrackSubMode0;
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) throws Exception {
        }

        @Override  // com.dji.industry.pilot.tracking.smarttrack.SmartTrackCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0) {
        }

        public static void lambda$9xAHO6lWJDfeNFDitKMyFZ24q3o(SelectGpsTarget smartTrackCommands$SelectGpsTarget0, SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) {
        }

        public static void lambda$LQmHVh9bDlyF97Q4xrh1uVwq6eY(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        @Override
        public String toString() {
        }
    }

    public static class SelectManualTarget implements SmartTrackCommand {
        private RectF gqN;

        public SelectManualTarget(RectF rectF0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0, SmartTrackBoundInfo smartTrackBoundInfo0, CompletableEmitter completableEmitter0) throws Exception {
        }

        @Override  // com.dji.industry.pilot.tracking.smarttrack.SmartTrackCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0) {
        }

        public static void lambda$Ehm028N30m-fRTCu1uIJv7eTT28(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        public static void lambda$KzzgTqeL9TL97-AQ1V44NexsC_c(SmartTrackOperator smartTrackOperator0, SmartTrackBoundInfo smartTrackBoundInfo0, CompletableEmitter completableEmitter0) {
        }

        @Override
        public String toString() {
        }
    }

    public static class SetCameraFocalLength implements SmartTrackCommand {
        private int focalLength;

        public SetCameraFocalLength(int v) {
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) throws Exception {
        }

        @Override  // com.dji.industry.pilot.tracking.smarttrack.SmartTrackCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0) {
            return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.SmartTrackCommands.SetCameraFocalLength.oGpa_yOLkh4GBQ_hiPu3C75NP84(this, smartTrackOperator0));
        }

        public static void lambda$oGpa_yOLkh4GBQ_hiPu3C75NP84(SetCameraFocalLength smartTrackCommands$SetCameraFocalLength0, SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) {
            smartTrackCommands$SetCameraFocalLength0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(smartTrackOperator0, completableEmitter0);
        }

        public static void lambda$ySJPztOhmwhj59oSoMgxiNYw4dU(CompletableEmitter completableEmitter0, DJIError dJIError0) {
            SetCameraFocalLength.Wwwwwwwwwwwwwwwwwwwwwwwwww(completableEmitter0, dJIError0);
        }

        @Override
        public String toString() {
        }
    }

    public static class Stop implements SmartTrackCommand {
        private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
            if(dJIError0 == null) {
                completableEmitter0.onComplete();
                return;
            }
            completableEmitter0.onError(new SmartTrackException(dJIError0));
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) throws Exception {
            smartTrackOperator0.stopSpotlight(new -..Lambda.SmartTrackCommands.Stop.Gqjrn1vmxKzDK_O8ZJ1eS5jZqZ0(completableEmitter0));
        }

        @Override  // com.dji.industry.pilot.tracking.smarttrack.SmartTrackCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0) {
        }

        public static void lambda$Gqjrn1vmxKzDK_O8ZJ1eS5jZqZ0(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        public static void lambda$rdcnAnto2JFJqw68Jyaeg0PE2_o(SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) {
            Stop.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(smartTrackOperator0, completableEmitter0);
        }

        @Override
        public String toString() {
            return "SmartTrack Stop";
        }
    }

    public static class SwitchTrackMode implements SmartTrackCommand {
        private SmartTrackSubMode gqO;

        public SwitchTrackMode(SmartTrackSubMode smartTrackSubMode0) {
            this.gqO = smartTrackSubMode0;
        }

        private static void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) throws Exception {
            smartTrackOperator0.switchTrackMode(this.gqO, new -..Lambda.SmartTrackCommands.SwitchTrackMode.BF1Zh4AB_oQ1jiELfweFLBDdkmY(completableEmitter0));
        }

        @Override  // com.dji.industry.pilot.tracking.smarttrack.SmartTrackCommand
        public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackOperator smartTrackOperator0) {
        }

        public static void lambda$BF1Zh4AB_oQ1jiELfweFLBDdkmY(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        }

        public static void lambda$D28-6OcZSDwgNd3uVZZcGNi1TPE(SwitchTrackMode smartTrackCommands$SwitchTrackMode0, SmartTrackOperator smartTrackOperator0, CompletableEmitter completableEmitter0) {
        }

        @Override
        public String toString() {
        }
    }

}

