package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public class jp {
    private static int a = Integer.MAX_VALUE;

    public static void a(jm jmVar, byte b) {
        a(jmVar, b, a);
    }

    public static void a(jm jmVar, byte b, int i) throws jg {
        if (i <= 0) {
            throw new jg("Maximum skip depth exceeded");
        }
        int i2 = 0;
        switch (b) {
            case 2:
                jmVar.mo1110a();
                return;
            case 3:
                jmVar.a();
                return;
            case 4:
                jmVar.mo1097a();
                return;
            case 5:
            case 7:
            case 9:
            default:
                return;
            case 6:
                jmVar.mo1107a();
                return;
            case 8:
                jmVar.mo1098a();
                return;
            case 10:
                jmVar.mo1099a();
                return;
            case 11:
                jmVar.mo1106a();
                return;
            case 12:
                jmVar.mo1104a();
                while (true) {
                    jj jjVarMo1100a = jmVar.mo1100a();
                    if (jjVarMo1100a.a == 0) {
                        jmVar.f();
                        return;
                    } else {
                        a(jmVar, jjVarMo1100a.a, i - 1);
                        jmVar.g();
                    }
                }
                break;
            case 13:
                jl jlVarMo1102a = jmVar.mo1102a();
                while (i2 < jlVarMo1102a.f806a) {
                    int i3 = i - 1;
                    a(jmVar, jlVarMo1102a.a, i3);
                    a(jmVar, jlVarMo1102a.b, i3);
                    i2++;
                }
                jmVar.h();
                return;
            case 14:
                jq jqVarMo1103a = jmVar.mo1103a();
                while (i2 < jqVarMo1103a.f807a) {
                    a(jmVar, jqVarMo1103a.a, i - 1);
                    i2++;
                }
                jmVar.j();
                return;
            case 15:
                jk jkVarMo1101a = jmVar.mo1101a();
                while (i2 < jkVarMo1101a.f805a) {
                    a(jmVar, jkVarMo1101a.a, i - 1);
                    i2++;
                }
                jmVar.i();
                return;
        }
    }
}
