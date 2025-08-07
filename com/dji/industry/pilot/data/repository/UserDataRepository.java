package com.dji.industry.pilot.data.repository;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.text.TextUtils;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.utils.StringUtil;
import com.dji.industry.pilot.data.cache.UserProviders;
import com.dji.industry.pilot.data.cache.dao.UserEntityDao;
import com.dji.industry.pilot.data.cache.po.UserEntity;
import com.dji.industry.pilot.data.entity.UserModel;
import com.dji.industry.pilot.data.exception.TokenInvalidException;
import com.dji.industry.pilot.data.exception.UnavailableException;
import com.dji.industry.pilot.data.service.ServiceFactory;
import com.dji.industry.pilot.data.service.UserService;
import com.dji.industry.pilot.data.service.config.AccountConfig;
import com.dji.industry.pilot.data.service.config.ServiceConfig;
import com.dji.industry.pilot.data.utils.EncryptUtil;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.domain.model.SmsType;
import com.dji.industry.pilot.domain.model.User;
import com.dji.industry.pilot.domain.repository.UserRepository;
import dji.log.DJILog;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.rx_cache2.internal.RxCache;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

public class UserDataRepository extends BaseDataRepository implements UserRepository {
    static class LazyHolder {
        private static UserDataRepository cQx;

        static {
        }

        static UserDataRepository ahQ() {
        }
    }

    private RxCache cOG;
    private static final String cQi;
    private static final String cQj;
    private static final String cQk;
    private final UserService cQl;
    private final UserProviders cQm;
    private String cQn;
    private UserEntityDao cQo;
    private User cQp;
    private String cQq;
    private long cQr;
    private Disposable cQs;

    private UserDataRepository() {
    }

    UserDataRepository(com.dji.industry.pilot.data.repository.UserDataRepository.1 userDataRepository$10) {
    }

