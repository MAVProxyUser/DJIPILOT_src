package org.bouncycastle.est;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.URL;
import java.util.Collection;
import java.util.Set;
import java.util.regex.Pattern;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cmc.SimplePKIResponse;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.pkcs.PKCS10CertificationRequest;
import org.bouncycastle.pkcs.PKCS10CertificationRequestBuilder;
import org.bouncycastle.util.Selector;
import org.bouncycastle.util.Store;
import org.bouncycastle.util.encoders.Base64;

public class ESTService {
    protected static final String CACERTS;
    protected static final String CSRATTRS;
    protected static final String FULLCMC;
    protected static final String SERVERGEN;
    protected static final String SIMPLE_ENROLL;
    protected static final String SIMPLE_REENROLL;
    private final ESTClientProvider clientProvider;
    protected static final Set illegalParts;
    private static final Pattern pathInvalid;
    private final String server;

    static {
    }

    ESTService(String s, String s1, ESTClientProvider eSTClientProvider0) {
    }

    static String access$000(ESTService eSTService0, byte[] arr_b) {
    }

    private String annotateRequest(byte[] arr_b) {
        StringWriter stringWriter0 = new StringWriter();
        PrintWriter printWriter0 = new PrintWriter(stringWriter0);
        int v = 0;
        do {
            if(v + 0x30 < arr_b.length) {
                printWriter0.print(Base64.toBase64String(arr_b, v, 0x30));
                v += 0x30;
            }
            else {
                printWriter0.print(Base64.toBase64String(arr_b, v, arr_b.length - v));
                v = arr_b.length;
            }
            printWriter0.print('\n');
        }
        while(v < arr_b.length);
        printWriter0.flush();
        return stringWriter0.toString();
    }

    public CACertsResponse getCACerts() throws Exception {
        CACertsResponse cACertsResponse0;
        Store store1;
        Store store0;
        ESTResponse eSTResponse0;
        ESTRequest eSTRequest0;
        URL uRL0;
        try {
            uRL0 = new URL(this.server + "/cacerts");
            ESTClient eSTClient0 = this.clientProvider.makeClient();
            eSTRequest0 = new ESTRequestBuilder("GET", uRL0).withClient(eSTClient0).build();
            eSTResponse0 = eSTClient0.doRequest(eSTRequest0);
        }
        catch(Throwable throwable0) {
            eSTResponse0 = null;
            throw (throwable0 instanceof ESTException) ? ((ESTException)throwable0) : new ESTException(throwable0.getMessage(), throwable0);
        }
        if(eSTResponse0.getStatusCode() != 200) {
            goto label_24;
        }
        try {
            if("application/pkcs7-mime".equals(eSTResponse0.getHeaders().getFirstValue("Content-Type"))) {
                goto label_11;
            }
            throw new ESTException("Response : " + uRL0.toString() + "Expecting application/pkcs7-mime " + (eSTResponse0.getHeaders().getFirstValue("Content-Type") == null ? " but was not present." : " got " + eSTResponse0.getHeaders().getFirstValue("Content-Type")), null, eSTResponse0.getStatusCode(), eSTResponse0.getInputStream());
        }
        catch(Throwable throwable0) {
            throw (throwable0 instanceof ESTException) ? ((ESTException)throwable0) : new ESTException(throwable0.getMessage(), throwable0);
        }
        try {
        label_11:
            if(eSTResponse0.getContentLength() != null && ((long)eSTResponse0.getContentLength()) > 0L) {
                SimplePKIResponse simplePKIResponse0 = new SimplePKIResponse(ContentInfo.getInstance(((ASN1Sequence)new ASN1InputStream(eSTResponse0.getInputStream()).readObject())));
                store0 = simplePKIResponse0.getCertificates();
                store1 = simplePKIResponse0.getCRLs();
            }
            else {
                goto label_19;
            }
            goto label_21;
        }
        catch(Throwable throwable1) {
        }
        try {
            throw new ESTException("Decoding CACerts: " + uRL0.toString() + " " + throwable1.getMessage(), throwable1, eSTResponse0.getStatusCode(), eSTResponse0.getInputStream());
        label_19:
            store0 = null;
            store1 = null;
        label_21:
            Store store2 = store0;
            Store store3 = store1;
            goto label_27;
        label_24:
            if(eSTResponse0.getStatusCode() != 204) {
                throw new ESTException("Get CACerts: " + uRL0.toString(), null, eSTResponse0.getStatusCode(), eSTResponse0.getInputStream());
            }
            store2 = null;
            store3 = null;
        label_27:
            cACertsResponse0 = new CACertsResponse(store2, store3, eSTRequest0, eSTResponse0.getSource(), this.clientProvider.isTrusted());
        }
        catch(Throwable throwable0) {
            throw (throwable0 instanceof ESTException) ? ((ESTException)throwable0) : new ESTException(throwable0.getMessage(), throwable0);
        }
        if(eSTResponse0 != null) {
            try {
                eSTResponse0.close();
            }
            catch(Exception exception0) {
                goto label_35;
            }
        }
        exception0 = null;
    label_35:
        if(exception0 != null) {
            if((exception0 instanceof ESTException)) {
                throw exception0;
            }
            throw new ESTException("Get CACerts: " + uRL0.toString(), exception0, eSTResponse0.getStatusCode(), null);
        }
        return cACertsResponse0;
    }

