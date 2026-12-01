package com.xiaomi.push;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.widget.RemoteViews;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class fa extends ey {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Bitmap f316a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private RemoteViews f317a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected CharSequence f318a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f319a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ArrayList<Notification.Action> f320a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Map<String, String> f321a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f322a;
    private int b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected CharSequence f323b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f324b;

    public fa(Context context, int i, String str) {
        super(context);
        this.f320a = new ArrayList<>();
        this.b = 0;
        this.f319a = str;
        this.a = i;
        m827c();
    }

    public fa(Context context, String str) {
        this(context, 0, str);
    }

    private Bitmap a() {
        return com.xiaomi.push.service.af.a(g.m873a(a(), this.f319a));
    }

    private String c() {
        boolean zE = e();
        this.f324b = zE;
        return zE ? b() : mo831a();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private void m827c() {
        int iA = a(a().getResources(), c(), "layout", a().getPackageName());
        if (iA == 0) {
            com.xiaomi.channel.commonutils.logger.b.m538a("create RemoteViews failed, no such layout resource was found");
        } else {
            this.f317a = new RemoteViews(a().getPackageName(), iA);
            this.f322a = mo825a();
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private boolean m828c() {
        Map<String, String> map = this.f321a;
        return map != null && Boolean.parseBoolean(map.get("custom_builder_set_title"));
    }

    private void d() {
        super.setContentTitle(this.f318a);
        super.setContentText(this.f323b);
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    private boolean m829d() {
        return (TextUtils.isEmpty(b()) || TextUtils.isEmpty(this.f319a)) ? false : true;
    }

    private boolean e() {
        return m829d() && f();
    }

    private boolean f() {
        List<StatusBarNotification> listM1184b = com.xiaomi.push.service.ar.a(a(), this.f319a).m1184b();
        if (listM1184b != null && !listM1184b.isEmpty()) {
            for (StatusBarNotification statusBarNotification : listM1184b) {
                if (statusBarNotification.getId() == this.a) {
                    Notification notification = statusBarNotification.getNotification();
                    if (notification == null) {
                        return false;
                    }
                    return !notification.extras.getBoolean("mipush.customCopyLayout", true);
                }
            }
        }
        return false;
    }

    protected int a(float f) {
        return (int) ((f * a().getResources().getDisplayMetrics().density) + 0.5f);
    }

    protected Bitmap a(Bitmap bitmap, float f) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        canvas.drawRoundRect(new RectF(rect), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final RemoteViews m830a() {
        return this.f317a;
    }

    @Override // com.xiaomi.push.ey
    public ey a(Map<String, String> map) {
        this.f321a = map;
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public fa addAction(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        addAction(new Notification.Action(i, charSequence, pendingIntent));
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public fa addAction(Notification.Action action) {
        if (action != null) {
            this.f320a.add(action);
        }
        int i = this.b;
        this.b = i + 1;
        a(i, action);
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public fa setLargeIcon(Bitmap bitmap) {
        this.f316a = bitmap;
        return this;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public fa setContentTitle(CharSequence charSequence) {
        this.f318a = charSequence;
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected abstract String mo831a();

    @Override // com.xiaomi.push.ey
    /* JADX INFO: renamed from: a */
    protected void mo824a() {
        super.mo824a();
        Bundle bundle = new Bundle();
        if (m829d()) {
            bundle.putBoolean("mipush.customCopyLayout", this.f324b);
        } else {
            bundle.putBoolean("mipush.customCopyLayout", false);
        }
        bundle.putBoolean("miui.customHeight", false);
        bundle.putBoolean("mipush.customNotification", true);
        bundle.putInt("mipush.customLargeIconId", a("large_icon"));
        if (this.f320a.size() > 0) {
            Notification.Action[] actionArr = new Notification.Action[this.f320a.size()];
            this.f320a.toArray(actionArr);
            bundle.putParcelableArray("mipush.customActions", actionArr);
        }
        if (m828c() || !com.xiaomi.push.service.as.m1186a(a().getContentResolver())) {
            d();
        } else {
            bundle.putCharSequence("mipush.customTitle", this.f318a);
            bundle.putCharSequence("mipush.customContent", this.f323b);
        }
        addExtras(bundle);
    }

    protected void a(int i) {
        Bitmap bitmapA = a();
        if (bitmapA != null) {
            m830a().setImageViewBitmap(i, bitmapA);
            return;
        }
        int iB = g.b(a(), this.f319a);
        if (iB != 0) {
            m830a().setImageViewResource(i, iB);
        }
    }

    protected void a(int i, Notification.Action action) {
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo825a();

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected final boolean m832a(int i) {
        return ((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d) < 192.0d;
    }

    @Override // android.app.Notification.Builder
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public fa setContentText(CharSequence charSequence) {
        this.f323b = charSequence;
        return this;
    }

    protected abstract String b();

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected final void m833b() {
        super.setContentTitle(this.f318a);
        super.setContentText(this.f323b);
        Bitmap bitmap = this.f316a;
        if (bitmap != null) {
            super.setLargeIcon(bitmap);
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected final boolean m834b() {
        return this.f322a;
    }
}
