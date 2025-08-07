package org.bouncycastle.jcajce.provider.symmetric.util;

import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.RC5ParameterSpec;
import org.bouncycastle.asn1.cms.GCMParameters;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.modes.AEADBlockCipher;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.modes.CCMBlockCipher;
import org.bouncycastle.crypto.modes.CFBBlockCipher;
import org.bouncycastle.crypto.modes.CTSBlockCipher;
import org.bouncycastle.crypto.modes.EAXBlockCipher;
import org.bouncycastle.crypto.modes.GCFBBlockCipher;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.crypto.modes.GOFBBlockCipher;
import org.bouncycastle.crypto.modes.OCBBlockCipher;
import org.bouncycastle.crypto.modes.OFBBlockCipher;
import org.bouncycastle.crypto.modes.OpenPGPCFBBlockCipher;
import org.bouncycastle.crypto.modes.PGPCFBBlockCipher;
import org.bouncycastle.crypto.modes.SICBlockCipher;
import org.bouncycastle.crypto.paddings.BlockCipherPadding;
import org.bouncycastle.crypto.paddings.ISO10126d2Padding;
import org.bouncycastle.crypto.paddings.ISO7816d4Padding;
import org.bouncycastle.crypto.paddings.TBCPadding;
import org.bouncycastle.crypto.paddings.X923Padding;
import org.bouncycastle.crypto.paddings.ZeroBytePadding;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.ParametersWithSBox;
import org.bouncycastle.jcajce.spec.GOST28147ParameterSpec;
import org.bouncycastle.util.Strings;

public class BaseBlockCipher extends BaseWrapCipher implements PBE {
    static class AEADGenericBlockCipher implements GenericBlockCipher {
        private static final Constructor aeadBadTagConstructor;
        private AEADBlockCipher cipher;

        static {
            Class class0 = BaseBlockCipher.access$100("javax.crypto.AEADBadTagException");
            AEADGenericBlockCipher.aeadBadTagConstructor = class0 == null ? null : AEADGenericBlockCipher.findExceptionConstructor(class0);
        }

        AEADGenericBlockCipher(AEADBlockCipher aEADBlockCipher0) {
        }

