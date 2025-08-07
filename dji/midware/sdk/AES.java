package dji.midware.sdk;

import android.content.Context;
import dji.midware.encryption.util.AES256Encryption;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class AES {
    private static String TAG;
    private static byte[] iv;

    static {
    }

    public static String H(String s, String s1) throws Exception {
    }

    public static String I(String s, String s1) throws Exception {
    }

    public static byte[] J(String s, String s1) {
    }

    public static File Kkkkkkkkk(String s, String s1, String s2) {
        FileInputStream fileInputStream1;
        FileOutputStream fileOutputStream0;
        File file1;
        File file0;
        FileInputStream fileInputStream0 = null;
        try {
            file0 = new File(s1);
            file1 = new File(s2);
            goto label_17;
        }
        catch(InvalidKeyException | InvalidAlgorithmParameterException | NoSuchAlgorithmException | NoSuchPaddingException | IOException iOException0) {
            file1 = null;
            fileOutputStream0 = null;
            goto label_81;
            try {
            label_17:
                if((file0.exists()) && (file0.isFile())) {
                    if(!file1.getParentFile().exists()) {
                        file1.getParentFile().mkdirs();
                    }
                    file1.createNewFile();
                    fileInputStream1 = new FileInputStream(file0);
                    goto label_39;
                }
                else {
                    goto label_115;
                }
                goto label_116;
            }
            catch(InvalidKeyException | InvalidAlgorithmParameterException | NoSuchAlgorithmException | NoSuchPaddingException | IOException iOException0) {
                fileOutputStream0 = null;
                goto label_81;
            }
            catch(Throwable throwable0) {
                fileInputStream1 = null;
                fileOutputStream0 = null;
                goto label_98;
            }
        }
        catch(Throwable throwable0) {
            fileInputStream1 = null;
            fileOutputStream0 = null;
            goto label_98;
        }
        try {
        label_39:
            fileOutputStream0 = new FileOutputStream(file1);
        }
        catch(InvalidKeyException | InvalidAlgorithmParameterException | NoSuchAlgorithmException | NoSuchPaddingException | IOException iOException0) {
            fileOutputStream0 = null;
            goto label_79;
        }
        catch(Throwable throwable0) {
            fileOutputStream0 = null;
            goto label_98;
        }
        try {
            Cipher cipher0 = Cipher.getInstance("AES/CBC/PKCS7Padding");
            byte[] arr_b = new byte[16];
            Arrays.fill(arr_b, 0);
            IvParameterSpec ivParameterSpec0 = new IvParameterSpec(arr_b);
            cipher0.init(2, new SecretKeySpec(AES256Encryption.getAESKeyFromString(s), "AES"), ivParameterSpec0);
            CipherOutputStream cipherOutputStream0 = new CipherOutputStream(fileOutputStream0, cipher0);
            byte[] arr_b1 = new byte[0x400];
            while(true) {
                int v = fileInputStream1.read(arr_b1);
                if(v < 0) {
                    break;
                }
                cipherOutputStream0.write(arr_b1, 0, v);
            }
            cipherOutputStream0.close();
            fileInputStream0 = fileOutputStream0;
            goto label_116;
        }
        catch(InvalidKeyException | InvalidAlgorithmParameterException | NoSuchAlgorithmException | NoSuchPaddingException | IOException iOException0) {
        label_79:
            fileInputStream0 = fileInputStream1;
            try {
            label_81:
                iOException0.printStackTrace();
            }
            catch(Throwable throwable0) {
                fileInputStream1 = fileInputStream0;
                goto label_98;
            }
            if(fileInputStream0 != null) {
                try {
                    fileInputStream0.close();
                }
                catch(IOException iOException1) {
                    iOException1.printStackTrace();
                }
            }
            if(fileOutputStream0 != null) {
                try {
                    fileOutputStream0.close();
                }
                catch(IOException iOException2) {
                    iOException2.printStackTrace();
                }
                return file1;
            }
            return file1;
        }
        catch(Throwable throwable0) {
        }
    label_98:
        if(fileInputStream1 != null) {
            try {
                fileInputStream1.close();
                goto label_105;
            }
            catch(IOException iOException3) {
            }
            iOException3.printStackTrace();
        }
    label_105:
        if(fileOutputStream0 != null) {
            try {
                fileOutputStream0.close();
            }
            catch(IOException iOException4) {
                iOException4.printStackTrace();
            }
        }
        throw throwable0;
    label_115:
        fileInputStream1 = null;
    label_116:
        if(fileInputStream1 != null) {
            try {
                fileInputStream1.close();
            }
            catch(IOException iOException5) {
                iOException5.printStackTrace();
            }
        }
        if(fileInputStream0 != null) {
            try {
                ((FileOutputStream)fileInputStream0).close();
            }
            catch(IOException iOException2) {
                iOException2.printStackTrace();
            }
            return file1;
        }
        return file1;
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v) throws Exception {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, byte[] arr_b, SecretKeySpec secretKeySpec0, String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, byte[] arr_b, SecretKeySpec secretKeySpec0, String s) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, String s, byte[] arr_b1) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, SecretKeySpec secretKeySpec0) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, SecretKeySpec secretKeySpec0, boolean z) {
    }

    public static String encryptHmacSha256(String s, String s1) {
    }
}

