package com.drew.metadata.exif.makernotes;

import com.drew.metadata.TagDescriptor;
import java.text.DecimalFormat;
import java.util.HashMap;

public class OlympusEquipmentMakernoteDescriptor extends TagDescriptor {
    private static final HashMap hEw;
    private static final HashMap hEx;

    static {
    }

    public OlympusEquipmentMakernoteDescriptor(OlympusEquipmentMakernoteDirectory olympusEquipmentMakernoteDirectory0) {
    }

    private static double Ad(int v) {
    }

    public String cfs() {
    }

    public String cft() {
        Integer integer0 = ((OlympusEquipmentMakernoteDirectory)this.hrk).zA(0x20A);
        return integer0 == null ? null : new DecimalFormat("0.#").format(OlympusEquipmentMakernoteDescriptor.Ad(integer0.intValue()));
    }

    public String cic() {
    }

    public String cid() {
    }

    public String cie() {
    }

    public String cif() {
        Integer integer0 = ((OlympusEquipmentMakernoteDirectory)this.hrk).zA(260);
        if(integer0 == null) {
            return null;
        }
        String s = String.format("%04X", integer0);
        return String.format("%s.%s", s.substring(0, s.length() - 3), s.substring(s.length() - 3));
    }

    public String cig() {
    }

    public String cih() {
        Integer integer0 = ((OlympusEquipmentMakernoteDirectory)this.hrk).zA(0x205);
        return integer0 == null ? null : new DecimalFormat("0.#").format(OlympusEquipmentMakernoteDescriptor.Ad(integer0.intValue()));
    }

    public String cii() {
    }

    public String cij() {
    }

    public String cik() {
    }

    public String cil() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x1000, new String[]{"None", 0, "Simple E-System", "E-System"});
    }

    public String cim() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
        switch(v) {
            case 0: {
                return this.cic();
            }
            case 0x100: {
                return this.cid();
            }
            case 0x103: {
                return this.cie();
            }
            case 260: {
                return this.cif();
            }
            case 0x201: {
                return this.cfs();
            }
            case 0x204: {
                return this.cig();
            }
            case 0x205: {
                return this.cih();
            }
            case 0x206: {
                return this.cii();
            }
            case 0x20A: {
                return this.cft();
            }
            case 0x20B: {
                return this.cij();
            }
            case 0x301: {
                return this.cik();
            }
            case 0x1000: {
                return this.cil();
            }
            case 0x1001: {
                return this.cim();
            }
            default: {
                return super.zL(v);
            }
        }
    }
}

