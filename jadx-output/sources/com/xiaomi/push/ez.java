package com.xiaomi.push;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.view.ViewCompat;
import com.alibaba.fastjson.asm.Opcodes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xm.adorcam.views.AlertView;

/* JADX INFO: loaded from: classes3.dex */
public class ez extends fa {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private PendingIntent f313a;
    private int b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Bitmap f314b;
    private int c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private CharSequence f315c;

    public ez(Context context, int i, String str) {
        super(context, i, str);
        this.a = 16777216;
        this.b = 16777216;
        this.c = 16777216;
    }

    private Drawable a(int i, int i2, int i3, float f) {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
        shapeDrawable.getPaint().setColor(i);
        shapeDrawable.getPaint().setStyle(Paint.Style.FILL);
        shapeDrawable.setIntrinsicWidth(i2);
        shapeDrawable.setIntrinsicHeight(i3);
        return shapeDrawable;
    }

    private void a(RemoteViews remoteViews, int i, int i2, int i3, boolean z) {
        int iA = a(6.0f);
        remoteViews.setViewPadding(i, iA, 0, iA, 0);
        int i4 = z ? -1 : ViewCompat.MEASURED_STATE_MASK;
        remoteViews.setTextColor(i2, i4);
        remoteViews.setTextColor(i3, i4);
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a */
    public ez setLargeIcon(Bitmap bitmap) {
        if (b() && bitmap != null) {
            if (bitmap.getWidth() != 984 || bitmap.getHeight() < 177 || bitmap.getHeight() > 207) {
                com.xiaomi.channel.commonutils.logger.b.m538a("colorful notification bg image resolution error, must [984*177, 984*207]");
            } else {
                this.f314b = bitmap;
            }
        }
        return this;
    }

    public ez a(CharSequence charSequence, PendingIntent pendingIntent) {
        if (b()) {
            super.addAction(0, charSequence, pendingIntent);
            this.f315c = charSequence;
            this.f313a = pendingIntent;
        }
        return this;
    }

    @Override // com.xiaomi.push.ey
    /* JADX INFO: renamed from: a */
    public ez mo826a(String str) {
        if (b() && !TextUtils.isEmpty(str)) {
            try {
                this.b = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m538a("parse colorful notification button bg color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a */
    protected String mo831a() {
        return "notification_colorful";
    }

    @Override // com.xiaomi.push.fa, com.xiaomi.push.ey
    /* JADX INFO: renamed from: a */
    public void mo824a() {
        RemoteViews remoteViewsA;
        Bitmap bitmapA;
        boolean zA;
        RemoteViews remoteViewsA2;
        RemoteViews remoteViewsA3;
        Drawable drawableA;
        if (!b()) {
            b();
            return;
        }
        super.mo824a();
        Resources resources = mo831a().getResources();
        String packageName = mo831a().getPackageName();
        int iA = a(resources, "icon", "id", packageName);
        if (this.f316a == null) {
            a(iA);
        } else {
            mo831a().setImageViewBitmap(iA, this.f316a);
        }
        int iA2 = a(resources, AlertView.TITLE, "id", packageName);
        int iA3 = a(resources, FirebaseAnalytics.Param.CONTENT, "id", packageName);
        mo831a().setTextViewText(iA2, this.f318a);
        mo831a().setTextViewText(iA3, this.f323b);
        if (!TextUtils.isEmpty(this.f315c)) {
            int iA4 = a(resources, "buttonContainer", "id", packageName);
            int iA5 = a(resources, "button", "id", packageName);
            int iA6 = a(resources, "buttonBg", "id", packageName);
            mo831a().setViewVisibility(iA4, 0);
            mo831a().setTextViewText(iA5, this.f315c);
            mo831a().setOnClickPendingIntent(iA4, this.f313a);
            if (this.b != 16777216) {
                int iA7 = a(70.0f);
                int iA8 = a(29.0f);
                mo831a().setImageViewBitmap(iA6, com.xiaomi.push.service.af.a(a(this.b, iA7, iA8, iA8 / 2.0f)));
                mo831a().setTextColor(iA5, a(this.b) ? -1 : ViewCompat.MEASURED_STATE_MASK);
            }
        }
        int iA9 = a(resources, "bg", "id", packageName);
        int iA10 = a(resources, "container", "id", packageName);
        if (this.a == 16777216) {
            if (this.f314b != null) {
                if (m.a(mo831a()) >= 10) {
                    remoteViewsA = mo831a();
                    bitmapA = a(this.f314b, 30.0f);
                } else {
                    remoteViewsA = mo831a();
                    bitmapA = this.f314b;
                }
                remoteViewsA.setImageViewBitmap(iA9, bitmapA);
                if (this.f321a != null && this.c == 16777216) {
                    c(this.f321a.get("notification_image_text_color"));
                }
                int i = this.c;
                zA = i == 16777216 || !a(i);
                remoteViewsA2 = mo831a();
            } else if (Build.VERSION.SDK_INT >= 24) {
                mo831a().setViewVisibility(iA, 8);
                mo831a().setViewVisibility(iA9, 8);
                try {
                    bl.a((Object) this, "setStyle", w.a(mo831a(), "android.app.Notification$DecoratedCustomViewStyle").getConstructor(null).newInstance(null));
                } catch (Exception unused) {
                    com.xiaomi.channel.commonutils.logger.b.m538a("load class DecoratedCustomViewStyle failed");
                }
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("miui.customHeight", true);
            addExtras(bundle);
            setCustomContentView(mo831a());
        }
        if (m.a(mo831a()) >= 10) {
            remoteViewsA3 = mo831a();
            drawableA = a(this.a, 984, Opcodes.CHECKCAST, 30.0f);
        } else {
            remoteViewsA3 = mo831a();
            drawableA = a(this.a, 984, Opcodes.CHECKCAST, 0.0f);
        }
        remoteViewsA3.setImageViewBitmap(iA9, com.xiaomi.push.service.af.a(drawableA));
        remoteViewsA2 = mo831a();
        zA = a(this.a);
        a(remoteViewsA2, iA10, iA2, iA3, zA);
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("miui.customHeight", true);
        addExtras(bundle2);
        setCustomContentView(mo831a());
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a */
    protected boolean mo825a() {
        if (!m.m1116a()) {
            return false;
        }
        Resources resources = mo831a().getResources();
        String packageName = mo831a().getPackageName();
        return (a(resources, "icon", "id", packageName) == 0 || a(resources, AlertView.TITLE, "id", packageName) == 0 || a(resources, FirebaseAnalytics.Param.CONTENT, "id", packageName) == 0) ? false : true;
    }

    public ez b(String str) {
        if (b() && !TextUtils.isEmpty(str)) {
            try {
                this.a = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m538a("parse colorful notification bg color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.fa
    protected String b() {
        return "notification_colorful_copy";
    }

    public ez c(String str) {
        if (b() && !TextUtils.isEmpty(str)) {
            try {
                this.c = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m538a("parse colorful notification image text color error");
            }
        }
        return this;
    }
}
