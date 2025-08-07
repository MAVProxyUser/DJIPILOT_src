package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.digests.GOST3411Digest;
import org.bouncycastle.crypto.digests.MD2Digest;
import org.bouncycastle.crypto.digests.RIPEMD160Digest;
import org.bouncycastle.crypto.digests.TigerDigest;
import org.bouncycastle.crypto.generators.OpenSSLPBEParametersGenerator;
import org.bouncycastle.crypto.generators.PKCS12ParametersGenerator;
import org.bouncycastle.crypto.generators.PKCS5S1ParametersGenerator;
import org.bouncycastle.crypto.generators.PKCS5S2ParametersGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public interface PBE {
    public static class Util {
        private static byte[] convertPassword(int v, PBEKeySpec pBEKeySpec0) {
        }

        private static PBEParametersGenerator makePBEGenerator(int v, int v1) {
            switch(v) {
                case 0: 
                case 4: {
                    switch(v1) {
                        case 0: {
                            return new PKCS5S1ParametersGenerator(DigestFactory.createMD5());
                        }
                        case 1: {
                            return new PKCS5S1ParametersGenerator(DigestFactory.createSHA1());
                        }
                        case 5: {
                            break;
                        }
                        default: {
                            throw new IllegalStateException("PKCS5 scheme 1 only supports MD2, MD5 and SHA1.");
                        }
                    }
                    return new PKCS5S1ParametersGenerator(new MD2Digest());
                }
                case 1: 
                case 5: {
                    break;
                }
                default: {
                    if(v == 2) {
                        switch(v1) {
                            case 0: {
                                return new PKCS12ParametersGenerator(DigestFactory.createMD5());
                            }
                            case 1: {
                                return new PKCS12ParametersGenerator(DigestFactory.createSHA1());
                            }
                            case 2: {
                                return new PKCS12ParametersGenerator(new RIPEMD160Digest());
                            }
                            case 3: {
                                return new PKCS12ParametersGenerator(new TigerDigest());
                            }
                            case 4: {
                                return new PKCS12ParametersGenerator(DigestFactory.createSHA256());
                            }
                            case 5: {
                                return new PKCS12ParametersGenerator(new MD2Digest());
                            }
                            case 6: {
                                return new PKCS12ParametersGenerator(new GOST3411Digest());
                            }
                            case 7: {
                                return new PKCS12ParametersGenerator(DigestFactory.createSHA224());
                            }
                            case 8: {
                                return new PKCS12ParametersGenerator(DigestFactory.createSHA384());
                            }
                            case 9: {
                                break;
                            }
                            default: {
                                throw new IllegalStateException("unknown digest scheme for PBE encryption.");
                            }
                        }
                        return new PKCS12ParametersGenerator(DigestFactory.createSHA512());
                    }
                    return new OpenSSLPBEParametersGenerator();
                }
            }
            switch(v1) {
                case 0: {
                    return new PKCS5S2ParametersGenerator(DigestFactory.createMD5());
                }
                case 1: {
                    return new PKCS5S2ParametersGenerator(DigestFactory.createSHA1());
                }
                case 2: {
                    return new PKCS5S2ParametersGenerator(new RIPEMD160Digest());
                }
                case 3: {
                    return new PKCS5S2ParametersGenerator(new TigerDigest());
                }
                case 4: {
                    return new PKCS5S2ParametersGenerator(DigestFactory.createSHA256());
                }
                case 5: {
                    return new PKCS5S2ParametersGenerator(new MD2Digest());
                }
                case 6: {
                    return new PKCS5S2ParametersGenerator(new GOST3411Digest());
                }
                case 7: {
                    return new PKCS5S2ParametersGenerator(DigestFactory.createSHA224());
                }
                case 8: {
                    return new PKCS5S2ParametersGenerator(DigestFactory.createSHA384());
                }
                case 9: {
                    return new PKCS5S2ParametersGenerator(DigestFactory.createSHA512());
                }
                default: {
                    throw new IllegalStateException("unknown digest scheme for PBE PKCS5S2 encryption.");
                }
            }
        }

        public static CipherParameters makePBEMacParameters(SecretKey secretKey0, int v, int v1, int v2, PBEParameterSpec pBEParameterSpec0) {
        }

        public static CipherParameters makePBEMacParameters(PBEKeySpec pBEKeySpec0, int v, int v1, int v2) {
        }

        public static CipherParameters makePBEMacParameters(BCPBEKey bCPBEKey0, AlgorithmParameterSpec algorithmParameterSpec0) {
        }

        public static CipherParameters makePBEParameters(PBEKeySpec pBEKeySpec0, int v, int v1, int v2, int v3) {
        }

        public static CipherParameters makePBEParameters(BCPBEKey bCPBEKey0, AlgorithmParameterSpec algorithmParameterSpec0, String s) {
        }

        public static CipherParameters makePBEParameters(byte[] arr_b, int v, int v1, int v2, int v3, AlgorithmParameterSpec algorithmParameterSpec0, String s) throws InvalidAlgorithmParameterException {
        }
    }

    public static final int GOST3411;
    public static final int MD2;
    public static final int MD5;
    public static final int OPENSSL;
    public static final int PKCS12;
    public static final int PKCS5S1;
    public static final int PKCS5S1_UTF8;
    public static final int PKCS5S2;
    public static final int PKCS5S2_UTF8;
    public static final int RIPEMD160;
    public static final int SHA1;
    public static final int SHA224;
    public static final int SHA256;
    public static final int SHA384;
    public static final int SHA512;
    public static final int TIGER;

}