    public CSRRequestResponse getCSRAttributes() throws ESTException {
    }

    protected EnrollmentResponse handleEnrollResponse(ESTResponse eSTResponse0) throws IOException {
    }

    public EnrollmentResponse simpleEnroll(EnrollmentResponse enrollmentResponse0) throws Exception {
    }

    public EnrollmentResponse simpleEnroll(boolean z, PKCS10CertificationRequest pKCS10CertificationRequest0, ESTAuth eSTAuth0) throws IOException {
    }

    public EnrollmentResponse simpleEnrollPoP(boolean z, PKCS10CertificationRequestBuilder pKCS10CertificationRequestBuilder0, ContentSigner contentSigner0, ESTAuth eSTAuth0) throws IOException {
        EnrollmentResponse enrollmentResponse0;
        if(this.clientProvider.isTrusted()) {
            ESTResponse eSTResponse0 = null;
            try {
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append(this.server);
                stringBuilder0.append((z ? "/simplereenroll" : "/simpleenroll"));
                ESTClient eSTClient0 = this.clientProvider.makeClient();
                org.bouncycastle.est.ESTService.1 eSTService$10 = new ESTSourceConnectionListener(pKCS10CertificationRequestBuilder0, contentSigner0) {
                    final PKCS10CertificationRequestBuilder val$builder;
                    final ContentSigner val$contentSigner;

                    @Override  // org.bouncycastle.est.ESTSourceConnectionListener
                    public ESTRequest onConnection(Source source0, ESTRequest eSTRequest0) throws IOException {
                    }
                };
                ESTRequestBuilder eSTRequestBuilder0 = new ESTRequestBuilder("POST", new URL(stringBuilder0.toString())).withClient(eSTClient0).withConnectionListener(eSTService$10);
                if(eSTAuth0 != null) {
                    eSTAuth0.applyAuth(eSTRequestBuilder0);
                }
                eSTResponse0 = eSTClient0.doRequest(eSTRequestBuilder0.build());
                enrollmentResponse0 = this.handleEnrollResponse(eSTResponse0);
            }
            catch(Throwable throwable0) {
                try {
                    throw (throwable0 instanceof ESTException) ? ((ESTException)throwable0) : new ESTException(throwable0.getMessage(), throwable0);
                }
                catch(Throwable throwable1) {
                    if(eSTResponse0 != null) {
                        eSTResponse0.close();
                    }
                    throw throwable1;
                }
            }
            if(eSTResponse0 != null) {
                eSTResponse0.close();
            }
            return enrollmentResponse0;
        }
        throw new IllegalStateException("No trust anchors.");
    }

    public static X509CertificateHolder[] storeToArray(Store store0) {
        return ESTService.storeToArray(store0, null);
    }

    public static X509CertificateHolder[] storeToArray(Store store0, Selector selector0) {
        Collection collection0 = store0.getMatches(selector0);
        return (X509CertificateHolder[])collection0.toArray(new X509CertificateHolder[collection0.size()]);
    }

    private String verifyLabel(String s) {
    }

    private String verifyServer(String s) {
    }
}

