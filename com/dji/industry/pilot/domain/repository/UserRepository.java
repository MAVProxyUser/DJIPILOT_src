package com.dji.industry.pilot.domain.repository;

import com.dji.industry.pilot.domain.model.SmsType;
import com.dji.industry.pilot.domain.model.User;
import io.reactivex.Completable;
import io.reactivex.Single;

public interface UserRepository {
    Single O000(String arg1, String arg2);

    Single Un();

    Single Wwwwwwwwwwwwwwwwwwww(String arg1, String arg2, String arg3);

    Single Wwwwwwwwwwwwwwwwwwwww(String arg1, String arg2, String arg3);

    Single Wwwwwwwwwwwwwwwwwwwwwww(String arg1, String arg2, String arg3, String arg4);

    Single Wwwwwwwwwwwwwwwwwwwwwwww(String arg1, String arg2, String arg3, String arg4);

    Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, String arg2, SmsType arg3, String arg4);

    Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, String arg2, String arg3, SmsType arg4);

    Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, String arg2, String arg3, boolean arg4);

    void ahI();

    String ahJ();

    Single ahL();

    Single ahM();

    void ahN();

    Completable ahO();

    Single ahP();

    User ahv();

    Single ahw();

    Single checkWeakPassword(String arg1);

    boolean isLogin();

    Single registerByMobile(String arg1, String arg2, String arg3, String arg4);

    Single resetPasswordByMobile(String arg1, String arg2, String arg3, String arg4, String arg5);
}

