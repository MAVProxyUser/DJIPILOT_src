package com.drew.metadata.exif.makernotes;

import com.drew.imaging.PhotographicConversions;
import com.drew.lang.Rational;
import com.drew.metadata.TagDescriptor;
import java.text.DecimalFormat;

public class OlympusMakernoteDescriptor extends TagDescriptor {
    public OlympusMakernoteDescriptor(OlympusMakernoteDirectory olympusMakernoteDirectory0) {
    }

    public String cdW() {
    }

    public String cdX() {
    }

    public String cdY() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x1029, new String[]{"High", "Normal", "Low"});
    }

    public String ceA() {
    }

    public String ceB() {
    }

    public String ceF() {
    }

    public String cee() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0xF002, new String[]{"P", "A", "S", "M"});
    }

    public String ceq() {
        Double double0 = ((OlympusMakernoteDirectory)this.hrk).zC(0x1002);
        return double0 == null ? null : OlympusMakernoteDescriptor.Kkkkkkkkkkkkkkkkkkkkk(PhotographicConversions.Kkkkkkkkkkkkkkkkkkkkkkkkk(double0.doubleValue()));
    }

    public String cey() {
    }

    public String cfB() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(4100, new String[]{0, 0, "On", "Off"});
    }

    public String cfD() {
    }

    public String cfF() {
    }

    public String cfy() {
    }

    public String cgF() {
    }

    public String cgG() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0xF015, new String[]{"No", "Yes"});
    }

    public String cgW() {
    }

    public String cgl() {
    }

    public String cgs() {
    }

    public String chT() {
    }

    public String chh() {
    }

    public String chm() {
    }

    public String ciG() {
    }

    public String ciH() {
    }

    public String ciI() {
    }

    public String ciJ() {
    }

    public String ciK() {
    }

    public String ciL() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0xF00C, new String[]{"Off", "On"});
    }

    public String ciM() {
    }

    public String ciN() {
    }

    public String ciO() {
    }

    public String ciP() {
    }

    public String ciQ() {
    }

    public String ciR() {
    }

    public String ciS() {
    }

    public String ciT() {
    }

    public String ciU() {
    }

    public String ciV() {
    }

    public String ciW() {
    }

    public String ciX() {
        Long long0 = ((OlympusMakernoteDirectory)this.hrk).zE(0xF01E);
        return long0 == null ? null : new DecimalFormat("0.##").format(((double)(((long)long0))) / 256.0);
    }

    public String ciY() {
    }

    public String ciZ() {
    }

    public String cie() {
        Rational rational0 = ((OlympusMakernoteDirectory)this.hrk).zH(0x205);
        return rational0 == null ? null : new DecimalFormat("0.###").format(rational0.doubleValue()) + " mm";
    }

    public String cip() {
    }

    public String ciy() {
    }

    public String cjA() {
    }

    public String cjB() {
    }

    public String cjC() {
    }

    public String cja() {
    }

    public String cjb() {
    }

    public String cjc() {
    }

    public String cjd() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0xF026, new String[]{"DiMAGE 7", "DiMAGE 5", "DiMAGE S304", "DiMAGE S404", "DiMAGE 7i", "DiMAGE 7Hi", "DiMAGE A1", "DiMAGE S414"});
    }

    public String cje() {
    }

    public String cjf() {
    }

    public String cjg() {
    }

    public String cjh() {
    }

    public String cji() {
    }

    public String cjj() {
    }

    public String cjk() {
        Long long0 = ((OlympusMakernoteDirectory)this.hrk).zE(0xF02D);
        return long0 == null ? null : new DecimalFormat("0.##").format(((double)(((long)long0))) / 8.0 - 6.0);
    }

    public String cjl() {
    }

    public String cjm() {
    }

    public String cjn() {
    }

    public String cjo() {
    }

    public String cjp() {
    }

    public String cjq() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0xF033, new String[]{"Exposure", "Contrast", "Saturation", "Filter"});
    }

    public String cjr() {
    }

    public String cjs() {
    }

    public String cjt() {
    }

    public String cju() {
    }

    public String cjv() {
    }

    public String cjw() {
    }

    public String cjx() {
    }

    public String cjy() {
    }

    public String cjz() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
        switch(v) {
            case 0: {
                return this.cgl();
            }
            case 0x101: {
                return this.cgF();
            }
            case 0x102: {
                return this.cjr();
            }
            case 0x103: {
                return this.chT();
            }
            case 0x200: {
                return this.cjC();
            }
            case 0x201: {
                return this.cjB();
            }
            case 0x202: {
                return this.cfD();
            }
            case 0x203: {
                return this.cjA();
            }
            case 0x204: {
                return this.cfF();
            }
            case 0x205: {
                return this.cie();
            }
            case 0x207: {
                return this.cjw();
            }
            case 0x209: {
                return this.cjx();
            }
            case 770: {
                return this.cjy();
            }
            case 0x1000: {
                return this.ceF();
            }
            case 0x1001: {
                return this.cjz();
            }
            case 0x1002: {
                return this.ceq();
            }
            case 4100: {
                return this.cfB();
            }
            case 0x100A: {
                return this.cjv();
            }
            case 0x100B: {
                return this.cgs();
            }
            case 0x100F: {
                return this.cdW();
            }
            case 0x1011: {
                return this.ciy();
            }
            case 0x1015: {
                return this.cjs();
            }
            case 0x1017: {
                return this.cjt();
            }
            case 4120: {
                return this.cju();
            }
            case 0x1029: {
                return this.cdY();
            }
            case 0x1035: {
                return this.chm();
            }
            case 0xF002: {
                return this.cee();
            }
            case 0xF003: {
                return this.ciG();
            }
            case 0xF004: {
                return this.ceA();
            }
            case 0xF005: {
                return this.cfy();
            }
            case 0xF006: {
                return this.ciH();
            }
            case 0xF007: {
                return this.cgW();
            }
            case 0xF008: {
                return this.ceB();
            }
            case 0xF009: {
                return this.ciI();
            }
            case 0xF00A: {
                return this.ciJ();
            }
            case 0xF00B: {
                return this.ciK();
            }
            case 0xF00C: {
                return this.ciL();
            }
            case 0xF00D: {
                return this.ciM();
            }
            case 0xF00E: {
                return this.ciN();
            }
            case 0xF00F: {
                return this.ciO();
            }
            case 0xF011: {
                return this.ciP();
            }
            case 0xF012: {
                return this.ciQ();
            }
            case 0xF013: {
                return this.cey();
            }
            case 0xF014: {
                return this.cip();
            }
            case 0xF015: {
                return this.cgG();
            }
            case 0xF016: {
                return this.ciR();
            }
            case 0xF017: {
                return this.ciS();
            }
            case 0xF018: {
                return this.ciT();
            }
            case 0xF01B: {
                return this.ciU();
            }
            case 0xF01C: {
                return this.ciV();
            }
            case 0xF01D: {
                return this.ciW();
            }
            case 0xF01E: {
                return this.ciX();
            }
            case 0xF01F: {
                return this.ciY();
            }
            case 0xF020: {
                return this.cdX();
            }
            case 0xF021: {
                return this.ciZ();
            }
            case 0xF022: {
                return this.cja();
            }
            case 0xF023: {
                return this.cjb();
            }
            case 0xF024: {
                return this.cjc();
            }
            case 0xF025: {
                return this.chh();
            }
            case 0xF026: {
                return this.cjd();
            }
            case 0xF027: {
                return this.cje();
            }
            case 0xF028: {
                return this.cjf();
            }
            case 0xF029: {
                return this.cjg();
            }
            case 0xF02A: {
                return this.cjh();
            }
            case 0xF02B: {
                return this.cji();
            }
            case 0xF02C: {
                return this.cjj();
            }
            case 0xF02D: {
                return this.cjk();
            }
            case 0xF02E: {
                return this.cjl();
            }
            case 0xF02F: {
                return this.cjm();
            }
            case 0xF030: {
                return this.cjn();
            }
            case 0xF031: {
                return this.cjo();
            }
            case 0xF032: {
                return this.cjp();
            }
            case 0xF033: {
                return this.cjq();
            }
            default: {
                return super.zL(v);
            }
        }
    }
}

