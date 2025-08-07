package com.dji.industry.pilot.data.repository;

import android.text.TextUtils;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.StringUtil;
import com.dji.industry.pilot.data.cache.FlightHubProviders;
import com.dji.industry.pilot.data.entity.FlyOrderModel;
import com.dji.industry.pilot.data.entity.TeamModel;
import com.dji.industry.pilot.data.service.FlightHubService;
import com.dji.industry.pilot.data.service.ServiceFactory;
import com.dji.industry.pilot.data.service.config.FlightHubConfig;
import com.dji.industry.pilot.data.utils.EncryptUtil;
import com.dji.industry.pilot.domain.model.FlightHubLevel;
import com.dji.industry.pilot.domain.model.FlyRecord;
import com.dji.industry.pilot.domain.model.User;
import com.dji.industry.pilot.domain.repository.FlightHubRepository;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleSource;
import io.reactivex.schedulers.Schedulers;
import io.rx_cache2.EvictProvider;
import io.rx_cache2.internal.RxCache;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class FlightHubDataRepository extends BaseDataRepository implements FlightHubRepository {
    private String cOA;
    private String cOB;
    private String cOC;
    private FlightHubService cOD;
    private FlightHubProviders cOE;
    private UserDataRepository cOF;
    private RxCache cOG;
    private final String cOH;
    private final String cOI;
    private final String cOJ;
    private final String cOK;

    private static List Illlll(List list0) throws Exception {
        List list1 = new ArrayList();
        if(list0 != null && !list0.isEmpty()) {
            for(Object object0: list0) {
                list1.add(((TeamModel)object0).fromModel());
            }
        }
        return list1;
    }

    private static Boolean Kkk(Integer integer0) throws Exception {
    }

    private static Boolean Kkkk(Integer integer0) throws Exception {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwww(Throwable throwable0) throws Exception {
    }

    private String Wwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) throws UnsupportedEncodingException {
        String s3 = URLEncoder.encode(ServiceFactory.Wwww(FlightHubConfig.class), "UTF-8");
        String s4 = "CN".equalsIgnoreCase(Locale.getDefault().getCountry()) ? "zh" : "en";
        String s5 = ServiceFactory.Kkkkkkkkkkkkkkkkkkkkkkkkk(FlightHubConfig.class);
        HashMap hashMap0 = new HashMap();
        hashMap0.put("pilot_id", s);
        hashMap0.put("pilot_name", s1);
        hashMap0.put("t", "1710882396681");
        hashMap0.put("sign", "");
        hashMap0.put("keyFlag", s5);
        String s6 = EncryptUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hashMap0, ServiceFactory.Www(FlightHubConfig.class)).toLowerCase();
        try {
            String s7 = EncryptUtil.OO0(s, ServiceFactory.Www(FlightHubConfig.class));
            return AndUtil.TF() ? StringUtil.Wwwwwwwwwwwwwwwwwwwwww(new String[]{"file:///android_asset/htmls/teaminfo/index_index.html", "?sn=", s2, "&t=", "1710882396681", "&locale=", s4, "&url=", s3, "&sign=", s6, "&pilot_id=", s, "&pilot_name=", s1, "&keyFlag=", s5, "&decryptPilotId=", s7, "&deviceType=", "pad"}) : StringUtil.Wwwwwwwwwwwwwwwwwwwwww(new String[]{"file:///android_asset/htmls/teaminfo/index_index.html", "?sn=", s2, "&t=", "1710882396681", "&locale=", s4, "&url=", s3, "&sign=", s6, "&pilot_id=", s, "&pilot_name=", s1, "&keyFlag=", s5, "&decryptPilotId=", s7, "&deviceType=", "phone"});
        }
        catch(Exception unused_ex) {
            return AndUtil.TF() ? StringUtil.Wwwwwwwwwwwwwwwwwwwwww(new String[]{"file:///android_asset/htmls/teaminfo/index_index.html", "?sn=", s2, "&t=", "1710882396681", "&locale=", s4, "&url=", s3, "&sign=", s6, "&pilot_id=", s, "&pilot_name=", s1, "&keyFlag=", s5, "&decryptPilotId=", s, "&deviceType=", "pad"}) : StringUtil.Wwwwwwwwwwwwwwwwwwwwww(new String[]{"file:///android_asset/htmls/teaminfo/index_index.html", "?sn=", s2, "&t=", "1710882396681", "&locale=", s4, "&url=", s3, "&sign=", s6, "&pilot_id=", s, "&pilot_name=", s1, "&keyFlag=", s5, "&decryptPilotId=", s, "&deviceType=", "phone"});
        }
    }

    private FlightHubService Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(User user0) throws Exception {
        String s;
        if(user0.are()) {
            s = TextUtils.isEmpty(user0.getRegisterPhone()) ? String.valueOf(user0.ZX()) : user0.getRegisterPhone();
        }
        else {
            s = user0.getEmail();
        }
        this.cOA = this.eO(s);
        this.cOB = this.eP(s);
        this.cOC = user0.getNickName();
        if(!TextUtils.isEmpty(this.cOA)) {
            this.cOD = ServiceFactory.getInstance().fu(this.cOB);
        }
        return this.cOD;
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubService flightHubService0) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, FlightHubService flightHubService0) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubService flightHubService0) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, FlightHubService flightHubService0) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, FlightHubService flightHubService0) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, String s1, String s2, FlightHubService flightHubService0) throws Exception {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyOrderModel flyOrderModel0, FlightHubService flightHubService0) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubService flightHubService0) throws Exception {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, FlightHubService flightHubService0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubLevel flightHubLevel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, SingleEmitter singleEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, String s1, String s2) {
        return this.afc().Kkkkkkkkk(new -..Lambda.FlightHubDataRepository.HxR0vSjU-XDYvx0HzLsKcI_bC28(this, v, s, s1, s2)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyRecord flyRecord0) {
    }

    public Single afc() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public Single afd() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public String afe() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public Boolean aff() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public void afg() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public Single br(boolean z) {
        Single single0 = this.afc().Kkkkkkkkk(new -..Lambda.FlightHubDataRepository.eSuKMkXYyus9QLCpl8qjQpohVDw(this));
        return this.cOE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(single0, new EvictProvider(z)).Kkkkkkk(-..Lambda.n6iskNtxjTFGjf2oRzTPoFT-6Ww.INSTANCE).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public Single bs(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public Single bt(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public void bu(boolean z) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public String eO(String s) {
    }

    public String eP(String s) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public Single eQ(String s) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public Single eR(String s) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public Single eS(String s) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public Single eT(String s) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.FlightHubRepository
    public Single kR(int v) {
    }

    public static SingleSource lambda$04sH0WwafHeiJ3mjhErMP9mPYtA(FlightHubDataRepository flightHubDataRepository0, int v, FlightHubService flightHubService0) {
    }

    public static SingleSource lambda$DjBOedQL0RKEPAYMt4qCYxPEP_Q(FlyOrderModel flyOrderModel0, FlightHubService flightHubService0) {
    }

    public static Boolean lambda$ErsK1hBSGDqmrDXh1uCFrGtqAPc(Integer integer0) {
        return FlightHubDataRepository.Kkkk(integer0);
    }

    public static SingleSource lambda$HxR0vSjU-XDYvx0HzLsKcI_bC28(FlightHubDataRepository flightHubDataRepository0, int v, String s, String s1, String s2, FlightHubService flightHubService0) {
    }

    public static SingleSource lambda$IgfHoH6ahhEwEPNUxDS6kMo_SoY(FlightHubDataRepository flightHubDataRepository0, String s, FlightHubService flightHubService0) {
    }

    public static SingleSource lambda$JJ6T0YHFOu0leTb8gLAsec2RJkw(FlightHubDataRepository flightHubDataRepository0, FlightHubService flightHubService0) {
        return flightHubDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightHubService0);
    }

    public static Boolean lambda$Sqch5ll2mLE9vX3ARv3RobhmlDQ(Integer integer0) {
    }

    public static SingleSource lambda$_XQqs-R-xjjoIyiY8d74WzpGKE4(FlightHubDataRepository flightHubDataRepository0, String s, FlightHubService flightHubService0) {
    }

    public static SingleSource lambda$d9F1fqfEnCS7jriIENGlrFn6JD4(FlightHubDataRepository flightHubDataRepository0, String s, FlightHubService flightHubService0) {
    }

    public static Boolean lambda$daOxkNg_ve-eKR1Z-l-m5tmt4jI(FlightHubLevel flightHubLevel0) {
    }

    public static SingleSource lambda$eSuKMkXYyus9QLCpl8qjQpohVDw(FlightHubDataRepository flightHubDataRepository0, FlightHubService flightHubService0) {
        return flightHubDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flightHubService0);
    }

    public static SingleSource lambda$kGa5TYx3qCqwxMa4ek6eGOTnUf4(FlightHubDataRepository flightHubDataRepository0, FlightHubService flightHubService0) {
    }

    public static void lambda$mw6HZGV27pwkrkmaJ3G0cBco08Y(FlightHubDataRepository flightHubDataRepository0, String s, SingleEmitter singleEmitter0) {
    }

    public static List lambda$uh8u3dIlBtZxfTQTJJl49nWzNzI(List list0) {
    }

    public static SingleSource lambda$y6z7l42AlKPuhdW4LtJvvRmhw0w(Throwable throwable0) {
    }

    public static FlightHubService lambda$zjwEMQXVu3X6alrurbCYeigRyfY(FlightHubDataRepository flightHubDataRepository0, User user0) {
    }
}

