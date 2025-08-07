package com.amazonaws.services.s3.internal.crypto;

import com.amazonaws.AmazonClientException;
import com.amazonaws.services.s3.internal.InputSubstream;
import com.amazonaws.services.s3.internal.RepeatableCipherInputStream;
import com.amazonaws.services.s3.internal.RepeatableFileInputStream;
import com.amazonaws.services.s3.model.DeleteObjectRequest;
import com.amazonaws.services.s3.model.EncryptionMaterials;
import com.amazonaws.services.s3.model.EncryptionMaterialsAccessor;
import com.amazonaws.services.s3.model.EncryptionMaterialsProvider;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.InitiateMultipartUploadRequest;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.amazonaws.util.Base64;
import com.amazonaws.util.json.JsonUtils;
import java.io.IOException;
import java.io.InputStream;
import java.security.Provider;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

public class EncryptionUtils {
    static final String INSTRUCTION_SUFFIX;

    public static S3Object adjustOutputToDesiredRange(S3Object s3Object0, long[] arr_v) {
    }

    private static EncryptionInstruction buildInstruction(EncryptionMaterials encryptionMaterials0, Provider provider0) {
    }

    public static EncryptionInstruction buildInstructionFromInstructionFile(S3Object s3Object0, EncryptionMaterials encryptionMaterials0, Provider provider0) {
    }

    public static EncryptionInstruction buildInstructionFromInstructionFile(S3Object s3Object0, EncryptionMaterialsProvider encryptionMaterialsProvider0, Provider provider0) {
    }

    public static EncryptionInstruction buildInstructionFromObjectMetadata(S3Object s3Object0, EncryptionMaterials encryptionMaterials0, Provider provider0) {
    }

    public static EncryptionInstruction buildInstructionFromObjectMetadata(S3Object s3Object0, EncryptionMaterialsProvider encryptionMaterialsProvider0, Provider provider0) {
    }

    private static long calculateCryptoContentLength(Cipher cipher0, PutObjectRequest putObjectRequest0, ObjectMetadata objectMetadata0) {
        long v = EncryptionUtils.getUnencryptedContentLength(putObjectRequest0, objectMetadata0);
        if(v < 0L) {
            return -1L;
        }
        long v1 = (long)cipher0.getBlockSize();
        return v + (v1 - v % v1);
    }

    public static long calculateCryptoContentLength(Cipher cipher0, UploadPartRequest uploadPartRequest0) {
    }

    private static Map convertInstructionToJSONObject(EncryptionInstruction encryptionInstruction0) {
    }

    private static Map convertJSONToMap(String s) {
    }

    private static String convertStreamToString(InputStream inputStream0) throws IOException {
    }

    public static DeleteObjectRequest createInstructionDeleteObjectRequest(DeleteObjectRequest deleteObjectRequest0) {
    }

    public static GetObjectRequest createInstructionGetRequest(GetObjectRequest getObjectRequest0) {
    }

    public static PutObjectRequest createInstructionPutRequest(PutObjectRequest putObjectRequest0, EncryptionInstruction encryptionInstruction0) {
    }

    public static PutObjectRequest createInstructionPutRequest(String s, String s1, EncryptionInstruction encryptionInstruction0) {
    }

    public static Cipher createSymmetricCipher(SecretKey secretKey0, int v, Provider provider0, byte[] arr_b) {
        if(provider0 == null) {
            goto label_3;
        }
        else {
            try {
                Cipher cipher0 = Cipher.getInstance("AES/CBC/PKCS5Padding", provider0);
                goto label_4;
            label_3:
                cipher0 = Cipher.getInstance("AES/CBC/PKCS5Padding");
            label_4:
                if(arr_b != null) {
                    cipher0.init(v, secretKey0, new IvParameterSpec(arr_b));
                    return cipher0;
                }
                cipher0.init(v, secretKey0);
                return cipher0;
            }
            catch(Exception exception0) {
                throw new AmazonClientException("Unable to build cipher: " + exception0.getMessage() + "\nMake sure you have the JCE unlimited strength policy files installed and configured for your JVM: http://www.ngs.ac.uk/tools/jcepolicyfiles", exception0);
            }
        }
        goto label_4;
    }

    public static S3Object decryptObjectUsingInstruction(S3Object s3Object0, EncryptionInstruction encryptionInstruction0) {
    }

    public static S3Object decryptObjectUsingMetadata(S3Object s3Object0, EncryptionMaterials encryptionMaterials0, Provider provider0) {
    }

    public static PutObjectRequest encryptRequestUsingInstruction(PutObjectRequest putObjectRequest0, EncryptionInstruction encryptionInstruction0) {
        ObjectMetadata objectMetadata0 = putObjectRequest0.getMetadata();
        if(objectMetadata0 == null) {
            objectMetadata0 = new ObjectMetadata();
        }
        if(objectMetadata0.getContentMD5() != null) {
            objectMetadata0.addUserMetadata("x-amz-unencrypted-content-md5", objectMetadata0.getContentMD5());
        }
        objectMetadata0.setContentMD5(null);
        long v = EncryptionUtils.getUnencryptedContentLength(putObjectRequest0, objectMetadata0);
        if(v >= 0L) {
            objectMetadata0.addUserMetadata("x-amz-unencrypted-content-length", Long.toString(v));
        }
        long v1 = EncryptionUtils.calculateCryptoContentLength(encryptionInstruction0.getSymmetricCipher(), putObjectRequest0, objectMetadata0);
        if(v1 >= 0L) {
            objectMetadata0.setContentLength(v1);
        }
        putObjectRequest0.setMetadata(objectMetadata0);
        putObjectRequest0.setInputStream(EncryptionUtils.getEncryptedInputStream(putObjectRequest0, encryptionInstruction0.getCipherFactory(), v));
        putObjectRequest0.setFile(null);
        return putObjectRequest0;
    }

