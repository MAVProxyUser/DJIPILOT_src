package com.dji.industry.pilot.data.repository.impl;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.data.model.PayloadWidgetModel;
import com.dji.industry.pilot.data.repository.ComponentDataRepository;
import com.dji.industry.pilot.data.repository.PayloadRepository;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.PayloadDeviceType;
import dji.common.payload.PayloadTextParam;
import dji.common.payload.PayloadWidget;
import dji.keysdk.PayloadKey;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PayloadDataRepository extends ComponentDataRepository implements PayloadRepository {
    static class SingleHolder {
        private static PayloadDataRepository cRY;

        static {
        }

        static PayloadDataRepository aih() {
        }
    }

    private static final String TAG;
    private volatile int cRX;

    private PayloadDataRepository() {
    }

    PayloadDataRepository(com.dji.industry.pilot.data.repository.impl.PayloadDataRepository.1 payloadDataRepository$10) {
    }

    private static List IIll(List list0) throws Exception {
    }

    private void IIlllllll(ObservableEmitter observableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.PayloadRepository
    public Observable Illllllllllllllllll(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.PayloadRepository
    public Observable Illlllllllllllllllll(CameraIndex cameraIndex0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadKey.create("FirmwareVersion", cameraIndex0.gimbalIndex())).map(-..Lambda.PayloadDataRepository.ELKJolGbRJyAz_kgapZJ2H6kBuQ.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.data.repository.PayloadRepository
    public Observable Illllllllllllllllllll(CameraIndex cameraIndex0) {
    }

    private ObservableSource Illlllllllllllllllllllllll(Integer integer0) throws Exception {
    }

    private ObservableSource Illllllllllllllllllllllllll(Integer integer0) throws Exception {
    }

    private ObservableSource Illlllllllllllllllllllllllll(Integer integer0) throws Exception {
    }

    private ObservableSource Illllllllllllllllllllllllllll(Integer integer0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.PayloadRepository
    public Observable Kkkkkkkkkkkkkkkkk(byte[] arr_b) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1) throws Exception {
        list1.addAll(list0);
        return list1;
    }

    private static PayloadDeviceType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.payload.PayloadDeviceType payloadDeviceType0) throws Exception {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetModel payloadWidgetModel0, PayloadWidgetModel payloadWidgetModel1) {
        if(payloadWidgetModel0 == null) {
            return 1;
        }
        return payloadWidgetModel1 == null ? -1 : payloadWidgetModel0.getIndex() - payloadWidgetModel1.getIndex();
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetModel payloadWidgetModel0, Integer integer0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, Integer integer0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.PayloadRepository
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadWidgetModel payloadWidgetModel0) {
    }

    private static dji.common.payload.PayloadDeviceType X(Object object0) throws Exception {
    }

    private static String Y(Object object0) throws Exception {
    }

    private static String Z(Object object0) throws Exception {
    }

    private static PayloadTextParam aa(Object object0) throws Exception {
    }

    private static List ab(Object object0) throws Exception {
    }

    private static List ac(Object object0) throws Exception {
        List list0 = new ArrayList();
        if(object0 != null) {
            try {
                if(((Object[])object0).length > 0) {
                    for(int v = 0; v < ((Object[])object0).length; ++v) {
                        Object object1 = ((Object[])object0)[v];
                        if((object1 instanceof PayloadWidget)) {
                            PayloadWidgetModel payloadWidgetModel0 = PayloadWidgetModel.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((PayloadWidget)object1));
                            if(payloadWidgetModel0 != null) {
                                list0.add(payloadWidgetModel0);
                            }
                        }
                    }
                }
                else {
                    LogUtil.d("PayloadDataRepository", "ObjectArray is null");
                }
            }
            catch(ClassCastException classCastException0) {
                classCastException0.printStackTrace();
                LogUtil.e("PayloadDataRepository", "getPayloadConfigWidget error:" + classCastException0.getMessage());
            }
        }
        Collections.sort(list0, -..Lambda.PayloadDataRepository.VcaITr9-36YIWVEO3f9xnXCPP-s.INSTANCE);
        return list0;
    }

    @Override  // com.dji.industry.pilot.data.repository.PayloadRepository
    public Observable afN() {
        return this.afR().flatMap(new -..Lambda.PayloadDataRepository.ivJeAFSvzcbT5DFRsSuX_KCa-tQ(this));
    }

    @Override  // com.dji.industry.pilot.data.repository.PayloadRepository
    public Observable afO() {
    }

    @Override  // com.dji.industry.pilot.data.repository.PayloadRepository
    public Observable afP() {
    }

    @Override  // com.dji.industry.pilot.data.repository.PayloadRepository
    public Observable afQ() {
        Observable observable0 = this.afP().map(-..Lambda.PayloadDataRepository.1M_GG9WtbX22kNi5rW3ocjezt4Y.INSTANCE).onErrorReturnItem(new ArrayList());
        return this.afO().onErrorReturnItem(new ArrayList()).zipWith(observable0, -..Lambda.PayloadDataRepository._5IEB-TGvhNx6QwGvqWhCE-LQOM.INSTANCE);
    }

    @Override  // com.dji.industry.pilot.data.repository.PayloadRepository
    public Observable afR() {
    }

    @Override  // com.dji.industry.pilot.data.repository.PayloadRepository
    public boolean afS() {
    }

    @Override  // com.dji.industry.pilot.data.repository.PayloadRepository
    public Observable afT() {
    }

    public boolean aig() {
    }

    public static PayloadDataRepository getInstance() {
    }

    public int getPayloadIndex() {
        return this.cRX;
    }

    @Override  // com.dji.industry.pilot.data.repository.PayloadRepository
    public Observable kX(int v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.PayloadRepository
    public Observable kY(int v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.PayloadRepository
    public int kZ(int v) {
    }

    public static ObservableSource lambda$0Odku1WKCt6zPoXakOl8ST6kd4g(PayloadDataRepository payloadDataRepository0, byte[] arr_b, Integer integer0) {
    }

    public static List lambda$1M_GG9WtbX22kNi5rW3ocjezt4Y(List list0) {
    }

    public static List lambda$DCnlhircefGjpelYSA7_YvkCOec(Object object0) {
    }

    public static ObservableSource lambda$Du6glysRH6bTQ17i_sjfECR56J8(PayloadDataRepository payloadDataRepository0, Integer integer0) {
    }

    public static String lambda$ELKJolGbRJyAz_kgapZJ2H6kBuQ(Object object0) {
    }

    public static ObservableSource lambda$HBDNOxUDo7XjB2BJIO9HioHeZ6k(PayloadDataRepository payloadDataRepository0, Integer integer0) {
    }

    public static String lambda$UGhtsYymRuowsudzp1FMhJrKe-0(Object object0) {
    }

    public static PayloadDeviceType lambda$VA59Py5X5EZO4baZjWv63fAVwao(dji.common.payload.PayloadDeviceType payloadDeviceType0) {
    }

    public static int lambda$VcaITr9-36YIWVEO3f9xnXCPP-s(PayloadWidgetModel payloadWidgetModel0, PayloadWidgetModel payloadWidgetModel1) {
    }

    public static List lambda$_5IEB-TGvhNx6QwGvqWhCE-LQOM(List list0, List list1) {
        return PayloadDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, list1);
    }

    public static ObservableSource lambda$ivJeAFSvzcbT5DFRsSuX_KCa-tQ(PayloadDataRepository payloadDataRepository0, Integer integer0) {
        return payloadDataRepository0.Illlllllllllllllllllllllll(integer0);
    }

    public static dji.common.payload.PayloadDeviceType lambda$kJqnUZy9UgE6jR21eYiBpSrY_ic(Object object0) {
    }

    public static void lambda$nwVo7QsF4uffAISlvleN3QeigZM(PayloadDataRepository payloadDataRepository0, ObservableEmitter observableEmitter0) {
    }

    public static List lambda$t-yj2f9MfVd0ph9bovu9gVZhhns(Object object0) {
    }

    public static ObservableSource lambda$uNcmbz5Kgd2b_79EfQU-9IpVDes(PayloadDataRepository payloadDataRepository0, PayloadWidgetModel payloadWidgetModel0, Integer integer0) {
        return payloadDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(payloadWidgetModel0, integer0);
    }

    public static ObservableSource lambda$vQFBMLU613_kEWt6hyi8bB3PB2k(PayloadDataRepository payloadDataRepository0, Integer integer0) {
    }

    public static PayloadTextParam lambda$xefqw9TP0FGh94OsP-J_phlZBAg(Object object0) {
    }

    public boolean lb(int v) {
    }

    class com.dji.industry.pilot.data.repository.impl.PayloadDataRepository.1 {
    }

}

