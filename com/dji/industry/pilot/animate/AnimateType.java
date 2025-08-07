package com.dji.industry.pilot.animate;

import com.dji.industry.pilot.animate.attention.BounceAnimator;
import com.dji.industry.pilot.animate.attention.FlashAnimator;
import com.dji.industry.pilot.animate.attention.PulseAnimator;
import com.dji.industry.pilot.animate.attention.RubberBandAnimator;
import com.dji.industry.pilot.animate.attention.ShakeAnimator;
import com.dji.industry.pilot.animate.attention.StandUpAnimator;
import com.dji.industry.pilot.animate.attention.SwingAnimator;
import com.dji.industry.pilot.animate.attention.TadaAnimator;
import com.dji.industry.pilot.animate.attention.WaveAnimator;
import com.dji.industry.pilot.animate.attention.WobbleAnimator;
import com.dji.industry.pilot.animate.bounce.BounceInAnimator;
import com.dji.industry.pilot.animate.bounce.BounceInDownAnimator;
import com.dji.industry.pilot.animate.bounce.BounceInLeftAnimator;
import com.dji.industry.pilot.animate.bounce.BounceInRightAnimator;
import com.dji.industry.pilot.animate.bounce.BounceInUpAnimator;
import com.dji.industry.pilot.animate.fade.FadeInAnimator;
import com.dji.industry.pilot.animate.fade.FadeInDownAnimator;
import com.dji.industry.pilot.animate.fade.FadeInLeftAnimator;
import com.dji.industry.pilot.animate.fade.FadeInRightAnimator;
import com.dji.industry.pilot.animate.fade.FadeInUpAnimator;
import com.dji.industry.pilot.animate.fade.FadeOutAnimator;
import com.dji.industry.pilot.animate.fade.FadeOutDownAnimator;
import com.dji.industry.pilot.animate.fade.FadeOutLeftAnimator;
import com.dji.industry.pilot.animate.fade.FadeOutRightAnimator;
import com.dji.industry.pilot.animate.fade.FadeOutUpAnimator;
import com.dji.industry.pilot.animate.flippers.FlipInXAnimator;
import com.dji.industry.pilot.animate.flippers.FlipInYAnimator;
import com.dji.industry.pilot.animate.flippers.FlipOutXAnimator;
import com.dji.industry.pilot.animate.flippers.FlipOutYAnimator;
import com.dji.industry.pilot.animate.rotate.FlipRotateAnimator;
import com.dji.industry.pilot.animate.rotate.FlipRotateHalfAnimator;
import com.dji.industry.pilot.animate.rotate.RotateAnimator;
import com.dji.industry.pilot.animate.rotate.RotateHalfAnimator;
import com.dji.industry.pilot.animate.rotate.RotateInAnimator;
import com.dji.industry.pilot.animate.rotate.RotateInDownLeftAnimator;
import com.dji.industry.pilot.animate.rotate.RotateInDownRightAnimator;
import com.dji.industry.pilot.animate.rotate.RotateInUpLeftAnimator;
import com.dji.industry.pilot.animate.rotate.RotateInUpRightAnimator;
import com.dji.industry.pilot.animate.rotate.RotateOutAnimator;
import com.dji.industry.pilot.animate.rotate.RotateOutDownLeftAnimator;
import com.dji.industry.pilot.animate.rotate.RotateOutDownRightAnimator;
import com.dji.industry.pilot.animate.rotate.RotateOutUpLeftAnimator;
import com.dji.industry.pilot.animate.rotate.RotateOutUpRightAnimator;
import com.dji.industry.pilot.animate.sliders.SlideInDownAnimator;
import com.dji.industry.pilot.animate.sliders.SlideInLeftAnimator;
import com.dji.industry.pilot.animate.sliders.SlideInRightAnimator;
import com.dji.industry.pilot.animate.sliders.SlideInRightViewAnimator;
import com.dji.industry.pilot.animate.sliders.SlideInUpAnimator;
import com.dji.industry.pilot.animate.sliders.SlideOutDownAnimator;
import com.dji.industry.pilot.animate.sliders.SlideOutLeftAnimator;
import com.dji.industry.pilot.animate.sliders.SlideOutRightAnimator;
import com.dji.industry.pilot.animate.sliders.SlideOutUpAnimator;
import com.dji.industry.pilot.animate.specials.RollInAnimator;
import com.dji.industry.pilot.animate.specials.RollOutAnimator;
import com.dji.industry.pilot.animate.zoom.ZoomInAnimator;
import com.dji.industry.pilot.animate.zoom.ZoomInDownAnimator;
import com.dji.industry.pilot.animate.zoom.ZoomInLeftAnimator;
import com.dji.industry.pilot.animate.zoom.ZoomInRightAnimator;
import com.dji.industry.pilot.animate.zoom.ZoomInUpAnimator;
import com.dji.industry.pilot.animate.zoom.ZoomOutAnimator;
import com.dji.industry.pilot.animate.zoom.ZoomOutDownAnimator;
import com.dji.industry.pilot.animate.zoom.ZoomOutLeftAnimator;
import com.dji.industry.pilot.animate.zoom.ZoomOutRightAnimator;
import com.dji.industry.pilot.animate.zoom.ZoomOutUpAnimator;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AnimateType extends Enum {
    public static final enum AnimateType Bounce;
    public static final enum AnimateType BounceIn;
    public static final enum AnimateType BounceInDown;
    public static final enum AnimateType BounceInLeft;
    public static final enum AnimateType BounceInRight;
    public static final enum AnimateType BounceInUp;
    public static final enum AnimateType FadeIn;
    public static final enum AnimateType FadeInDown;
    public static final enum AnimateType FadeInLeft;
    public static final enum AnimateType FadeInRight;
    public static final enum AnimateType FadeInUp;
    public static final enum AnimateType FadeOut;
    public static final enum AnimateType FadeOutDown;
    public static final enum AnimateType FadeOutLeft;
    public static final enum AnimateType FadeOutRight;
    public static final enum AnimateType FadeOutUp;
    public static final enum AnimateType Flash;
    public static final enum AnimateType FlipHalfRotate;
    public static final enum AnimateType FlipInX;
    public static final enum AnimateType FlipInY;
    public static final enum AnimateType FlipOutX;
    public static final enum AnimateType FlipOutY;
    public static final enum AnimateType FlipRotate;
    public static final enum AnimateType HalfRotate;
    public static final enum AnimateType Pulse;
    public static final enum AnimateType RollIn;
    public static final enum AnimateType RollOut;
    public static final enum AnimateType Rotate;
    public static final enum AnimateType RotateIn;
    public static final enum AnimateType RotateInDownLeft;
    public static final enum AnimateType RotateInDownRight;
    public static final enum AnimateType RotateInUpLeft;
    public static final enum AnimateType RotateInUpRight;
    public static final enum AnimateType RotateOut;
    public static final enum AnimateType RotateOutDownLeft;
    public static final enum AnimateType RotateOutDownRight;
    public static final enum AnimateType RotateOutUpLeft;
    public static final enum AnimateType RotateOutUpRight;
    public static final enum AnimateType RubberBand;
    public static final enum AnimateType Shake;
    public static final enum AnimateType SlideInDown;
    public static final enum AnimateType SlideInLeft;
    public static final enum AnimateType SlideInRight;
    public static final enum AnimateType SlideInRightView;
    public static final enum AnimateType SlideInUp;
    public static final enum AnimateType SlideOutDown;
    public static final enum AnimateType SlideOutLeft;
    public static final enum AnimateType SlideOutRight;
    public static final enum AnimateType SlideOutUp;
    public static final enum AnimateType StandUp;
    public static final enum AnimateType Swing;
    public static final enum AnimateType Tada;
    public static final enum AnimateType Wave;
    public static final enum AnimateType Wobble;
    public static final enum AnimateType ZoomIn;
    public static final enum AnimateType ZoomInDown;
    public static final enum AnimateType ZoomInLeft;
    public static final enum AnimateType ZoomInRight;
    public static final enum AnimateType ZoomInUp;
    public static final enum AnimateType ZoomOut;
    public static final enum AnimateType ZoomOutDown;
    public static final enum AnimateType ZoomOutLeft;
    public static final enum AnimateType ZoomOutRight;
    public static final enum AnimateType ZoomOutUp;
    private Class animatorClazz;
    private static final AnimateType[] ctq;

    static {
        AnimateType.Flash = new AnimateType("Flash", 0, FlashAnimator.class);
        AnimateType.Pulse = new AnimateType("Pulse", 1, PulseAnimator.class);
        AnimateType.RubberBand = new AnimateType("RubberBand", 2, RubberBandAnimator.class);
        AnimateType.Shake = new AnimateType("Shake", 3, ShakeAnimator.class);
        AnimateType.Swing = new AnimateType("Swing", 4, SwingAnimator.class);
        AnimateType.Wobble = new AnimateType("Wobble", 5, WobbleAnimator.class);
        AnimateType.Bounce = new AnimateType("Bounce", 6, BounceAnimator.class);
        AnimateType.Tada = new AnimateType("Tada", 7, TadaAnimator.class);
        AnimateType.StandUp = new AnimateType("StandUp", 8, StandUpAnimator.class);
        AnimateType.Wave = new AnimateType("Wave", 9, WaveAnimator.class);
        AnimateType.RollIn = new AnimateType("RollIn", 10, RollInAnimator.class);
        AnimateType.RollOut = new AnimateType("RollOut", 11, RollOutAnimator.class);
        AnimateType.BounceIn = new AnimateType("BounceIn", 12, BounceInAnimator.class);
        AnimateType.BounceInDown = new AnimateType("BounceInDown", 13, BounceInDownAnimator.class);
        AnimateType.BounceInLeft = new AnimateType("BounceInLeft", 14, BounceInLeftAnimator.class);
        AnimateType.BounceInRight = new AnimateType("BounceInRight", 15, BounceInRightAnimator.class);
        AnimateType.BounceInUp = new AnimateType("BounceInUp", 16, BounceInUpAnimator.class);
        AnimateType.FadeIn = new AnimateType("FadeIn", 17, FadeInAnimator.class);
        AnimateType.FadeInUp = new AnimateType("FadeInUp", 18, FadeInUpAnimator.class);
        AnimateType.FadeInDown = new AnimateType("FadeInDown", 19, FadeInDownAnimator.class);
        AnimateType.FadeInLeft = new AnimateType("FadeInLeft", 20, FadeInLeftAnimator.class);
        AnimateType.FadeInRight = new AnimateType("FadeInRight", 21, FadeInRightAnimator.class);
        AnimateType.FadeOut = new AnimateType("FadeOut", 22, FadeOutAnimator.class);
        AnimateType.FadeOutDown = new AnimateType("FadeOutDown", 23, FadeOutDownAnimator.class);
        AnimateType.FadeOutLeft = new AnimateType("FadeOutLeft", 24, FadeOutLeftAnimator.class);
        AnimateType.FadeOutRight = new AnimateType("FadeOutRight", 25, FadeOutRightAnimator.class);
        AnimateType.FadeOutUp = new AnimateType("FadeOutUp", 26, FadeOutUpAnimator.class);
        AnimateType.FlipInX = new AnimateType("FlipInX", 27, FlipInXAnimator.class);
        AnimateType.FlipOutX = new AnimateType("FlipOutX", 28, FlipOutXAnimator.class);
        AnimateType.FlipInY = new AnimateType("FlipInY", 29, FlipInYAnimator.class);
        AnimateType.FlipOutY = new AnimateType("FlipOutY", 30, FlipOutYAnimator.class);
        AnimateType.Rotate = new AnimateType("Rotate", 0x1F, RotateAnimator.class);
        AnimateType.HalfRotate = new AnimateType("HalfRotate", 0x20, RotateHalfAnimator.class);
        AnimateType.FlipHalfRotate = new AnimateType("FlipHalfRotate", 33, FlipRotateHalfAnimator.class);
        AnimateType.FlipRotate = new AnimateType("FlipRotate", 34, FlipRotateAnimator.class);
        AnimateType.RotateIn = new AnimateType("RotateIn", 35, RotateInAnimator.class);
        AnimateType.RotateInDownLeft = new AnimateType("RotateInDownLeft", 36, RotateInDownLeftAnimator.class);
        AnimateType.RotateInDownRight = new AnimateType("RotateInDownRight", 37, RotateInDownRightAnimator.class);
        AnimateType.RotateInUpLeft = new AnimateType("RotateInUpLeft", 38, RotateInUpLeftAnimator.class);
        AnimateType.RotateInUpRight = new AnimateType("RotateInUpRight", 39, RotateInUpRightAnimator.class);
        AnimateType.RotateOut = new AnimateType("RotateOut", 40, RotateOutAnimator.class);
        AnimateType.RotateOutDownLeft = new AnimateType("RotateOutDownLeft", 41, RotateOutDownLeftAnimator.class);
        AnimateType.RotateOutDownRight = new AnimateType("RotateOutDownRight", 42, RotateOutDownRightAnimator.class);
        AnimateType.RotateOutUpLeft = new AnimateType("RotateOutUpLeft", 43, RotateOutUpLeftAnimator.class);
        AnimateType.RotateOutUpRight = new AnimateType("RotateOutUpRight", 44, RotateOutUpRightAnimator.class);
        AnimateType.SlideInLeft = new AnimateType("SlideInLeft", 45, SlideInLeftAnimator.class);
        AnimateType.SlideInRight = new AnimateType("SlideInRight", 46, SlideInRightAnimator.class);
        AnimateType.SlideInRightView = new AnimateType("SlideInRightView", 0x2F, SlideInRightViewAnimator.class);
        AnimateType.SlideInUp = new AnimateType("SlideInUp", 0x30, SlideInUpAnimator.class);
        AnimateType.SlideInDown = new AnimateType("SlideInDown", 49, SlideInDownAnimator.class);
        AnimateType.SlideOutLeft = new AnimateType("SlideOutLeft", 50, SlideOutLeftAnimator.class);
        AnimateType.SlideOutRight = new AnimateType("SlideOutRight", 51, SlideOutRightAnimator.class);
        AnimateType.SlideOutUp = new AnimateType("SlideOutUp", 52, SlideOutUpAnimator.class);
        AnimateType.SlideOutDown = new AnimateType("SlideOutDown", 53, SlideOutDownAnimator.class);
        AnimateType.ZoomIn = new AnimateType("ZoomIn", 54, ZoomInAnimator.class);
        AnimateType.ZoomInDown = new AnimateType("ZoomInDown", 55, ZoomInDownAnimator.class);
        AnimateType.ZoomInLeft = new AnimateType("ZoomInLeft", 56, ZoomInLeftAnimator.class);
        AnimateType.ZoomInRight = new AnimateType("ZoomInRight", 57, ZoomInRightAnimator.class);
        AnimateType.ZoomInUp = new AnimateType("ZoomInUp", 58, ZoomInUpAnimator.class);
        AnimateType.ZoomOut = new AnimateType("ZoomOut", 59, ZoomOutAnimator.class);
        AnimateType.ZoomOutDown = new AnimateType("ZoomOutDown", 60, ZoomOutDownAnimator.class);
        AnimateType.ZoomOutLeft = new AnimateType("ZoomOutLeft", 61, ZoomOutLeftAnimator.class);
        AnimateType.ZoomOutRight = new AnimateType("ZoomOutRight", 62, ZoomOutRightAnimator.class);
        AnimateType.ZoomOutUp = new AnimateType("ZoomOutUp", 0x3F, ZoomOutUpAnimator.class);
        AnimateType.ctq = new AnimateType[]{AnimateType.Flash, AnimateType.Pulse, AnimateType.RubberBand, AnimateType.Shake, AnimateType.Swing, AnimateType.Wobble, AnimateType.Bounce, AnimateType.Tada, AnimateType.StandUp, AnimateType.Wave, AnimateType.RollIn, AnimateType.RollOut, AnimateType.BounceIn, AnimateType.BounceInDown, AnimateType.BounceInLeft, AnimateType.BounceInRight, AnimateType.BounceInUp, AnimateType.FadeIn, AnimateType.FadeInUp, AnimateType.FadeInDown, AnimateType.FadeInLeft, AnimateType.FadeInRight, AnimateType.FadeOut, AnimateType.FadeOutDown, AnimateType.FadeOutLeft, AnimateType.FadeOutRight, AnimateType.FadeOutUp, AnimateType.FlipInX, AnimateType.FlipOutX, AnimateType.FlipInY, AnimateType.FlipOutY, AnimateType.Rotate, AnimateType.HalfRotate, AnimateType.FlipHalfRotate, AnimateType.FlipRotate, AnimateType.RotateIn, AnimateType.RotateInDownLeft, AnimateType.RotateInDownRight, AnimateType.RotateInUpLeft, AnimateType.RotateInUpRight, AnimateType.RotateOut, AnimateType.RotateOutDownLeft, AnimateType.RotateOutDownRight, AnimateType.RotateOutUpLeft, AnimateType.RotateOutUpRight, AnimateType.SlideInLeft, AnimateType.SlideInRight, AnimateType.SlideInRightView, AnimateType.SlideInUp, AnimateType.SlideInDown, AnimateType.SlideOutLeft, AnimateType.SlideOutRight, AnimateType.SlideOutUp, AnimateType.SlideOutDown, AnimateType.ZoomIn, AnimateType.ZoomInDown, AnimateType.ZoomInLeft, AnimateType.ZoomInRight, AnimateType.ZoomInUp, AnimateType.ZoomOut, AnimateType.ZoomOutDown, AnimateType.ZoomOutLeft, AnimateType.ZoomOutRight, AnimateType.ZoomOutUp};
    }

    private AnimateType(String s, int v, Class class0) {
        super(s, v);
        this.animatorClazz = class0;
    }

    public BaseViewAnimator getAnimator() {
        try {
            return (BaseViewAnimator)this.animatorClazz.newInstance();
        }
        catch(Exception unused_ex) {
            throw new Error("Can not init animatorClazz instance");
        }
    }

    public static AnimateType valueOf(String s) {
    }

    public static AnimateType[] values() {
    }
}

