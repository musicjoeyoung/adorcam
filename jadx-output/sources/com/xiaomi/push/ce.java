package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class ce extends cg {
    public ce(String str, String str2, String[] strArr, String str3) {
        super(str, str2, strArr, str3);
    }

    public static ce a(Context context, String str, int i) {
        com.xiaomi.channel.commonutils.logger.b.b("delete  messages when db size is too bigger");
        String strM687a = ck.a(context).m687a(str);
        if (TextUtils.isEmpty(strM687a)) {
            return null;
        }
        StringBuilder sb = new StringBuilder("rowDataId in (select ");
        sb.append("rowDataId from " + strM687a);
        sb.append(" order by createTimeStamp asc limit ?)");
        return new ce(str, sb.toString(), new String[]{String.valueOf(i)}, "a job build to delete history message");
    }

    private void a(long j) {
        if (this.f164a == null || this.f164a.length <= 0) {
            return;
        }
        this.f164a[0] = String.valueOf(j);
    }

    @Override // com.xiaomi.push.ck.a
    public void a(Context context, Object obj) {
        if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            long jA = cq.a(a());
            long j = cc.f147a;
            if (jA <= j) {
                com.xiaomi.channel.commonutils.logger.b.b("db size is suitable");
                return;
            }
            long j2 = (long) ((((jA - j) * 1.2d) / j) * jLongValue);
            a(j2);
            by.a(context).a("begin delete " + j2 + "noUpload messages , because db size is " + jA + "B");
            super.a(context, obj);
        }
    }
}
