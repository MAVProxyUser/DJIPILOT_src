package dji.internal.useraccount;

public class UserAccountInfo implements Cloneable {
    public String account;
    public long expiredTime;
    public boolean isVerified;
    public String token;
    public String userID;

    @Override
    public Object clone() {
        try {
            return (UserAccountInfo)super.clone();
        }
        catch(CloneNotSupportedException unused_ex) {
            return null;
        }
    }

    public boolean isValid() {
    }

    public boolean isVerified() {
    }
}

