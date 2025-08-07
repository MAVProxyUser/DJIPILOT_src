package com.drew.metadata.iptc;

import com.drew.metadata.TagDescriptor;

public class IptcDescriptor extends TagDescriptor {
    public IptcDescriptor(IptcDirectory iptcDirectory0) {
    }

    public String Aj(int v) {
        String s = ((IptcDirectory)this.hrk).getString(v);
        if(s == null) {
            return null;
        }
        return s.length() == 8 ? s.substring(0, 4) + ':' + s.substring(4, 6) + ':' + s.substring(6) : s;
    }

    public String Ak(int v) {
    }

    public String ckd() {
        return ((IptcDirectory)this.hrk).getString(602);
    }

    public String clP() {
    }

    public String clQ() {
    }

    public String clR() {
    }

    public String clS() {
    }

    public String clT() {
    }

    public String clU() {
    }

    public String clV() {
    }

    public String clW() {
    }

    public String clX() {
    }

    public String clY() {
    }

    public String clZ() {
    }

    public String cma() {
    }

    public String cmb() {
    }

    public String cmc() {
        return ((IptcDirectory)this.hrk).getString(617);
    }

    public String cmd() {
    }

    public String cme() {
    }

    public String cmf() {
    }

    public String cmg() {
    }

    public String cmh() {
        return ((IptcDirectory)this.hrk).getString(607);
    }

    public String cmi() {
    }

    public String cmj() {
        return this.Aj(0x22F);
    }

    public String cmk() {
    }

    public String cml() {
    }

    public String cmm() {
        return ((IptcDirectory)this.hrk).getString(627);
    }

    public String cmn() {
    }

    public String cmo() {
        return ((IptcDirectory)this.hrk).getString(532);
    }

    public String cmp() {
        return this.Ak(572);
    }

    public String cmq() {
    }

    public String cmr() {
        return this.Ak(0x150);
    }

    public String cms() {
    }

    public String cmt() {
        return ((IptcDirectory)this.hrk).getString(634);
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
        switch(v) {
            case 276: {
                return this.clP();
            }
            case 326: {
                return this.clZ();
            }
            case 0x150: {
                return this.cmr();
            }
            case 537: {
                return this.cmd();
            }
            case 542: {
                return this.cmk();
            }
            case 547: {
                return this.cml();
            }
            case 549: {
                return this.cma();
            }
            case 550: {
                return this.cmb();
            }
            case 0x22F: {
                return this.cmj();
            }
            case 567: {
                return this.clX();
            }
            case 572: {
                return this.cmp();
            }
            case 574: {
                return this.clY();
            }
            case 0x23F: {
                return this.cmq();
            }
            default: {
                return super.zL(v);
            }
        }
    }
}

