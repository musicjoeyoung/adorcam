package com.xiaomi.push;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.view.ViewCompat;
import com.xm.adorcam.views.AlertView;

/* JADX INFO: loaded from: classes3.dex */
public class ex extends fa {
    private int a;
    private Bitmap b;
    private Bitmap c;

    public ex(Context context, String str) {
        super(context, str);
        this.a = 16777216;
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a */
    public ex setLargeIcon(Bitmap bitmap) {
        if (b() && bitmap != null) {
            if (bitmap.getWidth() != 984 || 184 > bitmap.getHeight() || bitmap.getHeight() > 1678) {
                com.xiaomi.channel.commonutils.logger.b.m538a("colorful notification banner image resolution error, must belong to [984*184, 984*1678]");
            } else {
                this.b = bitmap;
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.ey
    /* JADX INFO: renamed from: a */
    public ex mo826a(String str) {
        if (b() && !TextUtils.isEmpty(str)) {
            try {
                this.a = Color.parseColor(str);
            } catch (Exception unused) {
                com.xiaomi.channel.commonutils.logger.b.m538a("parse banner notification image text color error");
            }
        }
        return this;
    }

    @Override // com.xiaomi.push.fa, android.app.Notification.Builder
    /* JADX INFO: renamed from: a */
    public fa setLargeIcon(Bitmap bitmap) {
        return this;
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a */
    protected String mo831a() {
        return "notification_banner";
    }

    @Override // com.xiaomi.push.fa, com.xiaomi.push.ey
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo824a() {
        RemoteViews remoteViewsA;
        Bitmap bitmapA;
        if (!b() || this.b == null) {
            b();
            return;
        }
        super.mo824a();
        Resources resources = mo831a().getResources();
        String packageName = mo831a().getPackageName();
        int iA = a(resources, "bg", "id", packageName);
        if (m.a(mo831a()) >= 10) {
            remoteViewsA = mo831a();
            bitmapA = a(this.b, 30.0f);
        } else {
            remoteViewsA = mo831a();
            bitmapA = this.b;
        }
        remoteViewsA.setImageViewBitmap(iA, bitmapA);
        int iA2 = a(resources, "icon", "id", packageName);
        if (this.c != null) {
            mo831a().setImageViewBitmap(iA2, this.c);
        } else {
            a(iA2);
        }
        int iA3 = a(resources, AlertView.TITLE, "id", packageName);
        mo831a().setTextViewText(iA3, this.f318a);
        if (this.f321a != null && this.a == 16777216) {
            mo826a(this.f321a.get("notification_image_text_color"));
        }
        RemoteViews remoteViewsA2 = mo831a();
        int i = this.a;
        remoteViewsA2.setTextColor(iA3, (i == 16777216 || !a(i)) ? -1 : ViewCompat.MEASURED_STATE_MASK);
        setCustomContentView(mo831a());
        Bundle bundle = new Bundle();
        bundle.putBoolean("miui.customHeight", true);
        addExtras(bundle);
    }

    @Override // com.xiaomi.push.fa
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected boolean mo825a() {
        if (!m.m1116a()) {
            return false;
        }
        Resources resources = mo831a().getResources();
        String packageName = mo831a().getPackageName();
        return (a(mo831a().getResources(), "bg", "id", mo831a().getPackageName()) == 0 || a(resources, "icon", "id", packageName) == 0 || a(resources, AlertView.TITLE, "id", packageName) == 0 || m.a(mo831a()) < 9) ? false : true;
    }

    public ex b(Bitmap bitmap) {
        if (b() && bitmap != null) {
            this.c = bitmap;
        }
        return this;
    }

    @Override // com.xiaomi.push.fa
    protected String b() {
        return null;
    }
}
