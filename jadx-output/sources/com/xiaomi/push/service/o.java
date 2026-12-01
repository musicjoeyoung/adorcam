package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.fx;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class o {
    private static n a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static a f984a;

    public interface a {
        void a();
    }

    private static int a(Context context) {
        return context.getSharedPreferences("mipush_account", 0).getInt("enc_req_fail_count", 0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized n m1231a(Context context) {
        n nVar = a;
        if (nVar != null) {
            return nVar;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_account", 0);
        String string = sharedPreferences.getString("uuid", null);
        String string2 = sharedPreferences.getString("token", null);
        String string3 = sharedPreferences.getString("security", null);
        String string4 = sharedPreferences.getString("app_id", null);
        String string5 = sharedPreferences.getString("app_token", null);
        String string6 = sharedPreferences.getString(Constants.PACKAGE_NAME, null);
        String string7 = sharedPreferences.getString("device_id", null);
        int i = sharedPreferences.getInt("env_type", 1);
        if (!TextUtils.isEmpty(string7) && com.xiaomi.push.j.m1088a(string7)) {
            string7 = com.xiaomi.push.j.k(context);
            sharedPreferences.edit().putString("device_id", string7).commit();
        }
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
            return null;
        }
        String strK = com.xiaomi.push.j.k(context);
        if (!"com.xiaomi.xmsf".equals(context.getPackageName()) && !TextUtils.isEmpty(strK) && !TextUtils.isEmpty(string7) && !string7.equals(strK)) {
            com.xiaomi.channel.commonutils.logger.b.m538a("read_phone_state permission changes.");
        }
        n nVar2 = new n(string, string2, string3, string4, string5, string6, i);
        a = nVar2;
        return nVar2;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0329  */
    /* JADX WARN: Code duplicated, block: B:11:0x0044  */
    public static synchronized n a(Context context, String str, String str2, String str3) {
        String strSubstring;
        PackageInfo packageInfo;
        boolean z;
        com.xiaomi.push.bi biVarA;
        String str4;
        try {
            TreeMap treeMap = new TreeMap();
            treeMap.put("devid", com.xiaomi.push.j.a(context, false));
            n nVar = a;
            if (nVar == null || TextUtils.isEmpty(nVar.f983a)) {
                strSubstring = null;
            } else {
                treeMap.put("uuid", a.f983a);
                int iLastIndexOf = a.f983a.lastIndexOf("/");
                if (iLastIndexOf != -1) {
                    strSubstring = a.f983a.substring(iLastIndexOf + 1);
                } else {
                    strSubstring = null;
                }
            }
            com.xiaomi.push.bb.a(context).a(treeMap);
            String strB = com.xiaomi.push.j.b(context);
            if (!TextUtils.isEmpty(strB)) {
                treeMap.put("vdevid", strB);
            }
            String strA = com.xiaomi.push.j.a(context);
            if (!TextUtils.isEmpty(strA)) {
                treeMap.put("gaid", strA);
            }
            String str5 = m1233a(context) ? "1000271" : str2;
            String str6 = m1233a(context) ? "420100086271" : str3;
            String str7 = m1233a(context) ? "com.xiaomi.xmsf" : str;
            treeMap.put("appid", str5);
            treeMap.put("apptoken", str6);
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str7, 16384);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                packageInfo = null;
            }
            treeMap.put("appversion", packageInfo != null ? String.valueOf(packageInfo.versionCode) : "0");
            treeMap.put("sdkversion", Integer.toString(40002));
            treeMap.put("packagename", str7);
            treeMap.put("model", Build.MODEL);
            treeMap.put("board", Build.BOARD);
            if (!com.xiaomi.push.m.d()) {
                String strF = com.xiaomi.push.j.f(context);
                String str8 = TextUtils.isEmpty(strF) ? "" : "" + com.xiaomi.push.bq.a(strF);
                String strH = com.xiaomi.push.j.h(context);
                if (!TextUtils.isEmpty(str8) && !TextUtils.isEmpty(strH)) {
                    str8 = str8 + Constants.ACCEPT_TIME_SEPARATOR_SP + strH;
                }
                if (!TextUtils.isEmpty(str8)) {
                    treeMap.put(Constants.EXTRA_KEY_IMEI_MD5, str8);
                }
            }
            treeMap.put("os", Build.VERSION.RELEASE + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Build.VERSION.INCREMENTAL);
            int iA = com.xiaomi.push.j.a();
            if (iA >= 0) {
                treeMap.put("space_id", Integer.toString(iA));
            }
            treeMap.put(Constants.PHONE_BRAND, Build.BRAND + "");
            treeMap.put("ram", com.xiaomi.push.j.m1084a());
            treeMap.put("rom", com.xiaomi.push.j.m1089b());
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : treeMap.entrySet()) {
                try {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                } catch (JSONException e2) {
                    com.xiaomi.channel.commonutils.logger.b.d("failed to add data in json format: k=" + ((String) entry.getKey()) + ",v=" + ((String) entry.getValue()) + ". " + e2);
                }
            }
            String strA2 = bl.a(jSONObject.toString());
            TreeMap treeMap2 = new TreeMap();
            treeMap2.put("requestData", strA2);
            treeMap2.put("keyPairVer", "1");
            if (a(context) >= 2 || TextUtils.isEmpty(strA2)) {
                z = false;
            } else {
                com.xiaomi.channel.commonutils.logger.b.m538a("r.data = " + strA2);
                z = true;
            }
            String strA3 = a(context, z);
            if (z) {
                treeMap = treeMap2;
            }
            try {
                biVarA = com.xiaomi.push.bk.a(context, strA3, treeMap);
            } catch (IOException e3) {
                com.xiaomi.channel.commonutils.logger.b.d("device registration request failed. " + e3);
                biVarA = null;
            }
            if (biVarA == null || biVarA.a != 200) {
                z = z;
            } else {
                String strA4 = biVarA.a();
                if (TextUtils.isEmpty(strA4)) {
                    z = z;
                } else {
                    try {
                        JSONObject jSONObject2 = new JSONObject(strA4);
                        try {
                            if (jSONObject2.getInt("code") == 0) {
                                JSONObject jSONObject3 = jSONObject2.getJSONObject("data");
                                String string = jSONObject3.getString("ssecurity");
                                String string2 = jSONObject3.getString("token");
                                String string3 = jSONObject3.getString("userId");
                                if (TextUtils.isEmpty(strSubstring)) {
                                    strSubstring = "an" + com.xiaomi.push.bq.a(6);
                                }
                                n nVar2 = new n(string3 + "@xiaomi.com/" + strSubstring, string2, string, str5, str6, str7, com.xiaomi.push.af.a());
                                a(context, nVar2);
                                com.xiaomi.push.j.a(context, jSONObject3.optString("vdevid"));
                                a = nVar2;
                                a(context, 0);
                                com.xiaomi.channel.commonutils.logger.b.m538a("device registration is successful. " + string3);
                                return nVar2;
                            }
                            z = z;
                            r.a(context, jSONObject2.getInt("code"), jSONObject2.optString("description"));
                            com.xiaomi.channel.commonutils.logger.b.m538a("device registration resp: " + strA4);
                        } catch (JSONException e4) {
                            e = e4;
                            str4 = "failed to parse respone json data. " + e;
                            com.xiaomi.channel.commonutils.logger.b.d(str4);
                        } catch (Throwable th) {
                            th = th;
                            str4 = "unknow throwable. " + th;
                            com.xiaomi.channel.commonutils.logger.b.d(str4);
                        }
                    } catch (JSONException e5) {
                        e = e5;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    str4 = "failed to parse respone json data. " + e;
                    com.xiaomi.channel.commonutils.logger.b.d(str4);
                }
            }
            if (z && com.xiaomi.push.bk.c(context)) {
                a(context, a(context) + 1);
            }
            com.xiaomi.channel.commonutils.logger.b.m538a("fail to register push account. meet error.");
            return null;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    private static String a(Context context, boolean z) {
        if (com.xiaomi.push.ai.f83a && com.xiaomi.push.m.b(context)) {
            String strA = com.xiaomi.push.v.a("log.tag.debug.xmsf.dr", "");
            if (!TextUtils.isEmpty(strA)) {
                com.xiaomi.channel.commonutils.logger.b.m538a("[debug] device register url：" + strA);
                return strA;
            }
        }
        String strA2 = com.xiaomi.push.service.a.a(context).a();
        String str = z ? "/pass/v2/register/encrypt" : "/pass/v2/register";
        if (com.xiaomi.push.af.b()) {
            return "http://" + fx.b + ":9085" + str;
        }
        if (com.xiaomi.push.r.China.name().equals(strA2)) {
            return "https://cn.register.xmpush.xiaomi.com".concat(str);
        }
        if (com.xiaomi.push.r.Global.name().equals(strA2)) {
            return "https://register.xmpush.global.xiaomi.com".concat(str);
        }
        if (com.xiaomi.push.r.Europe.name().equals(strA2)) {
            return "https://fr.register.xmpush.global.xiaomi.com".concat(str);
        }
        if (com.xiaomi.push.r.Russia.name().equals(strA2)) {
            return "https://ru.register.xmpush.global.xiaomi.com".concat(str);
        }
        if (com.xiaomi.push.r.India.name().equals(strA2)) {
            return "https://idmb.register.xmpush.global.xiaomi.com".concat(str);
        }
        StringBuilder sb = new StringBuilder("https://");
        sb.append(com.xiaomi.push.af.m610a() ? "sandbox.xmpush.xiaomi.com" : "register.xmpush.xiaomi.com");
        sb.append(str);
        return sb.toString();
    }

    public static void a() {
        a aVar = f984a;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m1232a(Context context) {
        context.getSharedPreferences("mipush_account", 0).edit().clear().commit();
        a = null;
        a();
    }

    private static void a(Context context, int i) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_account", 0).edit();
        editorEdit.putInt("enc_req_fail_count", i);
        editorEdit.commit();
    }

    public static void a(Context context, n nVar) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_account", 0).edit();
        editorEdit.putString("uuid", nVar.f983a);
        editorEdit.putString("security", nVar.c);
        editorEdit.putString("token", nVar.b);
        editorEdit.putString("app_id", nVar.d);
        editorEdit.putString(Constants.PACKAGE_NAME, nVar.f);
        editorEdit.putString("app_token", nVar.e);
        editorEdit.putString("device_id", com.xiaomi.push.j.k(context));
        editorEdit.putInt("env_type", nVar.a);
        editorEdit.commit();
        a();
    }

    public static void a(a aVar) {
        f984a = aVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m1233a(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }
}
