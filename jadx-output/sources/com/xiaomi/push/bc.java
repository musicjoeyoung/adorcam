package com.xiaomi.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes3.dex */
class bc implements av {
    private static boolean a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f120a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ServiceConnection f121a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile int f119a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile a f122a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Object f123a = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f124a;
        String b;
        String c;
        String d;

        private a() {
            this.f124a = null;
            this.b = null;
            this.c = null;
            this.d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class b implements ServiceConnection {
        private b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (bc.this.f122a != null) {
                return;
            }
            new Thread(new be(this, iBinder)).start();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c {
        static String a(IBinder iBinder, String str, String str2, String str3) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                parcelObtain.writeString(str);
                parcelObtain.writeString(str2);
                parcelObtain.writeString(str3);
                iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public bc(Context context) {
        this.f120a = context;
        a();
    }

    private void a() {
        boolean zBindService;
        this.f121a = new b();
        Intent intent = new Intent();
        intent.setClassName("com.heytap.openid", "com.heytap.openid.IdentifyService");
        intent.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        try {
            zBindService = this.f120a.bindService(intent, this.f121a, 1);
        } catch (Exception unused) {
            zBindService = false;
        }
        this.f119a = zBindService ? 1 : 2;
    }

    private void a(String str) {
        if (this.f119a != 1 || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f123a) {
            try {
                com.xiaomi.channel.commonutils.logger.b.m538a("oppo's " + str + " wait...");
                this.f123a.wait(3000L);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.openid", 128);
            if (packageInfo != null) {
                long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
                boolean z = (packageInfo.applicationInfo.flags & 1) != 0;
                a = longVersionCode >= 1;
                if (z) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        ServiceConnection serviceConnection = this.f121a;
        if (serviceConnection != null) {
            try {
                this.f120a.unbindService(serviceConnection);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e() {
        try {
            Signature[] signatureArr = this.f120a.getPackageManager().getPackageInfo(this.f120a.getPackageName(), 64).signatures;
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            StringBuilder sb = new StringBuilder();
            for (byte b2 : messageDigest.digest(signatureArr[0].toByteArray())) {
                sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.xiaomi.push.av
    /* JADX INFO: renamed from: a */
    public String mo620a() {
        a("getUDID");
        if (this.f122a == null) {
            return null;
        }
        return this.f122a.f124a;
    }

    @Override // com.xiaomi.push.av
    /* JADX INFO: renamed from: a */
    public boolean mo621a() {
        return a;
    }

    @Override // com.xiaomi.push.av
    /* JADX INFO: renamed from: b */
    public String mo622b() {
        a("getOAID");
        if (this.f122a == null) {
            return null;
        }
        return this.f122a.b;
    }

    @Override // com.xiaomi.push.av
    public String c() {
        a("getVAID");
        if (this.f122a == null) {
            return null;
        }
        return this.f122a.c;
    }

    @Override // com.xiaomi.push.av
    public String d() {
        a("getAAID");
        if (this.f122a == null) {
            return null;
        }
        return this.f122a.d;
    }
}