        static AEADBlockCipher access$000(AEADGenericBlockCipher baseBlockCipher$AEADGenericBlockCipher0) {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public int doFinal(byte[] arr_b, int v) throws IllegalStateException, BadPaddingException {
        }

        private static Constructor findExceptionConstructor(Class class0) {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public String getAlgorithmName() {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public int getOutputSize(int v) {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public BlockCipher getUnderlyingCipher() {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public int getUpdateOutputSize(int v) {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public int processByte(byte b, byte[] arr_b, int v) throws DataLengthException {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws DataLengthException {
            return this.cipher.processBytes(arr_b, v, v1, arr_b1, v2);
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public void updateAAD(byte[] arr_b, int v, int v1) {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public boolean wrapOnNoPadding() {
        }
    }

    static class BufferedGenericBlockCipher implements GenericBlockCipher {
        private BufferedBlockCipher cipher;

        BufferedGenericBlockCipher(BlockCipher blockCipher0) {
        }

        BufferedGenericBlockCipher(BlockCipher blockCipher0, BlockCipherPadding blockCipherPadding0) {
        }

        BufferedGenericBlockCipher(BufferedBlockCipher bufferedBlockCipher0) {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public int doFinal(byte[] arr_b, int v) throws IllegalStateException, BadPaddingException {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public String getAlgorithmName() {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public int getOutputSize(int v) {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public BlockCipher getUnderlyingCipher() {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public int getUpdateOutputSize(int v) {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public int processByte(byte b, byte[] arr_b, int v) throws DataLengthException {
            return this.cipher.processByte(b, arr_b, v);
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws DataLengthException {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public void updateAAD(byte[] arr_b, int v, int v1) {
        }

        @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher$GenericBlockCipher
        public boolean wrapOnNoPadding() {
            return this.cipher instanceof CTSBlockCipher ^ 1;
        }
    }

    interface GenericBlockCipher {
        int doFinal(byte[] arg1, int arg2) throws IllegalStateException, BadPaddingException;

        String getAlgorithmName();

        int getOutputSize(int arg1);

        BlockCipher getUnderlyingCipher();

        int getUpdateOutputSize(int arg1);

        void init(boolean arg1, CipherParameters arg2) throws IllegalArgumentException;

        int processByte(byte arg1, byte[] arg2, int arg3) throws DataLengthException;

        int processBytes(byte[] arg1, int arg2, int arg3, byte[] arg4, int arg5) throws DataLengthException;

        void updateAAD(byte[] arg1, int arg2, int arg3);

        boolean wrapOnNoPadding();
    }

    static class InvalidKeyOrParametersException extends InvalidKeyException {
        private final Throwable cause;

        InvalidKeyOrParametersException(String s, Throwable throwable0) {
        }

        @Override
        public Throwable getCause() {
        }
    }

    private AEADParameters aeadParams;
    private Class[] availableSpecs;
    private BlockCipher baseEngine;
    private GenericBlockCipher cipher;
    private int digest;
    private BlockCipherProvider engineProvider;
    private boolean fixedIv;
    private static final Class gcmSpecClass;
    private int ivLength;
    private ParametersWithIV ivParam;
    private int keySizeInBits;
    private String modeName;
    private boolean padded;
    private String pbeAlgorithm;
    private PBEParameterSpec pbeSpec;
    private int scheme;

    static {
    }

    protected BaseBlockCipher(BlockCipher blockCipher0) {
    }

    protected BaseBlockCipher(BlockCipher blockCipher0, int v) {
    }

    protected BaseBlockCipher(BlockCipher blockCipher0, int v, int v1, int v2, int v3) {
        this.availableSpecs = new Class[]{RC2ParameterSpec.class, RC5ParameterSpec.class, BaseBlockCipher.gcmSpecClass, IvParameterSpec.class, PBEParameterSpec.class, GOST28147ParameterSpec.class};
        this.scheme = -1;
        this.ivLength = 0;
        this.fixedIv = true;
        this.pbeSpec = null;
        this.pbeAlgorithm = null;
        this.modeName = null;
        this.baseEngine = blockCipher0;
        this.scheme = v;
        this.digest = v1;
        this.keySizeInBits = v2;
        this.ivLength = v3;
        this.cipher = new BufferedGenericBlockCipher(blockCipher0);
    }

    protected BaseBlockCipher(BufferedBlockCipher bufferedBlockCipher0, int v) {
    }

    protected BaseBlockCipher(AEADBlockCipher aEADBlockCipher0) {
    }

    protected BaseBlockCipher(AEADBlockCipher aEADBlockCipher0, boolean z, int v) {
    }

    protected BaseBlockCipher(BlockCipherProvider blockCipherProvider0) {
    }

    static Class access$100(String s) {
    }

    private CipherParameters adjustParameters(AlgorithmParameterSpec algorithmParameterSpec0, CipherParameters cipherParameters0) {
        if((cipherParameters0 instanceof ParametersWithIV)) {
            CipherParameters cipherParameters1 = ((ParametersWithIV)cipherParameters0).getParameters();
            if((algorithmParameterSpec0 instanceof IvParameterSpec)) {
                this.ivParam = new ParametersWithIV(cipherParameters1, ((IvParameterSpec)algorithmParameterSpec0).getIV());
                return this.ivParam;
            }
            if((algorithmParameterSpec0 instanceof GOST28147ParameterSpec)) {
                ParametersWithSBox parametersWithSBox0 = new ParametersWithSBox(cipherParameters0, ((GOST28147ParameterSpec)algorithmParameterSpec0).getSbox());
                if(((GOST28147ParameterSpec)algorithmParameterSpec0).getIV() != null && this.ivLength != 0) {
                    this.ivParam = new ParametersWithIV(cipherParameters1, ((GOST28147ParameterSpec)algorithmParameterSpec0).getIV());
                    return this.ivParam;
                }
                return parametersWithSBox0;
            }
        }
        else {
            if((algorithmParameterSpec0 instanceof IvParameterSpec)) {
                this.ivParam = new ParametersWithIV(cipherParameters0, ((IvParameterSpec)algorithmParameterSpec0).getIV());
                return this.ivParam;
            }
            if((algorithmParameterSpec0 instanceof GOST28147ParameterSpec)) {
                ParametersWithSBox parametersWithSBox1 = new ParametersWithSBox(cipherParameters0, ((GOST28147ParameterSpec)algorithmParameterSpec0).getSbox());
                return ((GOST28147ParameterSpec)algorithmParameterSpec0).getIV() != null && this.ivLength != 0 ? new ParametersWithIV(parametersWithSBox1, ((GOST28147ParameterSpec)algorithmParameterSpec0).getIV()) : parametersWithSBox1;
            }
        }
        return cipherParameters0;
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected int engineDoFinal(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected byte[] engineDoFinal(byte[] arr_b, int v, int v1) throws IllegalBlockSizeException, BadPaddingException {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected int engineGetBlockSize() {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected byte[] engineGetIV() {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected int engineGetKeySize(Key key0) {
        return key0.getEncoded().length * 8;
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected int engineGetOutputSize(int v) {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected AlgorithmParameters engineGetParameters() {
        if(this.engineParams == null) {
            if(this.pbeSpec != null) {
                try {
                    this.engineParams = this.createParametersInstance(this.pbeAlgorithm);
                    this.engineParams.init(this.pbeSpec);
                    return this.engineParams;
                }
                catch(Exception unused_ex) {
                    return null;
                }
            }
            if(this.aeadParams != null) {
                try {
                    this.engineParams = this.createParametersInstance("GCM");
                    this.engineParams.init(new GCMParameters(this.aeadParams.getNonce(), this.aeadParams.getMacSize() / 8).getEncoded());
                    return this.engineParams;
                }
                catch(Exception exception0) {
                    throw new RuntimeException(exception0.toString());
                }
            }
            if(this.ivParam != null) {
                String s = this.cipher.getUnderlyingCipher().getAlgorithmName();
                if(s.indexOf(0x2F) >= 0) {
                    s = s.substring(0, s.indexOf(0x2F));
                }
                try {
                    this.engineParams = this.createParametersInstance(s);
                    this.engineParams.init(this.ivParam.getIV());
                    return this.engineParams;
                }
                catch(Exception exception1) {
                    throw new RuntimeException(exception1.toString());
                }
            }
        }
        return this.engineParams;
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected void engineInit(int v, Key key0, AlgorithmParameters algorithmParameters0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected void engineInit(int v, Key key0, SecureRandom secureRandom0) throws InvalidKeyException {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected void engineInit(int v, Key key0, AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidKeyException, InvalidAlgorithmParameterException {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected void engineSetMode(String s) throws NoSuchAlgorithmException {
        BufferedGenericBlockCipher baseBlockCipher$BufferedGenericBlockCipher1;
        BufferedGenericBlockCipher baseBlockCipher$BufferedGenericBlockCipher0;
        this.modeName = Strings.toUpperCase(s);
        if(this.modeName.equals("ECB")) {
            this.ivLength = 0;
            baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(this.baseEngine);
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
            return;
        }
        if(this.modeName.equals("CBC")) {
            this.ivLength = this.baseEngine.getBlockSize();
            baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(new CBCBlockCipher(this.baseEngine));
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
            return;
        }
        if(this.modeName.startsWith("OFB")) {
            this.ivLength = this.baseEngine.getBlockSize();
            if(this.modeName.length() != 3) {
                int v = Integer.parseInt(this.modeName.substring(3));
                baseBlockCipher$BufferedGenericBlockCipher1 = new BufferedGenericBlockCipher(new OFBBlockCipher(this.baseEngine, v));
                this.cipher = baseBlockCipher$BufferedGenericBlockCipher1;
                return;
            }
            baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(new OFBBlockCipher(this.baseEngine, this.baseEngine.getBlockSize() * 8));
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
            return;
        }
        if(this.modeName.startsWith("CFB")) {
            this.ivLength = this.baseEngine.getBlockSize();
            if(this.modeName.length() != 3) {
                int v1 = Integer.parseInt(this.modeName.substring(3));
                baseBlockCipher$BufferedGenericBlockCipher1 = new BufferedGenericBlockCipher(new CFBBlockCipher(this.baseEngine, v1));
                this.cipher = baseBlockCipher$BufferedGenericBlockCipher1;
                return;
            }
            baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(new CFBBlockCipher(this.baseEngine, this.baseEngine.getBlockSize() * 8));
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
            return;
        }
        if(this.modeName.startsWith("PGP")) {
            boolean z = this.modeName.equalsIgnoreCase("PGPCFBwithIV");
            this.ivLength = this.baseEngine.getBlockSize();
            baseBlockCipher$BufferedGenericBlockCipher1 = new BufferedGenericBlockCipher(new PGPCFBBlockCipher(this.baseEngine, z));
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher1;
            return;
        }
        if(this.modeName.equalsIgnoreCase("OpenPGPCFB")) {
            this.ivLength = 0;
            baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(new OpenPGPCFBBlockCipher(this.baseEngine));
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
            return;
        }
        if(this.modeName.startsWith("SIC")) {
            this.ivLength = this.baseEngine.getBlockSize();
            if(this.ivLength >= 16) {
                this.fixedIv = false;
                baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(new BufferedBlockCipher(new SICBlockCipher(this.baseEngine)));
                this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
                return;
            }
            throw new IllegalArgumentException("Warning: SIC-Mode can become a twotime-pad if the blocksize of the cipher is too small. Use a cipher with a block size of at least 128 bits (e.g. AES)");
        }
        if(this.modeName.startsWith("CTR")) {
            this.ivLength = this.baseEngine.getBlockSize();
            this.fixedIv = false;
            baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(new BufferedBlockCipher(new SICBlockCipher(this.baseEngine)));
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
            return;
        }
        if(this.modeName.startsWith("GOFB")) {
            this.ivLength = this.baseEngine.getBlockSize();
            baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(new BufferedBlockCipher(new GOFBBlockCipher(this.baseEngine)));
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
            return;
        }
        if(this.modeName.startsWith("GCFB")) {
            this.ivLength = this.baseEngine.getBlockSize();
            baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(new BufferedBlockCipher(new GCFBBlockCipher(this.baseEngine)));
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
            return;
        }
        if(this.modeName.startsWith("CTS")) {
            this.ivLength = this.baseEngine.getBlockSize();
            baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(new CTSBlockCipher(new CBCBlockCipher(this.baseEngine)));
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
            return;
        }
        if(this.modeName.startsWith("CCM")) {
            this.ivLength = 13;
            baseBlockCipher$BufferedGenericBlockCipher0 = new AEADGenericBlockCipher(new CCMBlockCipher(this.baseEngine));
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
            return;
        }
        if(this.modeName.startsWith("OCB")) {
            BlockCipherProvider blockCipherProvider0 = this.engineProvider;
            if(blockCipherProvider0 != null) {
                this.ivLength = 15;
                baseBlockCipher$BufferedGenericBlockCipher0 = new AEADGenericBlockCipher(new OCBBlockCipher(this.baseEngine, blockCipherProvider0.get()));
                this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
                return;
            }
            throw new NoSuchAlgorithmException("can\'t support mode " + s);
        }
        if(this.modeName.startsWith("EAX")) {
            this.ivLength = this.baseEngine.getBlockSize();
            baseBlockCipher$BufferedGenericBlockCipher0 = new AEADGenericBlockCipher(new EAXBlockCipher(this.baseEngine));
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
            return;
        }
        if(this.modeName.startsWith("GCM")) {
            this.ivLength = this.baseEngine.getBlockSize();
            baseBlockCipher$BufferedGenericBlockCipher0 = new AEADGenericBlockCipher(new GCMBlockCipher(this.baseEngine));
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
            return;
        }
        throw new NoSuchAlgorithmException("can\'t support mode " + s);
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected void engineSetPadding(String s) throws NoSuchPaddingException {
        BufferedGenericBlockCipher baseBlockCipher$BufferedGenericBlockCipher0;
        String s1 = Strings.toUpperCase(s);
        if(s1.equals("NOPADDING")) {
            if(this.cipher.wrapOnNoPadding()) {
                baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(new BufferedBlockCipher(this.cipher.getUnderlyingCipher()));
                this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
                return;
            }
            return;
        }
        if(s1.equals("WITHCTS")) {
            baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(new CTSBlockCipher(this.cipher.getUnderlyingCipher()));
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
            return;
        }
        this.padded = true;
        if(!this.isAEADModeName(this.modeName)) {
            if(!s1.equals("PKCS5PADDING") && !s1.equals("PKCS7PADDING")) {
                if(s1.equals("ZEROBYTEPADDING")) {
                    baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new ZeroBytePadding());
                    this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
                    return;
                }
                if(!s1.equals("ISO10126PADDING") && !s1.equals("ISO10126-2PADDING")) {
                    if(!s1.equals("X9.23PADDING") && !s1.equals("X923PADDING")) {
                        if(!s1.equals("ISO7816-4PADDING") && !s1.equals("ISO9797-1PADDING")) {
                            if(s1.equals("TBCPADDING")) {
                                baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new TBCPadding());
                                this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
                                return;
                            }
                            throw new NoSuchPaddingException("Padding " + s + " unknown.");
                        }
                        baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new ISO7816d4Padding());
                        this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
                        return;
                    }
                    baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new X923Padding());
                    this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
                    return;
                }
                baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher(), new ISO10126d2Padding());
            }
            else {
                baseBlockCipher$BufferedGenericBlockCipher0 = new BufferedGenericBlockCipher(this.cipher.getUnderlyingCipher());
            }
            this.cipher = baseBlockCipher$BufferedGenericBlockCipher0;
            return;
        }
        throw new NoSuchPaddingException("Only NoPadding can be used with AEAD modes.");
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected int engineUpdate(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws ShortBufferException {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher
    protected byte[] engineUpdate(byte[] arr_b, int v, int v1) {
    }

    @Override  // javax.crypto.CipherSpi
    protected void engineUpdateAAD(ByteBuffer byteBuffer0) {
        int v = byteBuffer0.arrayOffset() + byteBuffer0.position();
        this.engineUpdateAAD(byteBuffer0.array(), v, byteBuffer0.limit() - byteBuffer0.position());
    }

    @Override  // javax.crypto.CipherSpi
    protected void engineUpdateAAD(byte[] arr_b, int v, int v1) {
    }

    private boolean isAEADModeName(String s) {
    }

    private static Class lookup(String s) {
    }
}