    private Boolean Kkkkkkkkkkkkkkkkkkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single O000(String s, String s1) {
        return this.cQl.loginByEmail(s, s1, null, null).Kkkkkkkkk(new -..Lambda.UserDataRepository.ePd67sQYju7gp5jvSDGFxa4SFKM(this)).Wwwwwwwwwwwwwwwwww(new -..Lambda.UserDataRepository.vV5dcFJEMVl-WVNpJWEkWn2wzys(this)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single Un() {
    }

    private static Boolean Wwwwwwwwwwwwwww(Throwable throwable0) throws Exception {
        return Boolean.valueOf(((boolean)(throwable0 instanceof TokenInvalidException ^ 1)));
    }

    private SingleSource Wwwwwwwwwwwwwwww(Throwable throwable0) throws Exception {
        return this.ahx().Kkkkkkkkk(new -..Lambda.UserDataRepository.ePd67sQYju7gp5jvSDGFxa4SFKM(this));
    }

    private static void Wwwwwwwwwwwwwwwww(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single Wwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single Wwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(User user0) throws Exception {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(User user0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(User user0) throws Exception {
        DJILog.d("update user profile successful.", new Object[0]);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(User user0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(User user0) {
        synchronized(this) {
            if(user0 == null) {
                return false;
            }
            goto label_4;
        }
        return false;
        try {
        label_4:
            user0.Sssssssssss(user0.arg() * 1000L);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(user0.getToken(), user0.arg());
            UserEntity userEntity0 = UserEntity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(user0);
            return this.cQo.insertOrReplace(userEntity0) > 0L;
        }
        catch(Throwable throwable0) {
        }
        throw throwable0;
    }

    private UserModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserModel userModel0) throws Exception {
        userModel0.setToken(this.cQp.getToken());
        return userModel0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
        User user0;
        List list0 = this.cQo.loadAll();
        if(list0 != null && !list0.isEmpty()) {
            UserEntity userEntity0 = (UserEntity)list0.get(0);
            user0 = userEntity0 == null ? null : userEntity0.toDo();
        }
        else {
            user0 = null;
        }
        if(!singleEmitter0.isDisposed()) {
            if(user0 != null) {
                singleEmitter0.onSuccess(user0);
                return;
            }
            singleEmitter0.onError(new UnavailableException("get user from db info is null"));
        }
    }

    private Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserModel userModel0) {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(User user0, Boolean boolean0) throws Exception {
        return boolean0.booleanValue() ? this.cQl.logout(String.valueOf(user0.ZX()), user0.getToken()) : Single.fE(Boolean.valueOf(true));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserModel userModel0, SingleEmitter singleEmitter0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(User user0, AccountManager accountManager0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0) throws Exception {
        try {
            AccountManager accountManager0 = AccountManager.get(Pandora.getContext());
            Account[] arr_account = accountManager0.getAccounts();
            ArrayList arrayList0 = new ArrayList();
            for(int v = 0; v < arr_account.length; ++v) {
                Account account0 = arr_account[v];
                if(account0.type.equals("com.dji.go")) {
                    arrayList0.add(account0);
                }
            }
            int v1 = arrayList0.size();
            if(v1 <= 0) {
                completableEmitter0.onComplete();
                return;
            }
            AtomicInteger atomicInteger0 = new AtomicInteger();
            for(Object object0: arrayList0) {
                accountManager0.removeAccount(((Account)object0), new AccountManagerCallback(((Account)object0), atomicInteger0, v1, completableEmitter0) {
                    final Account cQt;
                    final int cQu;
                    final CompletableEmitter cQv;
                    final UserDataRepository cQw;
                    final AtomicInteger val$count;

                    {
                        UserDataRepository.this = userDataRepository0;
                        this.cQt = account0;
                        this.val$count = atomicInteger0;
                        this.cQu = v;
                        this.cQv = completableEmitter0;
                        super();
                    }

                    @Override  // android.accounts.AccountManagerCallback
                    public void run(AccountManagerFuture accountManagerFuture0) {
                    }
                }, null);
                continue;
            }
        }
        catch(SecurityException securityException0) {
            DJILog.e(securityException0.getMessage(), new Object[0]);
        }
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, SmsType smsType0, String s2) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, SmsType smsType0) {
        String s3 = smsType0.value();
        return this.cQl.checkSmsCode(s, s1, s2, s3).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, boolean z) {
    }

    private User ahA() {
        List list0 = this.cQo.loadAll();
        if(list0 != null && !list0.isEmpty()) {
            UserEntity userEntity0 = (UserEntity)list0.get(0);
            return userEntity0 == null ? null : userEntity0.toDo();
        }
        return null;
    }

    private User ahB() {
    }

    public String ahC() {
        String s;
        synchronized(this) {
            if(this.cQq == null) {
                this.cQp = this.ahz();
                this.cQq = this.cQp == null ? this.ahE() : this.cQp.getToken();
            }
            s = this.cQq;
        }
        return s;
    }

    public boolean ahD() {
    }

    private String ahE() {
        String s = SharedPreferencesUtil.getString("pref_user_token", "", false);
        if(!StringUtil.isEmpty(s)) {
            try {
                JSONObject jSONObject0 = new JSONObject(EncryptUtil.decrypt(s));
                if(jSONObject0.has("token")) {
                    return jSONObject0.getString("token");
                }
            }
            catch(Throwable throwable0) {
                throwable0.printStackTrace();
            }
        }
        return null;
    }

    private long ahF() {
    }

    private void ahG() {
    }

    private void ahH() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public void ahI() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public String ahJ() {
        this.cQn = this.ahK();
        return ServiceFactory.Wwww(AccountConfig.class) + "apis/apprest/v1/" + "vcode?srandom=" + this.cQn;
    }

    private String ahK() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single ahL() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single ahM() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public void ahN() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Completable ahO() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single ahP() {
        return this.cQl.getUserByToken(this.cQp.getToken()).Kkkkkkk(new -..Lambda.UserDataRepository.rkyUWxOWmtgvSTYivh4frAICdCc(this)).Kkkkkkkkk(new -..Lambda.UserDataRepository.ePd67sQYju7gp5jvSDGFxa4SFKM(this)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public User ahv() {
        return this.ahz();
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single ahw() {
    }

    private Single ahx() {
    }

    private Single ahy() {
    }

    private User ahz() {
        User user0;
        synchronized(this) {
            if(this.cQp == null) {
                this.cQp = this.ahA();
                if(this.cQp == null) {
                    this.cQp = this.ahB();
                    if(this.cQp == null) {
                        this.cQp = new User();
                    }
                    else if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cQp)) {
                        this.ahG();
                    }
                }
            }
            user0 = this.cQp;
        }
        return user0;
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single checkWeakPassword(String s) {
        return this.cQl.checkWeakPassword(s).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    public static UserDataRepository getInstance() {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public boolean isLogin() {
        return (ServiceConfig.isLDMEnabled()) || this.ahv() != null && !TextUtils.isEmpty(this.ahv().getToken());
    }

    public static void lambda$B04mBbyFnk7wsitAVWw84MYqvJA(UserDataRepository userDataRepository0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$LC4jFDVe-Sfz9E70l5HZAD9GHgo(UserDataRepository userDataRepository0, UserModel userModel0, SingleEmitter singleEmitter0) {
    }

    public static SingleSource lambda$Qqj7doQplutY8AiVdECePjsDw-w(UserDataRepository userDataRepository0, Throwable throwable0) {
    }

    public static void lambda$RRk6EZhUV1WFthQC5gAFHZlPibI(User user0) {
    }

    public static void lambda$YaR5DTcOZrq23y4ZAHciBJRO93k(Throwable throwable0) {
        UserDataRepository.Wwwwwwwwwwwwwwwww(throwable0);
    }

    public static Boolean lambda$a5NoMwbwSvTKH52zY_FDNMJoOF4(UserDataRepository userDataRepository0, Boolean boolean0) {
    }

    public static SingleSource lambda$cwOtJiS0xlZRq45lQx9WUcK3hRY(UserDataRepository userDataRepository0, User user0, Boolean boolean0) {
    }

    public static Boolean lambda$fL0LGZ0Ue5-1DFPqSJ9p1rBFnB4(Throwable throwable0) {
        return UserDataRepository.Wwwwwwwwwwwwwww(throwable0);
    }

    public static void lambda$iq1xz_EDWEjhqBMPoj6olWoIgpY(UserDataRepository userDataRepository0, User user0) {
    }

    public static String lambda$ix5BQrCqA3fU6gxG-DGAMjUkai0(User user0) {
    }

    public static void lambda$k0ciHTZ19zktzKJAF31wxiUWco0(User user0, AccountManager accountManager0) {
    }

    public static UserModel lambda$rkyUWxOWmtgvSTYivh4frAICdCc(UserDataRepository userDataRepository0, UserModel userModel0) {
        return userDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(userModel0);
    }

    public static void lambda$vV5dcFJEMVl-WVNpJWEkWn2wzys(UserDataRepository userDataRepository0, User user0) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single registerByMobile(String s, String s1, String s2, String s3) {
    }

    @Override  // com.dji.industry.pilot.domain.repository.UserRepository
    public Single resetPasswordByMobile(String s, String s1, String s2, String s3, String s4) {
    }
}

