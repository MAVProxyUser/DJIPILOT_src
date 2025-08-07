package org.bouncycastle.cert.dane;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;

public class DANEEntrySelectorFactory {
    private final DigestCalculator digestCalculator;

    public DANEEntrySelectorFactory(DigestCalculator digestCalculator0) {
    }

    public DANEEntrySelector createSelector(String s) throws DANEException {
        byte[] arr_b = Strings.toUTF8ByteArray(s.substring(0, s.indexOf(0x40)));
        try {
            OutputStream outputStream0 = this.digestCalculator.getOutputStream();
            outputStream0.write(arr_b);
            outputStream0.close();
            return new DANEEntrySelector(Strings.fromByteArray(Hex.encode(this.digestCalculator.getDigest())) + "._smimecert." + s.substring(s.indexOf(0x40) + 1));
        }
        catch(IOException iOException0) {
            throw new DANEException("Unable to calculate digest string: " + iOException0.getMessage(), iOException0);
        }
    }
}

