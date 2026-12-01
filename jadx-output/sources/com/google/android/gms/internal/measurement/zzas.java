package com.google.android.gms.internal.measurement;

import com.google.common.base.Ascii;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.0.2 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzas implements zzaq, Iterable<zzaq> {
    private final String zza;

    public final int hashCode() {
        return this.zza.hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:102:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:105:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:106:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:113:0x0206  */
    /* JADX WARN: Code duplicated, block: B:116:0x020d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0215  */
    /* JADX WARN: Code duplicated, block: B:120:0x0225  */
    /* JADX WARN: Code duplicated, block: B:121:0x022e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0247  */
    /* JADX WARN: Code duplicated, block: B:128:0x026e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0286  */
    /* JADX WARN: Code duplicated, block: B:132:0x029c  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x02af  */
    /* JADX WARN: Code duplicated, block: B:138:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:141:0x0302  */
    /* JADX WARN: Code duplicated, block: B:143:0x0314  */
    /* JADX WARN: Code duplicated, block: B:144:0x032d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0335  */
    /* JADX WARN: Code duplicated, block: B:148:0x034d  */
    /* JADX WARN: Code duplicated, block: B:151:0x037c  */
    /* JADX WARN: Code duplicated, block: B:153:0x038e  */
    /* JADX WARN: Code duplicated, block: B:155:0x039a  */
    /* JADX WARN: Code duplicated, block: B:157:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:158:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:160:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:161:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:164:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:166:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:173:0x040f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0416  */
    /* JADX WARN: Code duplicated, block: B:178:0x041a A[LOOP:0: B:177:0x0418->B:178:0x041a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:181:0x042d  */
    /* JADX WARN: Code duplicated, block: B:183:0x043f  */
    /* JADX WARN: Code duplicated, block: B:184:0x0453  */
    /* JADX WARN: Code duplicated, block: B:187:0x045c  */
    /* JADX WARN: Code duplicated, block: B:188:0x0467  */
    /* JADX WARN: Code duplicated, block: B:191:0x0478  */
    /* JADX WARN: Code duplicated, block: B:192:0x048b  */
    /* JADX WARN: Code duplicated, block: B:195:0x0498  */
    /* JADX WARN: Code duplicated, block: B:196:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:199:0x04be  */
    /* JADX WARN: Code duplicated, block: B:201:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:202:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:205:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:207:0x0505  */
    /* JADX WARN: Code duplicated, block: B:209:0x0508  */
    /* JADX WARN: Code duplicated, block: B:211:0x051c  */
    /* JADX WARN: Code duplicated, block: B:213:0x0532  */
    /* JADX WARN: Code duplicated, block: B:215:0x0544  */
    /* JADX WARN: Code duplicated, block: B:216:0x054b  */
    /* JADX WARN: Code duplicated, block: B:219:0x0561  */
    /* JADX WARN: Code duplicated, block: B:220:0x0564  */
    /* JADX WARN: Code duplicated, block: B:223:0x057d  */
    /* JADX WARN: Code duplicated, block: B:224:0x0580  */
    /* JADX WARN: Code duplicated, block: B:227:0x0594  */
    /* JADX WARN: Code duplicated, block: B:229:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:231:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:232:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:235:0x05de  */
    /* JADX WARN: Code duplicated, block: B:237:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:239:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:241:0x0610  */
    /* JADX WARN: Code duplicated, block: B:243:0x061c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:244:0x061d  */
    /* JADX WARN: Code duplicated, block: B:247:0x062b A[LOOP:1: B:245:0x0625->B:247:0x062b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:250:0x0649  */
    /* JADX WARN: Code duplicated, block: B:252:0x0659  */
    /* JADX WARN: Code duplicated, block: B:253:0x0672  */
    /* JADX WARN: Code duplicated, block: B:263:0x068f  */
    /* JADX WARN: Code duplicated, block: B:265:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:267:0x06af  */
    /* JADX WARN: Code duplicated, block: B:269:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:271:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:284:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5 A[PHI: r4
      0x00c5: PHI (r4v74 java.lang.String) = 
      (r4v5 java.lang.String)
      (r4v6 java.lang.String)
      (r4v7 java.lang.String)
      (r4v9 java.lang.String)
      (r4v11 java.lang.String)
      (r4v13 java.lang.String)
      (r4v15 java.lang.String)
      (r4v17 java.lang.String)
      (r4v20 java.lang.String)
      (r4v22 java.lang.String)
      (r4v24 java.lang.String)
      (r4v26 java.lang.String)
      (r4v28 java.lang.String)
      (r4v30 java.lang.String)
      (r4v32 java.lang.String)
      (r4v75 java.lang.String)
     binds: [B:103:0x01d9, B:99:0x01c8, B:296:?, B:295:?, B:294:?, B:293:?, B:292:?, B:291:?, B:290:?, B:289:?, B:288:?, B:287:?, B:286:?, B:285:?, B:284:?, B:43:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:58:0x0103  */
    /* JADX WARN: Code duplicated, block: B:61:0x010a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0115  */
    /* JADX WARN: Code duplicated, block: B:65:0x011c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0127  */
    /* JADX WARN: Code duplicated, block: B:69:0x012e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0139  */
    /* JADX WARN: Code duplicated, block: B:73:0x0142  */
    /* JADX WARN: Code duplicated, block: B:74:0x014e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0156  */
    /* JADX WARN: Code duplicated, block: B:78:0x0162  */
    /* JADX WARN: Code duplicated, block: B:81:0x016a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0176  */
    /* JADX WARN: Code duplicated, block: B:85:0x017e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0189  */
    /* JADX WARN: Code duplicated, block: B:89:0x0191  */
    /* JADX WARN: Code duplicated, block: B:90:0x019c  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01af  */
    /* JADX WARN: Code duplicated, block: B:97:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c2  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzaq
    public final zzaq zza(String str, zzh zzhVar, List<zzaq> list) {
        String str2;
        String str3;
        byte b;
        String str4;
        String str5;
        String str6;
        String str7;
        zzaq zzaqVarZza;
        double dDoubleValue;
        int i;
        int iZza;
        StringBuilder sb;
        int i2;
        String strZzf;
        Matcher matcher;
        String strZzf2;
        double dDoubleValue2;
        double dZza;
        String strZzf3;
        Matcher matcher2;
        String str8;
        double dDoubleValue3;
        double dZza2;
        double dMin;
        double length;
        double dZza3;
        double dMin2;
        String str9;
        ArrayList arrayList;
        String strZzf4;
        long jZzc;
        String[] strArrSplit;
        int length2;
        int i3;
        String str10;
        int iZza2;
        int length3;
        String strZzf5;
        zzaq zzaqVarZza2;
        String str11;
        int iIndexOf;
        zzh zzhVar2;
        String strZzf6;
        if (!"charAt".equals(str) && !"concat".equals(str) && !"hasOwnProperty".equals(str) && !"indexOf".equals(str) && !"lastIndexOf".equals(str) && !"match".equals(str) && !"replace".equals(str) && !FirebaseAnalytics.Event.SEARCH.equals(str) && !"slice".equals(str) && !"split".equals(str) && !"substring".equals(str) && !"toLowerCase".equals(str) && !"toLocaleLowerCase".equals(str) && !"toString".equals(str)) {
            str3 = "toUpperCase";
            str2 = "toLocaleUpperCase";
            if (!str3.equals(str) && !str2.equals(str)) {
                if (!"trim".equals(str)) {
                    throw new IllegalArgumentException(String.format("%s is not a String function", str));
                }
            }
            str.hashCode();
            b = -1;
            switch (str.hashCode()) {
                case -1789698943:
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    str7 = "toLocaleLowerCase";
                    if (str.equals(str5)) {
                        b = 0;
                    }
                    break;
                case -1776922004:
                    str4 = "charAt";
                    str6 = "toString";
                    str5 = r4;
                    if (str.equals(str6)) {
                        b = 1;
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                case -1464939364:
                    str4 = "charAt";
                    if (str.equals("toLocaleLowerCase")) {
                        str5 = r4;
                        str6 = "toString";
                        b = 2;
                    } else {
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                case -1361633751:
                    str4 = "charAt";
                    if (str.equals(str4)) {
                        str5 = r4;
                        str6 = "toString";
                        b = 3;
                    } else {
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                case -1354795244:
                    if (!str.equals("concat")) {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                        b = 4;
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                case -1137582698:
                    if (!str.equals("toLowerCase")) {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                        b = 5;
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                case -906336856:
                    if (!str.equals(FirebaseAnalytics.Event.SEARCH)) {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                        b = 6;
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                case -726908483:
                    if (!str.equals(str2)) {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                        b = 7;
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                case -467511597:
                    if (!str.equals("lastIndexOf")) {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                        b = 8;
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                case -399551817:
                    if (!str.equals(str3)) {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                        b = 9;
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                case 3568674:
                    if (!str.equals("trim")) {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                        b = 10;
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                case 103668165:
                    if (!str.equals("match")) {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                        b = 11;
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                case 109526418:
                    if (!str.equals("slice")) {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                        b = 12;
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                case 109648666:
                    if (!str.equals("split")) {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                        b = 13;
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                case 530542161:
                    if (!str.equals("substring")) {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                        b = 14;
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                case 1094496948:
                    if (!str.equals("replace")) {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                        b = Ascii.SI;
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                case 1943291465:
                    if (!str.equals("indexOf")) {
                        str4 = "charAt";
                        str5 = "hasOwnProperty";
                        str6 = "toString";
                    } else {
                        str4 = "charAt";
                        str5 = r4;
                        str6 = "toString";
                        b = Ascii.DLE;
                    }
                    str7 = "toLocaleLowerCase";
                    break;
                default:
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                    str7 = "toLocaleLowerCase";
                    break;
            }
            switch (b) {
                case 0:
                    zzg.zza(str5, 1, list);
                    String str12 = this.zza;
                    zzaqVarZza = zzhVar.zza(list.get(0));
                    if ("length".equals(zzaqVarZza.zzf())) {
                        return zzag.zzh;
                    }
                    dDoubleValue = zzaqVarZza.zze().doubleValue();
                    if (dDoubleValue != Math.floor(dDoubleValue) && (i = (int) dDoubleValue) >= 0 && i < str12.length()) {
                        return zzag.zzh;
                    }
                    return zzag.zzi;
                case 1:
                    zzg.zza(str6, 0, list);
                    return this;
                case 2:
                    zzg.zza(str7, 0, list);
                    return new zzas(this.zza.toLowerCase());
                case 3:
                    zzg.zzc(str4, 1, list);
                    if (list.isEmpty()) {
                        iZza = 0;
                    } else {
                        iZza = (int) zzg.zza(zzhVar.zza(list.get(0)).zze().doubleValue());
                    }
                    String str13 = this.zza;
                    if (iZza >= 0 || iZza >= str13.length()) {
                        return zzaq.zzj;
                    }
                    return new zzas(String.valueOf(str13.charAt(iZza)));
                case 4:
                    if (list.isEmpty()) {
                        return this;
                    }
                    sb = new StringBuilder(this.zza);
                    for (i2 = 0; i2 < list.size(); i2++) {
                        sb.append(zzhVar.zza(list.get(i2)).zzf());
                    }
                    return new zzas(sb.toString());
                case 5:
                    zzg.zza("toLowerCase", 0, list);
                    return new zzas(this.zza.toLowerCase(Locale.ENGLISH));
                case 6:
                    zzg.zzc(FirebaseAnalytics.Event.SEARCH, 1, list);
                    if (!list.isEmpty()) {
                        strZzf = zzhVar.zza(list.get(0)).zzf();
                    } else {
                        strZzf = zzaq.zzc.zzf();
                    }
                    matcher = Pattern.compile(strZzf).matcher(this.zza);
                    if (matcher.find()) {
                        return new zzai(Double.valueOf(matcher.start()));
                    }
                    return new zzai(Double.valueOf(-1.0d));
                case 7:
                    zzg.zza(str2, 0, list);
                    return new zzas(this.zza.toUpperCase());
                case 8:
                    zzg.zzc("lastIndexOf", 2, list);
                    String str14 = this.zza;
                    if (list.size() <= 0) {
                        strZzf2 = zzaq.zzc.zzf();
                    } else {
                        strZzf2 = zzhVar.zza(list.get(0)).zzf();
                    }
                    if (list.size() < 2) {
                        dDoubleValue2 = Double.NaN;
                    } else {
                        dDoubleValue2 = zzhVar.zza(list.get(1)).zze().doubleValue();
                    }
                    if (Double.isNaN(dDoubleValue2)) {
                        dZza = Double.POSITIVE_INFINITY;
                    } else {
                        dZza = zzg.zza(dDoubleValue2);
                    }
                    return new zzai(Double.valueOf(str14.lastIndexOf(strZzf2, (int) dZza)));
                case 9:
                    zzg.zza(str3, 0, list);
                    return new zzas(this.zza.toUpperCase(Locale.ENGLISH));
                case 10:
                    zzg.zza(str3, 0, list);
                    return new zzas(this.zza.trim());
                case 11:
                    zzg.zzc("match", 1, list);
                    String str15 = this.zza;
                    if (list.size() <= 0) {
                        strZzf3 = "";
                    } else {
                        strZzf3 = zzhVar.zza(list.get(0)).zzf();
                    }
                    matcher2 = Pattern.compile(strZzf3).matcher(str15);
                    if (matcher2.find()) {
                        return new zzaf(new zzas(matcher2.group()));
                    }
                    return zzaq.zzd;
                case 12:
                    zzg.zzc("slice", 2, list);
                    str8 = this.zza;
                    if (list.isEmpty()) {
                        dDoubleValue3 = 0.0d;
                    } else {
                        dDoubleValue3 = zzhVar.zza(list.get(0)).zze().doubleValue();
                    }
                    dZza2 = zzg.zza(dDoubleValue3);
                    if (dZza2 < 0.0d) {
                        dMin = Math.max(((double) str8.length()) + dZza2, 0.0d);
                    } else {
                        dMin = Math.min(dZza2, str8.length());
                    }
                    int i4 = (int) dMin;
                    if (list.size() > 1) {
                        length = zzhVar.zza(list.get(1)).zze().doubleValue();
                    } else {
                        length = str8.length();
                    }
                    dZza3 = zzg.zza(length);
                    if (dZza3 < 0.0d) {
                        dMin2 = Math.max(((double) str8.length()) + dZza3, 0.0d);
                    } else {
                        dMin2 = Math.min(dZza3, str8.length());
                    }
                    return new zzas(str8.substring(i4, Math.max(0, ((int) dMin2) - i4) + i4));
                case 13:
                    zzg.zzc("split", 2, list);
                    str9 = this.zza;
                    if (str9.length() == 0) {
                        return new zzaf(this);
                    }
                    arrayList = new ArrayList();
                    if (list.isEmpty()) {
                        arrayList.add(this);
                    } else {
                        strZzf4 = zzhVar.zza(list.get(0)).zzf();
                        if (list.size() > 1) {
                            jZzc = zzg.zzc(zzhVar.zza(list.get(1)).zze().doubleValue());
                        } else {
                            jZzc = 2147483647L;
                        }
                        if (jZzc == 0) {
                            return new zzaf();
                        }
                        strArrSplit = str9.split(Pattern.quote(strZzf4), ((int) jZzc) + 1);
                        length2 = strArrSplit.length;
                        if (strZzf4.isEmpty() || strArrSplit.length <= 0) {
                            i3 = 0;
                        } else {
                            boolean zIsEmpty = strArrSplit[0].isEmpty();
                            i3 = zIsEmpty;
                            if (strArrSplit[strArrSplit.length - 1].isEmpty()) {
                                length2 = strArrSplit.length - 1;
                                i3 = zIsEmpty;
                            }
                        }
                        if (strArrSplit.length > jZzc) {
                            length2--;
                        }
                        while (i3 < length2) {
                            arrayList.add(new zzas(strArrSplit[i3]));
                            i3++;
                        }
                    }
                    return new zzaf(arrayList);
                case 14:
                    zzg.zzc("substring", 2, list);
                    str10 = this.zza;
                    if (list.isEmpty()) {
                        iZza2 = 0;
                    } else {
                        iZza2 = (int) zzg.zza(zzhVar.zza(list.get(0)).zze().doubleValue());
                    }
                    if (list.size() > 1) {
                        length3 = (int) zzg.zza(zzhVar.zza(list.get(1)).zze().doubleValue());
                    } else {
                        length3 = str10.length();
                    }
                    int iMin = Math.min(Math.max(iZza2, 0), str10.length());
                    int iMin2 = Math.min(Math.max(length3, 0), str10.length());
                    return new zzas(str10.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
                case 15:
                    zzg.zzc("replace", 2, list);
                    strZzf5 = zzaq.zzc.zzf();
                    zzaqVarZza2 = zzaq.zzc;
                    if (!list.isEmpty()) {
                        strZzf5 = zzhVar.zza(list.get(0)).zzf();
                        if (list.size() > 1) {
                            zzaqVarZza2 = zzhVar.zza(list.get(1));
                        }
                    }
                    str11 = this.zza;
                    iIndexOf = str11.indexOf(strZzf5);
                    if (iIndexOf < 0) {
                        return this;
                    }
                    if (zzaqVarZza2 instanceof zzal) {
                        zzaqVarZza2 = ((zzal) zzaqVarZza2).zza(zzhVar, Arrays.asList(new zzas(strZzf5), new zzai(Double.valueOf(iIndexOf)), this));
                    }
                    return new zzas(str11.substring(0, iIndexOf) + zzaqVarZza2.zzf() + str11.substring(iIndexOf + strZzf5.length()));
                case 16:
                    zzg.zzc("indexOf", 2, list);
                    String str16 = this.zza;
                    if (list.size() <= 0) {
                        strZzf6 = zzaq.zzc.zzf();
                        zzhVar2 = zzhVar;
                    } else {
                        zzhVar2 = zzhVar;
                        strZzf6 = zzhVar2.zza(list.get(0)).zzf();
                    }
                    return new zzai(Double.valueOf(str16.indexOf(strZzf6, (int) zzg.zza(list.size() >= 2 ? zzhVar2.zza(list.get(1)).zze().doubleValue() : 0.0d))));
                default:
                    throw new IllegalArgumentException("Command not supported");
            }
        }
        str2 = "toLocaleUpperCase";
        str3 = "toUpperCase";
        str.hashCode();
        b = -1;
        switch (str.hashCode()) {
            case -1789698943:
                str4 = "charAt";
                str5 = r4;
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                if (str.equals(str5)) {
                    b = 0;
                }
                break;
            case -1776922004:
                str4 = "charAt";
                str6 = "toString";
                str5 = r4;
                if (str.equals(str6)) {
                    b = 1;
                }
                str7 = "toLocaleLowerCase";
                break;
            case -1464939364:
                str4 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str5 = r4;
                    str6 = "toString";
                    b = 2;
                }
                str7 = "toLocaleLowerCase";
                break;
            case -1361633751:
                str4 = "charAt";
                if (str.equals(str4)) {
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str5 = r4;
                    str6 = "toString";
                    b = 3;
                }
                str7 = "toLocaleLowerCase";
                break;
            case -1354795244:
                if (!str.equals("concat")) {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    b = 4;
                }
                str7 = "toLocaleLowerCase";
                break;
            case -1137582698:
                if (!str.equals("toLowerCase")) {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    b = 5;
                }
                str7 = "toLocaleLowerCase";
                break;
            case -906336856:
                if (!str.equals(FirebaseAnalytics.Event.SEARCH)) {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    b = 6;
                }
                str7 = "toLocaleLowerCase";
                break;
            case -726908483:
                if (!str.equals(str2)) {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    b = 7;
                }
                str7 = "toLocaleLowerCase";
                break;
            case -467511597:
                if (!str.equals("lastIndexOf")) {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    b = 8;
                }
                str7 = "toLocaleLowerCase";
                break;
            case -399551817:
                if (!str.equals(str3)) {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    b = 9;
                }
                str7 = "toLocaleLowerCase";
                break;
            case 3568674:
                if (!str.equals("trim")) {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    b = 10;
                }
                str7 = "toLocaleLowerCase";
                break;
            case 103668165:
                if (!str.equals("match")) {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    b = 11;
                }
                str7 = "toLocaleLowerCase";
                break;
            case 109526418:
                if (!str.equals("slice")) {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    b = 12;
                }
                str7 = "toLocaleLowerCase";
                break;
            case 109648666:
                if (!str.equals("split")) {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    b = 13;
                }
                str7 = "toLocaleLowerCase";
                break;
            case 530542161:
                if (!str.equals("substring")) {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    b = 14;
                }
                str7 = "toLocaleLowerCase";
                break;
            case 1094496948:
                if (!str.equals("replace")) {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    b = Ascii.SI;
                }
                str7 = "toLocaleLowerCase";
                break;
            case 1943291465:
                if (!str.equals("indexOf")) {
                    str4 = "charAt";
                    str5 = "hasOwnProperty";
                    str6 = "toString";
                } else {
                    str4 = "charAt";
                    str5 = r4;
                    str6 = "toString";
                    b = Ascii.DLE;
                }
                str7 = "toLocaleLowerCase";
                break;
            default:
                str4 = "charAt";
                str5 = "hasOwnProperty";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                break;
        }
        switch (b) {
            case 0:
                zzg.zza(str5, 1, list);
                String str17 = this.zza;
                zzaqVarZza = zzhVar.zza(list.get(0));
                if ("length".equals(zzaqVarZza.zzf())) {
                    return zzag.zzh;
                }
                dDoubleValue = zzaqVarZza.zze().doubleValue();
                if (dDoubleValue != Math.floor(dDoubleValue)) {
                    break;
                }
                return zzag.zzi;
            case 1:
                zzg.zza(str6, 0, list);
                return this;
            case 2:
                zzg.zza(str7, 0, list);
                return new zzas(this.zza.toLowerCase());
            case 3:
                zzg.zzc(str4, 1, list);
                if (list.isEmpty()) {
                    iZza = (int) zzg.zza(zzhVar.zza(list.get(0)).zze().doubleValue());
                } else {
                    iZza = 0;
                }
                String str18 = this.zza;
                if (iZza >= 0) {
                    break;
                }
                return zzaq.zzj;
            case 4:
                if (list.isEmpty()) {
                    return this;
                }
                sb = new StringBuilder(this.zza);
                while (i2 < list.size()) {
                    sb.append(zzhVar.zza(list.get(i2)).zzf());
                }
                return new zzas(sb.toString());
            case 5:
                zzg.zza("toLowerCase", 0, list);
                return new zzas(this.zza.toLowerCase(Locale.ENGLISH));
            case 6:
                zzg.zzc(FirebaseAnalytics.Event.SEARCH, 1, list);
                if (!list.isEmpty()) {
                    strZzf = zzhVar.zza(list.get(0)).zzf();
                } else {
                    strZzf = zzaq.zzc.zzf();
                }
                matcher = Pattern.compile(strZzf).matcher(this.zza);
                if (matcher.find()) {
                    return new zzai(Double.valueOf(matcher.start()));
                }
                return new zzai(Double.valueOf(-1.0d));
            case 7:
                zzg.zza(str2, 0, list);
                return new zzas(this.zza.toUpperCase());
            case 8:
                zzg.zzc("lastIndexOf", 2, list);
                String str19 = this.zza;
                if (list.size() <= 0) {
                    strZzf2 = zzaq.zzc.zzf();
                } else {
                    strZzf2 = zzhVar.zza(list.get(0)).zzf();
                }
                if (list.size() < 2) {
                    dDoubleValue2 = Double.NaN;
                } else {
                    dDoubleValue2 = zzhVar.zza(list.get(1)).zze().doubleValue();
                }
                if (Double.isNaN(dDoubleValue2)) {
                    dZza = Double.POSITIVE_INFINITY;
                } else {
                    dZza = zzg.zza(dDoubleValue2);
                }
                return new zzai(Double.valueOf(str19.lastIndexOf(strZzf2, (int) dZza)));
            case 9:
                zzg.zza(str3, 0, list);
                return new zzas(this.zza.toUpperCase(Locale.ENGLISH));
            case 10:
                zzg.zza(str3, 0, list);
                return new zzas(this.zza.trim());
            case 11:
                zzg.zzc("match", 1, list);
                String str110 = this.zza;
                if (list.size() <= 0) {
                    strZzf3 = "";
                } else {
                    strZzf3 = zzhVar.zza(list.get(0)).zzf();
                }
                matcher2 = Pattern.compile(strZzf3).matcher(str110);
                if (matcher2.find()) {
                    return new zzaf(new zzas(matcher2.group()));
                }
                return zzaq.zzd;
            case 12:
                zzg.zzc("slice", 2, list);
                str8 = this.zza;
                if (list.isEmpty()) {
                    dDoubleValue3 = zzhVar.zza(list.get(0)).zze().doubleValue();
                } else {
                    dDoubleValue3 = 0.0d;
                }
                dZza2 = zzg.zza(dDoubleValue3);
                if (dZza2 < 0.0d) {
                    dMin = Math.max(((double) str8.length()) + dZza2, 0.0d);
                } else {
                    dMin = Math.min(dZza2, str8.length());
                }
                int i5 = (int) dMin;
                if (list.size() > 1) {
                    length = zzhVar.zza(list.get(1)).zze().doubleValue();
                } else {
                    length = str8.length();
                }
                dZza3 = zzg.zza(length);
                if (dZza3 < 0.0d) {
                    dMin2 = Math.max(((double) str8.length()) + dZza3, 0.0d);
                } else {
                    dMin2 = Math.min(dZza3, str8.length());
                }
                return new zzas(str8.substring(i5, Math.max(0, ((int) dMin2) - i5) + i5));
            case 13:
                zzg.zzc("split", 2, list);
                str9 = this.zza;
                if (str9.length() == 0) {
                    return new zzaf(this);
                }
                arrayList = new ArrayList();
                if (list.isEmpty()) {
                    arrayList.add(this);
                } else {
                    strZzf4 = zzhVar.zza(list.get(0)).zzf();
                    if (list.size() > 1) {
                        jZzc = zzg.zzc(zzhVar.zza(list.get(1)).zze().doubleValue());
                    } else {
                        jZzc = 2147483647L;
                    }
                    if (jZzc == 0) {
                        return new zzaf();
                    }
                    strArrSplit = str9.split(Pattern.quote(strZzf4), ((int) jZzc) + 1);
                    length2 = strArrSplit.length;
                    if (strZzf4.isEmpty()) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                    }
                    if (strArrSplit.length > jZzc) {
                        length2--;
                    }
                    while (i3 < length2) {
                        arrayList.add(new zzas(strArrSplit[i3]));
                        i3++;
                    }
                }
                return new zzaf(arrayList);
            case 14:
                zzg.zzc("substring", 2, list);
                str10 = this.zza;
                if (list.isEmpty()) {
                    iZza2 = (int) zzg.zza(zzhVar.zza(list.get(0)).zze().doubleValue());
                } else {
                    iZza2 = 0;
                }
                if (list.size() > 1) {
                    length3 = (int) zzg.zza(zzhVar.zza(list.get(1)).zze().doubleValue());
                } else {
                    length3 = str10.length();
                }
                int iMin3 = Math.min(Math.max(iZza2, 0), str10.length());
                int iMin4 = Math.min(Math.max(length3, 0), str10.length());
                return new zzas(str10.substring(Math.min(iMin3, iMin4), Math.max(iMin3, iMin4)));
            case 15:
                zzg.zzc("replace", 2, list);
                strZzf5 = zzaq.zzc.zzf();
                zzaqVarZza2 = zzaq.zzc;
                if (!list.isEmpty()) {
                    strZzf5 = zzhVar.zza(list.get(0)).zzf();
                    if (list.size() > 1) {
                        zzaqVarZza2 = zzhVar.zza(list.get(1));
                    }
                }
                str11 = this.zza;
                iIndexOf = str11.indexOf(strZzf5);
                if (iIndexOf < 0) {
                    return this;
                }
                if (zzaqVarZza2 instanceof zzal) {
                    zzaqVarZza2 = ((zzal) zzaqVarZza2).zza(zzhVar, Arrays.asList(new zzas(strZzf5), new zzai(Double.valueOf(iIndexOf)), this));
                }
                return new zzas(str11.substring(0, iIndexOf) + zzaqVarZza2.zzf() + str11.substring(iIndexOf + strZzf5.length()));
            case 16:
                zzg.zzc("indexOf", 2, list);
                String str111 = this.zza;
                if (list.size() <= 0) {
                    strZzf6 = zzaq.zzc.zzf();
                    zzhVar2 = zzhVar;
                } else {
                    zzhVar2 = zzhVar;
                    strZzf6 = zzhVar2.zza(list.get(0)).zzf();
                }
                return new zzai(Double.valueOf(str111.indexOf(strZzf6, (int) zzg.zza(list.size() >= 2 ? zzhVar2.zza(list.get(1)).zze().doubleValue() : 0.0d))));
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final zzaq zzc() {
        return new zzas(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final Boolean zzd() {
        return Boolean.valueOf(!this.zza.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final Double zze() {
        if (this.zza.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(this.zza);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final String zzf() {
        return this.zza;
    }

    public final String toString() {
        return "\"" + this.zza + "\"";
    }

    @Override // com.google.android.gms.internal.measurement.zzaq
    public final Iterator<zzaq> zzh() {
        return new zzav(this);
    }

    @Override // java.lang.Iterable
    public final Iterator<zzaq> iterator() {
        return new zzau(this);
    }

    public zzas(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.zza = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzas) {
            return this.zza.equals(((zzas) obj).zza);
        }
        return false;
    }
}
