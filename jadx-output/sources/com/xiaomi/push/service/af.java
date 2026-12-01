package com.xiaomi.push.service;

import android.app.ActivityManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.messaging.Constants;
import com.xiaomi.push.ew;
import com.xiaomi.push.ex;
import com.xiaomi.push.ey;
import com.xiaomi.push.ez;
import com.xiaomi.push.hq;
import com.xiaomi.push.id;
import com.xiaomi.push.im;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class af {
    public static long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static volatile am f875a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final LinkedList<Pair<Integer, im>> f876a = new LinkedList<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ExecutorService f877a = Executors.newCachedThreadPool();

    private static class a implements Callable<Bitmap> {
        private Context a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f878a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f879a;

        public a(String str, Context context, boolean z) {
            this.a = context;
            this.f878a = str;
            this.f879a = z;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap call() throws Throwable {
            Bitmap bitmapA = null;
            if (TextUtils.isEmpty(this.f878a)) {
                com.xiaomi.channel.commonutils.logger.b.m538a("Failed get online picture/icon resource cause picUrl is empty");
                return null;
            }
            if (this.f878a.startsWith("http")) {
                aq.b bVarA = aq.a(this.a, this.f878a, this.f879a);
                if (bVarA != null) {
                    return bVarA.f896a;
                }
            } else {
                bitmapA = aq.a(this.a, this.f878a);
                if (bitmapA != null) {
                    return bitmapA;
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m538a("Failed get online picture/icon resource");
            return bitmapA;
        }
    }

    public static class b {
        long a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        Notification f880a;
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f881a;
        public long a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public boolean f882a = false;
    }

    static int a(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).getInt(str, Integer.MAX_VALUE);
    }

    private static int a(Context context, String str, String str2) {
        if (str.equals(context.getPackageName())) {
            return context.getResources().getIdentifier(str2, "drawable", str);
        }
        return 0;
    }

    private static int a(Context context, String str, Map<String, String> map, int i) {
        ComponentName componentNameA;
        Intent intentB = b(context, str, map, i);
        if (intentB == null || (componentNameA = h.a(context, intentB)) == null) {
            return 0;
        }
        return componentNameA.hashCode();
    }

    private static int a(Map<String, String> map) {
        String str = map == null ? null : map.get("timeout");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    private static Notification a(Notification notification) {
        Object objA = com.xiaomi.push.bl.a(notification, "extraNotification");
        if (objA != null) {
            com.xiaomi.push.bl.a(objA, "setCustomizedIcon", true);
        }
        return notification;
    }

    private static PendingIntent a(Context context, im imVar, String str, byte[] bArr, int i) {
        return a(context, imVar, str, bArr, i, 0, a(context, imVar, str));
    }

    private static PendingIntent a(Context context, im imVar, String str, byte[] bArr, int i, int i2, boolean z) {
        int i3;
        Intent intent;
        if (c(imVar)) {
            i3 = 1000;
        } else {
            i3 = m1161a(imVar) ? 3000 : -1;
        }
        id idVarM1020a = imVar.m1020a();
        String strM986a = idVarM1020a != null ? idVarM1020a.m986a() : "";
        boolean zM1161a = m1161a(imVar);
        if (idVarM1020a != null && !TextUtils.isEmpty(idVarM1020a.f547e)) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(idVarM1020a.f547e));
            intent2.addFlags(268435456);
            intent2.putExtra("messageId", strM986a);
            intent2.putExtra("eventMessageType", i3);
            return PendingIntent.getActivity(context, 0, intent2, 134217728);
        }
        if (zM1161a) {
            intent = new Intent();
            intent.setComponent(new ComponentName("com.xiaomi.xmsf", "com.xiaomi.mipush.sdk.PushMessageHandler"));
            intent.putExtra("mipush_payload", bArr);
            intent.putExtra("mipush_notified", true);
            intent.addCategory(String.valueOf(i));
            intent.addCategory(String.valueOf(strM986a));
        } else {
            intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
            intent.setComponent(new ComponentName(str, "com.xiaomi.mipush.sdk.PushMessageHandler"));
            intent.putExtra("mipush_payload", bArr);
            intent.putExtra("mipush_notified", true);
            intent.addCategory(String.valueOf(i));
            intent.addCategory(String.valueOf(strM986a));
        }
        intent.putExtra("notification_click_button", i2);
        intent.putExtra("messageId", strM986a);
        intent.putExtra("eventMessageType", i3);
        if (zM1161a || !z) {
            a(context, intent, imVar, idVarM1020a, strM986a, i2);
            return PendingIntent.getService(context, 0, intent, 134217728);
        }
        Intent intent3 = new Intent();
        intent3.setComponent(a(str));
        intent3.addFlags(276824064);
        intent3.putExtra("mipush_serviceIntent", intent);
        intent3.addCategory(String.valueOf(i));
        intent3.addCategory(String.valueOf(strM986a));
        intent3.addCategory(String.valueOf(i2));
        a(context, intent3, imVar, idVarM1020a, strM986a, i2);
        a(intent3);
        return PendingIntent.getActivity(context, 0, intent3, 134217728);
    }

    private static PendingIntent a(Context context, String str, im imVar, byte[] bArr, int i, int i2) {
        Map<String, String> mapM987a = imVar.m1020a().m987a();
        if (mapM987a == null) {
            return null;
        }
        boolean zA = a(context, imVar, str);
        if (zA) {
            return a(context, imVar, str, bArr, i, i2, zA);
        }
        Intent intentM1156a = m1156a(context, str, mapM987a, i2);
        if (intentM1156a != null) {
            return PendingIntent.getActivity(context, 0, intentM1156a, 134217728);
        }
        return null;
    }

    public static ComponentName a(String str) {
        return new ComponentName(str, "com.xiaomi.mipush.sdk.NotificationClickedActivity");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static Intent m1156a(Context context, String str, Map<String, String> map, int i) {
        if (m1166b(map)) {
            return a(context, str, map, String.format("cust_btn_%s_ne", Integer.valueOf(i)), String.format("cust_btn_%s_iu", Integer.valueOf(i)), String.format("cust_btn_%s_ic", Integer.valueOf(i)), String.format("cust_btn_%s_wu", Integer.valueOf(i)));
        }
        if (i == 1) {
            return a(context, str, map, "notification_style_button_left_notify_effect", "notification_style_button_left_intent_uri", "notification_style_button_left_intent_class", "notification_style_button_left_web_uri");
        }
        if (i == 2) {
            return a(context, str, map, "notification_style_button_mid_notify_effect", "notification_style_button_mid_intent_uri", "notification_style_button_mid_intent_class", "notification_style_button_mid_web_uri");
        }
        if (i == 3) {
            return a(context, str, map, "notification_style_button_right_notify_effect", "notification_style_button_right_intent_uri", "notification_style_button_right_intent_class", "notification_style_button_right_web_uri");
        }
        if (i != 4) {
            return null;
        }
        return a(context, str, map, "notification_colorful_button_notify_effect", "notification_colorful_button_intent_uri", "notification_colorful_button_intent_class", "notification_colorful_button_web_uri");
    }

    private static Intent a(Context context, String str, Map<String, String> map, String str2, String str3, String str4, String str5) {
        Intent launchIntentForPackage;
        Intent intent;
        StringBuilder sb;
        String message;
        String str6 = map.get(str2);
        if (TextUtils.isEmpty(str6)) {
            return null;
        }
        if (bd.a.equals(str6)) {
            try {
                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e.getMessage());
                launchIntentForPackage = null;
            }
        } else if (bd.b.equals(str6)) {
            if (map.containsKey(str3)) {
                String str7 = map.get(str3);
                if (str7 != null) {
                    try {
                        intent = Intent.parseUri(str7, 1);
                        try {
                            intent.setPackage(str);
                        } catch (URISyntaxException e2) {
                            e = e2;
                            sb = new StringBuilder("Cause: ");
                            message = e.getMessage();
                            sb.append(message);
                            com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                        }
                    } catch (URISyntaxException e3) {
                        e = e3;
                        intent = null;
                    }
                    launchIntentForPackage = intent;
                }
            } else if (map.containsKey(str4)) {
                String str8 = map.get(str4);
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(str, str8));
                launchIntentForPackage = intent2;
            }
            launchIntentForPackage = null;
        } else {
            if (bd.c.equals(str6)) {
                String str9 = map.get(str5);
                if (!TextUtils.isEmpty(str9)) {
                    String strTrim = str9.trim();
                    if (!strTrim.startsWith("http://") && !strTrim.startsWith("https://")) {
                        strTrim = "http://" + strTrim;
                    }
                    try {
                        String protocol = new URL(strTrim).getProtocol();
                        if ("http".equals(protocol) || "https".equals(protocol)) {
                            intent = new Intent("android.intent.action.VIEW");
                            try {
                                intent.setData(Uri.parse(strTrim));
                                as.a(context, intent);
                            } catch (MalformedURLException e4) {
                                e = e4;
                                sb = new StringBuilder("Cause: ");
                                message = e.getMessage();
                                sb.append(message);
                                com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                            }
                            launchIntentForPackage = intent;
                        }
                    } catch (MalformedURLException e5) {
                        e = e5;
                        intent = null;
                    }
                }
            }
            launchIntentForPackage = null;
        }
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(268435456);
            try {
                if (context.getPackageManager().resolveActivity(launchIntentForPackage, 65536) != null) {
                    return launchIntentForPackage;
                }
            } catch (Exception e6) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e6.getMessage());
            }
        }
        return null;
    }

    private static Bitmap a(Context context, int i) {
        return a(context.getResources().getDrawable(i));
    }

    private static Bitmap a(Context context, String str, boolean z) {
        Bitmap bitmap;
        Future futureSubmit = f877a.submit(new a(str, context, z));
        try {
            try {
                bitmap = (Bitmap) futureSubmit.get(180L, TimeUnit.SECONDS);
                if (bitmap == null) {
                    futureSubmit.cancel(true);
                }
            } catch (Throwable th) {
                futureSubmit.cancel(true);
                throw th;
            }
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            futureSubmit.cancel(true);
            bitmap = null;
        }
        return bitmap;
    }

    public static Bitmap a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 1;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight > 0 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private static RemoteViews a(Context context, im imVar, byte[] bArr) {
        id idVarM1020a = imVar.m1020a();
        String strA = a(imVar);
        if (idVarM1020a != null && idVarM1020a.m987a() != null) {
            Map<String, String> mapM987a = idVarM1020a.m987a();
            String str = mapM987a.get("layout_name");
            String str2 = mapM987a.get("layout_value");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                try {
                    Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(strA);
                    int identifier = resourcesForApplication.getIdentifier(str, "layout", strA);
                    if (identifier == 0) {
                        return null;
                    }
                    RemoteViews remoteViews = new RemoteViews(strA, identifier);
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        if (jSONObject.has("text")) {
                            JSONObject jSONObject2 = jSONObject.getJSONObject("text");
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String string = jSONObject2.getString(next);
                                int identifier2 = resourcesForApplication.getIdentifier(next, "id", strA);
                                if (identifier2 > 0) {
                                    remoteViews.setTextViewText(identifier2, string);
                                }
                            }
                        }
                        if (jSONObject.has("image")) {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("image");
                            Iterator<String> itKeys2 = jSONObject3.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                String string2 = jSONObject3.getString(next2);
                                int identifier3 = resourcesForApplication.getIdentifier(next2, "id", strA);
                                int identifier4 = resourcesForApplication.getIdentifier(string2, "drawable", strA);
                                if (identifier3 > 0) {
                                    remoteViews.setImageViewResource(identifier3, identifier4);
                                }
                            }
                        }
                        if (jSONObject.has("time")) {
                            JSONObject jSONObject4 = jSONObject.getJSONObject("time");
                            Iterator<String> itKeys3 = jSONObject4.keys();
                            while (itKeys3.hasNext()) {
                                String next3 = itKeys3.next();
                                String string3 = jSONObject4.getString(next3);
                                if (string3.length() == 0) {
                                    string3 = "yy-MM-dd hh:mm";
                                }
                                int identifier5 = resourcesForApplication.getIdentifier(next3, "id", strA);
                                if (identifier5 > 0) {
                                    remoteViews.setTextViewText(identifier5, new SimpleDateFormat(string3).format(new Date(System.currentTimeMillis())));
                                }
                            }
                        }
                        return remoteViews;
                    } catch (JSONException e) {
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                        return null;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                }
            }
        }
        return null;
    }

    private static com.xiaomi.push.am.a a(Context context, String str, int i, String str2, Notification notification) {
        return new ah(i, str2, context, str, notification);
    }

    private static ey a(Context context, im imVar, byte[] bArr, String str, int i) {
        PendingIntent pendingIntentA;
        String strA = a(imVar);
        Map<String, String> mapM987a = imVar.m1020a().m987a();
        String str2 = mapM987a.get("notification_style_type");
        ey eyVarA = (!com.xiaomi.push.m.m1117a(context) || f875a == null) ? null : f875a.a(context, i, strA, mapM987a);
        if (eyVarA != null) {
            eyVarA.a(mapM987a);
            return eyVarA;
        }
        if (ExifInterface.GPS_MEASUREMENT_2D.equals(str2)) {
            ey eyVar = new ey(context);
            Bitmap bitmapA = TextUtils.isEmpty(mapM987a.get("notification_bigPic_uri")) ? null : a(context, mapM987a.get("notification_bigPic_uri"), false);
            if (bitmapA == null) {
                com.xiaomi.channel.commonutils.logger.b.m538a("can not get big picture.");
                return eyVar;
            }
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle(eyVar);
            bigPictureStyle.bigPicture(bitmapA);
            bigPictureStyle.setSummaryText(str);
            bigPictureStyle.bigLargeIcon((Bitmap) null);
            eyVar.setStyle(bigPictureStyle);
            return eyVar;
        }
        if ("1".equals(str2)) {
            ey eyVar2 = new ey(context);
            eyVar2.setStyle(new Notification.BigTextStyle().bigText(str));
            return eyVar2;
        }
        if ("4".equals(str2) && com.xiaomi.push.m.m1116a()) {
            ex exVar = new ex(context, strA);
            if (!TextUtils.isEmpty(mapM987a.get("notification_banner_image_uri"))) {
                exVar.setLargeIcon(a(context, mapM987a.get("notification_banner_image_uri"), false));
            }
            if (!TextUtils.isEmpty(mapM987a.get("notification_banner_icon_uri"))) {
                exVar.b(a(context, mapM987a.get("notification_banner_icon_uri"), false));
            }
            exVar.a(mapM987a);
            return exVar;
        }
        if (!ExifInterface.GPS_MEASUREMENT_3D.equals(str2) || !com.xiaomi.push.m.m1116a()) {
            return new ey(context);
        }
        ez ezVar = new ez(context, i, strA);
        if (!TextUtils.isEmpty(mapM987a.get("notification_colorful_button_text")) && (pendingIntentA = a(context, strA, imVar, bArr, i, 4)) != null) {
            ezVar.a(mapM987a.get("notification_colorful_button_text"), pendingIntentA).mo826a(mapM987a.get("notification_colorful_button_bg_color"));
        }
        if (!TextUtils.isEmpty(mapM987a.get("notification_colorful_bg_color"))) {
            ezVar.b(mapM987a.get("notification_colorful_bg_color"));
        } else if (!TextUtils.isEmpty(mapM987a.get("notification_colorful_bg_image_uri"))) {
            ezVar.setLargeIcon(a(context, mapM987a.get("notification_colorful_bg_image_uri"), false));
        }
        ezVar.a(mapM987a);
        return ezVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0276  */
    /* JADX WARN: Code duplicated, block: B:102:0x0280  */
    /* JADX WARN: Code duplicated, block: B:112:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:113:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:169:0x0400  */
    /* JADX WARN: Code duplicated, block: B:171:0x0406  */
    /* JADX WARN: Code duplicated, block: B:175:0x041f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x0421  */
    /* JADX WARN: Code duplicated, block: B:177:0x042c  */
    /* JADX WARN: Code duplicated, block: B:190:0x0474  */
    /* JADX WARN: Code duplicated, block: B:192:0x0478  */
    /* JADX WARN: Code duplicated, block: B:195:0x048d  */
    /* JADX WARN: Code duplicated, block: B:198:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v13 */
    private static b a(Context context, im imVar, byte[] bArr, RemoteViews remoteViews, PendingIntent pendingIntent, int i) throws Throwable {
        ey eyVar;
        int iA;
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        long jCurrentTimeMillis;
        boolean z5;
        b bVar;
        int iA2;
        Notification notification;
        int iA3;
        int iA4;
        String strA;
        String strA2;
        Bitmap bitmapA;
        int i2;
        Bitmap bitmapA2;
        StringBuilder sb;
        String strA3;
        b bVar2 = new b();
        id idVarM1020a = imVar.m1020a();
        String strA4 = a(imVar);
        Map<String, String> mapM987a = idVarM1020a.m987a();
        String[] strArrA = a(context, idVarM1020a);
        if (remoteViews != null) {
            eyVar = new ey(context);
            eyVar.setCustomContentView(remoteViews);
        } else {
            eyVar = (mapM987a == null || !mapM987a.containsKey("notification_style_type")) ? new ey(context) : a(context, imVar, bArr, strArrA[1], i);
        }
        ey eyVar2 = eyVar;
        a(eyVar2, context, imVar.b(), imVar, bArr, i);
        eyVar2.setContentTitle(strArrA[0]);
        eyVar2.setContentText(strArrA[1]);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        eyVar2.setWhen(jCurrentTimeMillis2);
        String strA5 = a(mapM987a, "notification_show_when");
        if (!TextUtils.isEmpty(strA5)) {
            eyVar2.setShowWhen(Boolean.parseBoolean(strA5));
        } else if (Build.VERSION.SDK_INT >= 24) {
            eyVar2.setShowWhen(true);
        }
        eyVar2.setContentIntent(pendingIntent);
        int iA5 = a(context, strA4, "mipush_notification");
        int iA6 = a(context, strA4, "mipush_small_notification");
        if (iA5 > 0 && iA6 > 0) {
            eyVar2.setLargeIcon(a(context, iA5));
            eyVar2.setSmallIcon(iA6);
        } else if (!com.xiaomi.push.m.m1117a(context)) {
            String strA6 = a(mapM987a, "fcm_icon_uri");
            String strA7 = a(mapM987a, "fcm_icon_color");
            if (!TextUtils.isEmpty(strA6) && !TextUtils.isEmpty(strA7) && (iA = a(context, strA4, strA6)) > 0) {
                eyVar2.setSmallIcon(iA);
                eyVar2.mo826a(strA7);
            } else if (Build.VERSION.SDK_INT >= 23) {
                eyVar2.setSmallIcon(Icon.createWithResource(strA4, as.a(context, strA4)));
            } else {
                eyVar2.setSmallIcon(b(context, strA4));
            }
        } else if (Build.VERSION.SDK_INT >= 23) {
            eyVar2.setSmallIcon(Icon.createWithResource(strA4, as.a(context, strA4)));
        } else {
            eyVar2.setSmallIcon(b(context, strA4));
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (mapM987a == null) {
                bitmapA2 = null;
                i2 = 1;
            } else {
                i2 = 1;
                bitmapA2 = a(context, mapM987a.get("notification_small_icon_uri"), true);
            }
            if (bitmapA2 != null) {
                Object[] objArr = new Object[i2];
                objArr[0] = bitmapA2;
                Object objA = com.xiaomi.push.bl.a("android.graphics.drawable.Icon", "createWithBitmap", objArr);
                if (objA != null) {
                    Object[] objArr2 = new Object[i2];
                    objArr2[0] = objA;
                    com.xiaomi.push.bl.a((Object) eyVar2, "setSmallIcon", objArr2);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("miui.isGrayscaleIcon", i2);
                    eyVar2.addExtras(bundle);
                } else {
                    sb = new StringBuilder("failed te get small icon with url:");
                    strA3 = mapM987a.get("notification_small_icon_uri");
                }
                eyVar2.mo826a(a(mapM987a, "notification_small_icon_color"));
            } else {
                sb = new StringBuilder("failed to get small icon url:");
                strA3 = a(mapM987a, "notification_small_icon_uri");
            }
            sb.append(strA3);
            com.xiaomi.channel.commonutils.logger.b.m538a(sb.toString());
            eyVar2.mo826a(a(mapM987a, "notification_small_icon_color"));
        }
        String strA8 = a(mapM987a, "__dynamic_icon_uri");
        boolean z6 = Boolean.parseBoolean(a(mapM987a, "__adiom")) || !com.xiaomi.push.m.m1116a();
        if (TextUtils.isEmpty(strA8) || !z6) {
            z = false;
        } else {
            if (strA8.startsWith("http")) {
                aq.b bVarA = aq.a(context, strA8, true);
                if (bVarA != null) {
                    bitmapA = bVarA.f896a;
                    bVar2.a = bVarA.a;
                } else {
                    bitmapA = null;
                }
            } else {
                bitmapA = aq.a(context, strA8);
            }
            if (bitmapA != null) {
                eyVar2.setLargeIcon(bitmapA);
                z = true;
            } else {
                z = false;
            }
        }
        Bitmap bitmapA3 = mapM987a == null ? null : a(context, mapM987a.get("notification_large_icon_uri"), true);
        if (bitmapA3 != null) {
            eyVar2.setLargeIcon(bitmapA3);
        }
        String str2 = "com.xiaomi.xmsf";
        if (mapM987a != null && Build.VERSION.SDK_INT >= 24) {
            String strA9 = mapM987a.get("notification_group");
            boolean z7 = Boolean.parseBoolean(mapM987a.get("notification_is_summary"));
            boolean z8 = Boolean.parseBoolean(mapM987a.get("notification_group_disable_default"));
            if (TextUtils.isEmpty(strA9) && (com.xiaomi.push.m.m1116a() || !z8)) {
                strA9 = a(imVar);
            }
            String str3 = strA9;
            com.xiaomi.push.bl.a((Object) eyVar2, "setGroupSummary", Boolean.valueOf(z7));
            String str4 = mapM987a.get("notification_style_type");
            if ("com.xiaomi.xmsf".equals(context.getPackageName()) && ("4".equals(str4) || ExifInterface.GPS_MEASUREMENT_3D.equals(str4))) {
                str = a(imVar) + "_custom_" + jCurrentTimeMillis2;
                z3 = true;
                z4 = true;
                z2 = z7;
            } else {
                z2 = z7;
                str = str3;
            }
            eyVar2.setAutoCancel(z4);
            jCurrentTimeMillis = System.currentTimeMillis();
            if (mapM987a != null && mapM987a.containsKey("ticker")) {
                eyVar2.setTicker(mapM987a.get("ticker"));
            }
            if (jCurrentTimeMillis - a > 10000) {
                a = jCurrentTimeMillis;
                iA2 = idVarM1020a.f534a;
                if (m1164b(context, strA4)) {
                    iA2 = a(context, strA4);
                }
                eyVar2.setDefaults(iA2);
                if (mapM987a != null || (iA2 & 1) == 0) {
                    z5 = z;
                    bVar = bVar2;
                } else {
                    String str5 = mapM987a.get("sound_uri");
                    if (TextUtils.isEmpty(str5)) {
                        z5 = z;
                        bVar = bVar2;
                    } else {
                        bVar = bVar2;
                        z5 = z;
                        if (str5.startsWith("android.resource://" + strA4)) {
                            eyVar2.setDefaults(iA2 ^ 1);
                            eyVar2.setSound(Uri.parse(str5));
                        }
                    }
                }
            } else {
                z5 = z;
                bVar = bVar2;
                iA2 = -100;
            }
            if (mapM987a != null || Build.VERSION.SDK_INT < 26) {
                str2 = "com.xiaomi.xmsf";
                str = str;
                if (mapM987a != null && Build.VERSION.SDK_INT < 26) {
                    com.xiaomi.push.bl.a((Object) eyVar2, "setPriority", Integer.valueOf(c(mapM987a)));
                }
            } else {
                ar arVarA = ar.a(context, strA4);
                int iA7 = a(mapM987a);
                if (iA7 > 0) {
                    com.xiaomi.push.bl.a((Object) eyVar2, "setTimeoutAfter", Long.valueOf(iA7 * 1000));
                }
                String str6 = mapM987a.get("channel_id");
                if (!TextUtils.isEmpty(str6) || context.getApplicationInfo().targetSdkVersion >= 26) {
                    String strA10 = a(context, strA4, mapM987a);
                    int iB = b(mapM987a);
                    int i3 = idVarM1020a.f534a;
                    String str7 = mapM987a.get("channel_description");
                    String str8 = mapM987a.get("sound_uri");
                    if (iB >= 4 && com.xiaomi.push.m.m1117a(context) && m1167c(mapM987a)) {
                        int iE = e(mapM987a);
                        if (iE == 0) {
                            com.xiaomi.channel.commonutils.logger.b.d("meet prd of top notification is zero.");
                            strA2 = an.a(arVarA);
                        } else {
                            eyVar2.setPriority(2);
                            int iD = d(mapM987a);
                            Bundle bundle2 = new Bundle();
                            bundle2.putLong("mipush_org_when", jCurrentTimeMillis2);
                            bundle2.putBoolean("mipush_n_top_flag", true);
                            if (iD > 0 && iD <= iE) {
                                bundle2.putInt("mipush_n_top_fre", iD);
                            }
                            if (iE > 0 && iD <= iE) {
                                bundle2.putInt("mipush_n_top_prd", iE);
                            }
                            eyVar2.addExtras(bundle2);
                            strA2 = null;
                        }
                    } else {
                        strA2 = null;
                    }
                    if (strA2 == null) {
                        strA2 = an.a(arVarA, str6, strA10, str7, i3, iB, str8);
                    }
                    com.xiaomi.push.bl.a((Object) eyVar2, "setChannelId", strA2);
                    if (iA2 == -100 && as.a(mapM987a)) {
                        as.a(eyVar2, z2);
                    }
                    if ("pulldown".equals(as.a((Object) mapM987a)) && as.a(mapM987a) && Objects.equals(mapM987a.get("pull_down_pop_type"), "0")) {
                        as.a(eyVar2, z2);
                    }
                    if ("tts".equals(as.a((Object) mapM987a)) && as.a(mapM987a)) {
                        as.a(eyVar2, z2);
                    }
                }
                String str9 = mapM987a.get("background_color");
                if (!TextUtils.isEmpty(str9)) {
                    try {
                        int i4 = Integer.parseInt(str9);
                        eyVar2.setOngoing(true);
                        eyVar2.setColor(i4);
                        com.xiaomi.push.bl.a((Object) eyVar2, "setColorized", true);
                    } catch (Exception e) {
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                    }
                }
            }
            if (str != null) {
                if (z3) {
                    strA = str;
                } else {
                    strA = ao.a().a(context, eyVar2, str);
                }
                com.xiaomi.push.bl.a((Object) eyVar2, "setGroup", strA);
            }
            if (com.xiaomi.push.m.m1121c() && str2.equals(context.getPackageName())) {
                com.xiaomi.push.bl.a("miui.util.NotificationHelper", "setTargetPkg", context, eyVar2, a(imVar));
            }
            notification = eyVar2.getNotification();
            if (z5 && com.xiaomi.push.m.m1116a()) {
                a(notification);
            }
            if (mapM987a != null) {
                if (notification.extras == null) {
                    notification.extras = new Bundle();
                }
                if (!TextUtils.isEmpty(mapM987a.get("enable_keyguard"))) {
                    as.b(notification, Boolean.parseBoolean(mapM987a.get("enable_keyguard")));
                }
                if (!TextUtils.isEmpty(mapM987a.get("enable_float"))) {
                    as.a(notification, Boolean.parseBoolean(mapM987a.get("enable_float")));
                }
                if (!TextUtils.isEmpty(mapM987a.get("float_small_win")) && "0".equals(mapM987a.get("float_small_win")) && com.xiaomi.push.g.d(context, strA4)) {
                    as.a(notification, false);
                }
                iA3 = com.xiaomi.push.x.a(mapM987a.get("section_is_prr"), -1);
                iA4 = com.xiaomi.push.x.a(mapM987a.get("section_prr_cl"), -1);
                if (iA3 >= 0 && iA4 >= 0) {
                    as.a(notification, iA3, iA4);
                }
            }
            b bVar3 = bVar;
            bVar3.f880a = notification;
            return bVar3;
        }
        z2 = false;
        str = null;
        z3 = false;
        z4 = true;
        eyVar2.setAutoCancel(z4);
        jCurrentTimeMillis = System.currentTimeMillis();
        if (mapM987a != null) {
            eyVar2.setTicker(mapM987a.get("ticker"));
        }
        if (jCurrentTimeMillis - a > 10000) {
            a = jCurrentTimeMillis;
            iA2 = idVarM1020a.f534a;
            if (m1164b(context, strA4)) {
                iA2 = a(context, strA4);
            }
            eyVar2.setDefaults(iA2);
            if (mapM987a != null) {
                z5 = z;
                bVar = bVar2;
            } else {
                z5 = z;
                bVar = bVar2;
            }
        } else {
            z5 = z;
            bVar = bVar2;
            iA2 = -100;
        }
        if (mapM987a != null) {
            str2 = "com.xiaomi.xmsf";
            str = str;
            if (mapM987a != null) {
                com.xiaomi.push.bl.a((Object) eyVar2, "setPriority", Integer.valueOf(c(mapM987a)));
            }
        } else {
            str2 = "com.xiaomi.xmsf";
            str = str;
            if (mapM987a != null) {
                com.xiaomi.push.bl.a((Object) eyVar2, "setPriority", Integer.valueOf(c(mapM987a)));
            }
        }
        if (str != null) {
            if (z3) {
                strA = ao.a().a(context, eyVar2, str);
            } else {
                strA = str;
            }
            com.xiaomi.push.bl.a((Object) eyVar2, "setGroup", strA);
        }
        if (com.xiaomi.push.m.m1121c()) {
            com.xiaomi.push.bl.a("miui.util.NotificationHelper", "setTargetPkg", context, eyVar2, a(imVar));
        }
        notification = eyVar2.getNotification();
        if (z5) {
            a(notification);
        }
        if (mapM987a != null) {
            if (notification.extras == null) {
                notification.extras = new Bundle();
            }
            if (!TextUtils.isEmpty(mapM987a.get("enable_keyguard"))) {
                as.b(notification, Boolean.parseBoolean(mapM987a.get("enable_keyguard")));
            }
            if (!TextUtils.isEmpty(mapM987a.get("enable_float"))) {
                as.a(notification, Boolean.parseBoolean(mapM987a.get("enable_float")));
            }
            if (!TextUtils.isEmpty(mapM987a.get("float_small_win"))) {
                as.a(notification, false);
            }
            iA3 = com.xiaomi.push.x.a(mapM987a.get("section_is_prr"), -1);
            iA4 = com.xiaomi.push.x.a(mapM987a.get("section_prr_cl"), -1);
            if (iA3 >= 0) {
                as.a(notification, iA3, iA4);
            }
        }
        b bVar4 = bVar;
        bVar4.f880a = notification;
        return bVar4;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static c m1157a(Context context, im imVar, byte[] bArr) {
        Map<String, String> mapM987a;
        int iC;
        int i;
        String str;
        c cVar = new c();
        com.xiaomi.push.g.a aVarA = com.xiaomi.push.g.a(context, a(imVar), true);
        id idVarM1020a = imVar.m1020a();
        if (idVarM1020a != null) {
            iC = idVarM1020a.c();
            mapM987a = idVarM1020a.m987a();
        } else {
            mapM987a = null;
            iC = 0;
        }
        int iHashCode = ((a(imVar).hashCode() / 10) * 10) + iC;
        if (com.xiaomi.push.m.m1117a(context) && aVarA == com.xiaomi.push.g.a.NOT_ALLOWED) {
            if (idVarM1020a != null) {
                ew.a(context.getApplicationContext()).a(imVar.b(), b(imVar), idVarM1020a.m986a(), "10:" + a(imVar));
            }
            str = "Do not notify because user block " + a(imVar) + "‘s notification";
        } else if (com.xiaomi.push.m.m1117a(context) && f875a != null && f875a.m1169a(context, iHashCode, a(imVar), mapM987a)) {
            if (idVarM1020a != null) {
                ew.a(context.getApplicationContext()).a(imVar.b(), b(imVar), idVarM1020a.m986a(), "14:" + a(imVar));
            }
            str = "Do not notify because card notification is canceled or sequence incorrect";
        } else {
            RemoteViews remoteViewsA = a(context, imVar, bArr);
            PendingIntent pendingIntentA = a(context, imVar, imVar.b(), bArr, iHashCode);
            if (pendingIntentA != null) {
                b bVarA = a(context, imVar, bArr, remoteViewsA, pendingIntentA, iHashCode);
                cVar.a = bVarA.a;
                cVar.f881a = a(imVar);
                Notification notification = bVarA.f880a;
                if (com.xiaomi.push.m.m1116a()) {
                    if (!TextUtils.isEmpty(idVarM1020a.m986a())) {
                        notification.extras.putString(Constants.MessagePayloadKeys.MSGID_SERVER, idVarM1020a.m986a());
                    }
                    notification.extras.putString("local_paid", imVar.m1021a());
                    as.a(mapM987a, notification.extras, "msg_busi_type");
                    as.a(mapM987a, notification.extras, "disable_notification_flags");
                    String str2 = idVarM1020a.m992b() == null ? null : idVarM1020a.m992b().get("score_info");
                    if (!TextUtils.isEmpty(str2)) {
                        notification.extras.putString("score_info", str2);
                    }
                    notification.extras.putString("pushUid", a(idVarM1020a.f538a, "n_stats_expose"));
                    if (c(imVar)) {
                        i = 1000;
                    } else {
                        i = m1161a(imVar) ? 3000 : -1;
                    }
                    notification.extras.putString("eventMessageType", String.valueOf(i));
                    notification.extras.putString("target_package", a(imVar));
                }
                String str3 = idVarM1020a.m987a() == null ? null : idVarM1020a.m987a().get("message_count");
                if (com.xiaomi.push.m.m1116a() && str3 != null) {
                    try {
                        as.a(notification, Integer.parseInt(str3));
                    } catch (NumberFormatException e) {
                        if (idVarM1020a != null) {
                            ew.a(context.getApplicationContext()).b(imVar.b(), b(imVar), idVarM1020a.m986a(), "8");
                        }
                        com.xiaomi.channel.commonutils.logger.b.d("fail to set message count. " + e);
                    }
                }
                String strA = a(imVar);
                if (!com.xiaomi.push.m.m1121c() && com.xiaomi.push.m.m1117a(context)) {
                    as.m1185a(notification, strA);
                }
                ar arVarA = ar.a(context, strA);
                if (com.xiaomi.push.m.m1117a(context) && f875a != null) {
                    f875a.a(imVar, idVarM1020a.m987a(), iHashCode, notification);
                }
                if (com.xiaomi.push.m.m1117a(context) && f875a != null && f875a.a(idVarM1020a.m987a(), iHashCode, notification)) {
                    com.xiaomi.channel.commonutils.logger.b.b("consume this notificaiton by agent");
                } else {
                    arVarA.a(iHashCode, notification);
                    cVar.f882a = true;
                }
                if (com.xiaomi.push.m.m1116a() && com.xiaomi.push.m.m1117a(context)) {
                    ao.a().a(context, iHashCode, notification);
                    if (Build.VERSION.SDK_INT >= 26 && notification != null && notification.extras.getBoolean("mipush_n_top_flag", false)) {
                        b(context, strA, iHashCode, idVarM1020a.m986a(), notification);
                    }
                }
                if (m1161a(imVar)) {
                    ew.a(context.getApplicationContext()).a(imVar.b(), b(imVar), idVarM1020a.m986a(), 3002, null);
                }
                if (c(imVar)) {
                    ew.a(context.getApplicationContext()).a(imVar.b(), b(imVar), idVarM1020a.m986a(), 1002, null);
                }
                if (Build.VERSION.SDK_INT < 26) {
                    String strM986a = idVarM1020a != null ? idVarM1020a.m986a() : null;
                    com.xiaomi.push.am amVarA = com.xiaomi.push.am.a(context);
                    int iA = a(idVarM1020a.m987a());
                    if (iA > 0 && !TextUtils.isEmpty(strM986a)) {
                        String str4 = "n_timeout_" + strM986a;
                        amVarA.m614a(str4);
                        amVarA.b(new ag(str4, arVarA, iHashCode), iA);
                    }
                }
                Pair<Integer, im> pair = new Pair<>(Integer.valueOf(iHashCode), imVar);
                LinkedList<Pair<Integer, im>> linkedList = f876a;
                synchronized (linkedList) {
                    linkedList.add(pair);
                    if (linkedList.size() > 100) {
                        linkedList.remove();
                    }
                }
                return cVar;
            }
            if (idVarM1020a != null) {
                ew.a(context.getApplicationContext()).a(imVar.b(), b(imVar), idVarM1020a.m986a(), "11");
            }
            str = "The click PendingIntent is null. ";
        }
        com.xiaomi.channel.commonutils.logger.b.m538a(str);
        return cVar;
    }

    private static String a(Context context, String str, Map<String, String> map) {
        return (map == null || TextUtils.isEmpty(map.get("channel_name"))) ? com.xiaomi.push.g.m877b(context, str) : map.get("channel_name");
    }

    public static String a(im imVar) {
        id idVarM1020a;
        if ("com.xiaomi.xmsf".equals(imVar.f630b) && (idVarM1020a = imVar.m1020a()) != null && idVarM1020a.m987a() != null) {
            String str = idVarM1020a.m987a().get("miui_package_name");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return imVar.f630b;
    }

    public static String a(Map<String, String> map, int i) {
        String str;
        if (i == 0) {
            str = "notify_effect";
        } else if (m1166b(map)) {
            str = String.format("cust_btn_%s_ne", Integer.valueOf(i));
        } else if (i == 1) {
            str = "notification_style_button_left_notify_effect";
        } else if (i == 2) {
            str = "notification_style_button_mid_notify_effect";
        } else if (i == 3) {
            str = "notification_style_button_right_notify_effect";
        } else {
            str = i == 4 ? "notification_colorful_button_notify_effect" : null;
        }
        if (map == null || str == null) {
            return null;
        }
        return map.get(str);
    }

    private static String a(Map<String, String> map, String str) {
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    private static void a(Context context, Intent intent, im imVar, id idVar, String str, int i) {
        if (imVar == null || idVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        String strA = a(idVar.m987a(), i);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        if (bd.a.equals(strA) || bd.b.equals(strA) || bd.c.equals(strA)) {
            intent.putExtra("messageId", str);
            intent.putExtra("local_paid", imVar.f626a);
            if (!TextUtils.isEmpty(imVar.f630b)) {
                intent.putExtra("target_package", imVar.f630b);
            }
            intent.putExtra("job_key", a(idVar.m987a(), "jobkey"));
            intent.putExtra(i + "_target_component", a(context, imVar.f630b, idVar.m987a(), i));
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m1158a(Context context, String str) {
        a(context, str, -1);
    }

    public static void a(Context context, String str, int i) {
        a(context, str, i, -1);
    }

    public static void a(Context context, String str, int i, int i2) {
        int iHashCode;
        if (context == null || TextUtils.isEmpty(str) || i < -1) {
            return;
        }
        ar arVarA = ar.a(context, str);
        List<StatusBarNotification> listM1184b = arVarA.m1184b();
        if (com.xiaomi.push.x.a(listM1184b)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        boolean z = false;
        if (i == -1) {
            iHashCode = 0;
            z = true;
        } else {
            iHashCode = ((str.hashCode() / 10) * 10) + i;
        }
        for (StatusBarNotification statusBarNotification : listM1184b) {
            if (!TextUtils.isEmpty(String.valueOf(statusBarNotification.getId()))) {
                int id = statusBarNotification.getId();
                if (!z) {
                    if (iHashCode == id) {
                        d.a(context, statusBarNotification, i2);
                        linkedList.add(statusBarNotification);
                        arVarA.a(id);
                        break;
                    }
                } else {
                    linkedList.add(statusBarNotification);
                    arVarA.a(id);
                }
            }
        }
        a(context, (LinkedList<? extends Object>) linkedList);
    }

    public static void a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        ar arVarA = ar.a(context, str);
        List<StatusBarNotification> listM1184b = arVarA.m1184b();
        if (com.xiaomi.push.x.a(listM1184b)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (StatusBarNotification statusBarNotification : listM1184b) {
            Notification notification = statusBarNotification.getNotification();
            if (notification != null && !TextUtils.isEmpty(String.valueOf(statusBarNotification.getId()))) {
                int id = statusBarNotification.getId();
                String strA = as.a(notification);
                String strB = as.b(notification);
                if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strB) && a(strA, str2) && a(strB, str3)) {
                    linkedList.add(statusBarNotification);
                    arVarA.a(id);
                }
            }
        }
        a(context, (LinkedList<? extends Object>) linkedList);
    }

    public static void a(Context context, LinkedList<? extends Object> linkedList) {
        if (linkedList == null || linkedList.size() <= 0) {
            return;
        }
        bs.a(context, "category_clear_notification", "clear_notification", linkedList.size(), "");
    }

    private static void a(Intent intent) {
        try {
            Method declaredMethod = intent.getClass().getDeclaredMethod("addMiuiFlags", Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(intent, 2);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.b("insert flags error " + e);
        }
    }

    private static void a(ey eyVar, Context context, String str, im imVar, byte[] bArr, int i) {
        PendingIntent pendingIntentA;
        PendingIntent pendingIntentA2;
        PendingIntent pendingIntentA3;
        PendingIntent pendingIntentA4;
        Map<String, String> mapM987a = imVar.m1020a().m987a();
        if (TextUtils.equals(ExifInterface.GPS_MEASUREMENT_3D, mapM987a.get("notification_style_type")) || TextUtils.equals("4", mapM987a.get("notification_style_type"))) {
            return;
        }
        if (m1166b(mapM987a)) {
            for (int i2 = 1; i2 <= 3; i2++) {
                String str2 = mapM987a.get(String.format("cust_btn_%s_n", Integer.valueOf(i2)));
                if (!TextUtils.isEmpty(str2) && (pendingIntentA4 = a(context, str, imVar, bArr, i, i2)) != null) {
                    eyVar.addAction(0, str2, pendingIntentA4);
                }
            }
            return;
        }
        if (!TextUtils.isEmpty(mapM987a.get("notification_style_button_left_name")) && (pendingIntentA3 = a(context, str, imVar, bArr, i, 1)) != null) {
            eyVar.addAction(0, mapM987a.get("notification_style_button_left_name"), pendingIntentA3);
        }
        if (!TextUtils.isEmpty(mapM987a.get("notification_style_button_mid_name")) && (pendingIntentA2 = a(context, str, imVar, bArr, i, 2)) != null) {
            eyVar.addAction(0, mapM987a.get("notification_style_button_mid_name"), pendingIntentA2);
        }
        if (TextUtils.isEmpty(mapM987a.get("notification_style_button_right_name")) || (pendingIntentA = a(context, str, imVar, bArr, i, 3)) == null) {
            return;
        }
        eyVar.addAction(0, mapM987a.get("notification_style_button_right_name"), pendingIntentA);
    }

    private static boolean a(Context context, im imVar, String str) {
        if (imVar != null && imVar.m1020a() != null && imVar.m1020a().m987a() != null && !TextUtils.isEmpty(str)) {
            return Boolean.parseBoolean(imVar.m1020a().m987a().get("use_clicked_activity")) && h.a(context, a(str));
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("should clicked activity params are null.");
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m1160a(Context context, String str) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && Arrays.asList(runningAppProcessInfo.pkgList).contains(str)) {
                return true;
            }
        }
        return false;
    }

    private static boolean a(id idVar) {
        if (idVar == null) {
            return false;
        }
        String strM986a = idVar.m986a();
        return !TextUtils.isEmpty(strM986a) && strM986a.length() == 22 && "satuigmo".indexOf(strM986a.charAt(0)) >= 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m1161a(im imVar) {
        id idVarM1020a = imVar.m1020a();
        return a(idVarM1020a) && idVarM1020a.l();
    }

    private static boolean a(String str, String str2) {
        return TextUtils.isEmpty(str) || str2.contains(str);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m1162a(Map<String, String> map) {
        if (map == null || !map.containsKey("notify_foreground")) {
            return true;
        }
        return "1".equals(map.get("notify_foreground"));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0072 A[PHI: r0 r3
      0x0072: PHI (r0v4 java.lang.String) = (r0v2 java.lang.String), (r0v5 java.lang.String) binds: [B:18:0x0070, B:10:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0072: PHI (r3v14 java.lang.String) = (r3v13 java.lang.String), (r3v20 java.lang.String) binds: [B:18:0x0070, B:10:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    private static String[] a(Context context, id idVar) {
        String str;
        String strM994c = idVar.m994c();
        String strD = idVar.d();
        Map<String, String> mapM987a = idVar.m987a();
        if (mapM987a != null) {
            int iIntValue = Float.valueOf((context.getResources().getDisplayMetrics().widthPixels / context.getResources().getDisplayMetrics().density) + 0.5f).intValue();
            if (iIntValue <= 320) {
                String str2 = mapM987a.get("title_short");
                if (!TextUtils.isEmpty(str2)) {
                    strM994c = str2;
                }
                str = mapM987a.get("description_short");
                if (!TextUtils.isEmpty(str)) {
                    strD = str;
                }
            } else if (iIntValue > 360) {
                String str3 = mapM987a.get("title_long");
                if (!TextUtils.isEmpty(str3)) {
                    strM994c = str3;
                }
                str = mapM987a.get("description_long");
                if (!TextUtils.isEmpty(str)) {
                    strD = str;
                }
            }
        }
        return new String[]{strM994c, strD};
    }

    private static int b(Context context, String str) {
        int iA = a(context, str, "mipush_notification");
        int iA2 = a(context, str, "mipush_small_notification");
        if (iA <= 0) {
            iA = iA2 > 0 ? iA2 : context.getApplicationInfo().icon;
        }
        return iA == 0 ? context.getApplicationInfo().logo : iA;
    }

    private static int b(Map<String, String> map) {
        if (map == null) {
            return 3;
        }
        String str = map.get("channel_importance");
        if (TextUtils.isEmpty(str)) {
            return 3;
        }
        try {
            com.xiaomi.channel.commonutils.logger.b.c("importance=" + str);
            return Integer.parseInt(str);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("parsing channel importance error: " + e);
            return 3;
        }
    }

    public static Intent b(Context context, String str, Map<String, String> map, int i) {
        Intent launchIntentForPackage;
        String str2;
        Intent intent;
        StringBuilder sb;
        String message;
        if (map == null) {
            return null;
        }
        if (i != 0) {
            return m1156a(context, str, map, i);
        }
        if (!map.containsKey("notify_effect")) {
            return null;
        }
        String str3 = map.get("notify_effect");
        String str4 = map.get("intent_flag");
        int i2 = -1;
        try {
            if (!TextUtils.isEmpty(str4)) {
                i2 = Integer.parseInt(str4);
            }
        } catch (NumberFormatException e) {
            com.xiaomi.channel.commonutils.logger.b.d("Cause by intent_flag: " + e.getMessage());
        }
        if (bd.a.equals(str3)) {
            try {
                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            } catch (Exception e2) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e2.getMessage());
                launchIntentForPackage = null;
            }
        } else if (bd.b.equals(str3)) {
            if (map.containsKey("intent_uri")) {
                String str5 = map.get("intent_uri");
                if (str5 != null) {
                    try {
                        intent = Intent.parseUri(str5, 1);
                        try {
                            intent.setPackage(str);
                        } catch (URISyntaxException e3) {
                            e = e3;
                            sb = new StringBuilder("Cause: ");
                            message = e.getMessage();
                            sb.append(message);
                            com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                        }
                    } catch (URISyntaxException e4) {
                        e = e4;
                        intent = null;
                    }
                    launchIntentForPackage = intent;
                }
            } else if (map.containsKey("class_name")) {
                String str6 = map.get("class_name");
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(str, str6));
                launchIntentForPackage = intent2;
            }
            launchIntentForPackage = null;
        } else {
            if (bd.c.equals(str3) && (str2 = map.get("web_uri")) != null) {
                String strTrim = str2.trim();
                if (!strTrim.startsWith("http://") && !strTrim.startsWith("https://")) {
                    strTrim = "http://" + strTrim;
                }
                try {
                    String protocol = new URL(strTrim).getProtocol();
                    if ("http".equals(protocol) || "https".equals(protocol)) {
                        intent = new Intent("android.intent.action.VIEW");
                        try {
                            intent.setData(Uri.parse(strTrim));
                        } catch (MalformedURLException e5) {
                            e = e5;
                            sb = new StringBuilder("Cause: ");
                            message = e.getMessage();
                            sb.append(message);
                            com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                        }
                        launchIntentForPackage = intent;
                    }
                } catch (MalformedURLException e6) {
                    e = e6;
                    intent = null;
                }
            }
            launchIntentForPackage = null;
        }
        if (launchIntentForPackage != null) {
            if (i2 >= 0) {
                launchIntentForPackage.setFlags(i2);
            }
            launchIntentForPackage.addFlags(268435456);
            try {
                if (context.getPackageManager().resolveActivity(launchIntentForPackage, 65536) != null) {
                    return launchIntentForPackage;
                }
                com.xiaomi.channel.commonutils.logger.b.m538a("not resolve activity:" + launchIntentForPackage);
            } catch (Exception e7) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e7.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(int i, String str) {
        return "n_top_update_" + i + "_" + str;
    }

    public static String b(im imVar) {
        if (m1161a(imVar)) {
            return "E100002";
        }
        if (c(imVar)) {
            return "E100000";
        }
        if (m1165b(imVar)) {
            return "E100001";
        }
        return d(imVar) ? "E100003" : "";
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    static void m1163b(Context context, String str) {
        context.getSharedPreferences("pref_notify_type", 0).edit().remove(str).commit();
    }

    static void b(Context context, String str, int i) {
        context.getSharedPreferences("pref_notify_type", 0).edit().putInt(str, i).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, String str, int i, String str2, Notification notification) {
        boolean z;
        Notification notification2 = notification;
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || ar.a(context, str) == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        ar arVarA = ar.a(context, str);
        if (notification2 == null) {
            List<StatusBarNotification> listM1184b = arVarA.m1184b();
            if (listM1184b == null) {
                return;
            }
            Iterator<StatusBarNotification> it = listM1184b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    notification2 = null;
                    break;
                }
                StatusBarNotification next = it.next();
                Notification notification3 = next.getNotification();
                String string = notification3.extras.getString(Constants.MessagePayloadKeys.MSGID_SERVER);
                if (i == next.getId() && str2.equals(string)) {
                    notification2 = notification3;
                    break;
                }
            }
            z = false;
        } else if (!str2.equals(notification2.extras.getString(Constants.MessagePayloadKeys.MSGID_SERVER))) {
            return;
        } else {
            z = true;
        }
        if (notification2 != null) {
            if (notification2.getGroupAlertBehavior() != 1) {
                com.xiaomi.push.bl.a((Object) notification2, "mGroupAlertBehavior", (Object) 1);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = notification2.extras.getLong("mipush_org_when", 0L);
            int i2 = notification2.extras.getInt("mipush_n_top_fre", 0);
            int iMin = notification2.extras.getInt("mipush_n_top_prd", 0);
            if (iMin <= 0 || iMin < i2) {
                return;
            }
            long j2 = ((long) (iMin * 1000)) + j;
            if (j >= jCurrentTimeMillis || jCurrentTimeMillis >= j2) {
                iMin = 0;
            } else if (i2 > 0 && (iMin = (int) Math.min((j2 - jCurrentTimeMillis) / 1000, i2)) > 0 && !z) {
                notification2.when = jCurrentTimeMillis;
                com.xiaomi.channel.commonutils.logger.b.m538a("update top notification: " + str2);
                arVarA.a(i, notification2);
            }
            if (iMin > 0) {
                com.xiaomi.channel.commonutils.logger.b.m538a("schedule top notification next update delay: " + iMin);
                com.xiaomi.push.am.a(context).m614a(b(i, str2));
                com.xiaomi.push.am.a(context).b(a(context, str, i, str2, (Notification) null), iMin);
                return;
            }
            String strA = an.a(arVarA);
            Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(context, notification2);
            builderRecoverBuilder.setChannelId(strA);
            builderRecoverBuilder.setPriority(0);
            com.xiaomi.channel.commonutils.logger.b.m538a("update top notification to common: " + str2);
            arVarA.a(i, builderRecoverBuilder.build());
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    static boolean m1164b(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).contains(str);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m1165b(im imVar) {
        id idVarM1020a = imVar.m1020a();
        return a(idVarM1020a) && idVarM1020a.f540b == 1 && !m1161a(imVar);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private static boolean m1166b(Map<String, String> map) {
        if (map != null) {
            return "6".equals(map.get("notification_style_type"));
        }
        com.xiaomi.channel.commonutils.logger.b.m538a("meta extra is null");
        return false;
    }

    private static int c(Map<String, String> map) {
        if (map == null) {
            return 0;
        }
        String str = map.get("notification_priority");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            com.xiaomi.channel.commonutils.logger.b.c("priority=" + str);
            return Integer.parseInt(str);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("parsing notification priority error: " + e);
            return 0;
        }
    }

    public static boolean c(im imVar) {
        id idVarM1020a = imVar.m1020a();
        return a(idVarM1020a) && idVarM1020a.f540b == 0 && !m1161a(imVar);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private static boolean m1167c(Map<String, String> map) {
        if (map != null) {
            String str = map.get("notification_top_repeat");
            if (!TextUtils.isEmpty(str)) {
                boolean z = Boolean.parseBoolean(str);
                com.xiaomi.channel.commonutils.logger.b.c("top notification' repeat is " + z);
                return z;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    private static int d(Map<String, String> map) {
        int i;
        if (map != null) {
            String str = map.get("notification_top_frequency");
            if (TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                try {
                    com.xiaomi.channel.commonutils.logger.b.c("fre of top notification is " + str);
                    i = Integer.parseInt(str);
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.d("parsing top notification frequency error: " + e);
                    i = 0;
                }
            }
        } else {
            i = 0;
        }
        return Math.max(0, i);
    }

    public static boolean d(im imVar) {
        return imVar.a() == hq.Registration;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    private static int e(Map<String, String> map) {
        int i;
        if (map != null) {
            String str = map.get("notification_top_period");
            if (TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                try {
                    com.xiaomi.channel.commonutils.logger.b.c("prd of top notification is " + str);
                    i = Integer.parseInt(str);
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.d("parsing top notification period error: " + e);
                    i = 0;
                }
            }
        } else {
            i = 0;
        }
        return Math.max(0, i);
    }

    public static boolean e(im imVar) {
        return m1161a(imVar) || c(imVar) || m1165b(imVar);
    }
}
