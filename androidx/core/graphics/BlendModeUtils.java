package androidx.core.graphics;

import android.graphics.BlendMode;
import android.graphics.PorterDuff.Mode;

class BlendModeUtils {
    static PorterDuff.Mode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BlendModeCompat blendModeCompat0) {
    }

    static BlendMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BlendModeCompat blendModeCompat0) {
        switch(androidx.core.graphics.BlendModeUtils.1.QT[blendModeCompat0.ordinal()]) {
            case 1: {
                return BlendMode.CLEAR;
            }
            case 2: {
                return BlendMode.SRC;
            }
            case 3: {
                return BlendMode.DST;
            }
            case 4: {
                return BlendMode.SRC_OVER;
            }
            case 5: {
                return BlendMode.DST_OVER;
            }
            case 6: {
                return BlendMode.SRC_IN;
            }
            case 7: {
                return BlendMode.DST_IN;
            }
            case 8: {
                return BlendMode.SRC_OUT;
            }
            case 9: {
                return BlendMode.DST_OUT;
            }
            case 10: {
                return BlendMode.SRC_ATOP;
            }
            case 11: {
                return BlendMode.DST_ATOP;
            }
            case 12: {
                return BlendMode.XOR;
            }
            case 13: {
                return BlendMode.PLUS;
            }
            case 14: {
                return BlendMode.MODULATE;
            }
            case 15: {
                return BlendMode.SCREEN;
            }
            case 16: {
                return BlendMode.OVERLAY;
            }
            case 17: {
                return BlendMode.DARKEN;
            }
            case 18: {
                return BlendMode.LIGHTEN;
            }
            case 19: {
                return BlendMode.COLOR_DODGE;
            }
            case 20: {
                return BlendMode.COLOR_BURN;
            }
            case 21: {
                return BlendMode.HARD_LIGHT;
            }
            case 22: {
                return BlendMode.SOFT_LIGHT;
            }
            case 23: {
                return BlendMode.DIFFERENCE;
            }
            case 24: {
                return BlendMode.EXCLUSION;
            }
            case 25: {
                return BlendMode.MULTIPLY;
            }
            case 26: {
                return BlendMode.HUE;
            }
            case 27: {
                return BlendMode.SATURATION;
            }
            case 28: {
                return BlendMode.COLOR;
            }
            case 29: {
                return BlendMode.LUMINOSITY;
            }
            default: {
                return null;
            }
        }
    }

    class androidx.core.graphics.BlendModeUtils.1 {
        static final int[] QT;

        static {
            androidx.core.graphics.BlendModeUtils.1.QT = new int[BlendModeCompat.values().length];
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.CLEAR.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.SRC.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.DST.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.SRC_OVER.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.DST_OVER.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.SRC_IN.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.DST_IN.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.SRC_OUT.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.DST_OUT.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.SRC_ATOP.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.DST_ATOP.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.XOR.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.PLUS.ordinal()] = 13;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.MODULATE.ordinal()] = 14;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.SCREEN.ordinal()] = 15;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.OVERLAY.ordinal()] = 16;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.DARKEN.ordinal()] = 17;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.LIGHTEN.ordinal()] = 18;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.COLOR_DODGE.ordinal()] = 19;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.COLOR_BURN.ordinal()] = 20;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.HARD_LIGHT.ordinal()] = 21;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.SOFT_LIGHT.ordinal()] = 22;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.DIFFERENCE.ordinal()] = 23;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.EXCLUSION.ordinal()] = 24;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.MULTIPLY.ordinal()] = 25;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.HUE.ordinal()] = 26;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.SATURATION.ordinal()] = 27;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.COLOR.ordinal()] = 28;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                androidx.core.graphics.BlendModeUtils.1.QT[BlendModeCompat.LUMINOSITY.ordinal()] = 29;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