    @Deprecated
    public static PutObjectRequest encryptRequestUsingMetadata(PutObjectRequest putObjectRequest0, EncryptionMaterials encryptionMaterials0, Provider provider0) {
        EncryptionInstruction encryptionInstruction0 = EncryptionUtils.generateInstruction(encryptionMaterials0, provider0);
        PutObjectRequest putObjectRequest1 = EncryptionUtils.encryptRequestUsingInstruction(putObjectRequest0, encryptionInstruction0);
        EncryptionUtils.updateMetadataWithEncryptionInstruction(putObjectRequest0, encryptionInstruction0);
        return putObjectRequest1;
    }

    public static EncryptionInstruction generateInstruction(EncryptionMaterials encryptionMaterials0, Provider provider0) {
    }

    public static EncryptionInstruction generateInstruction(EncryptionMaterialsProvider encryptionMaterialsProvider0, Provider provider0) {
    }

    public static EncryptionInstruction generateInstruction(EncryptionMaterialsProvider encryptionMaterialsProvider0, Map map0, Provider provider0) {
    }

    public static SecretKey generateOneTimeUseSymmetricKey() {
    }

    public static long[] getAdjustedCryptoRange(long[] arr_v) {
        return arr_v == null || arr_v[0] > arr_v[1] ? null : new long[]{EncryptionUtils.getCipherBlockLowerBound(arr_v[0]), EncryptionUtils.getCipherBlockUpperBound(arr_v[1])};
    }

    private static long getCipherBlockLowerBound(long v) {
    }

    private static long getCipherBlockUpperBound(long v) {
    }

    private static byte[] getCryptoBytesFromMetadata(String s, ObjectMetadata objectMetadata0) {
    }

    private static SecretKey getDecryptedSymmetricKey(byte[] arr_b, EncryptionMaterials encryptionMaterials0, Provider provider0) {
    }

    public static ByteRangeCapturingInputStream getEncryptedInputStream(UploadPartRequest uploadPartRequest0, CipherFactory cipherFactory0) {
        try {
            InputStream inputStream0 = uploadPartRequest0.getInputStream();
            if(uploadPartRequest0.getFile() != null) {
                inputStream0 = new InputSubstream(new RepeatableFileInputStream(uploadPartRequest0.getFile()), uploadPartRequest0.getFileOffset(), uploadPartRequest0.getPartSize(), uploadPartRequest0.isLastPart());
            }
            RepeatableCipherInputStream repeatableCipherInputStream0 = new RepeatableCipherInputStream(inputStream0, cipherFactory0);
            InputSubstream inputSubstream0 = uploadPartRequest0.isLastPart() ? repeatableCipherInputStream0 : new InputSubstream(repeatableCipherInputStream0, 0L, uploadPartRequest0.getPartSize(), false);
            long v = uploadPartRequest0.getPartSize();
            return new ByteRangeCapturingInputStream(inputSubstream0, v - ((long)cipherFactory0.createCipher().getBlockSize()), v);
        }
        catch(Exception exception0) {
            throw new AmazonClientException("Unable to create cipher input stream: " + exception0.getMessage(), exception0);
        }
    }

    private static InputStream getEncryptedInputStream(PutObjectRequest putObjectRequest0, CipherFactory cipherFactory0, long v) {
    }

    public static byte[] getEncryptedSymmetricKey(SecretKey secretKey0, EncryptionMaterials encryptionMaterials0, Provider provider0) {
    }

    private static String getStringFromMetadata(String s, ObjectMetadata objectMetadata0) {
    }

    private static long getUnencryptedContentLength(PutObjectRequest putObjectRequest0, ObjectMetadata objectMetadata0) {
    }

    public static boolean isEncryptionInfoInInstructionFile(S3Object s3Object0) {
    }

    public static boolean isEncryptionInfoInMetadata(S3Object s3Object0) {
        Map map0 = s3Object0.getObjectMetadata().getUserMetadata();
        return map0 != null && (map0.containsKey("x-amz-iv")) && (map0.containsKey("x-amz-key"));
    }

    private static Map parseJSONInstruction(S3Object s3Object0) {
    }

    private static EncryptionMaterials retrieveOriginalMaterials(Map map0, EncryptionMaterialsAccessor encryptionMaterialsAccessor0) {
    }

    private static void updateMetadata(ObjectMetadata objectMetadata0, byte[] arr_b, Cipher cipher0, Map map0) {
        if(arr_b != null) {
            objectMetadata0.addUserMetadata("x-amz-key", Base64.encodeAsString(arr_b));
        }
        objectMetadata0.addUserMetadata("x-amz-iv", Base64.encodeAsString(cipher0.getIV()));
        objectMetadata0.addUserMetadata("x-amz-matdesc", JsonUtils.mapToString(map0));
    }

    public static ObjectMetadata updateMetadataWithEncryptionInfo(InitiateMultipartUploadRequest initiateMultipartUploadRequest0, byte[] arr_b, Cipher cipher0, Map map0) {
    }

    public static void updateMetadataWithEncryptionInstruction(PutObjectRequest putObjectRequest0, EncryptionInstruction encryptionInstruction0) {
    }
}

