package com.xm.sdk.struct.c;

import com.lzy.okgo.cookie.SerializableCookie;
import com.lzy.okgo.model.Progress;
import com.xm.adorcam.common.Constants;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static String a;
    private static String b;

    public static byte[] A(int i) {
        return b(i);
    }

    public static byte[] A(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("mode", i);
            jSONObjectA.put("channel", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] B(int i) {
        return b(i);
    }

    public static byte[] B(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("mode", i);
            jSONObjectA.put("channel", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] C(int i) {
        return b(i);
    }

    public static byte[] C(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("res", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] D(int i) {
        return b(i);
    }

    public static byte[] E(int i) {
        return b(i);
    }

    public static byte[] F(int i) {
        return b(i);
    }

    public static byte[] G(int i) {
        return b(i);
    }

    public static byte[] H(int i) {
        return b(i);
    }

    public static byte[] I(int i) {
        return b(i);
    }

    public static byte[] J(int i) {
        return b(i);
    }

    public static byte[] K(int i) {
        return b(i);
    }

    public static byte[] L(int i) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] M(int i) {
        return b(i);
    }

    public static byte[] N(int i) {
        return b(i);
    }

    public static byte[] O(int i) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] P(int i) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] Q(int i) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] R(int i) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put(Constants.Intent.LANGUAGE_JSON_KEY, i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] S(int i) {
        try {
            JSONObject jSONObjectA = a();
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            jSONObject.put("ChannelOpen", i);
            jSONObject.put("StreamLvl", 0);
            jSONObject.put("IsAllTheTime", 0);
            jSONArray2.put(a("Sun", 1, "000000", "235959"));
            jSONArray2.put(a("Mon", 1, "000000", "235959"));
            jSONArray2.put(a("Tue", 1, "000000", "235959"));
            jSONArray2.put(a("Wed", 1, "000000", "235959"));
            jSONArray2.put(a("Thu", 1, "000000", "235959"));
            jSONArray2.put(a("Fri", 1, "000000", "235959"));
            jSONArray2.put(a("Sat", 1, "000000", "235959"));
            jSONObject.put("ArmTime", jSONArray2);
            jSONArray.put(jSONObject);
            jSONObjectA.put("VideoRecordList", jSONArray);
            jSONObjectA.put("VideoRecClose", 0);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] T(int i) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("status", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("camera_sn", b);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public static JSONObject a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("camera_sn", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private static JSONObject a(String str, int i, String str2, String str3) {
        JSONObject jSONObjectA = a();
        try {
            jSONObjectA.put("weekday", str);
            jSONObjectA.put("IsEnable", i);
            jSONObjectA.put("StartTime", str2);
            jSONObjectA.put("EndTime", str3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObjectA;
    }

    public static byte[] a(int i) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put(Constants.JsonKey.JSON_CTRL_KEY, i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(int i, int i2, int i3) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("token", i);
            jSONObjectA.put("ctrlcmd", i2);
            jSONObjectA.put("channel", i3);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(int i, int i2, int i3, int i4) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put(Constants.JsonKey.JSON_CTRL_KEY, i2);
            jSONObjectA.put("alarmno", i3);
            jSONObjectA.put("play_time", i4);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(int i, int i2, int i3, int i4, int i5) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("contrval", i2);
            jSONObjectA.put("hueval", i3);
            jSONObjectA.put("lumaval", i4);
            jSONObjectA.put("satuval", i5);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(int i, int i2, int i3, int i4, int i5, int i6) {
        JSONObject jSONObjectA = a();
        try {
            jSONObjectA.put("channel", i);
            jSONObjectA.put("area", i2);
            jSONObjectA.put("horizontal", i3);
            jSONObjectA.put("vertical", i4);
            jSONObjectA.put("zoom", i5);
            jSONObjectA.put("step", i6);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObjectA.toString().getBytes();
    }

    public static byte[] a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("width", i2);
            jSONObjectA.put("hight", i3);
            jSONObjectA.put("startx", i4);
            jSONObjectA.put("starty", i5);
            jSONObjectA.put("endx", i6);
            jSONObjectA.put("endy", i7);
            jSONObjectA.put("sensitivity", i8);
            jSONObjectA.put("enable", i9);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(int i, int i2, int i3, long j, int i4, int i5) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("photonum", i2);
            jSONObjectA.put("quality", i3);
            jSONObjectA.put("intervalTime", j);
            jSONObjectA.put("width", i4);
            jSONObjectA.put("height", i5);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(int i, int i2, JSONArray jSONArray) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("type", i2);
            jSONObjectA.put("arminglist", jSONArray);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(int i, String str, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put(Progress.DATE, str);
            jSONObjectA.put("type", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(int i, String str, int i2, int i3, JSONArray jSONArray) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("camera_sn", str);
            jSONObjectA.put("sensitivity", i3);
            jSONObjectA.put("enable", i2);
            jSONObjectA.put("axis_size", jSONArray.length());
            jSONObjectA.put("axis", jSONArray);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(int i, String str, String str2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("dirname", str);
            jSONObjectA.put("filename", str2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(int i, String str, String str2, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("dirname", str);
            jSONObjectA.put("filename", str2);
            jSONObjectA.put("type", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(int i, boolean z) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("scan", z);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(long j, int i, int i2, int i3) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("sec", j);
            jSONObjectA.put("usec", i);
            jSONObjectA.put("zone", i2);
            jSONObjectA.put("istwelve", i3);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(long j, int i, String str, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("sec", j);
            jSONObjectA.put("countries", str);
            jSONObjectA.put("zone", i);
            jSONObjectA.put("time_format", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(String str, int i) {
        try {
            JSONObject jSONObjectA = a(str);
            jSONObjectA.put(Constants.JsonKey.JSON_CTRL_KEY, i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(String str, int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("url", str);
            jSONObjectA.put("type", i);
            jSONObjectA.put("channel", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return b();
        }
    }

    public static byte[] a(String str, String str2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("dirname", str);
            jSONObjectA.put("filename", str2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(String str, String str2, int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put(Constants.JsonKey.JSON_SSID_KEY, str);
            jSONObjectA.put("passwd", str2);
            jSONObjectA.put("authType", i);
            jSONObjectA.put("channel", i2);
            jSONObjectA.put("auto_connect", 1);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(String str, String str2, String str3, String str4) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("username", str);
            jSONObjectA.put("random", str2);
            jSONObjectA.put("auth", str3);
            jSONObjectA.put("newpass", str4);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] a(String str, List<String> list) {
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObjectA = a();
            jSONObjectA.put("dirname", str);
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObjectA.put("files", jSONArray);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void b(String str) {
        b = str;
    }

    public static byte[] b() {
        return a().toString().getBytes();
    }

    public static byte[] b(int i) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] b(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i2);
            jSONObjectA.put("ctrlcmd", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] b(int i, int i2, int i3) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("token", i2);
            jSONObjectA.put("offsettime", i3);
            jSONObjectA.put("channel", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] b(int i, int i2, int i3, int i4) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("irmode", i2);
            jSONObjectA.put("starttime", i3);
            jSONObjectA.put("endtime", i4);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void c(String str) {
        a = str;
    }

    public static byte[] c() {
        return b();
    }

    public static byte[] c(int i) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put(Constants.JsonKey.JSON_CTRL_KEY, i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] c(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("enable", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] c(int i, int i2, int i3) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put(Constants.JsonKey.JSON_CTRL_KEY, i2);
            jSONObjectA.put("alarmno", i3);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] c(int i, int i2, int i3, int i4) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("mode", i2);
            jSONObjectA.put("starttime", i3);
            jSONObjectA.put("endtime", i4);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] d() {
        return b();
    }

    public static byte[] d(int i) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] d(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("ctrlcmd", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] d(int i, int i2, int i3) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("mode", i2);
            jSONObjectA.put("time", i3);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] d(int i, int i2, int i3, int i4) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("recmode", i2);
            jSONObjectA.put("starttime", i3);
            jSONObjectA.put("endtime", i4);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] d(String str) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put(SerializableCookie.DOMAIN, str);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] e(int i) {
        return b(i);
    }

    public static byte[] e(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i2);
            jSONObjectA.put("type", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] e(int i, int i2, int i3) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("type", i2);
            jSONObjectA.put(Constants.JsonKey.JSON_CTRL_KEY, i3);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] f(int i) {
        return b(i);
    }

    public static byte[] f(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put(Constants.JsonKey.JSON_CTRL_KEY, i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] f(int i, int i2, int i3) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("sensitivity", i3);
            jSONObjectA.put("status", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] g(int i) {
        return b(i);
    }

    public static byte[] g(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("type", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] g(int i, int i2, int i3) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("alltimerecord", i);
            jSONObjectA.put("alarmrecord", i2);
            jSONObjectA.put("manualrecord", i3);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] h(int i) {
        return b(i);
    }

    public static byte[] h(int i, int i2) {
        JSONObject jSONObjectA = a();
        try {
            jSONObjectA.put("channel", i);
            jSONObjectA.put("area", i2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObjectA.toString().getBytes();
    }

    public static byte[] i(int i) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("screenBrightness", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] i(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("alarmtime", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] j(int i) {
        return b(i);
    }

    public static byte[] j(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            String str = a;
            jSONObjectA.put((str == null || !str.startsWith("YANTECH-")) ? "volume" : "vol", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] k(int i) {
        return b(i);
    }

    public static byte[] k(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("bitrate", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] l(int i) {
        return b(i);
    }

    public static byte[] l(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("toneid", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] m(int i) {
        return b(i);
    }

    public static byte[] m(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("circflag", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] n(int i) {
        return b(i);
    }

    public static byte[] n(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("toneid", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] o(int i) {
        return b(i);
    }

    public static byte[] o(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("volume", i2);
            jSONObjectA.put("channel", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] p(int i) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] p(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("osd_logo", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] q(int i) {
        return b(i);
    }

    public static byte[] q(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("irmode", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] r(int i) {
        return b(i);
    }

    public static byte[] r(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put(Constants.JsonKey.JSON_CTRL_KEY, i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] s(int i) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] s(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("mirror_mode", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] t(int i) {
        return b(i);
    }

    public static byte[] t(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put(Constants.JsonKey.JSON_CTRL_KEY, i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] u(int i) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] u(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("sensitivity", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] v(int i) {
        return b(i);
    }

    public static byte[] v(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("recaiflag", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] w(int i) {
        return b(i);
    }

    public static byte[] w(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("recordtime", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] x(int i) {
        return b(i);
    }

    public static byte[] x(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("recmode", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] y(int i) {
        return b(i);
    }

    public static byte[] y(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("res", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] z(int i) {
        return b(i);
    }

    public static byte[] z(int i, int i2) {
        try {
            JSONObject jSONObjectA = a();
            jSONObjectA.put("channel", i);
            jSONObjectA.put("sadthr", i2);
            return jSONObjectA.toString().getBytes();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
