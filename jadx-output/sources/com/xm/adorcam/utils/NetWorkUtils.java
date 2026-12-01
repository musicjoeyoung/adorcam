package com.xm.adorcam.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class NetWorkUtils {
    private static final String TAG = "NetWorkUtils";
    private static NetWorkUtils netWorkUtils;
    private Context mContext;
    private ArrayList<String> networkIdList = new ArrayList<>();
    private boolean isNetworkAvailable = false;

    public boolean isNetworkAvailable() {
        return this.isNetworkAvailable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNetworkAvailable(boolean z) {
        this.isNetworkAvailable = z;
    }

    public static NetWorkUtils getInstance() {
        if (netWorkUtils == null) {
            netWorkUtils = new NetWorkUtils();
        }
        return netWorkUtils;
    }

    public void init(Context context) {
        this.mContext = context;
        registerNetWorkListener(context.getApplicationContext());
    }

    private class NetWorkReceiver extends BroadcastReceiver {
        private NetWorkReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction());
        }
    }

    private void registerNetWorkListener(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().build();
        if (connectivityManager != null) {
            try {
                connectivityManager.registerNetworkCallback(networkRequestBuild, new NetworkCallbackImpl());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private class NetworkCallbackImpl extends ConnectivityManager.NetworkCallback {
        private NetworkCallbackImpl() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            NetWorkUtils.this.networkIdList.add(network.toString());
            NetWorkUtils.this.setNetworkAvailable(true);
            Log.d(NetWorkUtils.TAG, "onAvailable network = " + network.toString());
            Log.d(NetWorkUtils.TAG, "onAvailable networkIdList = " + NetWorkUtils.this.networkIdList.size());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            NetWorkUtils.this.networkIdList.remove(network.toString());
            NetWorkUtils netWorkUtils = NetWorkUtils.this;
            boolean zIsNetAvailable = netWorkUtils.isNetAvailable(netWorkUtils.mContext);
            Log.d(NetWorkUtils.TAG, "onLost network = " + network.toString() + ", isNetworkAvailable = " + zIsNetAvailable);
            String str = NetWorkUtils.TAG;
            StringBuilder sb = new StringBuilder("onLost networkIdList = ");
            sb.append(NetWorkUtils.this.networkIdList.size());
            Log.d(str, sb.toString());
            if (NetWorkUtils.this.networkIdList.size() == 0) {
                NetWorkUtils.this.setNetworkAvailable(false);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            super.onCapabilitiesChanged(network, networkCapabilities);
            NetWorkUtils.this.setNetworkAvailable(true);
        }
    }

    private boolean isNetworkAvailable(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        Log.d(TAG, "isNetworkAvailable ");
        for (Network network : connectivityManager.getAllNetworks()) {
            String str = TAG;
            Log.d(str, "isNetworkAvailable item = " + network);
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            Log.d(str, "isNetworkAvailable nc = " + networkCapabilities);
            if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
                return true;
            }
        }
        return false;
    }

    private boolean isWifiConnected(Context context) {
        NetworkInfo networkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(1);
        if (networkInfo != null) {
            return networkInfo.isConnected();
        }
        return false;
    }

    private boolean isMobleConnected(Context context) {
        NetworkInfo networkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(0);
        if (networkInfo != null) {
            return networkInfo.isConnected();
        }
        return false;
    }

    private void getType(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            String str = TAG;
            Log.i(str, "yyy-type: " + activeNetworkInfo.isAvailable() + " " + activeNetworkInfo.isConnected() + " " + activeNetworkInfo.toString());
            Log.i(str, "yyy-type: " + activeNetworkInfo.getSubtypeName() + " " + activeNetworkInfo.getTypeName() + " " + activeNetworkInfo.getExtraInfo());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isNetAvailable(Context context) {
        ConnectivityManager connectivityManager;
        NetworkCapabilities networkCapabilities;
        if (context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
            if (Build.VERSION.SDK_INT < 23) {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && (activeNetworkInfo.getType() == 1 || activeNetworkInfo.getType() == 0)) {
                    return true;
                }
            } else {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0))) {
                    return true;
                }
            }
        }
        return false;
    }
}
