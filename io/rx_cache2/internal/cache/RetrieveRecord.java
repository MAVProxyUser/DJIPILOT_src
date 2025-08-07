package io.rx_cache2.internal.cache;

import io.rx_cache2.Source;
import io.rx_cache2.internal.Memory;
import io.rx_cache2.internal.Persistence;
import io.rx_cache2.internal.Record;

public final class RetrieveRecord extends Action {
    private final String nrT;
    private final HasRecordExpired nsl;
    private final EvictRecord nso;

    public RetrieveRecord(Memory memory0, Persistence persistence0, EvictRecord evictRecord0, HasRecordExpired hasRecordExpired0, String s) {
    }

    Record Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, boolean z, Long long0, boolean z1) {
        String s3 = this.Kkkkk(s, s1, s2);
        Record record0 = this.nsa.CG(s3);
        if(record0 == null) {
            try {
                record0 = this.nsb.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s3, z1, this.nrT);
                record0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Source.PERSISTENCE);
                this.nsa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s3, record0);
            }
            catch(Exception unused_ex) {
                return null;
            }
        }
        else {
            record0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Source.MEMORY);
        }
        record0.QQOOOOO(long0);
        if(this.nsl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(record0)) {
            if(!s2.isEmpty()) {
                this.nso.Kkk(s, s1, s2);
                return z ? record0 : null;
            }
            if(!s1.isEmpty()) {
                this.nso.ac(s, s1);
                return z ? record0 : null;
            }
            this.nso.CI(s);
            return z ? record0 : null;
        }
        return record0;
    }
}

