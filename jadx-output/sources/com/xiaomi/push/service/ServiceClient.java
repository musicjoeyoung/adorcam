package com.xiaomi.push.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.fb;
import com.xiaomi.push.gk;
import com.xiaomi.push.gl;
import com.xiaomi.push.gm;
import com.xiaomi.push.gp;
import com.xiaomi.push.gy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.NameValuePair;

/* JADX INFO: loaded from: classes3.dex */
public class ServiceClient {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ServiceClient f824a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f825a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f826a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f829a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Messenger f830b;
    private static String b = gy.a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
    private static long a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Messenger f827a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<Message> f828a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f831b = false;

    private ServiceClient(Context context) {
        this.f829a = false;
        this.f826a = context.getApplicationContext();
        if (m1128a()) {
            com.xiaomi.channel.commonutils.logger.b.c("use miui push service");
            this.f829a = true;
        }
    }

    private Intent a() {
        if (!isMiuiPushServiceEnabled()) {
            Intent intent = new Intent(this.f826a, (Class<?>) XMPushService.class);
            intent.putExtra(bd.A, this.f826a.getPackageName());
            b();
            return intent;
        }
        Intent intent2 = new Intent();
        intent2.setPackage("com.xiaomi.xmsf");
        intent2.setClassName("com.xiaomi.xmsf", m1124a());
        intent2.putExtra(bd.A, this.f826a.getPackageName());
        m1126a();
        return intent2;
    }

    private Message a(Intent intent) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 17;
        messageObtain.obj = intent;
        return messageObtain;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private String m1124a() {
        try {
            return this.f826a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106 ? "com.xiaomi.push.service.XMPushService" : "com.xiaomi.xmsf.push.service.XMPushService";
        } catch (Exception unused) {
            return "com.xiaomi.xmsf.push.service.XMPushService";
        }
    }

