package org.bouncycastle.cms;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class CMSProcessableFile implements CMSReadable, CMSTypedData {
    private static final int DEFAULT_BUF_SIZE;
    private final byte[] buf;
    private final File file;
    private final ASN1ObjectIdentifier type;

    public CMSProcessableFile(File file0) {
    }

    public CMSProcessableFile(File file0, int v) {
    }

    public CMSProcessableFile(ASN1ObjectIdentifier aSN1ObjectIdentifier0, File file0, int v) {
    }

    @Override  // org.bouncycastle.cms.CMSProcessable
    public Object getContent() {
    }

    @Override  // org.bouncycastle.cms.CMSTypedData
    public ASN1ObjectIdentifier getContentType() {
    }

    @Override  // org.bouncycastle.cms.CMSReadable
    public InputStream getInputStream() throws IOException, CMSException {
    }

    @Override  // org.bouncycastle.cms.CMSProcessable
    public void write(OutputStream outputStream0) throws IOException, CMSException {
    }
}

