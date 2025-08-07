package dji.midware.media.player;

import dji.midware.data.config.P3.ProductType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;

public class DJIMediaPlayerFactory {
    public static DJIMediaPlayer Illlllllllllllllllllllllll(ProductType productType0) {
    }

    public static DJIMediaPlayer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProductType productType0, int v) {
        DJIMediaPlayer dJIMediaPlayer0;
        switch(dji.midware.media.player.DJIMediaPlayerFactory.1.kcs[DataCameraGetPushStateInfo.getInstance().getCameraType(v).ordinal()]) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                dJIMediaPlayer0 = new DJIMediaPlayerLitchis(new int[]{v});
                break;
            }
            case 6: 
            case 7: 
            case 8: {
                dJIMediaPlayer0 = new DJIMediaPlayerH1(new int[]{v});
                break;
            }
            default: {
                dJIMediaPlayer0 = null;
            }
        }
        if(dJIMediaPlayer0 != null) {
            return dJIMediaPlayer0;
        }
        switch(dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[productType0.ordinal()]) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: {
                return new DJIMediaPlayerLitchix();
            }
            case 8: 
            case 9: 
            case 10: {
                return new DJIMediaPlayerLitchis(new int[0]);
            }
            case 11: {
                return new DJIMediaPlayerLitchix();
            }
            case 12: 
            case 13: 
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: 
            case 20: 
            case 21: 
            case 22: {
                return new DJIMediaPlayerH1(new int[0]);
            }
            default: {
                return new DJIMediaPlayerLitchix();
            }
        }
    }

    class dji.midware.media.player.DJIMediaPlayerFactory.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$ProductType;
        static final int[] kcs;

        static {
            dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType = new int[ProductType.values().length];
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.Orange.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.litchiX.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.Longan.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.N1.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.BigBanana.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.OrangeRAW.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.OrangeCV600.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.litchiC.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.litchiS.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.P34K.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.Tomato.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.Pomato.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.PomatoSDR.ordinal()] = 13;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.Orange2.ordinal()] = 14;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.M200.ordinal()] = 15;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.M210.ordinal()] = 16;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.M210RTK.ordinal()] = 17;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.PM420.ordinal()] = 18;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.PM420PRO.ordinal()] = 19;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.PM420PRO_RTK.ordinal()] = 20;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.Potato.ordinal()] = 21;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.$SwitchMap$dji$midware$data$config$P3$ProductType[ProductType.PomatoRTK.ordinal()] = 22;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            dji.midware.media.player.DJIMediaPlayerFactory.1.kcs = new int[CameraType.values().length];
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.kcs[CameraType.DJICameraTypeTau336.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.kcs[CameraType.DJICameraTypeTau640.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.kcs[CameraType.DJICameraTypeGD600.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.kcs[CameraType.DJICameraTypeFC1705.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.kcs[CameraType.DJICameraTypeTP1810.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.kcs[CameraType.DJICameraTypeFC6510.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.kcs[CameraType.DJICameraTypeFC6520.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.midware.media.player.DJIMediaPlayerFactory.1.kcs[CameraType.DJICameraTypeFC6540.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

