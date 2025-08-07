package dji.midware.data.manager.P3;

import android.content.Context;
import android.util.Log;
import dji.log.DJILog;
import dji.log.DJILogHelper;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.config.P3.RCMode;
import dji.midware.data.model.P3.Data1860GetPushCheckStatus;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataGimbalGetPushType.DJIGimbalType;
import dji.midware.data.model.P3.DataGimbalGetPushType;
import dji.midware.data.model.P3.DataOsdGetPushCommon.DroneType;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushPowerStatus;
import dji.midware.link.DJILinkType;
import dji.midware.usb.P3.DJIUsbAccessoryReceiver.UsbModel;
import dji.midware.usb.P3.UsbAccessoryService;
import dji.midware.util.DJIEventBusUtil;
import dji.midware.util.DjiSharedPreferencesManager;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIProductManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIProductRcEvent extends Enum {
        public static final enum DJIProductRcEvent Changed;
        private static final DJIProductRcEvent[] kfQ;

        static {
        }

        private DJIProductRcEvent(String s, int v) {
        }

        public static DJIProductRcEvent valueOf(String s) {
        }

        public static DJIProductRcEvent[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIProductStatus extends Enum {
        public static final enum DJIProductStatus RemoteSetted;
        private static final DJIProductStatus[] kfR;

        static {
        }

        private DJIProductStatus(String s, int v) {
        }

        public static DJIProductStatus valueOf(String s) {
        }

        public static DJIProductStatus[] values() {
        }
    }

    private static final String TAG;
    private Context ctx;
    private CameraType jqr;
    private static final String kfB;
    private static DJIProductManager kfC;
    private final String kfD;
    private final String kfE;
    private final String kfF;
    private volatile boolean kfG;
    private volatile boolean kfH;
    private ProductType kfI;
    private CameraType kfJ;
    private ProductType kfK;
    private DroneType kfL;
    private RCMode kfM;
    private ProductType productType;

    static {
    }

    private DJIProductManager(Context context0) {
    }

    public void Illllllllllllllllllllllllllll(ProductType productType0) {
        synchronized(this) {
            if(productType0 == ProductType.litchiX && this.productType == ProductType.litchiS) {
                productType0 = ProductType.litchiS;
            }
            if(this.kfI != productType0) {
                this.kfI = productType0;
                DJIEventBusUtil.getDefault().post(DJIProductRcEvent.Changed);
                DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ctx, "PRODUCT_RC_KEY", this.kfI.value());
            }
            DJILog.d("DJIProductManager", "updateRCType rcType: " + this.kfI, new Object[0]);
            DJILogHelper.getInstance().LOGI("DJIProductManager", "===rcType===[" + productType0 + "]", false, true);
        }
    }

    public void Kk(ProductType productType0) {
    }

    private void Wwwwww(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILinkType dJILinkType0) {
        int v;
        synchronized(this) {
            ProductType productType0 = null;
            switch(dji.midware.data.manager.P3.DJIProductManager.1.kfN[dJILinkType0.ordinal()]) {
                case 1: 
                case 2: 
                case 3: {
                    if(!ProductType.isValidType(this.kfI) || (this.kfI.isFromWifi())) {
                        productType0 = ProductType.Tomato;
                        v = 1;
                        break;
                    }
                    if(UsbAccessoryService.getInstance().dIH() == UsbModel.AG) {
                        DJILog.d("DJIProductManager", "2", new Object[0]);
                        productType0 = ProductType.PomatoRTK;
                        v = 0;
                        break;
                    }
                    v = 0;
                    break;
                }
                case 4: {
                    if(DataCameraGetPushStateInfo.getInstance().isGetted()) {
                        this.jqr = DataCameraGetPushStateInfo.getInstance().getCameraType(0);
                        this.Wwwwww(this.jqr);
                        switch(dji.midware.data.manager.P3.DJIProductManager.1.kcs[this.jqr.ordinal()]) {
                            case 1: {
                                productType0 = ProductType.Longan;
                                break;
                            }
                            case 2: {
                                productType0 = ProductType.LonganZoom;
                                break;
                            }
                            case 3: 
                            case 4: {
                                productType0 = ProductType.KumquatX;
                                if(!this.dpq()) {
                                    this.Kk(productType0);
                                    Log.d("Set Type:", "updateRcTypeByLinkType:" + productType0);
                                    this.qO(true);
                                }
                                break;
                            }
                            case 5: {
                                productType0 = ProductType.Mammoth;
                                break;
                            }
                            case 6: {
                                productType0 = ProductType.WM230;
                                break;
                            }
                            case 7: 
                            case 8: {
                                productType0 = ProductType.WM240;
                                break;
                            }
                            case 9: 
                            case 10: {
                                productType0 = ProductType.WM245;
                                break;
                            }
                            default: {
                                this.qO(false);
                            }
                        }
                        if(!this.dpq()) {
                            this.Kk(productType0);
                            this.qO(true);
                        }
                    }
                    v = 0;
                    break;
                }
                case 5: {
                    DJILog.d("DJIProductManager", "ble link", new Object[0]);
                    ProductType productType1 = ProductType.LonganMobile;
                    DJILog.d("DJIProductManager", "DataGimbalGetPushType getted？ :" + DataGimbalGetPushType.getInstance().isGetted(), new Object[0]);
                    if(DataGimbalGetPushType.getInstance().isGetted()) {
                        DJIGimbalType dataGimbalGetPushType$DJIGimbalType0 = DataGimbalGetPushType.getInstance().getType();
                        if(dataGimbalGetPushType$DJIGimbalType0 == DJIGimbalType.HG300) {
                            productType1 = ProductType.LonganMobile;
                        }
                        else if(dataGimbalGetPushType$DJIGimbalType0 == DJIGimbalType.HG301) {
                            productType1 = ProductType.LonganMobile2;
                        }
                        DJILog.d("DJIProductManager", "DataGimbalGetPushType getted, Type:" + dataGimbalGetPushType$DJIGimbalType0, new Object[0]);
                    }
                    if(productType1 != null) {
                        this.qO(true);
                        this.Kk(productType1);
                        this.qN(true);
                    }
                    v = 0;
                    break;
                }
                default: {
                    this.qO(false);
                    v = 0;
                    break;
                }
            }
            if(productType0 != null && this.kfI != productType0) {
                this.kfI = productType0;
                DJIEventBusUtil.getDefault().post(DJIProductRcEvent.Changed);
                if(v != 0) {
                    this.qO(false);
                }
            }
            DJILogHelper.getInstance().LOGI("", "===rcType bylink===[" + productType0 + "]", false, true);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RCMode rCMode0) {
    }

    public static DJIProductManager build(Context context0) {
        DJIProductManager dJIProductManager0;
        Class class0 = DJIProductManager.class;
        synchronized(class0) {
            if(DJIProductManager.kfC == null) {
                DJIProductManager.kfC = new DJIProductManager(context0);
                DJIProductManager.kfC.init();
            }
            else {
                DJIEventBusUtil.register(DJIProductManager.kfC);
            }
            dJIProductManager0 = DJIProductManager.kfC;
        }
        return dJIProductManager0;
    }

    public void destroy() {
    }

    public ProductType dpn() {
    }

    public ProductType dpo() {
    }

    public ProductType dpp() {
    }

    public boolean dpq() {
    }

    private void dpr() {
    }

    public boolean dps() {
    }

    public RCMode dpt() {
    }

    public CameraType getCameraType() {
    }

    public static DJIProductManager getInstance() {
    }

    public int getSubType() {
        Data1860GetPushCheckStatus data1860GetPushCheckStatus0 = Data1860GetPushCheckStatus.getInstance();
        int v = data1860GetPushCheckStatus0.isGetted() ? data1860GetPushCheckStatus0.getDeviceSubType() : 0;
        if(this.dpo() == ProductType.WM240) {
            CameraType dataCameraGetPushStateInfo$CameraType0 = DataCameraGetPushStateInfo.getInstance().getCameraType();
            if(dataCameraGetPushStateInfo$CameraType0 == CameraType.DJICameraTypeFC240_1) {
                v = 1;
            }
            else if(dataCameraGetPushStateInfo$CameraType0 == CameraType.DJICameraTypeFC240) {
                v = 2;
            }
        }
        if(this.dpo() == ProductType.WM245) {
            CameraType dataCameraGetPushStateInfo$CameraType1 = DataCameraGetPushStateInfo.getInstance().getCameraType();
            if(dataCameraGetPushStateInfo$CameraType1 == CameraType.DJICameraTypeFC245_IMX477) {
                return 1;
            }
            return dataCameraGetPushStateInfo$CameraType1 == CameraType.DJICameraTypeFC2403 ? 2 : v;
        }
        return v;
    }

    public void init() {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataGimbalGetPushType dataGimbalGetPushType0) {
        DJIGimbalType dataGimbalGetPushType$DJIGimbalType0 = dataGimbalGetPushType0.getType();
        ProductType productType0 = dataGimbalGetPushType$DJIGimbalType0 == DJIGimbalType.HG301 ? ProductType.LonganMobile2 : null;
        DJILog.d("DJIProductManager", "DataGimbalGetPushType push, Type:" + dataGimbalGetPushType$DJIGimbalType0, new Object[0]);
        if(productType0 != null) {
            this.qO(true);
            this.Kk(productType0);
            this.qN(true);
        }
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
        if(dataOsdGetPushCommon0.isPushLosed()) {
            return;
        }
        if(this.kfL == null) {
            this.kfL = dataOsdGetPushCommon0.getDroneType();
            switch(dji.midware.data.manager.P3.DJIProductManager.1.kfO[this.kfL.ordinal()]) {
                case 1: {
                    this.Kk(ProductType.N1);
                    this.qN(true);
                    break;
                }
                case 2: {
                    this.Kk(ProductType.A3);
                    this.qN(true);
                    break;
                }
                case 3: {
                    this.Kk(ProductType.PM820);
                    this.qN(true);
                    break;
                }
                case 4: {
                    this.Kk(ProductType.PM820PRO);
                    this.qN(true);
                    break;
                }
                case 5: {
                    this.Kk(ProductType.A2);
                    this.qN(true);
                    break;
                }
                case 6: {
                    this.Kk(ProductType.Orange2);
                    this.qN(true);
                    break;
                }
                case 7: {
                    this.Kk(ProductType.N3);
                    this.qN(true);
                    break;
                }
                case 8: {
                    this.Kk(ProductType.Tomato);
                    this.qN(true);
                    break;
                }
                case 9: {
                    this.Kk(ProductType.Potato);
                    this.qN(true);
                    break;
                }
                case 10: {
                    this.Kk(ProductType.Pomato);
                    this.qN(true);
                    break;
                }
                case 11: {
                    this.Kk(ProductType.KumquatX);
                    this.qN(true);
                    break;
                }
                case 12: {
                    DJILogHelper.getInstance().LOGI("", "droneType=" + this.kfL, false, true);
                    this.Kk(ProductType.Mammoth);
                    this.qO(true);
                    break;
                }
                case 13: {
                    this.Kk(ProductType.WM230);
                    this.qO(true);
                    break;
                }
                case 14: {
                    this.Kk(ProductType.WM240);
                    this.qO(true);
                    break;
                }
                case 15: {
                    this.Kk(ProductType.WM245);
                    this.qO(true);
                    break;
                }
                case 16: {
                    this.Kk(ProductType.M200);
                    this.qN(true);
                    break;
                }
                case 17: {
                    this.Kk(ProductType.M210);
                    this.qN(true);
                    break;
                }
                case 18: {
                    this.Kk(ProductType.M210RTK);
                    this.qN(true);
                    break;
                }
                case 19: {
                    this.Kk(ProductType.PM420);
                    this.qN(true);
                    break;
                }
                case 20: {
                    this.Kk(ProductType.PM420PRO);
                    this.qN(true);
                    break;
                }
                case 21: {
                    this.Kk(ProductType.PM420PRO_RTK);
                    this.qN(true);
                    break;
                }
                case 22: {
                    this.Kk(ProductType.PM430PRO_RTK);
                    this.qN(true);
                    break;
                }
                case 23: {
                    this.Kk(ProductType.PomatoSDR);
                    this.qN(true);
                    break;
                }
                case 24: {
                    this.Kk(ProductType.PomatoRTK);
                    this.qN(true);
                    break;
                }
                case 25: {
                    this.Kk(ProductType.P4M);
                    this.qN(true);
                    break;
                }
                case 26: {
                    this.Kk(ProductType.WM247);
                    this.qO(true);
                }
            }
            DJILogHelper.getInstance().LOGI("DJIProductManager", "According To DroneType=" + this.kfL + " and SetType " + this.dpo(), false, true);
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataOsdGetPushPowerStatus dataOsdGetPushPowerStatus0) {
        ProductType productType0;
        DJILogHelper.getInstance().LOGI("", "===DataOsdGetPushPowerStatus===[" + dataOsdGetPushPowerStatus0.getPowerStatus() + "]", false, true);
        if(this.jqr == null) {
            productType0 = null;
        }
        else {
            switch(dji.midware.data.manager.P3.DJIProductManager.1.kcs[this.jqr.ordinal()]) {
                case 1: {
                    productType0 = ProductType.Longan;
                    break;
                }
                case 2: {
                    productType0 = ProductType.LonganZoom;
                    break;
                }
                case 11: {
                    productType0 = ProductType.LonganPro;
                    break;
                }
                case 12: {
                    productType0 = ProductType.LonganRaw;
                    break;
                }
                default: {
                    productType0 = null;
                }
            }
        }
        if(productType0 != null) {
            this.Kk(productType0);
            this.qN(true);
        }
    }

    public void onEvent3BackgroundThread(DJILinkType dJILinkType0) {
    }

    public void qN(boolean z) {
    }

    public void qO(boolean z) {
    }

    class dji.midware.data.manager.P3.DJIProductManager.1 {
        static final int[] $SwitchMap$dji$midware$data$manager$P3$DataCameraEvent;
        static final int[] bHJ;
        static final int[] kcs;
        static final int[] kfN;
        static final int[] kfO;
        static final int[] kfP;

        static {
        }
    }

}

