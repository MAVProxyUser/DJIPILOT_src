package dji.midware.util;

import dji.midware.component.DJIComponentManager.CameraComponentType;
import dji.midware.parser.plugins.DJIPluginLBChanneParser.DJILBChannelID;

public class DoubleCameraSupportUtil {
    public static final int lpP;
    public static final int lpQ;
    public static final int lpR;
    public static final int lpS;
    public static final int lpT;
    public static final int lpU;
    public static final int lpV;
    public static final int lpW;
    public static final String lpX;
    public static final int lpY;
    public static final int lpZ;
    public static volatile boolean lqa;
    private static final int lqb;
    private static final int lqc;
    private static volatile int lqd;
    private static volatile CameraComponentType lqe;
    private static volatile CameraComponentType lqf;
    private static volatile int lqg;
    private static volatile int lqh;
    private static volatile int lqi;

    static {
        DoubleCameraSupportUtil.lqe = CameraComponentType.None;
        DoubleCameraSupportUtil.lqf = CameraComponentType.None;
        DoubleCameraSupportUtil.lqg = -1;
        DoubleCameraSupportUtil.lqh = -1;
        DoubleCameraSupportUtil.lqi = 0;
    }

    public static void Sj(int v) {
        DoubleCameraSupportUtil.lqi = v;
    }

    public static void Sk(int v) {
        DoubleCameraSupportUtil.lqd = v;
        DoubleCameraSupportUtil.reset();
    }

    public static final int Sl(int v) {
        if(v != 0) {
            switch(v) {
                case 1: {
                    return 2;
                }
                case 2: 
                case 3: {
                    return 1;
                }
                case 4: {
                    return 4;
                }
                default: {
                    return 0;
                }
            }
            return 4;
        }
        return 0;
    }

    public static final int Sm(int v) {
    }

    public static final int Sn(int v) {
    }

    public static final int So(int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraComponentType dJIComponentManager$CameraComponentType0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraComponentType dJIComponentManager$CameraComponentType0) {
    }

    public static boolean dIv() {
    }

    public static boolean dIw() {
    }

    public static int dJc() {
        return DoubleCameraSupportUtil.lqi;
    }

    public static int dJd() {
        return DoubleCameraSupportUtil.lqd;
    }

    public static CameraComponentType dJe() {
    }

    public static CameraComponentType dJf() {
    }

    public static final int dJg() {
        int v10;
        int v9;
        int v8;
        int v7;
        int v6;
        int v5;
        int v4;
        int v3;
        int v2;
        int v1;
        int v;
        Class class0 = DoubleCameraSupportUtil.class;
        synchronized(class0) {
            if(DoubleCameraSupportUtil.lqg != -1) {
                v = DoubleCameraSupportUtil.lqg;
                return v;
            }
            goto label_6;
        }
        return v;
        try {
        label_6:
            if(DoubleCameraSupportUtil.lqd > 0) {
                switch(dji.midware.util.DoubleCameraSupportUtil.1.$SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType[DoubleCameraSupportUtil.lqe.ordinal()]) {
                    case 1: 
                    case 2: 
                    case 3: {
                        DoubleCameraSupportUtil.lqg = DJILBChannelID.LiveView.value();
                        v2 = DoubleCameraSupportUtil.lqg;
                        return v2;
                    }
                    case 4: {
                        DoubleCameraSupportUtil.lqg = DJILBChannelID.ThirdLiveViewZ30.value();
                        v3 = DoubleCameraSupportUtil.lqg;
                        return v3;
                    }
                    case 5: 
                    case 6: 
                    case 7: {
                        DoubleCameraSupportUtil.lqg = DJILBChannelID.FourthLiveViewXT.value();
                        v4 = DoubleCameraSupportUtil.lqg;
                        return v4;
                    }
                    case 8: {
                        DoubleCameraSupportUtil.lqg = DJILBChannelID.PayloadLiveView.value();
                        v5 = DoubleCameraSupportUtil.lqg;
                        return v5;
                    }
                    default: {
                        v1 = DJILBChannelID.LiveView.value();
                        return v1;
                    }
                }
            }
            goto label_28;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return v1;
        try {
            DoubleCameraSupportUtil.lqg = DJILBChannelID.LiveView.value();
            v2 = DoubleCameraSupportUtil.lqg;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return v2;
        try {
            DoubleCameraSupportUtil.lqg = DJILBChannelID.ThirdLiveViewZ30.value();
            v3 = DoubleCameraSupportUtil.lqg;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return v3;
        try {
            DoubleCameraSupportUtil.lqg = DJILBChannelID.FourthLiveViewXT.value();
            v4 = DoubleCameraSupportUtil.lqg;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return v4;
        try {
            DoubleCameraSupportUtil.lqg = DJILBChannelID.PayloadLiveView.value();
            v5 = DoubleCameraSupportUtil.lqg;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return v5;
        try {
        label_28:
            switch(dji.midware.util.DoubleCameraSupportUtil.1.$SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType[DoubleCameraSupportUtil.lqf.ordinal()]) {
                case 1: 
                case 2: {
                    DoubleCameraSupportUtil.lqg = DJILBChannelID.LiveView.value();
                    v7 = DoubleCameraSupportUtil.lqg;
                    return v7;
                }
                case 4: {
                    DoubleCameraSupportUtil.lqg = DJILBChannelID.ThirdLiveViewZ30.value();
                    v8 = DoubleCameraSupportUtil.lqg;
                    return v8;
                }
                case 5: 
                case 6: 
                case 7: {
                    DoubleCameraSupportUtil.lqg = DJILBChannelID.FourthLiveViewXT.value();
                    v9 = DoubleCameraSupportUtil.lqg;
                    return v9;
                }
                case 8: {
                    DoubleCameraSupportUtil.lqg = DJILBChannelID.PayloadLiveView.value();
                    v10 = DoubleCameraSupportUtil.lqg;
                    return v10;
                }
                default: {
                    v6 = DJILBChannelID.LiveView.value();
                }
            }
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
        return v6;
    }

    public static final int dJh() {
    }

    public static final void reset() {
    }

    class dji.midware.util.DoubleCameraSupportUtil.1 {
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType;

        static {
        }
    }

}

