package com.dji.industry.pilot.data.cache.po;

import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.data.model.IOStatesOnBoard;
import dji.common.flightcontroller.GPIOWorkModeOnBoard;
import dji.common.flightcontroller.IOMode;
import dji.common.remotecontroller.ProfessionalRC.ButtonAction;
import dji.common.remotecontroller.ProfessionalRC.CustomizableButton;

public class IOStatesOnBoardEntity {
    private Long cIj;
    private Boolean cIk;
    private GPIOWorkModeOnBoard cIl;
    private Integer cIm;
    private Integer cIn;
    private Boolean cIo;
    private Boolean cIp;
    private Boolean cIq;
    private Integer cIr;
    private Integer cIs;
    private CustomizableButton cIt;
    private ButtonAction functionID;
    private Long id;
    private Integer index;
    private IOMode ioMode;

    public IOStatesOnBoardEntity() {
    }

    public IOStatesOnBoardEntity(Integer integer0, Boolean boolean0, IOMode iOMode0, GPIOWorkModeOnBoard gPIOWorkModeOnBoard0, Integer integer1, Integer integer2, Boolean boolean1, Boolean boolean2, Boolean boolean3, Integer integer3, Integer integer4, CustomizableButton professionalRC$CustomizableButton0, ButtonAction professionalRC$ButtonAction0) {
    }

    public IOStatesOnBoardEntity(Long long0, Long long1, Integer integer0, Boolean boolean0, IOMode iOMode0, GPIOWorkModeOnBoard gPIOWorkModeOnBoard0, Integer integer1, Integer integer2, Boolean boolean1, Boolean boolean2, Boolean boolean3, Integer integer3, Integer integer4, CustomizableButton professionalRC$CustomizableButton0, ButtonAction professionalRC$ButtonAction0) {
        Boolean boolean4 = Boolean.valueOf(false);
        Integer integer5 = (int)0;
        this.cIm = integer5;
        this.cIn = integer5;
        this.cIp = boolean4;
        this.cIq = boolean4;
        this.cIr = integer5;
        this.cIs = (int)1000;
        this.id = long0;
        this.cIj = long1;
        this.index = integer0;
        this.cIk = boolean0;
        this.ioMode = iOMode0;
        this.cIl = gPIOWorkModeOnBoard0;
        this.cIm = integer1;
        this.cIn = integer2;
        this.cIo = boolean1;
        this.cIp = boolean2;
        this.cIq = boolean3;
        this.cIr = integer3;
        this.cIs = integer4;
        this.cIt = professionalRC$CustomizableButton0;
        this.functionID = professionalRC$ButtonAction0;
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(Long long0) {
    }

    public Long Ny() {
    }

    public Integer WA() {
    }

    public Boolean WB() {
        return this.cIk;
    }

    public GPIOWorkModeOnBoard WC() {
    }

    public Integer WD() {
    }

    public Integer WE() {
    }

    public Boolean WF() {
    }

    public CustomizableButton WG() {
    }

    public Integer WH() {
    }

    public Integer WI() {
        return this.cIs;
    }

    public Boolean WJ() {
    }

    public Boolean WK() {
    }

    public Boolean WL() {
    }

    public void Wwwwwww(Integer integer0) {
    }

    public void Wwwwwwww(Integer integer0) {
    }

    public void Wwwwwwwww(Integer integer0) {
    }

    public void Wwwwwwwwww(Integer integer0) {
    }

    public void Wwwwwwwwwww(Integer integer0) {
    }

    public void Wwwwwwwwwwwwwwwwwww(Boolean boolean0) {
    }

    public void Wwwwwwwwwwwwwwwwwwww(Boolean boolean0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwww(Boolean boolean0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPIOWorkModeOnBoard gPIOWorkModeOnBoard0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOMode iOMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonAction professionalRC$ButtonAction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomizableButton professionalRC$CustomizableButton0) {
    }

    public static IOStatesOnBoardEntity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    public IOStatesOnBoard Wy() {
        return new IOStatesOnBoard(ConvertUtil.toLong(this.id), ConvertUtil.toLong(this.cIj), ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index), ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cIk), this.ioMode, this.cIl, ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cIm), ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cIn), ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cIo), ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cIp), ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cIq), ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cIr), ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cIs), this.cIt, this.functionID);
    }

    public Long Wz() {
    }

    public ButtonAction getFunctionID() {
    }

    public IOMode getIoMode() {
    }
}

