package com.xiaomi.push;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.view.PointerIconCompat;
import com.bumptech.glide.load.Key;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class da {

    public static class a extends cz {
        public a() {
            super(1);
        }

        @Override // com.xiaomi.push.cz
        public String a(Context context, String str, List<bj> list) {
            URL url;
            if (list == null) {
                url = new URL(str);
            } else {
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                for (bj bjVar : list) {
                    builderBuildUpon.appendQueryParameter(bjVar.a(), bjVar.b());
                }
                url = new URL(builderBuildUpon.toString());
            }
            return bk.a(context, url);
        }
    }

    static int a(int i, int i2) {
        return (((i2 + 243) / 1448) * 132) + 1080 + i + i2;
    }

    static int a(int i, int i2, int i3) {
        return (((i2 + 200) / 1448) * 132) + PointerIconCompat.TYPE_COPY + i2 + i + i3;
    }

    private static int a(cz czVar, String str, List<bj> list, String str2) {
        if (czVar.a() == 1) {
            return a(str.length(), a(str2));
        }
        if (czVar.a() != 2) {
            return -1;
        }
        return a(str.length(), a(list), a(str2));
    }

    static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return str.getBytes(Key.STRING_CHARSET_NAME).length;
        } catch (UnsupportedEncodingException unused) {
            return 0;
        }
    }

    static int a(List<bj> list) {
        int length = 0;
        for (bj bjVar : list) {
            if (!TextUtils.isEmpty(bjVar.a())) {
                length += bjVar.a().length();
            }
            if (!TextUtils.isEmpty(bjVar.b())) {
                length += bjVar.b().length();
            }
        }
        return length * 2;
    }

    public static String a(Context context, String str, List<bj> list) {
        return a(context, str, list, new a(), true);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00aa A[Catch: MalformedURLException -> 0x00c3, TRY_ENTER, TryCatch #4 {MalformedURLException -> 0x00c3, blocks: (B:4:0x000f, B:6:0x0016, B:8:0x0020, B:11:0x0027, B:13:0x002d, B:14:0x0030, B:15:0x0035, B:17:0x003b, B:19:0x0044, B:21:0x004c, B:22:0x0050, B:25:0x0058, B:26:0x005c, B:29:0x0064, B:49:0x00aa, B:50:0x00bc, B:35:0x007e, B:37:0x008f), top: B:64:0x000f }] */
    public static String a(Context context, String str, List<bj> list, cz czVar, boolean z) {
        cs csVar;
        IOException iOException;
        String str2;
        String str3;
        if (bk.b(context)) {
            try {
                ArrayList<String> arrayList = new ArrayList<>();
                if (z) {
                    cs csVarM702a = cw.a().m702a(str);
                    if (csVarM702a != null) {
                        arrayList = csVarM702a.a(str);
                    }
                    csVar = csVarM702a;
                } else {
                    csVar = null;
                }
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
                String str4 = null;
                for (String str5 : arrayList) {
                    ArrayList arrayList2 = list != null ? new ArrayList(list) : null;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        if (!czVar.m711a(context, str5, (List<bj>) arrayList2)) {
                            return str4;
                        }
                        String strA = czVar.a(context, str5, (List<bj>) arrayList2);
                        try {
                            if (!TextUtils.isEmpty(strA)) {
                                if (csVar != null) {
                                    try {
                                        csVar.a(str5, System.currentTimeMillis() - jCurrentTimeMillis, a(czVar, str5, arrayList2, strA));
                                    } catch (IOException e) {
                                        iOException = e;
                                        str2 = strA;
                                    }
                                }
                                return strA;
                            }
                            if (csVar != null) {
                                str3 = strA;
                                try {
                                    csVar.a(str5, System.currentTimeMillis() - jCurrentTimeMillis, a(czVar, str5, arrayList2, strA), null);
                                } catch (IOException e2) {
                                    e = e2;
                                    String str6 = str3;
                                    iOException = e;
                                    str2 = str6;
                                    if (csVar != null) {
                                        csVar.a(str5, System.currentTimeMillis() - jCurrentTimeMillis, a(czVar, str5, arrayList2, str2), iOException);
                                    }
                                    iOException.printStackTrace();
                                    str4 = str2;
                                }
                            } else {
                                str3 = strA;
                            }
                            str4 = str3;
                        } catch (IOException e3) {
                            e = e3;
                            str3 = strA;
                        }
                        String str7 = str3;
                        iOException = e;
                        str2 = str7;
                    } catch (IOException e4) {
                        iOException = e4;
                        str2 = str4;
                    }
                    if (csVar != null) {
                        csVar.a(str5, System.currentTimeMillis() - jCurrentTimeMillis, a(czVar, str5, arrayList2, str2), iOException);
                    }
                    iOException.printStackTrace();
                    str4 = str2;
                }
                return str4;
            } catch (MalformedURLException e5) {
                e5.printStackTrace();
            }
        }
        return null;
    }
}
