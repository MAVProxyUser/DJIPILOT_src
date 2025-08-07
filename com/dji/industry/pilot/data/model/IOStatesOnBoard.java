package com.dji.industry.pilot.data.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import dji.common.flightcontroller.GPIOWorkModeOnBoard;
import dji.common.flightcontroller.IOMode;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.CustomizableButton;

public class IOStatesOnBoard implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private GPIOWorkModeOnBoard cIl;
    private CustomizableButton cIt;
    private long cLU;
    private boolean cLV;
    private boolean cLW;
    private int cLX;
    private int cLY;
    private int dutyRatioOfPWM;
    private int frequencyOfPWM;
    private ButtonAction functionID;
    private long id;
    private int index;
    private boolean initiated;
    private IOMode ioMode;
    private boolean isInHighElectricLevel;

    static {
    }

    private IOStatesOnBoard() {
    }

    public IOStatesOnBoard(long v, long v1, int v2, boolean z, IOMode iOMode0, GPIOWorkModeOnBoard gPIOWorkModeOnBoard0, int v3, int v4, boolean z1, boolean z2, boolean z3, int v5, int v6, CustomizableButton professionalRC$CustomizableButton0, ButtonAction professionalRC$ButtonAction0) {
    }

    protected IOStatesOnBoard(Parcel parcel0) {
    }

    public void O000000000(long v) {
    }

    public GPIOWorkModeOnBoard WC() {
    }

    public CustomizableButton WG() {
    }

    public static IOStatesOnBoard Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPIOWorkModeOnBoard gPIOWorkModeOnBoard0) {
        this.cIl = gPIOWorkModeOnBoard0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOMode iOMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonAction professionalRC$ButtonAction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomizableButton professionalRC$CustomizableButton0) {
    }

    public static IOStatesOnBoard Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, boolean z, boolean z1, boolean z2, int v3, int v4, CustomizableButton professionalRC$CustomizableButton0, ButtonAction professionalRC$ButtonAction0) {
    }

    public static IOStatesOnBoard Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, GPIOWorkModeOnBoard gPIOWorkModeOnBoard0, boolean z1, CustomizableButton professionalRC$CustomizableButton0, ButtonAction professionalRC$ButtonAction0) {
    }

    public static IOStatesOnBoard Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, GPIOWorkModeOnBoard gPIOWorkModeOnBoard0, boolean z1) {
    }

    public long ZY() {
    }

    public boolean ZZ() {
    }

    public void aL(boolean z) {
    }

    public void aM(boolean z) {
    }

    public void aN(boolean z) {
    }

    public void aO(boolean z) {
    }

    public int aaa() {
    }

    public int aab() {
    }

    public boolean aac() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof IOStatesOnBoard)) {
            return false;
        }
        if(this.cLU != ((IOStatesOnBoard)object0).cLU) {
            return false;
        }
        if(this.id != ((IOStatesOnBoard)object0).id) {
            return false;
        }
        if(this.index != ((IOStatesOnBoard)object0).index) {
            return false;
        }
        if(this.initiated != ((IOStatesOnBoard)object0).initiated) {
            return false;
        }
        if(this.ioMode != ((IOStatesOnBoard)object0).ioMode) {
            return false;
        }
        if(this.cIl != ((IOStatesOnBoard)object0).cIl) {
            return false;
        }
        if(this.frequencyOfPWM != ((IOStatesOnBoard)object0).frequencyOfPWM) {
            return false;
        }
        if(this.dutyRatioOfPWM != ((IOStatesOnBoard)object0).dutyRatioOfPWM) {
            return false;
        }
        if(this.isInHighElectricLevel != ((IOStatesOnBoard)object0).isInHighElectricLevel) {
            return false;
        }
        if(this.cLV != ((IOStatesOnBoard)object0).cLV) {
            return false;
        }
        if(this.cLW != ((IOStatesOnBoard)object0).cLW) {
            return false;
        }
        if(this.cLX != ((IOStatesOnBoard)object0).cLX) {
            return false;
        }
        if(this.cLY != ((IOStatesOnBoard)object0).cLY) {
            return false;
        }
        return this.cIt != ((IOStatesOnBoard)object0).cIt ? false : this.functionID != ((IOStatesOnBoard)object0).functionID;
    }

    public int getDutyRatioOfPWM() {
        return this.dutyRatioOfPWM;
    }

    public int getFrequencyOfPWM() {
        return this.frequencyOfPWM;
    }

    public ButtonAction getFunctionID() {
    }

    public long getId() {
    }

    public int getIndex() {
    }

    public IOMode getIoMode() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = (((((((((((((int)(((long)(((int)(this.id * 0x1FL)) * 0x1F)) + this.cLU)) * 0x1F + this.index) * 0x1F + this.initiated) * 0x1F + (this.ioMode == null ? 0 : this.ioMode.hashCode())) * 0x1F + (this.cIl == null ? 0 : this.cIl.hashCode())) * 0x1F + this.frequencyOfPWM) * 0x1F + this.dutyRatioOfPWM) * 0x1F + this.isInHighElectricLevel) * 0x1F + this.cLV) * 0x1F + this.cLW) * 0x1F + this.cLX) * 0x1F + this.cLY) * 0x1F;
        int v2 = this.cIt == null ? 0 : this.cIt.hashCode();
        ButtonAction professionalRC$ButtonAction0 = this.functionID;
        if(professionalRC$ButtonAction0 != null) {
            v = professionalRC$ButtonAction0.hashCode();
        }
        return (v1 + v2) * 0x1F + v;
    }

    public boolean isInHighElectricLevel() {
    }

    public boolean isInitiated() {
    }

    public void jI(int v) {
    }

    public void jJ(int v) {
    }

    public void jK(int v) {
        this.cLX = v;
    }

    public void jL(int v) {
    }

    protected void setId(long v) {
        this.id = v;
    }

    public void setIndex(int v) {
        this.index = v;
    }

    // String Decryptor: 1 succeeded, 0 failed
    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("IOStatesOnBoard{ id:\'");
        stringBuilder0.append(this.id);
        stringBuilder0.append("\',configId:\'");
        stringBuilder0.append(this.cLU);
        stringBuilder0.append("\',index:\',");
        stringBuilder0.append(this.index);
        stringBuilder0.append("\',initiated:\'");
        stringBuilder0.append(this.initiated);
        stringBuilder0.append("\',ioMode:\'");
        String s = "is null\',";
        stringBuilder0.append((this.ioMode == null ? "is null\'," : this.ioMode.name() + "\',"));
        stringBuilder0.append("gpIOWorkModeOnBoard:\'");
        stringBuilder0.append((this.cIl == null ? "is null\'," : this.cIl.name() + "\',"));
        stringBuilder0.append("frequencyOfPWM:\'");
        stringBuilder0.append(this.frequencyOfPWM);
        stringBuilder0.append("\',dutyRatioOfPWM:\'");
        stringBuilder0.append(this.dutyRatioOfPWM);
        stringBuilder0.append("\',isInHighElectricLevel:\'");
        stringBuilder0.append(this.isInHighElectricLevel);
        stringBuilder0.append("\',isOpposeOfPWM:\'");
        stringBuilder0.append(this.cLV);
        stringBuilder0.append("\',isSelfDefDutyRangeOfPWM:\'");
        stringBuilder0.append(this.cLW);
        stringBuilder0.append("\',dutyMinOfPWM:\'");
        stringBuilder0.append(this.cLX);
        stringBuilder0.append("\',dutyMaxOfPWM:\'");
        stringBuilder0.append(this.cLY);
        stringBuilder0.append("\',buttonID:\'");
        if(this.cIt != null) {
            s = this.cIt.name() + "\',";
        }
        stringBuilder0.append(s);
        stringBuilder0.append("functionID:\'");
        stringBuilder0.append((this.functionID == null ? "is null\'" : this.functionID.name() + "\',"));
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.dji.industry.pilot.data.model.IOStatesOnBoard.1 implements Parcelable.Creator {
        public IOStatesOnBoard Kkkkkkkkkkkkkkkkkkkkkkkkk(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        public IOStatesOnBoard[] jM(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

