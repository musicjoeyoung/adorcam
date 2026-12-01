package com.xm.adorcam.utils;

import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xm.adorcam.MyApplication;

/* JADX INFO: loaded from: classes2.dex */
public class WifiUtils {
    public static final int WIFI_NOT_FIND = 3;
    public static final int WIFI_NOT_GPS = 4;
    public static final int WIFI_NO_2_4G = 2;
    public static final int WIFI_YES_2_4G = 1;
    private static WifiUtils wifiUtils = new WifiUtils();
    private WifiManager mWifiManager = (WifiManager) MyApplication.getAppContext().getApplicationContext().getSystemService("wifi");

    public static WifiUtils getInstance() {
        return wifiUtils;
    }

    private WifiUtils() {
    }

    public boolean getWifiEnable() {
        boolean zIsWifiEnabled = this.mWifiManager.isWifiEnabled();
        Log.d("wifi", "getWifiEnable flag = " + zIsWifiEnabled);
        return zIsWifiEnabled;
    }

    public boolean getConnectState() {
        boolean zIsConnected = ((ConnectivityManager) MyApplication.getAppContext().getSystemService("connectivity")).getNetworkInfo(1).isConnected();
        Log.d("wifi", "getConnectState flag = " + zIsConnected);
        return zIsConnected;
    }

    private WifiManager getWifiManager() {
        return (WifiManager) MyApplication.getAppContext().getApplicationContext().getSystemService("wifi");
    }

    public void startScan() {
        if (getWifiManager() != null) {
            Log.d("wifi", "startScan");
            getWifiManager().startScan();
        }
    }

    public int is24GHzWifi(String str) {
        int i = 3;
        if (getWifiManager() == null) {
            return 3;
        }
        for (ScanResult scanResult : getWifiManager().getScanResults()) {
            AppLog.log("ssid = " + str + ", scanResult SSID = " + scanResult.SSID + ", frequency = " + scanResult.frequency);
            if (str.equals(scanResult.SSID)) {
                AppLog.log("ssid2 = " + str + ", scanResult SSID = " + scanResult.SSID + ", frequency = " + scanResult.frequency);
                int i2 = scanResult.frequency;
                if (i2 > 2400 && i2 < 2500) {
                    return 1;
                }
                i = 2;
            }
        }
        return i;
    }

    public boolean isLocServiceEnable() {
        LocationManager locationManager = (LocationManager) MyApplication.getAppContext().getSystemService(FirebaseAnalytics.Param.LOCATION);
        boolean zIsProviderEnabled = locationManager.isProviderEnabled("gps");
        boolean zIsProviderEnabled2 = locationManager.isProviderEnabled("network");
        if (zIsProviderEnabled || zIsProviderEnabled2) {
            Log.d("wifi", "isLocServiceEnable = true");
            return true;
        }
        Log.d("wifi", "isLocServiceEnable = false");
        return false;
    }
}
