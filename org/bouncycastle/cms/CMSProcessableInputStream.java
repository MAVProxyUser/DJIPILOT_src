package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

class CMSProcessableInputStream implements CMSProcessable, CMSReadable {
    private InputStream input;
    private boolean used;

    public CMSProcessableInputStream(InputStream inputStream0) {
    }

    private void checkSingleUsage() {
    }

    @Override  // org.bouncycastle.cms.CMSProcessable
    public Object getContent() {
    }

    @Override  // org.bouncycastle.cms.CMSReadable
    public InputStream getInputStream() {
        this.checkSingleUsage();
        return this.input;
    }

    @Override  // org.bouncycastle.cms.CMSProcessable
    public void write(OutputStream outputStream0) throws IOException, CMSException {
    }
}

