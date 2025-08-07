package dji.common.flightcontroller;

import dji.midware.data.model.P3.DataOnBoardSdkSetIOState.GPIOMode;

public class IOStateOnBoard {
    public static class Builder {
        public static IOStateOnBoard createFChannelInitialParams(int v, int v1, boolean z) {
            IOStateOnBoard iOStateOnBoard0 = new IOStateOnBoard(null);
            IOStateOnBoard.access$102(iOStateOnBoard0, IOMode.PWM);
            IOStateOnBoard.access$602(iOStateOnBoard0, v);
            IOStateOnBoard.access$502(iOStateOnBoard0, v1);
            IOStateOnBoard.access$702(iOStateOnBoard0, z);
            return iOStateOnBoard0;
        }

        public static IOStateOnBoard createFChannelInitialParams(boolean z, boolean z1) {
        }

        public static IOStateOnBoard createFChannelReturnValue(int v, boolean z) {
        }

        public static IOStateOnBoard createInitialParams(int v, int v1) {
        }

        public static IOStateOnBoard createInitialParams(GPIOWorkModeOnBoard gPIOWorkModeOnBoard0) {
        }

        public static IOStateOnBoard createReturnValue(int v, int v1, boolean z) {
            IOStateOnBoard iOStateOnBoard0 = new IOStateOnBoard(null);
            IOStateOnBoard.access$102(iOStateOnBoard0, IOMode.PWM);
            IOStateOnBoard.access$502(iOStateOnBoard0, v1);
            IOStateOnBoard.access$302(iOStateOnBoard0, z);
            IOStateOnBoard.access$602(iOStateOnBoard0, v);
            return iOStateOnBoard0;
        }

        public static IOStateOnBoard createReturnValue(boolean z, GPIOMode dataOnBoardSdkSetIOState$GPIOMode0, boolean z1) {
        }

        public static IOStateOnBoard createSetParams(int v) {
        }

        public static IOStateOnBoard createSetParams(boolean z) {
        }
    }

    private int dutyRatioOfPWM;
    private int frequencyOfPWM;
    private GPIOWorkModeOnBoard gpioWorkModeOnBoard;
    private boolean initiated;
    private IOMode ioMode;
    private boolean isInHighElectricLevel;
    private boolean isOutputMode;

    private IOStateOnBoard() {
        this.initiated = false;
        this.ioMode = IOMode.OTHER;
        this.gpioWorkModeOnBoard = GPIOWorkModeOnBoard.OTHER;
        this.dutyRatioOfPWM = -1;
        this.frequencyOfPWM = 0;
        this.isInHighElectricLevel = false;
        this.isOutputMode = false;
    }

    IOStateOnBoard(dji.common.flightcontroller.IOStateOnBoard.1 iOStateOnBoard$10) {
    }

    static IOMode access$102(IOStateOnBoard iOStateOnBoard0, IOMode iOMode0) {
    }

    static GPIOWorkModeOnBoard access$202(IOStateOnBoard iOStateOnBoard0, GPIOWorkModeOnBoard gPIOWorkModeOnBoard0) {
    }

    static boolean access$302(IOStateOnBoard iOStateOnBoard0, boolean z) {
    }

    static boolean access$402(IOStateOnBoard iOStateOnBoard0, boolean z) {
        iOStateOnBoard0.isInHighElectricLevel = z;
        return z;
    }

    static int access$502(IOStateOnBoard iOStateOnBoard0, int v) {
    }

    static int access$602(IOStateOnBoard iOStateOnBoard0, int v) {
    }

    static boolean access$702(IOStateOnBoard iOStateOnBoard0, boolean z) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getDutyRatioOfPWM() {
    }

    public int getFrequencyOfPWM() {
    }

    public GPIOWorkModeOnBoard getGpioWorkModeOnBoard() {
        return this.gpioWorkModeOnBoard;
    }

    public IOMode getIoMode() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isInHighElectricLevel() {
    }

    public boolean isInitiated() {
        return this.initiated;
    }

    public boolean isOutputMode() {
        return this.isOutputMode;
    }

    class dji.common.flightcontroller.IOStateOnBoard.1 {
    }

}

