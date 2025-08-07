package dji.pilot2.utils;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager.WifiLock;
import android.net.wifi.WifiManager;
import java.util.HashMap;
import java.util.List;

public class WifiAdmin {
    private WifiInfo lzV;
    private List lzW;
    private List lzX;
    WifiManager.WifiLock lzY;
    Context mContext;
    private WifiManager mWifiManager;

    public WifiAdmin(Context context0) {
    }

    public void FT() {
    }

    public void FU() {
    }

    public HashMap FV() {
    }

    public void Sw(int v) {
    }

    public static boolean Sx(int v) {
    }

    public static boolean Sy(int v) {
    }

    public void Sz(int v) {
    }

    public WifiConfiguration Wwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WifiConfiguration wifiConfiguration0) {
        int v = this.mWifiManager.addNetwork(wifiConfiguration0);
        return v == -1 ? false : this.mWifiManager.enableNetwork(v, true);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WifiConfiguration wifiConfiguration0) {
    }

    public boolean dLS() {
    }

    public int dLT() {
    }

    public void dLU() {
    }

    public void dLV() {
    }

    public void dLW() {
    }

    public List dLX() {
    }

    public void dLY() {
        this.mWifiManager.startScan();
        this.lzW = this.mWifiManager.getScanResults();
        this.lzX = this.mWifiManager.getConfiguredNetworks();
    }

    public List dLZ() {
    }

    public StringBuilder dMa() {
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v = 0; v < this.lzW.size(); ++v) {
            stringBuilder0.append("Index_" + new Integer(v + 1).toString() + ":");
            stringBuilder0.append(((ScanResult)this.lzW.get(v)).toString());
            stringBuilder0.append("/n");
        }
        return stringBuilder0;
    }

    public int dMb() {
        return this.lzV == null ? 0 : this.lzV.getIpAddress();
    }

    public String dMc() {
    }

    public void ev(int v) {
    }

    public String getBSSID() {
    }

    public int getFrequency() {
    }

    public String getMacAddress() {
    }

    public int getNetworkId() {
        return this.lzV == null ? 0 : this.lzV.getNetworkId();
    }

    public String getSSID() {
        return this.lzV == null ? "NULL" : this.lzV.getSSID();
    }

    public WifiConfiguration zS(String s) {
    }

    public boolean zT(String s) {
    }
}

