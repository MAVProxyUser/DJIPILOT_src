package androidx.core.hardware.fingerprint;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager.AuthenticationCallback;
import android.hardware.fingerprint.FingerprintManager.AuthenticationResult;
import android.hardware.fingerprint.FingerprintManager.CryptoObject;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Handler;
import androidx.core.os.CancellationSignal;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

public class FingerprintManagerCompat {
    public static abstract class AuthenticationCallback {
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AuthenticationResult fingerprintManagerCompat$AuthenticationResult0) {
        }

        public void onAuthenticationError(int v, CharSequence charSequence0) {
        }

        public void onAuthenticationFailed() {
        }

        public void onAuthenticationHelp(int v, CharSequence charSequence0) {
        }
    }

    public static final class AuthenticationResult {
        private final CryptoObject SX;

        public AuthenticationResult(CryptoObject fingerprintManagerCompat$CryptoObject0) {
        }

        public CryptoObject gw() {
            return this.SX;
        }
    }

    public static class CryptoObject {
        private final Signature SY;
        private final Cipher SZ;
        private final Mac Ta;

        public CryptoObject(Signature signature0) {
            this.SY = signature0;
            this.SZ = null;
            this.Ta = null;
        }

        public CryptoObject(Cipher cipher0) {
        }

        public CryptoObject(Mac mac0) {
        }

        public Cipher getCipher() {
        }

        public Mac getMac() {
        }

        public Signature getSignature() {
        }
    }

    private final Context mContext;

    private FingerprintManagerCompat(Context context0) {
        this.mContext = context0;
    }

    private static FingerprintManager Kkkkkkkkkkkkkkkkkkkk(Context context0) {
    }

    public static FingerprintManagerCompat Kkkkkkkkkkkkkkkkkkkkk(Context context0) {
        return new FingerprintManagerCompat(context0);
    }

    private static FingerprintManager.AuthenticationCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AuthenticationCallback fingerprintManagerCompat$AuthenticationCallback0) {

        class androidx.core.hardware.fingerprint.FingerprintManagerCompat.1 extends FingerprintManager.AuthenticationCallback {
            final AuthenticationCallback SW;

            androidx.core.hardware.fingerprint.FingerprintManagerCompat.1(AuthenticationCallback fingerprintManagerCompat$AuthenticationCallback0) {
            }

            @Override  // android.hardware.fingerprint.FingerprintManager$AuthenticationCallback
            public void onAuthenticationError(int v, CharSequence charSequence0) {
            }

            @Override  // android.hardware.fingerprint.FingerprintManager$AuthenticationCallback
            public void onAuthenticationFailed() {
            }

            @Override  // android.hardware.fingerprint.FingerprintManager$AuthenticationCallback
            public void onAuthenticationHelp(int v, CharSequence charSequence0) {
            }

            @Override  // android.hardware.fingerprint.FingerprintManager$AuthenticationCallback
            public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult fingerprintManager$AuthenticationResult0) {
            }
        }

    }

    private static FingerprintManager.CryptoObject Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CryptoObject fingerprintManagerCompat$CryptoObject0) {
        if(fingerprintManagerCompat$CryptoObject0 == null) {
            return null;
        }
        if(fingerprintManagerCompat$CryptoObject0.getCipher() != null) {
            return new FingerprintManager.CryptoObject(fingerprintManagerCompat$CryptoObject0.getCipher());
        }
        if(fingerprintManagerCompat$CryptoObject0.getSignature() != null) {
            return new FingerprintManager.CryptoObject(fingerprintManagerCompat$CryptoObject0.getSignature());
        }
        return fingerprintManagerCompat$CryptoObject0.getMac() == null ? null : new FingerprintManager.CryptoObject(fingerprintManagerCompat$CryptoObject0.getMac());
    }

    static CryptoObject Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FingerprintManager.CryptoObject fingerprintManager$CryptoObject0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CryptoObject fingerprintManagerCompat$CryptoObject0, int v, CancellationSignal cancellationSignal0, AuthenticationCallback fingerprintManagerCompat$AuthenticationCallback0, Handler handler0) {
    }

    public boolean hasEnrolledFingerprints() {
    }

    public boolean isHardwareDetected() {
    }
}

