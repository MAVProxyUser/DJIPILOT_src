package com.dji.industry.pilot.data.service;

import com.dji.industry.pilot.data.service.config.AccountConfig;
import com.dji.industry.pilot.data.service.config.BaseConfig.ServiceTypeEnum;
import com.dji.industry.pilot.data.service.config.BindingConfig;
import com.dji.industry.pilot.data.service.config.FlightHubConfig;
import com.dji.industry.pilot.data.service.config.FlightRecordConfig;
import com.dji.industry.pilot.data.service.config.RtkConfig;
import com.dji.industry.pilot.data.service.config.UpgradeConfig;
import com.dji.industry.pilot.data.service.converter.EmptyJsonLenientConverterFactory;
import com.dji.industry.pilot.data.service.converter.ServiceGsonConverterFactory;
import com.dji.industry.pilot.data.service.interceptor.FlightHubAuthInterceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit.Builder;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;

public class ServiceFactory {
    static final class SingletonHolder {
        private static ServiceFactory cTg;

        static {
            SingletonHolder.cTg = new ServiceFactory(null);
        }

        static ServiceFactory aiY() {
            return SingletonHolder.cTg;
        }
    }

    private static OkHttpClient cTe;
    private static final String cTf;

    private ServiceFactory() {
    }

    ServiceFactory(com.dji.industry.pilot.data.service.ServiceFactory.1 serviceFactory$10) {
    }

    public static String Kkkkkkkkkkkkkkkkkkkkkkkkk(Class class0) {
    }

    public static String Kkkkkkkkkkkkkkkkkkkkkkkkkk(Class class0) {
    }

    public static String Www(Class class0) {
        String s = class0.getName();
        if(FlightHubConfig.class.getName().equals(s)) {
            return FlightHubConfig.getInstance().aja();
        }
        if(AccountConfig.class.getName().equals(s)) {
            return AccountConfig.getInstance().aja();
        }
        if(BindingConfig.class.getName().equals(s)) {
            return BindingConfig.getInstance().aja();
        }
        return UpgradeConfig.class.getName().equals(s) ? UpgradeConfig.getInstance().aja() : "default_value";
    }

    public static String Wwww(Class class0) {
        String s = class0.getName();
        if(FlightHubConfig.class.getName().equals(s)) {
            return FlightHubConfig.getInstance().aiZ();
        }
        if("com.dji.industry.pilot.data.service.config.AccountConfig".equals(s)) {
            return AccountConfig.getInstance().aiZ();
        }
        if("com.dji.industry.pilot.data.service.config.BindingConfig".equals(s)) {
            return BindingConfig.getInstance().aiZ();
        }
        if("com.dji.industry.pilot.data.service.config.UpgradeConfig".equals(s)) {
            return UpgradeConfig.getInstance().aiZ();
        }
        if("com.dji.industry.pilot.data.service.config.FlightRecordConfig".equals(s)) {
            return FlightRecordConfig.getInstance().aiZ();
        }
        return "com.dji.industry.pilot.data.service.config.RtkConfig".equals(s) ? RtkConfig.getInstance().aiZ() : "default_value";
    }

    public static ServiceTypeEnum Wwwww(Class class0) {
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s) {
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, Object object0) {
    }

    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s) {
        Builder retrofit$Builder0 = this.aiT();
        retrofit$Builder0.baseUrl(s);
        return retrofit$Builder0.build().create(class0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, ServiceTypeEnum baseConfig$ServiceTypeEnum0) {
    }

    private Builder aiT() {
        Builder retrofit$Builder0 = new Builder();
        retrofit$Builder0.validateEagerly(false);
        retrofit$Builder0.addCallAdapterFactory(RxJava2CallAdapterFactory.create());
        retrofit$Builder0.addConverterFactory(new EmptyJsonLenientConverterFactory(ServiceGsonConverterFactory.ajo()));
        retrofit$Builder0.client(ServiceFactory.cTe);
        return retrofit$Builder0;
    }

    public UpgradeService aiU() {
    }

    public UserService aiV() {
    }

    public BindingService aiW() {
    }

    public FlightRecordService aiX() {
    }

    public FlightHubService fu(String s) {
        Builder retrofit$Builder0 = this.aiT();
        retrofit$Builder0.baseUrl(ServiceFactory.Wwww(FlightHubConfig.class));
        retrofit$Builder0.client(ServiceFactory.cTe.newBuilder().addInterceptor(new FlightHubAuthInterceptor(s)).build());
        return (FlightHubService)retrofit$Builder0.build().create(FlightHubService.class);
    }

    public static ServiceFactory getInstance() {
    }

    class com.dji.industry.pilot.data.service.ServiceFactory.1 {
    }

}