    private String a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(entry.getValue());
            if (i < map.size()) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i++;
        }
        return sb.toString();
    }

    private Map<String, String> a(List<NameValuePair> list) {
        HashMap map = new HashMap();
        if (list != null && list.size() > 0) {
            for (NameValuePair nameValuePair : list) {
                if (nameValuePair != null) {
                    map.put(nameValuePair.getName(), nameValuePair.getValue());
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m1126a() {
        this.f826a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f826a, (Class<?>) XMPushService.class), 2, 1);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private synchronized void m1127a(Intent intent) {
        try {
            if (this.f831b) {
                Message messageA = a(intent);
                if (this.f828a.size() >= 50) {
                    this.f828a.remove(0);
                }
                this.f828a.add(messageA);
                return;
            }
            if (this.f830b == null) {
                this.f826a.bindService(intent, new bn(this), 1);
                this.f831b = true;
                this.f828a.clear();
                this.f828a.add(a(intent));
            } else {
                try {
                    this.f830b.send(a(intent));
                } catch (RemoteException unused) {
                    this.f830b = null;
                    this.f831b = false;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void a(Intent intent, String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        intent.putExtra(bd.p, str);
        intent.putExtra(bd.s, str2);
        intent.putExtra(bd.u, str3);
        intent.putExtra(bd.w, str5);
        intent.putExtra(bd.v, str4);
        intent.putExtra(bd.x, z);
        intent.putExtra(bd.E, f825a);
        intent.putExtra(bd.I, this.f827a);
        if (map != null && map.size() > 0) {
            String strA = a(map);
            if (!TextUtils.isEmpty(strA)) {
                intent.putExtra(bd.y, strA);
            }
        }
        if (map2 == null || map2.size() <= 0) {
            return;
        }
        String strA2 = a(map2);
        if (TextUtils.isEmpty(strA2)) {
            return;
        }
        intent.putExtra(bd.z, strA2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m1128a() {
        if (com.xiaomi.push.af.e) {
            return false;
        }
        try {
            PackageInfo packageInfo = this.f826a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            return packageInfo != null && packageInfo.versionCode >= 104;
        } catch (Exception unused) {
            return false;
        }
    }

    private void b() {
        this.f826a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f826a, (Class<?>) XMPushService.class), 1, 1);
    }

    public static ServiceClient getInstance(Context context) {
        if (f824a == null) {
            f824a = new ServiceClient(context);
        }
        return f824a;
    }

    public static String getSession() {
        return f825a;
    }

    public static void setSession(String str) {
        f825a = str;
    }

    public boolean batchSendMessage(gm[] gmVarArr, boolean z) {
        if (!com.xiaomi.push.bk.b(this.f826a)) {
            return false;
        }
        Intent intentA = a();
        int length = gmVarArr.length;
        Bundle[] bundleArr = new Bundle[length];
        for (int i = 0; i < gmVarArr.length; i++) {
            String strA = fb.a();
            if (!TextUtils.isEmpty(strA)) {
                gk gkVar = new gk("pf", null, null, null);
                gk gkVar2 = new gk("sent", null, null, null);
                gkVar2.m920a(strA);
                gkVar.a(gkVar2);
                gmVarArr[i].a(gkVar);
            }
            com.xiaomi.channel.commonutils.logger.b.c("SEND:" + gmVarArr[i].mo922a());
            bundleArr[i] = gmVarArr[i].a();
        }
        if (length <= 0) {
            return false;
        }
        intentA.setAction(bd.g);
        intentA.putExtra(bd.E, f825a);
        intentA.putExtra("ext_packets", bundleArr);
        intentA.putExtra("ext_encrypt", z);
        return startServiceSafely(intentA);
    }

    public void checkAlive() {
        Intent intentA = a();
        intentA.setAction("com.xiaomi.push.check_alive");
        startServiceSafely(intentA);
    }

    public boolean closeChannel() {
        Intent intentA = a();
        intentA.setAction(bd.i);
        return startServiceSafely(intentA);
    }

    public boolean closeChannel(String str) {
        Intent intentA = a();
        intentA.setAction(bd.i);
        intentA.putExtra(bd.s, str);
        return startServiceSafely(intentA);
    }

    public boolean closeChannel(String str, String str2) {
        Intent intentA = a();
        intentA.setAction(bd.i);
        intentA.putExtra(bd.s, str);
        intentA.putExtra(bd.p, str2);
        return startServiceSafely(intentA);
    }

    @Deprecated
    public boolean forceReconnection(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        return forceReconnection(str, str2, str3, str4, str5, z, a(list), a(list2));
    }

    public boolean forceReconnection(String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        Intent intentA = a();
        intentA.setAction(bd.j);
        a(intentA, str, str2, str3, str4, str5, z, map, map2);
        return startServiceSafely(intentA);
    }

    public boolean isMiuiPushServiceEnabled() {
        return this.f829a;
    }

    public int openChannel(String str, String str2, String str3, String str4, String str5, Map<String, String> map, Map<String, String> map2, boolean z) {
        Intent intentA = a();
        intentA.setAction(bd.d);
        a(intentA, str, str2, str3, str4, str5, z, map, map2);
        startServiceSafely(intentA);
        return 0;
    }

    @Deprecated
    public int openChannel(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        return openChannel(str, str2, str3, str4, str5, a(list), a(list2), z);
    }

    @Deprecated
    public void resetConnection(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        resetConnection(str, str2, str3, str4, str5, z, a(list), a(list2));
    }

    public void resetConnection(String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        Intent intentA = a();
        intentA.setAction(bd.k);
        a(intentA, str, str2, str3, str4, str5, z, map, map2);
        startServiceSafely(intentA);
    }

    public boolean sendIQ(gl glVar) {
        if (!com.xiaomi.push.bk.b(this.f826a)) {
            return false;
        }
        Intent intentA = a();
        Bundle bundleA = glVar.a();
        if (bundleA == null) {
            return false;
        }
        com.xiaomi.channel.commonutils.logger.b.c("SEND:" + glVar.mo922a());
        intentA.setAction(bd.f);
        intentA.putExtra(bd.E, f825a);
        intentA.putExtra("ext_packet", bundleA);
        return startServiceSafely(intentA);
    }

    public boolean sendMessage(gm gmVar, boolean z) {
        if (!com.xiaomi.push.bk.b(this.f826a)) {
            return false;
        }
        Intent intentA = a();
        String strA = fb.a();
        if (!TextUtils.isEmpty(strA)) {
            gk gkVar = new gk("pf", null, null, null);
            gk gkVar2 = new gk("sent", null, null, null);
            gkVar2.m920a(strA);
            gkVar.a(gkVar2);
            gmVar.a(gkVar);
        }
        Bundle bundleA = gmVar.a();
        if (bundleA == null) {
            return false;
        }
        com.xiaomi.channel.commonutils.logger.b.c("SEND:" + gmVar.mo922a());
        intentA.setAction(bd.e);
        intentA.putExtra(bd.E, f825a);
        intentA.putExtra("ext_packet", bundleA);
        intentA.putExtra("ext_encrypt", z);
        return startServiceSafely(intentA);
    }

    public boolean sendMessage(byte[] bArr, String str, String str2) {
        String strSubstring;
        if (!com.xiaomi.push.bk.b(this.f826a) || bArr == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("Failed to send message: message|userId|chid may be empty, or the network is unavailable.");
            return false;
        }
        Intent intentA = a();
        if (bArr == null) {
            return false;
        }
        intentA.setAction(bd.e);
        intentA.putExtra(bd.E, f825a);
        intentA.putExtra("ext_raw_packet", bArr);
        int iIndexOf = str.indexOf("@");
        String strSubstring2 = null;
        String strSubstring3 = iIndexOf != -1 ? str.substring(0, iIndexOf) : null;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            strSubstring2 = str.substring(iIndexOf + 1, iLastIndexOf);
            strSubstring = str.substring(iLastIndexOf + 1);
        } else {
            strSubstring = null;
        }
        intentA.putExtra(bd.p, strSubstring3);
        intentA.putExtra(bd.f1129q, strSubstring2);
        intentA.putExtra(bd.r, strSubstring);
        StringBuilder sb = new StringBuilder();
        sb.append(b);
        long j = a;
        a = 1 + j;
        sb.append(j);
        String string = sb.toString();
        intentA.putExtra("ext_pkt_id", string);
        intentA.putExtra("ext_chid", str2);
        com.xiaomi.channel.commonutils.logger.b.e("SEND: chid=" + str2 + ", packetId=" + string);
        return startServiceSafely(intentA);
    }

    public boolean sendPresence(gp gpVar) {
        if (!com.xiaomi.push.bk.b(this.f826a)) {
            return false;
        }
        Intent intentA = a();
        Bundle bundleA = gpVar.a();
        if (bundleA == null) {
            return false;
        }
        com.xiaomi.channel.commonutils.logger.b.c("SEND:" + gpVar.mo922a());
        intentA.setAction(bd.h);
        intentA.putExtra(bd.E, f825a);
        intentA.putExtra("ext_packet", bundleA);
        return startServiceSafely(intentA);
    }

    public void setMessenger(Messenger messenger) {
        this.f827a = messenger;
    }

    public boolean startServiceSafely(Intent intent) {
        try {
            if (com.xiaomi.push.m.m1116a() || Build.VERSION.SDK_INT < 26) {
                this.f826a.startService(intent);
                return true;
            }
            m1127a(intent);
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    @Deprecated
    public void updateChannelInfo(String str, List<NameValuePair> list, List<NameValuePair> list2) {
        updateChannelInfo(str, a(list), a(list2));
    }

    public void updateChannelInfo(String str, Map<String, String> map, Map<String, String> map2) {
        Intent intentA = a();
        intentA.setAction(bd.l);
        if (map != null) {
            String strA = a(map);
            if (!TextUtils.isEmpty(strA)) {
                intentA.putExtra(bd.y, strA);
            }
        }
        if (map2 != null) {
            String strA2 = a(map2);
            if (!TextUtils.isEmpty(strA2)) {
                intentA.putExtra(bd.z, strA2);
            }
        }
        intentA.putExtra(bd.s, str);
        startServiceSafely(intentA);
    }
}
