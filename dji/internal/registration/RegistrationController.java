package dji.internal.registration;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Build.VERSION;
import android.provider.Settings.Secure;
import android.telephony.TelephonyManager;
import dji.common.error.DJIError;
import dji.internal.util.PermissionUtil;
import dji.log.DJILog;
import dji.midware.util.ContextUtil;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.UUID;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public class RegistrationController {
    public interface OnRegistrationResultListener {
        void onResult(DJIError arg1);
    }

    private static final String TAG;
    private Context context;
    private static final String jGU;
    private static final String jGV;
    private String jGW;
    private String jGX;
    private static final int jGY;
    private static final int jGZ;
    private static final int jHa;
    private static final int jHb;
    private String[] jHc;
    private OnRegistrationResultListener jHd;
    private final HostnameVerifier jHe;

    static {
    }

    private DJIError Ho(int v) {
    }

    private boolean Kkkkkkkkkk(DJIError dJIError0) {
    }

    private void Kkkkkkkkkkk(DJIError dJIError0) {
    }

    private DJIError Mm(String s, String s1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, OnRegistrationResultListener registrationController$OnRegistrationResultListener0) {
    }

    public void deL() {
    }

    private void deM() {
    }

    public static String deN() {
        try {
            return ContextUtil.getContext().getPackageManager().getApplicationInfo("com.dji.industry.pilot", 0x80).metaData.getString("com.dji.sdk.API_KEY");
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            DJILog.e("Registration", "Exception is: " + packageManager$NameNotFoundException0.getMessage(), new Object[0]);
            return "";
        }
    }

    private boolean deO() {
    }

    private String[] deP() {
    }

    private String deQ() {
        TelephonyManager telephonyManager0 = (TelephonyManager)this.context.getSystemService("phone");
        if((PermissionUtil.isReadPhoneInfoPermissionGranted()) && Build.VERSION.SDK_INT <= 28) {
            String s = "" + telephonyManager0.getDeviceId();
            String s1 = s + telephonyManager0.getSimSerialNumber();
            return new UUID(((long)("" + Settings.Secure.getString(this.context.getContentResolver(), "android_id")).hashCode()), ((long)s.hashCode()) << 0x20 | ((long)s1.hashCode())).toString();
        }
        return new UUID(((long)("" + Settings.Secure.getString(this.context.getContentResolver(), "android_id")).hashCode()), 0L).toString();
    }

    private void deR() {
        TrustManager[] arr_trustManager = {new X509TrustManager() {
            final RegistrationController jHf;

            @Override  // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] arr_x509Certificate, String s) throws CertificateException {
            }

            @Override  // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] arr_x509Certificate, String s) throws CertificateException {
            }

            @Override  // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
            }
        }};
        try {
            SSLContext sSLContext0 = SSLContext.getInstance("TLS");
            sSLContext0.init(null, arr_trustManager, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext0.getSocketFactory());
        }
        catch(Exception exception0) {
            DJILog.e("Registration", "Exception is: " + exception0.getMessage(), new Object[0]);
        }
    }

    private boolean deS() {
    }

    private String tooYoung(String s, String s1) {
    }

    private String wh(String s) throws Exception {
    }

    private boolean wi(String s) {
    }

    private String wj(String s) {
    }

    class dji.internal.registration.RegistrationController.1 implements HostnameVerifier {
        final RegistrationController jHf;

        dji.internal.registration.RegistrationController.1(RegistrationController registrationController0) {
        }

        @Override  // javax.net.ssl.HostnameVerifier
        public boolean verify(String s, SSLSession sSLSession0) {
            return true;
        }
    }

}

