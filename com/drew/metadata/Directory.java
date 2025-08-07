package com.drew.metadata;

import com.drew.lang.Rational;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;

public abstract class Directory {
    static final boolean $assertionsDisabled;
    private static final String hqR;
    protected final Map hqS;
    protected final Collection hqT;
    private final Collection hqU;
    protected TagDescriptor hqV;
    private Directory hqW;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, double[] arr_f) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww(v, arr_f);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int[] arr_v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, StringValue stringValue0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, float[] arr_f) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww(v, arr_f);
    }

    public Date Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, TimeZone timeZone0) {
    }

    public Date Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, TimeZone timeZone0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Rational rational0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Date date0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Rational[] arr_rational) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwww(v, arr_rational);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, StringValue[] arr_stringValue) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String[] arr_s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Directory directory0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TagDescriptor tagDescriptor0) {
    }

    protected abstract HashMap cdd();

    public Collection cde() {
    }

    public int cdf() {
    }

    public Iterable cdg() {
    }

    public int cdh() {
        return this.hqU.size();
    }

    public Directory cdi() {
        return this.hqW;
    }

    public boolean getBoolean(int v) throws MetadataException {
    }

    public byte[] getByteArray(int v) {
    }

    public double getDouble(int v) throws MetadataException {
    }

    public float getFloat(int v) throws MetadataException {
    }

    public int getInt(int v) throws MetadataException {
    }

    public int[] getIntArray(int v) {
    }

    public long getLong(int v) throws MetadataException {
    }

    public abstract String getName();

    public Object getObject(int v) {
    }

    public String getString(int v) {
    }

    public String getString(int v, String s) {
    }

    public String[] getStringArray(int v) {
        Object object0 = this.getObject(v);
        String[] arr_s = null;
        if(object0 == null) {
            return null;
        }
        if((object0 instanceof String[])) {
            return (String[])object0;
        }
        int v1 = 0;
        if((object0 instanceof String)) {
            return new String[]{((String)object0)};
        }
        if((object0 instanceof StringValue)) {
            return new String[]{object0.toString()};
        }
        if((object0 instanceof StringValue[])) {
            String[] arr_s1 = new String[((StringValue[])object0).length];
            while(v1 < arr_s1.length) {
                arr_s1[v1] = ((StringValue[])object0)[v1].toString();
                ++v1;
            }
            return arr_s1;
        }
        if((object0 instanceof int[])) {
            String[] arr_s2 = new String[((int[])object0).length];
            while(v1 < arr_s2.length) {
                arr_s2[v1] = Integer.toString(((int[])object0)[v1]);
                ++v1;
            }
            return arr_s2;
        }
        if((object0 instanceof byte[])) {
            String[] arr_s3 = new String[((byte[])object0).length];
            while(v1 < arr_s3.length) {
                arr_s3[v1] = Byte.toString(((byte[])object0)[v1]);
                ++v1;
            }
            return arr_s3;
        }
        if((object0 instanceof Rational[])) {
            arr_s = new String[((Rational[])object0).length];
            for(int v2 = 0; v2 < arr_s.length; ++v2) {
                arr_s[v2] = ((Rational[])object0)[v2].toSimpleString(false);
            }
        }
        return arr_s;
    }

    public String getTagName(int v) {
    }

    public boolean hasErrors() {
    }

    public boolean isEmpty() {
    }

    public void pr(String s) {
    }

    public void setBoolean(int v, boolean z) {
    }

    public void setDouble(int v, double f) {
        this.setObject(v, Double.valueOf(f));
    }

    public void setFloat(int v, float f) {
    }

    public void setInt(int v, int v1) {
    }

    public void setLong(int v, long v1) {
    }

    public void setObject(int v, Object object0) {
        if(object0 != null) {
            if(!this.hqS.containsKey(Integer.valueOf(v))) {
                Tag tag0 = new Tag(v, this);
                this.hqT.add(tag0);
            }
            this.hqS.put(Integer.valueOf(v), object0);
            return;
        }
        throw new NullPointerException("cannot set a null object");
    }

    public void setString(int v, String s) {
    }

    @Override
    public String toString() {
        return String.format("%s Directory (%d %s)", this.getName(), this.hqS.size(), (this.hqS.size() == 1 ? "tag" : "tags"));
    }

    public Integer zA(int v) {
    }

    public StringValue[] zB(int v) {
    }

    public Double zC(int v) {
        Object object0 = this.getObject(v);
        if(object0 == null) {
            return null;
        }
        if(!(object0 instanceof String) && !(object0 instanceof StringValue)) {
            return (object0 instanceof Number) ? ((Number)object0).doubleValue() : null;
        }
        try {
            return Double.parseDouble(object0.toString());
        }
        catch(NumberFormatException unused_ex) {
            return null;
        }
    }

    public Float zD(int v) {
    }

    public Long zE(int v) {
    }

    public Boolean zF(int v) {
    }

    public Date zG(int v) {
    }

    public Rational zH(int v) {
    }

    public Rational[] zI(int v) {
        Object object0 = this.getObject(v);
        if(object0 == null) {
            return null;
        }
        return (object0 instanceof Rational[]) ? ((Rational[])object0) : null;
    }

    public StringValue zJ(int v) {
    }

    public boolean zK(int v) {
    }

    public String zL(int v) {
    }

    public boolean zz(int v) {
    }
}

