package com.drew.metadata.exif.makernotes;

import com.drew.metadata.TagDescriptor;
import java.text.DecimalFormat;
import java.util.HashMap;

public class CanonMakernoteDescriptor extends TagDescriptor {
    private static final HashMap hwJ;

    static {
    }

    public CanonMakernoteDescriptor(CanonMakernoteDirectory canonMakernoteDirectory0) {
    }

    public String cdW() {
    }

    public String cdX() {
    }

    public String cdY() {
    }

    public String ceA() {
    }

    public String ceB() {
    }

    public String cee() {
    }

    public String cfA() {
    }

    public String cfB() {
    }

    public String cfC() {
        Integer integer0 = ((CanonMakernoteDirectory)this.hrk).zA(0xC102);
        if(integer0 == null) {
            return null;
        }
        return ((int)integer0) == 0 ? "Self timer not used" : new DecimalFormat("0.##").format(((double)(((int)integer0))) * 0.1) + " sec";
    }

    public String cfD() {
    }

    public String cfE() {
    }

    public String cfF() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0xC10C, new String[]{"No digital zoom", "2x", "4x"});
    }

    public String cfG() {
    }

    public String cfH() {
    }

    public String cfI() {
    }

    public String cfJ() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0xC11E, 0, new String[]{"Single", "Continuous", 0, 0, 0, 0, 0, 0, "Manual"});
    }

    public String cfK() {
    }

    public String cfL() {
    }

    public String cfM() {
    }

    public String cfN() {
    }

    public String cfO() {
    }

    public String cfP() {
    }

    public String cfQ() {
    }

    public String cfj() {
    }

    public String cfk() {
    }

    public String cfl() {
    }

    public String cfm() {
    }

    public String cfn() {
    }

    public String cfo() {
        Integer integer0 = ((CanonMakernoteDirectory)this.hrk).zA(0xC11D);
        if(integer0 == null) {
            return null;
        }
        if((((int)integer0) >> 14 & 1) != 0) {
            return "External E-TTL";
        }
        if((((int)integer0) >> 13 & 1) != 0) {
            return "Internal flash";
        }
        if((((int)integer0) >> 11 & 1) != 0) {
            return "FP sync used";
        }
        return (((int)integer0) >> 4 & 1) == 0 ? "Unknown (" + integer0 + ")" : "FP sync enabled";
    }

    public String cfp() {
    }

    public String cfq() {
    }

    public String cfr() {
    }

    public String cfs() {
    }

    public String cft() {
    }

    public String cfu() {
    }

    public String cfv() {
    }

    public String cfw() {
    }

    public String cfx() {
    }

    public String cfy() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0xC10A, new String[]{"Large", "Medium", "Small"});
    }

    public String cfz() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
        switch(v) {
            case 12: {
                return this.cfj();
            }
            case 0xC101: {
                return this.cfD();
            }
            case 0xC102: {
                return this.cfC();
            }
            case 0xC103: {
                return this.cfE();
            }
            case 0xC104: {
                return this.cfB();
            }
            case 0xC105: {
                return this.cfA();
            }
            case 0xC107: {
                return this.cfz();
            }
            case 0xC109: {
                return this.cfG();
            }
            case 0xC10A: {
                return this.cfy();
            }
            case 0xC10B: {
                return this.cfx();
            }
            case 0xC10C: {
                return this.cfF();
            }
            case 0xC10D: {
                return this.cdY();
            }
            case 0xC10E: {
                return this.cdX();
            }
            case 0xC10F: {
                return this.cdW();
            }
            case 0xC110: {
                return this.cfw();
            }
            case 0xC111: {
                return this.ceB();
            }
            case 0xC112: {
                return this.cfH();
            }
            case 0xC113: {
                return this.cfv();
            }
            case 0xC114: {
                return this.cee();
            }
            case 49430: {
                return this.cfs();
            }
            case 0xC117: {
                return this.cfr();
            }
            case 0xC118: {
                return this.cfq();
            }
            case 0xC119: {
                return this.cfp();
            }
            case 0xC11A: {
                return this.cft();
            }
            case 0xC11B: {
                return this.cfu();
            }
            case 0xC11C: {
                return this.cfI();
            }
            case 0xC11D: {
                return this.cfo();
            }
            case 0xC11E: {
                return this.cfJ();
            }
            case 0xC11F: {
                return this.cfK();
            }
            case 0xC120: {
                return this.cfn();
            }
            case 0xC121: {
                return this.cfL();
            }
            case 0xC125: {
                return this.cfM();
            }
            case 0xC126: {
                return this.cfN();
            }
            case 0xC127: {
                return this.cfO();
            }
            case 0xC129: {
                return this.cfP();
            }
            case 0xC12D: {
                return this.cfQ();
            }
            case 0xC207: {
                return this.ceA();
            }
            case 0xC20E: {
                return this.cfl();
            }
            case 0xC20F: {
                return this.cfk();
            }
            case 0xD20A: {
                return this.cfm();
            }
            default: {
                return super.zL(v);
            }
        }
    }

    private double zZ(int v) {
    }
}

