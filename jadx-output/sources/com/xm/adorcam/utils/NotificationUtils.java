package com.xm.adorcam.utils;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.home.HomeTabHostActivity;
import com.xm.adorcam.activity.user.WebViewActivity;
import com.xm.adorcam.views.AlertView;

/* JADX INFO: loaded from: classes2.dex */
public class NotificationUtils {
    static int id;

    public static void sendNotification(Context context, String str, String str2) {
        PendingIntent activity;
        id++;
        if (context == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) HomeTabHostActivity.class);
        if (str2 != null) {
            JSONObject object = JSON.parseObject(str2);
            if (object.getIntValue("push") == 116) {
                intent = new Intent(context, (Class<?>) WebViewActivity.class);
                intent.putExtra("url", object.getString("url"));
                intent.putExtra(AlertView.TITLE, str);
                AppLog.log("推送 ----> 进入LiveView");
            }
        }
        intent.addFlags(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        if (Build.VERSION.SDK_INT >= 23) {
            activity = PendingIntent.getActivity(context, 0, intent, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        } else {
            activity = PendingIntent.getActivity(context, 0, intent, 1073741824);
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        Notification.Builder builder = new Notification.Builder(context);
        builder.setContentTitle(str).setSmallIcon(R.mipmap.ic_launcher).setAutoCancel(true).setWhen(System.currentTimeMillis()).setShowWhen(true).setContentIntent(activity).setDefaults(-1);
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannelM = ImageUtils$$ExternalSyntheticApiModelOutline0.m("AppTestNotificationId", "AppTestNotificationName", 3);
            notificationChannelM.getAudioAttributes();
            notificationManager.createNotificationChannel(notificationChannelM);
            builder.setChannelId("AppTestNotificationId");
        }
        notificationManager.notify(id, builder.build());
    }
}
