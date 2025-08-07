package dji.thirdparty.afinal.http;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.client.CookieStore;
import org.apache.http.cookie.Cookie;
import org.apache.http.impl.cookie.BasicClientCookie;

public class PreferencesCookieStore implements CookieStore {
    public class SerializableCookie implements Serializable {
        private transient BasicClientCookie clientCookie;
        private final transient Cookie cookie;
        private static final long serialVersionUID;

        public SerializableCookie(PreferencesCookieStore preferencesCookieStore0, Cookie cookie0) {
        }

        public Cookie getCookie() {
        }

        private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
        }

        private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
        }
    }

    private static final String COOKIE_NAME_PREFIX;
    private static final String COOKIE_NAME_STORE;
    private static final String COOKIE_PREFS;
    private final SharedPreferences cookiePrefs;
    private final ConcurrentHashMap cookies;

    public PreferencesCookieStore(Context context0) {
    }

    public void addCookie(Cookie cookie0) {
    }

    protected String byteArrayToHexString(byte[] arr_b) {
    }

    public void clear() {
        this.cookies.clear();
        SharedPreferences.Editor sharedPreferences$Editor0 = this.cookiePrefs.edit();
        for(Object object0: this.cookies.keySet()) {
            sharedPreferences$Editor0.remove("cookie_" + ((String)object0));
        }
        sharedPreferences$Editor0.remove("names");
        sharedPreferences$Editor0.commit();
    }

    public boolean clearExpired(Date date0) {
    }

    protected Cookie decodeCookie(String s) {
    }

    protected String encodeCookie(SerializableCookie preferencesCookieStore$SerializableCookie0) {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        try {
            new ObjectOutputStream(byteArrayOutputStream0).writeObject(preferencesCookieStore$SerializableCookie0);
            return this.byteArrayToHexString(byteArrayOutputStream0.toByteArray());
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    public List getCookies() {
    }

    protected byte[] hexStringToByteArray(String s) {
    }
}

