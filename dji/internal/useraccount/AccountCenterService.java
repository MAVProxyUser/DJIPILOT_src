package dji.internal.useraccount;

import dji.common.useraccount.UserAccountState;
import java.util.List;

public class AccountCenterService {
    static class SingletonHolder {
        private static final AccountCenterService jMD;

        static {
        }

        static AccountCenterService dgy() {
        }
    }

    public interface UserAccountStateChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountState arg1, AccountCenterInfo arg2);
    }

    private AccountCenterInfo jMB;
    private UserAccountState jMC;
    private List userAccountStateChangeListenerList;

    private AccountCenterService() {
    }

    AccountCenterService(dji.internal.useraccount.AccountCenterService.1 accountCenterService$10) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountStateChangeListener accountCenterService$UserAccountStateChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountState userAccountState0, AccountCenterInfo accountCenterInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserAccountStateChangeListener accountCenterService$UserAccountStateChangeListener0) {
    }

    public void destroy() {
        List list0 = this.userAccountStateChangeListenerList;
        if(list0 != null) {
            list0.clear();
            this.userAccountStateChangeListenerList = null;
        }
    }

    public AccountCenterInfo dgx() {
        return this.jMB;
    }

    public static AccountCenterService getInstance() {
    }

    public UserAccountState getUserAccountState() {
    }

    class dji.internal.useraccount.AccountCenterService.1 {
    }

}

