package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.manager.ClientReportClient;
import com.xiaomi.push.bb;
import com.xiaomi.push.bq;
import com.xiaomi.push.df;
import com.xiaomi.push.du;
import com.xiaomi.push.dv;
import com.xiaomi.push.et;
import com.xiaomi.push.eu;
import com.xiaomi.push.ev;
import com.xiaomi.push.fg;
import com.xiaomi.push.hq;
import com.xiaomi.push.hu;
import com.xiaomi.push.hv;
import com.xiaomi.push.ia;
import com.xiaomi.push.id;
import com.xiaomi.push.ie;
import com.xiaomi.push.ik;
import com.xiaomi.push.ip;
import com.xiaomi.push.iq;
import com.xiaomi.push.iu;
import com.xiaomi.push.iw;
import com.xiaomi.push.iy;
import com.xiaomi.push.service.receivers.NetworkStatusReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MiPushClient {
    public static final String COMMAND_REGISTER = "register";
    public static final String COMMAND_SET_ACCEPT_TIME = "accept-time";
    public static final String COMMAND_SET_ACCOUNT = "set-account";
    public static final String COMMAND_SET_ALIAS = "set-alias";
    public static final String COMMAND_SUBSCRIBE_TOPIC = "subscribe-topic";
    public static final String COMMAND_UNREGISTER = "unregister";
    public static final String COMMAND_UNSET_ACCOUNT = "unset-account";
    public static final String COMMAND_UNSET_ALIAS = "unset-alias";
    public static final String COMMAND_UNSUBSCRIBE_TOPIC = "unsubscibe-topic";
    public static final String PREF_EXTRA = "mipush_extra";
    private static Context sContext;
    private static long sCurMsgId = System.currentTimeMillis();

    public static class CodeResult {
        private long resultCode = -1;

        public long getResultCode() {
            return this.resultCode;
        }

        protected void setResultCode(long j) {
            this.resultCode = j;
        }
    }

    public interface ICallbackResult<R> {
        void onResult(R r);
    }

    @Deprecated
    public static abstract class MiPushClientCallback {
        private String category;

        protected String getCategory() {
            return this.category;
        }

        public void onCommandResult(String str, long j, String str2, List<String> list) {
        }

        public void onInitializeResult(long j, String str, String str2) {
        }

        public void onReceiveMessage(MiPushMessage miPushMessage) {
        }

        public void onReceiveMessage(String str, String str2, String str3, boolean z) {
        }

        public void onSubscribeResult(long j, String str, String str2) {
        }

        public void onUnsubscribeResult(long j, String str, String str2) {
        }

        protected void setCategory(String str) {
            this.category = str;
        }
    }

    public static class TokenResult {
        private String token = null;
        private long resultCode = -1;

        public long getResultCode() {
            return this.resultCode;
        }

        public String getToken() {
            return this.token;
        }

        protected void setResultCode(long j) {
            this.resultCode = j;
        }

        protected void setToken(String str) {
            this.token = str;
        }
    }

    public interface UPSRegisterCallBack extends ICallbackResult<TokenResult> {
    }

    public interface UPSTurnCallBack extends ICallbackResult<CodeResult> {
    }

    public interface UPSUnRegisterCallBack extends ICallbackResult<TokenResult> {
    }

    private static boolean acceptTimeSet(Context context, String str, String str2) {
        return TextUtils.equals(getAcceptTime(context), str + Constants.ACCEPT_TIME_SEPARATOR_SP + str2);
    }

    public static long accountSetTime(Context context, String str) {
        return context.getSharedPreferences("mipush_extra", 0).getLong("account_" + str, -1L);
    }

    static synchronized void addAcceptTime(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putString(Constants.EXTRA_KEY_ACCEPT_TIME, str + Constants.ACCEPT_TIME_SEPARATOR_SP + str2);
        com.xiaomi.push.u.a(editorEdit);
    }

    static synchronized void addAccount(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("account_" + str, System.currentTimeMillis()).commit();
    }

    static synchronized void addAlias(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("alias_" + str, System.currentTimeMillis()).commit();
    }

    private static void addPullNotificationTime(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putLong("last_pull_notification", System.currentTimeMillis());
        com.xiaomi.push.u.a(editorEdit);
    }

    private static void addRegRequestTime(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putLong("last_reg_request", System.currentTimeMillis());
        com.xiaomi.push.u.a(editorEdit);
    }

    static synchronized void addTopic(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("topic_" + str, System.currentTimeMillis()).commit();
    }

    public static long aliasSetTime(Context context, String str) {
        return context.getSharedPreferences("mipush_extra", 0).getLong("alias_" + str, -1L);
    }

    public static void awakeApps(final Context context, final String[] strArr) {
        com.xiaomi.push.am.a(context).a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.4
            @Override // java.lang.Runnable
            public void run() {
                PackageInfo packageInfo;
                try {
                    for (String str : strArr) {
                        if (!TextUtils.isEmpty(str) && (packageInfo = context.getPackageManager().getPackageInfo(str, 4)) != null) {
                            MiPushClient.awakePushServiceByPackageInfo(context, packageInfo);
                        }
                    }
                } catch (Throwable th) {
                    com.xiaomi.channel.commonutils.logger.b.a(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void awakePushServiceByPackageInfo(Context context, PackageInfo packageInfo) {
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                if (serviceInfo.exported && serviceInfo.enabled && "com.xiaomi.mipush.sdk.PushMessageHandler".equals(serviceInfo.name) && !context.getPackageName().equals(serviceInfo.packageName)) {
                    try {
                        Thread.sleep(((long) ((Math.random() * 2.0d) + 1.0d)) * 1000);
                        Intent intent = new Intent();
                        intent.setClassName(serviceInfo.packageName, serviceInfo.name);
                        intent.setAction("com.xiaomi.mipush.sdk.WAKEUP");
                        intent.putExtra("waker_pkgname", context.getPackageName());
                        PushMessageHandler.a(context, intent);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
            }
        }
    }

    private static void checkNotNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new IllegalArgumentException("param " + str + " is not nullable");
    }

    protected static void clearExtras(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.clear();
        editorEdit.commit();
    }

    private static void clearExtrasForInitialize(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        Iterator<String> it = getAllAlias(context).iterator();
        while (it.hasNext()) {
            editorEdit.remove("alias_" + it.next());
        }
        Iterator<String> it2 = getAllUserAccount(context).iterator();
        while (it2.hasNext()) {
            editorEdit.remove("account_" + it2.next());
        }
        Iterator<String> it3 = getAllTopic(context).iterator();
        while (it3.hasNext()) {
            editorEdit.remove("topic_" + it3.next());
        }
        editorEdit.remove(Constants.EXTRA_KEY_ACCEPT_TIME);
        editorEdit.commit();
    }

    public static void clearLocalNotificationType(Context context) {
        ao.a(context).m578e();
    }

    public static void clearNotification(Context context) {
        ao.a(context).a(-1);
    }

    public static void clearNotification(Context context, int i) {
        ao.a(context).a(i);
    }

    public static void clearNotification(Context context, String str, String str2) {
        ao.a(context).a(str, str2);
    }

    public static void disablePush(Context context) {
        ao.a(context).a(true);
    }

    public static void enablePush(Context context) {
        ao.a(context).a(false);
    }

    protected static String getAcceptTime(Context context) {
        return context.getSharedPreferences("mipush_extra", 0).getString(Constants.EXTRA_KEY_ACCEPT_TIME, "00:00-23:59");
    }

    public static List<String> getAllAlias(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("alias_")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    public static List<String> getAllTopic(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("topic_") && !str.contains("**ALL**")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    public static List<String> getAllUserAccount(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : context.getSharedPreferences("mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("account_")) {
                arrayList.add(str.substring(8));
            }
        }
        return arrayList;
    }

    public static String getAppRegion(Context context) {
        if (b.m579a(context).m588c()) {
            return b.m579a(context).f();
        }
        return null;
    }

    private static boolean getDefaultSwitch() {
        return com.xiaomi.push.m.m1120b();
    }

    protected static boolean getOpenFCMPush(Context context) {
        checkNotNull(context, "context");
        return f.a(context).b(e.ASSEMBLE_PUSH_FCM);
    }

    protected static boolean getOpenHmsPush(Context context) {
        checkNotNull(context, "context");
        return f.a(context).b(e.ASSEMBLE_PUSH_HUAWEI);
    }

    protected static boolean getOpenOPPOPush(Context context) {
        checkNotNull(context, "context");
        return f.a(context).b(e.ASSEMBLE_PUSH_COS);
    }

    protected static boolean getOpenVIVOPush(Context context) {
        return f.a(context).b(e.ASSEMBLE_PUSH_FTOS);
    }

    public static String getRegId(Context context) {
        if (b.m579a(context).m588c()) {
            return b.m579a(context).m587c();
        }
        return null;
    }

    private static void initEventPerfLogic(final Context context) {
        ev.a(new ev.a() { // from class: com.xiaomi.mipush.sdk.MiPushClient.5
            @Override // com.xiaomi.push.ev.a
            public void uploader(Context context2, hu huVar) {
                MiTinyDataClient.upload(context2, huVar);
            }
        });
        Config configA = ev.a(context);
        com.xiaomi.clientreport.manager.a.a(context).a("4_0_2");
        ClientReportClient.init(context, configA, new et(context), new eu(context));
        a.a(context);
        t.a(context, configA);
        com.xiaomi.push.service.at.a(context).a(new com.xiaomi.push.service.at.a(100, "perf event job update") { // from class: com.xiaomi.mipush.sdk.MiPushClient.6
            @Override // com.xiaomi.push.service.at.a
            protected void onCallback() {
                ev.m822a(context);
            }
        });
    }

    @Deprecated
    public static void initialize(Context context, String str, String str2, MiPushClientCallback miPushClientCallback) {
        initialize(context, str, str2, miPushClientCallback, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initialize(Context context, String str, String str2, MiPushClientCallback miPushClientCallback, String str3, ICallbackResult iCallbackResult) {
        try {
            com.xiaomi.channel.commonutils.logger.b.a(context.getApplicationContext());
            com.xiaomi.channel.commonutils.logger.b.e("sdk_version = 4_0_2");
            bb.a(context).a();
            df.m714a(context);
            if (miPushClientCallback != null) {
                PushMessageHandler.a(miPushClientCallback);
            }
            if (iCallbackResult != null) {
                PushMessageHandler.a(iCallbackResult);
            }
            if (com.xiaomi.push.w.m1241a(sContext)) {
                v.a(sContext);
            }
            boolean z = b.m579a(sContext).a() != Constants.a();
            if (!z && !shouldSendRegRequest(sContext)) {
                ao.a(sContext).m570a();
                com.xiaomi.channel.commonutils.logger.b.m538a("Could not send  register message within 5s repeatly .");
                return;
            }
            if (z || !b.m579a(sContext).a(str, str2) || b.m579a(sContext).m591f()) {
                String strA = bq.a(6);
                b.m579a(sContext).m581a();
                b.m579a(sContext).a(Constants.a());
                b.m579a(sContext).a(str, str2, strA);
                MiTinyDataClient.a.a().b(MiTinyDataClient.PENDING_REASON_APPID);
                clearExtras(sContext);
                clearNotification(context);
                iq iqVar = new iq();
                iqVar.a(com.xiaomi.push.service.aw.a());
                iqVar.b(str);
                iqVar.e(str2);
                iqVar.d(sContext.getPackageName());
                iqVar.f(strA);
                Context context2 = sContext;
                iqVar.c(com.xiaomi.push.g.m874a(context2, context2.getPackageName()));
                Context context3 = sContext;
                iqVar.b(com.xiaomi.push.g.a(context3, context3.getPackageName()));
                iqVar.h("4_0_2");
                iqVar.a(40002);
                iqVar.a(ie.Init);
                if (!TextUtils.isEmpty(str3)) {
                    iqVar.g(str3);
                }
                if (!com.xiaomi.push.m.d()) {
                    String strG = com.xiaomi.push.j.g(sContext);
                    if (!TextUtils.isEmpty(strG)) {
                        iqVar.i(bq.a(strG) + Constants.ACCEPT_TIME_SEPARATOR_SP + com.xiaomi.push.j.j(sContext));
                    }
                }
                int iA = com.xiaomi.push.j.a();
                if (iA >= 0) {
                    iqVar.c(iA);
                }
                ao.a(sContext).a(iqVar, z);
                sContext.getSharedPreferences("mipush_extra", 4).getBoolean("mipush_registed", true);
            } else {
                if (1 == PushMessageHelper.getPushMode(sContext)) {
                    checkNotNull(miPushClientCallback, "callback");
                    miPushClientCallback.onInitializeResult(0L, null, b.m579a(sContext).m587c());
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(b.m579a(sContext).m587c());
                    PushMessageHelper.sendCommandMessageBroadcast(sContext, PushMessageHelper.generateCommandMessage(fg.COMMAND_REGISTER.f333a, arrayList, 0L, null, null));
                }
                ao.a(sContext).m570a();
                if (b.m579a(sContext).m583a()) {
                    ip ipVar = new ip();
                    ipVar.b(b.m579a(sContext).m580a());
                    ipVar.c(ia.ClientInfoUpdate.f503a);
                    ipVar.a(com.xiaomi.push.service.aw.a());
                    ipVar.f642a = new HashMap();
                    Map<String, String> map = ipVar.f642a;
                    Context context4 = sContext;
                    map.put(Constants.EXTRA_KEY_APP_VERSION, com.xiaomi.push.g.m874a(context4, context4.getPackageName()));
                    Map<String, String> map2 = ipVar.f642a;
                    Context context5 = sContext;
                    map2.put(Constants.EXTRA_KEY_APP_VERSION_CODE, Integer.toString(com.xiaomi.push.g.a(context5, context5.getPackageName())));
                    ipVar.f642a.put("push_sdk_vn", "4_0_2");
                    ipVar.f642a.put("push_sdk_vc", Integer.toString(40002));
                    com.xiaomi.push.j.a(sContext, ipVar.f642a);
                    String strE = b.m579a(sContext).e();
                    if (!TextUtils.isEmpty(strE)) {
                        ipVar.f642a.put("deviceid", strE);
                    }
                    ao.a(sContext).a(ipVar, hq.Notification, false, (id) null);
                }
                if (!com.xiaomi.push.o.m1122a(sContext, "update_devId", false)) {
                    updateImeiOrOaid();
                    com.xiaomi.push.o.a(sContext, "update_devId", true);
                }
                String strC = com.xiaomi.push.j.c(sContext);
                if (!TextUtils.isEmpty(strC)) {
                    ik ikVar = new ik();
                    ikVar.a(com.xiaomi.push.service.aw.a());
                    ikVar.b(str);
                    ikVar.c(fg.COMMAND_CHK_VDEVID.f333a);
                    ArrayList arrayList2 = new ArrayList();
                    String strB = com.xiaomi.push.j.b(sContext);
                    if (!TextUtils.isEmpty(strB)) {
                        arrayList2.add(strB);
                    }
                    if (strC == null) {
                        strC = "";
                    }
                    arrayList2.add(strC);
                    arrayList2.add(Build.MODEL != null ? Build.MODEL : "");
                    arrayList2.add(Build.BOARD != null ? Build.BOARD : "");
                    ikVar.a(arrayList2);
                    ao.a(sContext).a(ikVar, hq.Command, false, (id) null);
                }
                if (shouldUseMIUIPush(sContext) && shouldPullNotification(sContext)) {
                    ip ipVar2 = new ip();
                    ipVar2.b(b.m579a(sContext).m580a());
                    ipVar2.c(ia.PullOfflineMessage.f503a);
                    ipVar2.a(com.xiaomi.push.service.aw.a());
                    ipVar2.a(false);
                    ao.a(sContext).a(ipVar2, hq.Notification, false, (id) null, false);
                    addPullNotificationTime(sContext);
                }
            }
            addRegRequestTime(sContext);
            scheduleOcVersionCheckJob();
            scheduleDataCollectionJobs(sContext);
            initEventPerfLogic(sContext);
            av.a(sContext);
            if (!sContext.getPackageName().equals("com.xiaomi.xmsf")) {
                if (Logger.getUserLogger() != null) {
                    Logger.setLogger(sContext, Logger.getUserLogger());
                }
                com.xiaomi.channel.commonutils.logger.b.a(2);
            }
            operateSyncAction(context);
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
        }
    }

    private static void operateSyncAction(Context context) {
        if ("syncing".equals(af.a(sContext).a(au.DISABLE_PUSH))) {
            disablePush(sContext);
        }
        if ("syncing".equals(af.a(sContext).a(au.ENABLE_PUSH))) {
            enablePush(sContext);
        }
        if ("syncing".equals(af.a(sContext).a(au.UPLOAD_HUAWEI_TOKEN))) {
            syncAssemblePushToken(sContext);
        }
        if ("syncing".equals(af.a(sContext).a(au.UPLOAD_FCM_TOKEN))) {
            syncAssembleFCMPushToken(sContext);
        }
        if ("syncing".equals(af.a(sContext).a(au.UPLOAD_COS_TOKEN))) {
            syncAssembleCOSPushToken(context);
        }
        if ("syncing".equals(af.a(sContext).a(au.UPLOAD_FTOS_TOKEN))) {
            syncAssembleFTOSPushToken(context);
        }
    }

    public static void pausePush(Context context, String str) {
        setAcceptTime(context, 0, 0, 0, 0, str);
    }

    static void reInitialize(Context context, ie ieVar) {
        com.xiaomi.channel.commonutils.logger.b.e("re-register reason: " + ieVar);
        String strA = bq.a(6);
        String strM580a = b.m579a(context).m580a();
        String strB = b.m579a(context).b();
        b.m579a(context).m581a();
        clearExtrasForInitialize(context);
        clearNotification(context);
        b.m579a(context).a(Constants.a());
        b.m579a(context).a(strM580a, strB, strA);
        iq iqVar = new iq();
        iqVar.a(com.xiaomi.push.service.aw.a());
        iqVar.b(strM580a);
        iqVar.e(strB);
        iqVar.f(strA);
        iqVar.d(context.getPackageName());
        iqVar.c(com.xiaomi.push.g.m874a(context, context.getPackageName()));
        iqVar.b(com.xiaomi.push.g.a(context, context.getPackageName()));
        iqVar.h("4_0_2");
        iqVar.a(40002);
        iqVar.a(ieVar);
        int iA = com.xiaomi.push.j.a();
        if (iA >= 0) {
            iqVar.c(iA);
        }
        ao.a(context).a(iqVar, false);
    }

    @Deprecated
    public static void registerCrashHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
    }

    private static void registerNetworkReceiver(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addCategory("android.intent.category.DEFAULT");
            context.getApplicationContext().registerReceiver(new NetworkStatusReceiver(null), intentFilter, null, com.xiaomi.push.p.a());
            com.xiaomi.push.p.a(context, (Class<?>) NetworkStatusReceiver.class);
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m538a("dynamic register network status receiver failed:" + th);
        }
    }

    public static void registerPush(Context context, String str, String str2) {
        registerPush(context, str, str2, new PushConfiguration());
    }

    public static void registerPush(Context context, String str, String str2, PushConfiguration pushConfiguration) {
        registerPush(context, str, str2, pushConfiguration, null, null);
    }

    private static void registerPush(Context context, final String str, final String str2, PushConfiguration pushConfiguration, final String str3, final ICallbackResult iCallbackResult) {
        checkNotNull(context, "context");
        checkNotNull(str, "appID");
        checkNotNull(str2, "appToken");
        Context applicationContext = context.getApplicationContext();
        sContext = applicationContext;
        if (applicationContext == null) {
            sContext = context;
        }
        Context context2 = sContext;
        com.xiaomi.push.w.m1239a(context2);
        if (!NetworkStatusReceiver.a()) {
            registerNetworkReceiver(sContext);
        }
        f.a(sContext).a(pushConfiguration);
        com.xiaomi.push.am.a(context2).a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.1
            @Override // java.lang.Runnable
            public void run() {
                MiPushClient.initialize(MiPushClient.sContext, str, str2, null, str3, iCallbackResult);
            }
        });
    }

    public static void registerPush(Context context, String str, String str2, String str3) {
        registerPush(context, str, str2, new PushConfiguration(), str3, null);
    }

    public static void registerToken(Context context, String str, String str2, String str3, UPSRegisterCallBack uPSRegisterCallBack) {
        registerPush(context, str, str2, new PushConfiguration(), null, uPSRegisterCallBack);
    }

    static synchronized void removeAcceptTime(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.remove(Constants.EXTRA_KEY_ACCEPT_TIME);
        com.xiaomi.push.u.a(editorEdit);
    }

    static synchronized void removeAccount(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().remove("account_" + str).commit();
    }

    static synchronized void removeAlias(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().remove("alias_" + str).commit();
    }

    static synchronized void removeAllAccounts(Context context) {
        Iterator<String> it = getAllUserAccount(context).iterator();
        while (it.hasNext()) {
            removeAccount(context, it.next());
        }
    }

    static synchronized void removeAllAliases(Context context) {
        Iterator<String> it = getAllAlias(context).iterator();
        while (it.hasNext()) {
            removeAlias(context, it.next());
        }
    }

    static synchronized void removeAllTopics(Context context) {
        Iterator<String> it = getAllTopic(context).iterator();
        while (it.hasNext()) {
            removeTopic(context, it.next());
        }
    }

    static synchronized void removeTopic(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().remove("topic_" + str).commit();
    }

    public static void reportAppRunInBackground(Context context, boolean z) {
        if (b.m579a(context).m586b()) {
            ia iaVar = z ? ia.APP_SLEEP : ia.APP_WAKEUP;
            ip ipVar = new ip();
            ipVar.b(b.m579a(context).m580a());
            ipVar.c(iaVar.f503a);
            ipVar.d(context.getPackageName());
            ipVar.a(com.xiaomi.push.service.aw.a());
            ipVar.a(false);
            ao.a(context).a(ipVar, hq.Notification, false, (id) null, false);
        }
    }

    static void reportIgnoreRegMessageClicked(Context context, String str, id idVar, String str2, String str3) {
        ip ipVar = new ip();
        if (TextUtils.isEmpty(str3)) {
            com.xiaomi.channel.commonutils.logger.b.d("do not report clicked message");
            return;
        }
        ipVar.b(str3);
        ipVar.c("bar:click");
        ipVar.a(str);
        ipVar.a(false);
        ao.a(context).a(ipVar, hq.Notification, false, true, idVar, true, str2, str3);
    }

    public static void reportMessageClicked(Context context, MiPushMessage miPushMessage) {
        id idVar = new id();
        idVar.a(miPushMessage.getMessageId());
        idVar.b(miPushMessage.getTopic());
        idVar.d(miPushMessage.getDescription());
        idVar.c(miPushMessage.getTitle());
        idVar.c(miPushMessage.getNotifyId());
        idVar.a(miPushMessage.getNotifyType());
        idVar.b(miPushMessage.getPassThrough());
        idVar.a(miPushMessage.getExtra());
        reportMessageClicked(context, miPushMessage.getMessageId(), idVar, null);
    }

    @Deprecated
    public static void reportMessageClicked(Context context, String str) {
        reportMessageClicked(context, str, null, null);
    }

    static void reportMessageClicked(Context context, String str, id idVar, String str2) {
        ip ipVar = new ip();
        if (TextUtils.isEmpty(str2)) {
            if (!b.m579a(context).m586b()) {
                com.xiaomi.channel.commonutils.logger.b.d("do not report clicked message");
                return;
            }
            str2 = b.m579a(context).m580a();
        }
        ipVar.b(str2);
        ipVar.c("bar:click");
        ipVar.a(str);
        ipVar.a(false);
        ao.a(context).a(ipVar, hq.Notification, false, idVar);
    }

    public static void resumePush(Context context, String str) {
        setAcceptTime(context, 0, 0, 23, 59, str);
    }

    private static void scheduleDataCollectionJobs(Context context) {
        if (com.xiaomi.push.service.at.a(sContext).a(hv.DataCollectionSwitch.a(), getDefaultSwitch())) {
            du.a().a(new r(context));
            com.xiaomi.push.am.a(sContext).a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.2
                @Override // java.lang.Runnable
                public void run() {
                    dv.a(MiPushClient.sContext);
                }
            }, 10);
        }
    }

    private static void scheduleOcVersionCheckJob() {
        com.xiaomi.push.am.a(sContext).a(new ae(sContext), com.xiaomi.push.service.at.a(sContext).a(hv.OcVersionCheckFrequency.a(), 86400), 5);
    }

    public static void setAcceptTime(Context context, int i, int i2, int i3, int i4, String str) {
        if (i < 0 || i >= 24 || i3 < 0 || i3 >= 24 || i2 < 0 || i2 >= 60 || i4 < 0 || i4 >= 60) {
            throw new IllegalArgumentException("the input parameter is not valid.");
        }
        long rawOffset = ((TimeZone.getTimeZone("GMT+08").getRawOffset() - TimeZone.getDefault().getRawOffset()) / 1000) / 60;
        long j = ((((long) ((i * 60) + i2)) + rawOffset) + 1440) % 1440;
        long j2 = ((((long) ((i3 * 60) + i4)) + rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j / 60), Long.valueOf(j % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(String.format("%1$02d:%2$02d", Integer.valueOf(i), Integer.valueOf(i2)));
        arrayList2.add(String.format("%1$02d:%2$02d", Integer.valueOf(i3), Integer.valueOf(i4)));
        if (!acceptTimeSet(context, (String) arrayList.get(0), (String) arrayList.get(1))) {
            setCommand(context, fg.COMMAND_SET_ACCEPT_TIME.f333a, (ArrayList<String>) arrayList, str);
        } else if (1 == PushMessageHelper.getPushMode(context)) {
            PushMessageHandler.a(context, str, fg.COMMAND_SET_ACCEPT_TIME.f333a, 0L, null, arrayList2);
        } else {
            PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(fg.COMMAND_SET_ACCEPT_TIME.f333a, arrayList2, 0L, null, null));
        }
    }

    public static void setAlias(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setCommand(context, fg.COMMAND_SET_ALIAS.f333a, str, str2);
    }

    protected static void setCommand(Context context, String str, String str2, String str3) {
        StringBuilder sb;
        fg fgVar;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
        }
        if (fg.COMMAND_SET_ALIAS.f333a.equalsIgnoreCase(str) && Math.abs(System.currentTimeMillis() - aliasSetTime(context, str2)) < 86400000) {
            if (1 != PushMessageHelper.getPushMode(context)) {
                fgVar = fg.COMMAND_SET_ALIAS;
                PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(fgVar.f333a, arrayList, 0L, null, str3));
                return;
            }
            PushMessageHandler.a(context, str3, str, 0L, null, arrayList);
            return;
        }
        if (fg.COMMAND_UNSET_ALIAS.f333a.equalsIgnoreCase(str) && aliasSetTime(context, str2) < 0) {
            sb = new StringBuilder("Don't cancel alias for ");
        } else {
            if (fg.COMMAND_SET_ACCOUNT.f333a.equalsIgnoreCase(str) && Math.abs(System.currentTimeMillis() - accountSetTime(context, str2)) < 3600000) {
                if (1 != PushMessageHelper.getPushMode(context)) {
                    fgVar = fg.COMMAND_SET_ACCOUNT;
                    PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(fgVar.f333a, arrayList, 0L, null, str3));
                    return;
                }
                PushMessageHandler.a(context, str3, str, 0L, null, arrayList);
                return;
            }
            if (!fg.COMMAND_UNSET_ACCOUNT.f333a.equalsIgnoreCase(str) || accountSetTime(context, str2) >= 0) {
                setCommand(context, str, (ArrayList<String>) arrayList, str3);
                return;
            }
            sb = new StringBuilder("Don't cancel account for ");
        }
        sb.append(bq.a(arrayList.toString(), 3));
        sb.append(" is unseted");
        com.xiaomi.channel.commonutils.logger.b.m538a(sb.toString());
    }

    protected static void setCommand(Context context, String str, ArrayList<String> arrayList, String str2) {
        if (TextUtils.isEmpty(b.m579a(context).m580a())) {
            return;
        }
        ik ikVar = new ik();
        String strA = com.xiaomi.push.service.aw.a();
        ikVar.a(strA);
        ikVar.b(b.m579a(context).m580a());
        ikVar.c(str);
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            ikVar.m1011a(it.next());
        }
        ikVar.e(str2);
        ikVar.d(context.getPackageName());
        com.xiaomi.channel.commonutils.logger.b.e("cmd:" + str + ", " + strA);
        ao.a(context).a(ikVar, hq.Command, (id) null);
    }

    public static void setLocalNotificationType(Context context, int i) {
        ao.a(context).b(i);
    }

    public static void setUserAccount(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setCommand(context, fg.COMMAND_SET_ACCOUNT.f333a, str, str2);
    }

    private static boolean shouldPullNotification(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_pull_notification", -1L)) > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    private static boolean shouldSendRegRequest(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_reg_request", -1L)) > 5000;
    }

    public static boolean shouldUseMIUIPush(Context context) {
        return ao.a(context).m572a();
    }

    public static void subscribe(Context context, String str, String str2) {
        if (TextUtils.isEmpty(b.m579a(context).m580a()) || TextUtils.isEmpty(str)) {
            return;
        }
        if (Math.abs(System.currentTimeMillis() - topicSubscribedTime(context, str)) <= 86400000) {
            if (1 == PushMessageHelper.getPushMode(context)) {
                PushMessageHandler.a(context, str2, 0L, null, str);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(fg.COMMAND_SUBSCRIBE_TOPIC.f333a, arrayList, 0L, null, null));
            return;
        }
        iu iuVar = new iu();
        String strA = com.xiaomi.push.service.aw.a();
        iuVar.a(strA);
        iuVar.b(b.m579a(context).m580a());
        iuVar.c(str);
        iuVar.d(context.getPackageName());
        iuVar.e(str2);
        com.xiaomi.channel.commonutils.logger.b.e("cmd:" + fg.COMMAND_SUBSCRIBE_TOPIC + ", " + strA);
        ao.a(context).a(iuVar, hq.Subscription, (id) null);
    }

    public static void syncAssembleCOSPushToken(Context context) {
        ao.a(context).a((String) null, au.UPLOAD_COS_TOKEN, e.ASSEMBLE_PUSH_COS);
    }

    public static void syncAssembleFCMPushToken(Context context) {
        ao.a(context).a((String) null, au.UPLOAD_FCM_TOKEN, e.ASSEMBLE_PUSH_FCM);
    }

    public static void syncAssembleFTOSPushToken(Context context) {
        ao.a(context).a((String) null, au.UPLOAD_FTOS_TOKEN, e.ASSEMBLE_PUSH_FTOS);
    }

    public static void syncAssemblePushToken(Context context) {
        ao.a(context).a((String) null, au.UPLOAD_HUAWEI_TOKEN, e.ASSEMBLE_PUSH_HUAWEI);
    }

    public static long topicSubscribedTime(Context context, String str) {
        return context.getSharedPreferences("mipush_extra", 0).getLong("topic_" + str, -1L);
    }

    public static void turnOffPush(Context context, UPSTurnCallBack uPSTurnCallBack) {
        disablePush(context);
        if (uPSTurnCallBack != null) {
            CodeResult codeResult = new CodeResult();
            codeResult.setResultCode(0L);
            codeResult.getResultCode();
            uPSTurnCallBack.onResult(codeResult);
        }
    }

    public static void turnOnPush(Context context, UPSTurnCallBack uPSTurnCallBack) {
        enablePush(context);
        if (uPSTurnCallBack != null) {
            CodeResult codeResult = new CodeResult();
            codeResult.setResultCode(0L);
            codeResult.getResultCode();
            uPSTurnCallBack.onResult(codeResult);
        }
    }

    public static void unRegisterToken(Context context, UPSUnRegisterCallBack uPSUnRegisterCallBack) {
        unregisterPush(context);
        if (uPSUnRegisterCallBack != null) {
            TokenResult tokenResult = new TokenResult();
            tokenResult.setToken(null);
            tokenResult.getToken();
            tokenResult.setResultCode(0L);
            tokenResult.getResultCode();
            uPSUnRegisterCallBack.onResult(tokenResult);
        }
    }

    public static void unregisterPush(Context context) {
        i.c(context);
        com.xiaomi.push.service.at.a(context).a();
        if (b.m579a(context).m586b()) {
            iw iwVar = new iw();
            iwVar.a(com.xiaomi.push.service.aw.a());
            iwVar.b(b.m579a(context).m580a());
            iwVar.c(b.m579a(context).m587c());
            iwVar.e(b.m579a(context).b());
            iwVar.d(context.getPackageName());
            ao.a(context).a(iwVar);
            PushMessageHandler.a();
            PushMessageHandler.b();
            b.m579a(context).m585b();
            clearLocalNotificationType(context);
            clearNotification(context);
            clearExtras(context);
        }
    }

    public static void unsetAlias(Context context, String str, String str2) {
        setCommand(context, fg.COMMAND_UNSET_ALIAS.f333a, str, str2);
    }

    public static void unsetUserAccount(Context context, String str, String str2) {
        setCommand(context, fg.COMMAND_UNSET_ACCOUNT.f333a, str, str2);
    }

    public static void unsubscribe(Context context, String str, String str2) {
        if (b.m579a(context).m586b()) {
            if (topicSubscribedTime(context, str) < 0) {
                com.xiaomi.channel.commonutils.logger.b.m538a("Don't cancel subscribe for " + str + " is unsubscribed");
                return;
            }
            iy iyVar = new iy();
            String strA = com.xiaomi.push.service.aw.a();
            iyVar.a(strA);
            iyVar.b(b.m579a(context).m580a());
            iyVar.c(str);
            iyVar.d(context.getPackageName());
            iyVar.e(str2);
            com.xiaomi.channel.commonutils.logger.b.e("cmd:" + fg.COMMAND_UNSUBSCRIBE_TOPIC + ", " + strA);
            ao.a(context).a(iyVar, hq.UnSubscription, (id) null);
        }
    }

    private static void updateImeiOrOaid() {
        new Thread(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.3
            @Override // java.lang.Runnable
            public void run() {
                if (com.xiaomi.push.m.d()) {
                    return;
                }
                if (com.xiaomi.push.j.f(MiPushClient.sContext) != null || bb.a(MiPushClient.sContext).mo621a()) {
                    ip ipVar = new ip();
                    ipVar.b(b.m579a(MiPushClient.sContext).m580a());
                    ipVar.c(ia.ClientInfoUpdate.f503a);
                    ipVar.a(com.xiaomi.push.service.aw.a());
                    ipVar.a(new HashMap());
                    String strF = com.xiaomi.push.j.f(MiPushClient.sContext);
                    String str = "";
                    if (!TextUtils.isEmpty(strF)) {
                        str = "" + bq.a(strF);
                    }
                    String strH = com.xiaomi.push.j.h(MiPushClient.sContext);
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strH)) {
                        str = str + Constants.ACCEPT_TIME_SEPARATOR_SP + strH;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        ipVar.m1036a().put(Constants.EXTRA_KEY_IMEI_MD5, str);
                    }
                    bb.a(MiPushClient.sContext).a(ipVar.m1036a());
                    com.xiaomi.push.j.a(MiPushClient.sContext, ipVar.f642a);
                    int iA = com.xiaomi.push.j.a();
                    if (iA >= 0) {
                        ipVar.m1036a().put("space_id", Integer.toString(iA));
                    }
                    ao.a(MiPushClient.sContext).a(ipVar, hq.Notification, false, (id) null);
                }
            }
        }).start();
    }
}
