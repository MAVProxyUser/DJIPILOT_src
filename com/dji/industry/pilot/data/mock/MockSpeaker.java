package com.dji.industry.pilot.data.mock;

import com.dji.industry.pilot.data.repository.object.Speaker.UploadModel;
import com.dji.industry.pilot.data.repository.object.Speaker;
import dji.common.accessory.SettingsDefinitions.PlayMode;
import dji.common.accessory.SpeakerState;
import dji.sdk.accessory.speaker.AudioFileInfo;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class MockSpeaker extends Speaker {
    SpeakerState cLc;
    List cLd;
    private int cLe;
    private Disposable cLf;
    UploadModel cLg;
    ObservableEmitter cLh;

    private static SpeakerState O00000(Object object0) throws Exception {
    }

    private static ObservableSource Wwwwwww(Boolean boolean0) throws Exception {
    }

    private Boolean Wwwwwwww(Boolean boolean0) throws Exception {
        for(Object object0: this.cLd) {
            ((ObservableEmitter)object0).onNext(this.cLc);
        }
        return boolean0;
    }

    private Boolean Wwwwwwwww(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
        this.cLd.add(observableEmitter0);
        observableEmitter0.onNext(this.cLc);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservableEmitter observableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.object.Speaker
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayMode settingsDefinitions$PlayMode0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.object.Speaker
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AudioFileInfo audioFileInfo0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.object.Speaker
    public Observable Zt() {
    }

    @Override  // com.dji.industry.pilot.data.repository.object.Speaker
    public Observable Zu() {
    }

    @Override  // com.dji.industry.pilot.data.repository.object.Speaker
    public Observable Zv() {
    }

    @Override  // com.dji.industry.pilot.data.repository.object.Speaker
    public Observable jz(int v) {
    }

    public static void lambda$59whXjAZVjMl3gVR1XISYTrDR1U(MockSpeaker mockSpeaker0, ObservableEmitter observableEmitter0) {
        mockSpeaker0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(observableEmitter0);
    }

    public static void lambda$BuCJcypCP8UPJ5ZmXylsZnk_lP0(MockSpeaker mockSpeaker0, int v, Boolean boolean0) {
        mockSpeaker0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, boolean0);
    }

    public static void lambda$FF36QP0l3r-3eHK6pWyxXGVXir0(MockSpeaker mockSpeaker0, ObservableEmitter observableEmitter0) {
    }

    public static SpeakerState lambda$FrJV3sau3frTrsWHyoGA3E-7K-M(Object object0) {
    }

    public static void lambda$KLPqlznkNjYc-LuVdBOSjEigpzU(ObservableEmitter observableEmitter0) {
    }

    public static Boolean lambda$KzbjNT0HDdjZ-qKKx4xuYYWcAsA(MockSpeaker mockSpeaker0, Boolean boolean0) {
    }

    public static ObservableSource lambda$WX6bZqHeb_qD9Vru6tcP54ccN6A(Boolean boolean0) {
    }

    public static void lambda$eN_0olZeZCO8yDaJuX44Hy6kZ44(MockSpeaker mockSpeaker0, ObservableEmitter observableEmitter0) {
    }

    public static Boolean lambda$kPrVnPp0ciCi_cRvEaExdfOvyM8(MockSpeaker mockSpeaker0, Boolean boolean0) {
    }
}

