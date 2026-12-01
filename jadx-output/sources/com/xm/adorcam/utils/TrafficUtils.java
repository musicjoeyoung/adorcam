package com.xm.adorcam.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.TrafficStats;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class TrafficUtils implements Serializable {
    private static final String TAG = "TrafficBean";
    private static final int UNSUPPORT = -1;
    static int UUID;
    private static Context context;
    private static TrafficUtils instance;
    private Handler handler;
    private long preRxBytes = 0;
    private Timer mTimer = null;
    private final int UPDATE_FREQUENCY = 1;
    private int times = 1;

    public TrafficUtils(Context context2, Handler handler, int i) {
        context = context2.getApplicationContext();
        this.handler = handler;
        UUID = i;
    }

    public TrafficUtils(Context context2) {
        context = context2.getApplicationContext();
    }

    public static TrafficUtils getInstance(Context context2) {
        if (instance == null) {
            instance = new TrafficUtils(context2);
        }
        return instance;
    }

    public TrafficUtils setHandler(Handler handler) {
        this.handler = handler;
        return instance;
    }

    public long getTrafficInfo() throws Throwable {
        long recTraffic = getRecTraffic();
        long sendTraffic = getSendTraffic();
        if (recTraffic == -1 || sendTraffic == -1) {
            return -1L;
        }
        return recTraffic + sendTraffic;
    }

    private long getSendTraffic() throws Throwable {
        StringBuilder sb;
        String str = "Close RandomAccessFile exception: ";
        long uidTxBytes = TrafficStats.getUidTxBytes(UUID);
        if (uidTxBytes == -1) {
            return -1L;
        }
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile("/proc/uid_stat/" + UUID + "/tcp_snd", "r");
                try {
                    uidTxBytes = Long.parseLong(randomAccessFile2.readLine());
                    try {
                        randomAccessFile2.close();
                    } catch (IOException e) {
                        e = e;
                        sb = new StringBuilder("Close RandomAccessFile exception: ");
                        sb.append(e.getMessage());
                        Log.w(TAG, sb.toString());
                    }
                } catch (FileNotFoundException e2) {
                    e = e2;
                    randomAccessFile = randomAccessFile2;
                    Log.e(TAG, "FileNotFoundException: " + e.getMessage());
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e3) {
                            str = "Close RandomAccessFile exception: " + e3.getMessage();
                            Log.w(TAG, str);
                        }
                    }
                    uidTxBytes = -1;
                } catch (IOException e4) {
                    e = e4;
                    randomAccessFile = randomAccessFile2;
                    Log.e(TAG, "IOException: " + e.getMessage());
                    e.printStackTrace();
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e5) {
                            e = e5;
                            sb = new StringBuilder("Close RandomAccessFile exception: ");
                            sb.append(e.getMessage());
                            Log.w(TAG, sb.toString());
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e6) {
                            Log.w(TAG, str + e6.getMessage());
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e7) {
            e = e7;
        } catch (IOException e8) {
            e = e8;
        }
        return uidTxBytes;
    }

    private long getRecTraffic() throws Throwable {
        StringBuilder sb;
        String str = "Close RandomAccessFile exception: ";
        long uidRxBytes = TrafficStats.getUidRxBytes(UUID);
        if (uidRxBytes == -1) {
            return -1L;
        }
        Log.i(TAG, uidRxBytes + " ---1");
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile("/proc/uid_stat/" + UUID + "/tcp_rcv", "r");
                try {
                    uidRxBytes = Long.parseLong(randomAccessFile2.readLine());
                    try {
                        randomAccessFile2.close();
                    } catch (IOException e) {
                        e = e;
                        sb = new StringBuilder("Close RandomAccessFile exception: ");
                        sb.append(e.getMessage());
                        Log.w(TAG, sb.toString());
                    }
                } catch (FileNotFoundException e2) {
                    e = e2;
                    randomAccessFile = randomAccessFile2;
                    Log.e(TAG, "FileNotFoundException: " + e.getMessage());
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e3) {
                            str = "Close RandomAccessFile exception: " + e3.getMessage();
                            Log.w(TAG, str);
                        }
                    }
                    uidRxBytes = -1;
                } catch (IOException e4) {
                    e = e4;
                    randomAccessFile = randomAccessFile2;
                    Log.e(TAG, "IOException: " + e.getMessage());
                    e.printStackTrace();
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e5) {
                            e = e5;
                            sb = new StringBuilder("Close RandomAccessFile exception: ");
                            sb.append(e.getMessage());
                            Log.w(TAG, sb.toString());
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e6) {
                            Log.w(TAG, str + e6.getMessage());
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e7) {
            e = e7;
        } catch (IOException e8) {
            e = e8;
        }
        Log.i("test", uidRxBytes + "--2");
        return uidRxBytes;
    }

    public static long getNetworkRxBytes() {
        if (UUID <= 0) {
            UUID = getUid();
        }
        int i = UUID;
        if (i > 0) {
            return TrafficStats.getUidRxBytes(i);
        }
        return TrafficStats.getTotalRxBytes();
    }

    public static long getNetworkTxBytes() {
        return TrafficStats.getTotalTxBytes();
    }

    public double getNetSpeed() {
        long networkRxBytes = getNetworkRxBytes();
        if (this.preRxBytes == 0) {
            this.preRxBytes = networkRxBytes;
        }
        long j = networkRxBytes - this.preRxBytes;
        this.preRxBytes = networkRxBytes;
        return new BigDecimal(j / 1024.0d).setScale(1, 4).doubleValue();
    }

    public synchronized void startCalculateNetSpeed() {
        this.preRxBytes = getNetworkRxBytes();
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
            this.mTimer = null;
        }
        if (this.mTimer == null) {
            Timer timer2 = new Timer();
            this.mTimer = timer2;
            timer2.schedule(new TimerTask() { // from class: com.xm.adorcam.utils.TrafficUtils.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (TrafficUtils.this.times == 1) {
                        Message message = new Message();
                        message.what = 0;
                        message.obj = Double.valueOf(TrafficUtils.this.getNetSpeed());
                        TrafficUtils.this.handler.sendMessage(message);
                        TrafficUtils.this.times = 1;
                        return;
                    }
                    TrafficUtils.this.times++;
                }
            }, 1000L, 1000L);
        }
    }

    public synchronized void stopCalculateNetSpeed() {
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
            this.mTimer = null;
        }
    }

    public static int getUid() {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).uid;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return -1;
        }
    }
}
