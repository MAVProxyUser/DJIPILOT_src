package dji.internal.version;

import android.content.Context;
import dji.midware.component.DJIComponentManager.RcComponentType;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus;
import java.util.List;
import java.util.Map;

public class DJIVersionRC {
    public interface RcVersionListener {
        void onUpdate(String arg1);
    }

    public interface RcVersionListenerOnce extends RcVersionListener {
    }

    private static final String TAG;
    private Context context;
    private static final boolean jNV;
    private DJIVersionBaseComponent jOe;
    private final Map jOg;
    private final List mListeners;
    private RcComponentType rcComponentType;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcVersionListenerOnce dJIVersionRC$RcVersionListenerOnce0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcVersionListener dJIVersionRC$RcVersionListener0) {
    }

    private DJIVersionBaseComponent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcComponentType dJIComponentManager$RcComponentType0) {
    }

    public RcVersionListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcVersionListener dJIVersionRC$RcVersionListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcVersionListenerOnce dJIVersionRC$RcVersionListenerOnce0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcVersionListenerOnce dJIVersionRC$RcVersionListenerOnce0, long v) {
    }

    public void bPu() {
    }

    public String getVersion() {
        return this.jOe == null ? null : this.jOe.dhe();
    }

    public void init(Context context0) {
    }

    public static void lambda$F-cxSL4I1UVktsYtZNAUXoPkwGw(DJIVersionRC dJIVersionRC0, RcVersionListenerOnce dJIVersionRC$RcVersionListenerOnce0) {
        dJIVersionRC0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIVersionRC$RcVersionListenerOnce0);
    }

    public void onEvent3BackgroundThread(DJIVersionBaseComponent dJIVersionBaseComponent0) {
    }

    public void onEvent3BackgroundThread(RcComponentType dJIComponentManager$RcComponentType0) {
    }

    public void onEvent3BackgroundThread(DataCommonGetPushUpgradeStatus dataCommonGetPushUpgradeStatus0) {
    }

    private void updateValue() {
    }

    class dji.internal.version.DJIVersionRC.1 {
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType;

        static {
            dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType = new int[RcComponentType.values().length];
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.P3P4.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.P4PSdr.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.P4P.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.P4A.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.Inspire.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.LB2.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.Inspire2.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.Cendence.ordinal()] = 8;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.CendenceSDR.ordinal()] = 9;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.FoldingDrone.ordinal()] = 10;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.Spark.ordinal()] = 11;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.WM230.ordinal()] = 12;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.WM240.ordinal()] = 13;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.WM245.ordinal()] = 14;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.RM500.ordinal()] = 15;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.PM430.ordinal()] = 16;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.internal.version.DJIVersionRC.1.$SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType[RcComponentType.P4RTK.ordinal()] = 17;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

