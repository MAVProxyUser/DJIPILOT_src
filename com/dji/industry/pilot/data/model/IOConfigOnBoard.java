package com.dji.industry.pilot.data.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class IOConfigOnBoard implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List cIh;
    private long cLS;
    private long cLT;
    private long createTime;
    private long id;
    private String name;
    private int productType;

    static {
        IOConfigOnBoard.CREATOR = new Parcelable.Creator() {
            public IOConfigOnBoard Kkkkkkkkkkkkkkkkkkkkkkkkkk(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            public IOConfigOnBoard[] jH(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.jH(v);
            }
        };
    }

    public IOConfigOnBoard() {
    }

    public IOConfigOnBoard(long v, String s, long v1, long v2, long v3, int v4, List list0) {
    }

    protected IOConfigOnBoard(Parcel parcel0) {
        this.id = parcel0.readLong();
        this.name = parcel0.readString();
        this.createTime = parcel0.readLong();
        this.cLS = parcel0.readLong();
        this.cLT = parcel0.readLong();
        this.productType = parcel0.readInt();
        this.cIh = parcel0.createTypedArrayList(IOStatesOnBoard.CREATOR);
    }

    public IOConfigOnBoard(String s, long v, long v1, long v2, int v3, List list0) {
        this.name = s;
        this.createTime = v;
        this.cLS = v1;
        this.cLT = v2;
        this.productType = v3;
        this.cIh = list0;
    }

    public void Illlllllllll(List list0) {
        this.cIh = list0;
    }

    public Long NS() {
        return (long)this.cLS;
    }

    public Long Ny() {
    }

    public void O0000000000(long v) {
    }

    public Long Wu() {
    }

    public int Wv() {
    }

    public List Ww() {
    }

    public void Www(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public long ZX() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getName() {
    }

    public void js(int v) {
    }

    protected void setId(long v) {
    }

    public void setName(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

