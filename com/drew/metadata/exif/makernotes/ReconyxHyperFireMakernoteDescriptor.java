package com.drew.metadata.exif.makernotes;

import com.drew.metadata.StringValue;
import com.drew.metadata.TagDescriptor;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class ReconyxHyperFireMakernoteDescriptor extends TagDescriptor {
    public ReconyxHyperFireMakernoteDescriptor(ReconyxHyperFireMakernoteDirectory reconyxHyperFireMakernoteDirectory0) {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
        switch(v) {
            case 0: {
                return String.format("%d", ((ReconyxHyperFireMakernoteDirectory)this.hrk).zA(0));
            }
            case 2: {
                return ((ReconyxHyperFireMakernoteDirectory)this.hrk).getString(2);
            }
            case 12: {
                return ((ReconyxHyperFireMakernoteDirectory)this.hrk).getString(12);
            }
            case 14: {
                int[] arr_v = ((ReconyxHyperFireMakernoteDirectory)this.hrk).getIntArray(14);
                return arr_v == null ? null : String.format("%d/%d", ((int)arr_v[0]), ((int)arr_v[1]));
            }
            case 18: {
                return String.format("%d", ((ReconyxHyperFireMakernoteDirectory)this.hrk).zA(18));
            }
            case 22: {
                String s = ((ReconyxHyperFireMakernoteDirectory)this.hrk).getString(22);
                try {
                    SimpleDateFormat simpleDateFormat0 = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
                    return simpleDateFormat0.format(simpleDateFormat0.parse(s));
                }
                catch(ParseException unused_ex) {
                    return null;
                }
            }
            case 36: {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(36, new String[]{"New", "Waxing Crescent", "First Quarter", "Waxing Gibbous", "Full", "Waning Gibbous", "Last Quarter", "Waning Crescent"});
            }
            case 38: 
            case 40: {
                return String.format("%d", ((ReconyxHyperFireMakernoteDirectory)this.hrk).zA(v));
            }
            case 42: {
                StringValue stringValue0 = ((ReconyxHyperFireMakernoteDirectory)this.hrk).zJ(42);
                return stringValue0 == null ? null : stringValue0.toString();
            }
            case 72: 
            case 74: 
            case 76: 
            case 78: {
                return String.format("%d", ((ReconyxHyperFireMakernoteDirectory)this.hrk).zA(v));
            }
            case 80: {
                return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(80, new String[]{"Off", "On"});
            }
            case 82: {
                return String.format("%d", ((ReconyxHyperFireMakernoteDirectory)this.hrk).zA(82));
            }
            case 84: {
                Double double0 = ((ReconyxHyperFireMakernoteDirectory)this.hrk).zC(84);
                return double0 == null ? null : new DecimalFormat("0.000").format(double0);
            }
            case 86: {
                return ((ReconyxHyperFireMakernoteDirectory)this.hrk).getString(86);
            }
            default: {
                return super.zL(v);
            }
        }
    }
}

