package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class em implements Runnable {
    final /* synthetic */ Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ el f307a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f308a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;

    em(el elVar, String str, Context context, String str2, String str3) {
        this.f307a = elVar;
        this.f308a = str;
        this.a = context;
        this.b = str2;
        this.c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        String str;
        String str2;
        el elVar;
        en enVar;
        Context context2;
        if (TextUtils.isEmpty(this.f308a)) {
            context = this.a;
            str = "null";
            str2 = "A receive a incorrect message with empty info";
        } else {
            try {
                eh.a(this.a, this.f308a, 1001, "get message");
                JSONObject jSONObject = new JSONObject(this.f308a);
                String strOptString = jSONObject.optString("action");
                String strOptString2 = jSONObject.optString("awakened_app_packagename");
                String strOptString3 = jSONObject.optString("awake_app_packagename");
                String strOptString4 = jSONObject.optString("awake_app");
                String strOptString5 = jSONObject.optString("awake_type");
                int iOptInt = jSONObject.optInt("awake_foreground", 0);
                if (this.b.equals(strOptString3) && this.c.equals(strOptString4)) {
                    if (TextUtils.isEmpty(strOptString5) || TextUtils.isEmpty(strOptString3) || TextUtils.isEmpty(strOptString4) || TextUtils.isEmpty(strOptString2)) {
                        eh.a(this.a, this.f308a, 1008, "A receive a incorrect message with empty type");
                        return;
                    }
                    this.f307a.b(strOptString3);
                    this.f307a.a(strOptString4);
                    ek ekVar = new ek();
                    ekVar.b(strOptString);
                    ekVar.a(strOptString2);
                    ekVar.a(iOptInt);
                    ekVar.d(this.f308a);
                    if (NotificationCompat.CATEGORY_SERVICE.equals(strOptString5)) {
                        if (TextUtils.isEmpty(strOptString)) {
                            ekVar.c("com.xiaomi.mipush.sdk.PushMessageHandler");
                            elVar = this.f307a;
                            enVar = en.SERVICE_COMPONENT;
                            context2 = this.a;
                        } else {
                            elVar = this.f307a;
                            enVar = en.SERVICE_ACTION;
                            context2 = this.a;
                        }
                    } else if (en.ACTIVITY.f310a.equals(strOptString5)) {
                        elVar = this.f307a;
                        enVar = en.ACTIVITY;
                        context2 = this.a;
                    } else {
                        if (!en.PROVIDER.f310a.equals(strOptString5)) {
                            eh.a(this.a, this.f308a, 1008, "A receive a incorrect message with unknown type " + strOptString5);
                            return;
                        }
                        elVar = this.f307a;
                        enVar = en.PROVIDER;
                        context2 = this.a;
                    }
                    elVar.a(enVar, context2, ekVar);
                    return;
                }
                eh.a(this.a, this.f308a, 1008, "A receive a incorrect message with incorrect package info" + strOptString3);
                return;
            } catch (JSONException e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                context = this.a;
                str = this.f308a;
                str2 = "A meet a exception when receive the message";
            }
        }
        eh.a(context, str, 1008, str2);
    }
}
