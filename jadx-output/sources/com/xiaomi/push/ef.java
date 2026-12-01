package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class ef {

    public static final class a extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f241a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f243b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f245c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f247d;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private boolean f249e;

        /* JADX INFO: renamed from: f, reason: collision with other field name */
        private boolean f250f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean k;
        private int a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private long f239a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f240a = "";

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private String f242b = "";

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private String f244c = "";

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private String f246d = "";

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private String f248e = "";
        private int b = 1;
        private int c = 0;
        private int d = 0;
        private String f = "";
        private int e = -1;

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.e < 0) {
                b();
            }
            return this.e;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public long m746a() {
            return this.f239a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public a m747a() {
            this.f250f = false;
            this.f246d = "";
            return this;
        }

        public a a(int i) {
            this.f241a = true;
            this.a = i;
            return this;
        }

        public a a(long j) {
            this.f243b = true;
            this.f239a = j;
            return this;
        }

        @Override // com.xiaomi.push.e
        public a a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM625a = bVar.m625a();
                switch (iM625a) {
                    case 0:
                        return this;
                    case 8:
                        a(bVar.m634b());
                        break;
                    case 16:
                        a(bVar.m635b());
                        break;
                    case 26:
                        a(bVar.m628a());
                        break;
                    case 34:
                        b(bVar.m628a());
                        break;
                    case 42:
                        c(bVar.m628a());
                        break;
                    case 50:
                        d(bVar.m628a());
                        break;
                    case 58:
                        e(bVar.m628a());
                        break;
                    case 64:
                        b(bVar.m634b());
                        break;
                    case 72:
                        c(bVar.m634b());
                        break;
                    case 80:
                        d(bVar.m634b());
                        break;
                    case 90:
                        f(bVar.m628a());
                        break;
                    default:
                        if (!a(bVar, iM625a)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }

        public a a(String str) {
            this.f245c = true;
            this.f240a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m748a() {
            return this.f240a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m749a()) {
                cVar.m668a(1, c());
            }
            if (m751b()) {
                cVar.m682b(2, m746a());
            }
            if (m753c()) {
                cVar.m672a(3, m748a());
            }
            if (m755d()) {
                cVar.m672a(4, m750b());
            }
            if (m757e()) {
                cVar.m672a(5, m752c());
            }
            if (m759f()) {
                cVar.m672a(6, m754d());
            }
            if (g()) {
                cVar.m672a(7, m756e());
            }
            if (h()) {
                cVar.m668a(8, d());
            }
            if (i()) {
                cVar.m668a(9, e());
            }
            if (j()) {
                cVar.m668a(10, f());
            }
            if (k()) {
                cVar.m672a(11, m758f());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m749a() {
            return this.f241a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m749a() ? com.xiaomi.push.c.a(1, c()) : 0;
            if (m751b()) {
                iA += com.xiaomi.push.c.b(2, m746a());
            }
            if (m753c()) {
                iA += com.xiaomi.push.c.a(3, m748a());
            }
            if (m755d()) {
                iA += com.xiaomi.push.c.a(4, m750b());
            }
            if (m757e()) {
                iA += com.xiaomi.push.c.a(5, m752c());
            }
            if (m759f()) {
                iA += com.xiaomi.push.c.a(6, m754d());
            }
            if (g()) {
                iA += com.xiaomi.push.c.a(7, m756e());
            }
            if (h()) {
                iA += com.xiaomi.push.c.a(8, d());
            }
            if (i()) {
                iA += com.xiaomi.push.c.a(9, e());
            }
            if (j()) {
                iA += com.xiaomi.push.c.a(10, f());
            }
            if (k()) {
                iA += com.xiaomi.push.c.a(11, m758f());
            }
            this.e = iA;
            return iA;
        }

        public a b(int i) {
            this.h = true;
            this.b = i;
            return this;
        }

        public a b(String str) {
            this.f247d = true;
            this.f242b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m750b() {
            return this.f242b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m751b() {
            return this.f243b;
        }

        public int c() {
            return this.a;
        }

        public a c(int i) {
            this.i = true;
            this.c = i;
            return this;
        }

        public a c(String str) {
            this.f249e = true;
            this.f244c = str;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public String m752c() {
            return this.f244c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m753c() {
            return this.f245c;
        }

        public int d() {
            return this.b;
        }

        public a d(int i) {
            this.j = true;
            this.d = i;
            return this;
        }

        public a d(String str) {
            this.f250f = true;
            this.f246d = str;
            return this;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public String m754d() {
            return this.f246d;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m755d() {
            return this.f247d;
        }

        public int e() {
            return this.c;
        }

        public a e(String str) {
            this.g = true;
            this.f248e = str;
            return this;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public String m756e() {
            return this.f248e;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m757e() {
            return this.f249e;
        }

        public int f() {
            return this.d;
        }

        public a f(String str) {
            this.k = true;
            this.f = str;
            return this;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public String m758f() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public boolean m759f() {
            return this.f250f;
        }

        public boolean g() {
            return this.g;
        }

        public boolean h() {
            return this.h;
        }

        public boolean i() {
            return this.i;
        }

        public boolean j() {
            return this.j;
        }

        public boolean k() {
            return this.k;
        }
    }

    public static final class b extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f251a;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f253c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f254d;
        private boolean e;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f252b = false;
        private int a = 0;
        private int b = 0;
        private int c = 0;
        private int d = -1;

        public static b a(byte[] bArr) {
            return (b) new b().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.d < 0) {
                b();
            }
            return this.d;
        }

        public b a(int i) {
            this.f253c = true;
            this.a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public b a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM625a = bVar.m625a();
                if (iM625a == 0) {
                    return this;
                }
                if (iM625a == 8) {
                    a(bVar.m631a());
                } else if (iM625a == 24) {
                    a(bVar.m634b());
                } else if (iM625a == 32) {
                    b(bVar.m634b());
                } else if (iM625a == 40) {
                    c(bVar.m634b());
                } else if (!a(bVar, iM625a)) {
                    return this;
                }
            }
        }

        public b a(boolean z) {
            this.f251a = true;
            this.f252b = z;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m761b()) {
                cVar.m673a(1, m760a());
            }
            if (m762c()) {
                cVar.m668a(3, c());
            }
            if (m763d()) {
                cVar.m668a(4, d());
            }
            if (m764e()) {
                cVar.m668a(5, e());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m760a() {
            return this.f252b;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m761b() ? com.xiaomi.push.c.a(1, m760a()) : 0;
            if (m762c()) {
                iA += com.xiaomi.push.c.a(3, c());
            }
            if (m763d()) {
                iA += com.xiaomi.push.c.a(4, d());
            }
            if (m764e()) {
                iA += com.xiaomi.push.c.a(5, e());
            }
            this.d = iA;
            return iA;
        }

        public b b(int i) {
            this.f254d = true;
            this.b = i;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m761b() {
            return this.f251a;
        }

        public int c() {
            return this.a;
        }

        public b c(int i) {
            this.e = true;
            this.c = i;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m762c() {
            return this.f253c;
        }

        public int d() {
            return this.b;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m763d() {
            return this.f254d;
        }

        public int e() {
            return this.c;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m764e() {
            return this.e;
        }
    }

    public static final class c extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f256a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f257b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f258c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f259d;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private boolean f260e;

        /* JADX INFO: renamed from: f, reason: collision with other field name */
        private boolean f261f;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f255a = "";
        private String b = "";
        private String c = "";
        private String d = "";
        private String e = "";
        private String f = "";
        private int a = -1;

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public c a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM625a = bVar.m625a();
                if (iM625a == 0) {
                    return this;
                }
                if (iM625a == 10) {
                    a(bVar.m628a());
                } else if (iM625a == 18) {
                    b(bVar.m628a());
                } else if (iM625a == 26) {
                    c(bVar.m628a());
                } else if (iM625a == 34) {
                    d(bVar.m628a());
                } else if (iM625a == 42) {
                    e(bVar.m628a());
                } else if (iM625a == 50) {
                    f(bVar.m628a());
                } else if (!a(bVar, iM625a)) {
                    return this;
                }
            }
        }

        public c a(String str) {
            this.f256a = true;
            this.f255a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m765a() {
            return this.f255a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m766a()) {
                cVar.m672a(1, m765a());
            }
            if (m768b()) {
                cVar.m672a(2, m767b());
            }
            if (m769c()) {
                cVar.m672a(3, c());
            }
            if (m770d()) {
                cVar.m672a(4, d());
            }
            if (m771e()) {
                cVar.m672a(5, e());
            }
            if (m772f()) {
                cVar.m672a(6, f());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m766a() {
            return this.f256a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m766a() ? com.xiaomi.push.c.a(1, m765a()) : 0;
            if (m768b()) {
                iA += com.xiaomi.push.c.a(2, m767b());
            }
            if (m769c()) {
                iA += com.xiaomi.push.c.a(3, c());
            }
            if (m770d()) {
                iA += com.xiaomi.push.c.a(4, d());
            }
            if (m771e()) {
                iA += com.xiaomi.push.c.a(5, e());
            }
            if (m772f()) {
                iA += com.xiaomi.push.c.a(6, f());
            }
            this.a = iA;
            return iA;
        }

        public c b(String str) {
            this.f257b = true;
            this.b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m767b() {
            return this.b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m768b() {
            return this.f257b;
        }

        public c c(String str) {
            this.f258c = true;
            this.c = str;
            return this;
        }

        public String c() {
            return this.c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m769c() {
            return this.f258c;
        }

        public c d(String str) {
            this.f259d = true;
            this.d = str;
            return this;
        }

        public String d() {
            return this.d;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m770d() {
            return this.f259d;
        }

        public c e(String str) {
            this.f260e = true;
            this.e = str;
            return this;
        }

        public String e() {
            return this.e;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m771e() {
            return this.f260e;
        }

        public c f(String str) {
            this.f261f = true;
            this.f = str;
            return this;
        }

        public String f() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public boolean m772f() {
            return this.f261f;
        }
    }

    public static final class d extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f263a;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f265c;
        private boolean d;
        private boolean e;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f264b = false;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f262a = "";
        private String b = "";
        private String c = "";
        private int a = -1;

        public static d a(byte[] bArr) {
            return (d) new d().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public d a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM625a = bVar.m625a();
                if (iM625a == 0) {
                    return this;
                }
                if (iM625a == 8) {
                    a(bVar.m631a());
                } else if (iM625a == 18) {
                    a(bVar.m628a());
                } else if (iM625a == 26) {
                    b(bVar.m628a());
                } else if (iM625a == 34) {
                    c(bVar.m628a());
                } else if (!a(bVar, iM625a)) {
                    return this;
                }
            }
        }

        public d a(String str) {
            this.f265c = true;
            this.f262a = str;
            return this;
        }

        public d a(boolean z) {
            this.f263a = true;
            this.f264b = z;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m773a() {
            return this.f262a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m776b()) {
                cVar.m673a(1, m774a());
            }
            if (m777c()) {
                cVar.m672a(2, m773a());
            }
            if (d()) {
                cVar.m672a(3, m775b());
            }
            if (e()) {
                cVar.m672a(4, c());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m774a() {
            return this.f264b;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m776b() ? com.xiaomi.push.c.a(1, m774a()) : 0;
            if (m777c()) {
                iA += com.xiaomi.push.c.a(2, m773a());
            }
            if (d()) {
                iA += com.xiaomi.push.c.a(3, m775b());
            }
            if (e()) {
                iA += com.xiaomi.push.c.a(4, c());
            }
            this.a = iA;
            return iA;
        }

        public d b(String str) {
            this.d = true;
            this.b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m775b() {
            return this.b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m776b() {
            return this.f263a;
        }

        public d c(String str) {
            this.e = true;
            this.c = str;
            return this;
        }

        public String c() {
            return this.c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m777c() {
            return this.f265c;
        }

        public boolean d() {
            return this.d;
        }

        public boolean e() {
            return this.e;
        }
    }

    public static final class e extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f268a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f270b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f272c;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f274d;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private boolean f275e;

        /* JADX INFO: renamed from: f, reason: collision with other field name */
        private boolean f276f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private int a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f267a = "";

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private String f269b = "";

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private String f271c = "";
        private int b = 0;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private String f273d = "";
        private String e = "";
        private String f = "";

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private b f266a = null;
        private int c = 0;
        private int d = -1;

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.d < 0) {
                b();
            }
            return this.d;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public b m778a() {
            return this.f266a;
        }

        public e a(int i) {
            this.f268a = true;
            this.a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public e a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM625a = bVar.m625a();
                switch (iM625a) {
                    case 0:
                        return this;
                    case 8:
                        a(bVar.c());
                        break;
                    case 18:
                        a(bVar.m628a());
                        break;
                    case 26:
                        b(bVar.m628a());
                        break;
                    case 34:
                        c(bVar.m628a());
                        break;
                    case 40:
                        b(bVar.m634b());
                        break;
                    case 50:
                        d(bVar.m628a());
                        break;
                    case 58:
                        e(bVar.m628a());
                        break;
                    case 66:
                        f(bVar.m628a());
                        break;
                    case 74:
                        b bVar2 = new b();
                        bVar.a(bVar2);
                        a(bVar2);
                        break;
                    case 80:
                        c(bVar.m634b());
                        break;
                    default:
                        if (!a(bVar, iM625a)) {
                            return this;
                        }
                        break;
                        break;
                }
            }
        }

        public e a(b bVar) {
            bVar.getClass();
            this.i = true;
            this.f266a = bVar;
            return this;
        }

        public e a(String str) {
            this.f270b = true;
            this.f267a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m779a() {
            return this.f267a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m780a()) {
                cVar.m681b(1, c());
            }
            if (m782b()) {
                cVar.m672a(2, m779a());
            }
            if (m784c()) {
                cVar.m672a(3, m781b());
            }
            if (m786d()) {
                cVar.m672a(4, m783c());
            }
            if (m788e()) {
                cVar.m668a(5, d());
            }
            if (m789f()) {
                cVar.m672a(6, m785d());
            }
            if (g()) {
                cVar.m672a(7, m787e());
            }
            if (h()) {
                cVar.m672a(8, f());
            }
            if (i()) {
                cVar.m671a(9, (com.xiaomi.push.e) m778a());
            }
            if (j()) {
                cVar.m668a(10, e());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m780a() {
            return this.f268a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iB = m780a() ? com.xiaomi.push.c.b(1, c()) : 0;
            if (m782b()) {
                iB += com.xiaomi.push.c.a(2, m779a());
            }
            if (m784c()) {
                iB += com.xiaomi.push.c.a(3, m781b());
            }
            if (m786d()) {
                iB += com.xiaomi.push.c.a(4, m783c());
            }
            if (m788e()) {
                iB += com.xiaomi.push.c.a(5, d());
            }
            if (m789f()) {
                iB += com.xiaomi.push.c.a(6, m785d());
            }
            if (g()) {
                iB += com.xiaomi.push.c.a(7, m787e());
            }
            if (h()) {
                iB += com.xiaomi.push.c.a(8, f());
            }
            if (i()) {
                iB += com.xiaomi.push.c.a(9, (com.xiaomi.push.e) m778a());
            }
            if (j()) {
                iB += com.xiaomi.push.c.a(10, e());
            }
            this.d = iB;
            return iB;
        }

        public e b(int i) {
            this.f275e = true;
            this.b = i;
            return this;
        }

        public e b(String str) {
            this.f272c = true;
            this.f269b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m781b() {
            return this.f269b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m782b() {
            return this.f270b;
        }

        public int c() {
            return this.a;
        }

        public e c(int i) {
            this.j = true;
            this.c = i;
            return this;
        }

        public e c(String str) {
            this.f274d = true;
            this.f271c = str;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public String m783c() {
            return this.f271c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m784c() {
            return this.f272c;
        }

        public int d() {
            return this.b;
        }

        public e d(String str) {
            this.f276f = true;
            this.f273d = str;
            return this;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public String m785d() {
            return this.f273d;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m786d() {
            return this.f274d;
        }

        public int e() {
            return this.c;
        }

        public e e(String str) {
            this.g = true;
            this.e = str;
            return this;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public String m787e() {
            return this.e;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m788e() {
            return this.f275e;
        }

        public e f(String str) {
            this.h = true;
            this.f = str;
            return this;
        }

        public String f() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public boolean m789f() {
            return this.f276f;
        }

        public boolean g() {
            return this.g;
        }

        public boolean h() {
            return this.h;
        }

        public boolean i() {
            return this.i;
        }

        public boolean j() {
            return this.j;
        }
    }

    public static final class f extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f279a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f280b;
        private boolean c;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f278a = "";
        private String b = "";

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private b f277a = null;
        private int a = -1;

        public static f a(byte[] bArr) {
            return (f) new f().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public b m790a() {
            return this.f277a;
        }

        @Override // com.xiaomi.push.e
        public f a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM625a = bVar.m625a();
                if (iM625a == 0) {
                    return this;
                }
                if (iM625a == 10) {
                    a(bVar.m628a());
                } else if (iM625a == 18) {
                    b(bVar.m628a());
                } else if (iM625a == 26) {
                    b bVar2 = new b();
                    bVar.a(bVar2);
                    a(bVar2);
                } else if (!a(bVar, iM625a)) {
                    return this;
                }
            }
        }

        public f a(b bVar) {
            bVar.getClass();
            this.c = true;
            this.f277a = bVar;
            return this;
        }

        public f a(String str) {
            this.f279a = true;
            this.f278a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m791a() {
            return this.f278a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m792a()) {
                cVar.m672a(1, m791a());
            }
            if (m794b()) {
                cVar.m672a(2, m793b());
            }
            if (c()) {
                cVar.m671a(3, (com.xiaomi.push.e) m790a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m792a() {
            return this.f279a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m792a() ? com.xiaomi.push.c.a(1, m791a()) : 0;
            if (m794b()) {
                iA += com.xiaomi.push.c.a(2, m793b());
            }
            if (c()) {
                iA += com.xiaomi.push.c.a(3, (com.xiaomi.push.e) m790a());
            }
            this.a = iA;
            return iA;
        }

        public f b(String str) {
            this.f280b = true;
            this.b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m793b() {
            return this.b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m794b() {
            return this.f280b;
        }

        public boolean c() {
            return this.c;
        }
    }

    public static final class g extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f282a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f283b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f284c;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f281a = "";
        private String b = "";
        private String c = "";
        private int a = -1;

        public static g a(byte[] bArr) {
            return (g) new g().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public g a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM625a = bVar.m625a();
                if (iM625a == 0) {
                    return this;
                }
                if (iM625a == 10) {
                    a(bVar.m628a());
                } else if (iM625a == 18) {
                    b(bVar.m628a());
                } else if (iM625a == 26) {
                    c(bVar.m628a());
                } else if (!a(bVar, iM625a)) {
                    return this;
                }
            }
        }

        public g a(String str) {
            this.f282a = true;
            this.f281a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m795a() {
            return this.f281a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m796a()) {
                cVar.m672a(1, m795a());
            }
            if (m798b()) {
                cVar.m672a(2, m797b());
            }
            if (m799c()) {
                cVar.m672a(3, c());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m796a() {
            return this.f282a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m796a() ? com.xiaomi.push.c.a(1, m795a()) : 0;
            if (m798b()) {
                iA += com.xiaomi.push.c.a(2, m797b());
            }
            if (m799c()) {
                iA += com.xiaomi.push.c.a(3, c());
            }
            this.a = iA;
            return iA;
        }

        public g b(String str) {
            this.f283b = true;
            this.b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m797b() {
            return this.b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m798b() {
            return this.f283b;
        }

        public g c(String str) {
            this.f284c = true;
            this.c = str;
            return this;
        }

        public String c() {
            return this.c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m799c() {
            return this.f284c;
        }
    }

    public static final class h extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f286a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f287b;
        private int a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f285a = "";
        private int b = -1;

        public static h a(byte[] bArr) {
            return (h) new h().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.b < 0) {
                b();
            }
            return this.b;
        }

        public h a(int i) {
            this.f286a = true;
            this.a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public h a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM625a = bVar.m625a();
                if (iM625a == 0) {
                    return this;
                }
                if (iM625a == 8) {
                    a(bVar.m634b());
                } else if (iM625a == 18) {
                    a(bVar.m628a());
                } else if (!a(bVar, iM625a)) {
                    return this;
                }
            }
        }

        public h a(String str) {
            this.f287b = true;
            this.f285a = str;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m800a() {
            return this.f285a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m801a()) {
                cVar.m668a(1, c());
            }
            if (m802b()) {
                cVar.m672a(2, m800a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m801a() {
            return this.f286a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m801a() ? com.xiaomi.push.c.a(1, c()) : 0;
            if (m802b()) {
                iA += com.xiaomi.push.c.a(2, m800a());
            }
            this.b = iA;
            return iA;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m802b() {
            return this.f287b;
        }

        public int c() {
            return this.a;
        }
    }

    public static final class i extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f289a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private com.xiaomi.push.a f288a = com.xiaomi.push.a.a;
        private int a = -1;

        public static i a(byte[] bArr) {
            return (i) new i().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public com.xiaomi.push.a m803a() {
            return this.f288a;
        }

        public i a(com.xiaomi.push.a aVar) {
            this.f289a = true;
            this.f288a = aVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public i a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM625a = bVar.m625a();
                if (iM625a == 0) {
                    return this;
                }
                if (iM625a == 10) {
                    a(bVar.m627a());
                } else if (!a(bVar, iM625a)) {
                    return this;
                }
            }
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m804a()) {
                cVar.m670a(1, m803a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m804a() {
            return this.f289a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m804a() ? com.xiaomi.push.c.a(1, m803a()) : 0;
            this.a = iA;
            return iA;
        }
    }

    public static final class j extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f292a;
        private boolean b;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private com.xiaomi.push.a f290a = com.xiaomi.push.a.a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private b f291a = null;
        private int a = -1;

        public static j a(byte[] bArr) {
            return (j) new j().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a < 0) {
                b();
            }
            return this.a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public com.xiaomi.push.a m805a() {
            return this.f290a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public b m806a() {
            return this.f291a;
        }

        public j a(com.xiaomi.push.a aVar) {
            this.f292a = true;
            this.f290a = aVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public j a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM625a = bVar.m625a();
                if (iM625a == 0) {
                    return this;
                }
                if (iM625a == 10) {
                    a(bVar.m627a());
                } else if (iM625a == 18) {
                    b bVar2 = new b();
                    bVar.a(bVar2);
                    a(bVar2);
                } else if (!a(bVar, iM625a)) {
                    return this;
                }
            }
        }

        public j a(b bVar) {
            bVar.getClass();
            this.b = true;
            this.f291a = bVar;
            return this;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m807a()) {
                cVar.m670a(1, m805a());
            }
            if (m808b()) {
                cVar.m671a(2, (com.xiaomi.push.e) m806a());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m807a() {
            return this.f292a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m807a() ? com.xiaomi.push.c.a(1, m805a()) : 0;
            if (m808b()) {
                iA += com.xiaomi.push.c.a(2, (com.xiaomi.push.e) m806a());
            }
            this.a = iA;
            return iA;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m808b() {
            return this.b;
        }
    }

    public static final class k extends com.xiaomi.push.e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f295a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f298b;
        private boolean c;
        private boolean d;
        private boolean e;
        private boolean g;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f294a = "";

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private String f297b = "";

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private long f293a = 0;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private long f296b = 0;
        private boolean f = false;
        private int a = 0;
        private int b = -1;

        public static k a(byte[] bArr) {
            return (k) new k().a(bArr);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.b < 0) {
                b();
            }
            return this.b;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public long m809a() {
            return this.f293a;
        }

        public k a(int i) {
            this.g = true;
            this.a = i;
            return this;
        }

        public k a(long j) {
            this.c = true;
            this.f293a = j;
            return this;
        }

        @Override // com.xiaomi.push.e
        public k a(com.xiaomi.push.b bVar) throws com.xiaomi.push.d {
            while (true) {
                int iM625a = bVar.m625a();
                if (iM625a == 0) {
                    return this;
                }
                if (iM625a == 10) {
                    a(bVar.m628a());
                } else if (iM625a == 18) {
                    b(bVar.m628a());
                } else if (iM625a == 24) {
                    a(bVar.m626a());
                } else if (iM625a == 32) {
                    b(bVar.m626a());
                } else if (iM625a == 40) {
                    a(bVar.m631a());
                } else if (iM625a == 48) {
                    a(bVar.m634b());
                } else if (!a(bVar, iM625a)) {
                    return this;
                }
            }
        }

        public k a(String str) {
            this.f295a = true;
            this.f294a = str;
            return this;
        }

        public k a(boolean z) {
            this.e = true;
            this.f = z;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m810a() {
            return this.f294a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c cVar) throws IOException {
            if (m811a()) {
                cVar.m672a(1, m810a());
            }
            if (m814b()) {
                cVar.m672a(2, m813b());
            }
            if (m815c()) {
                cVar.m669a(3, m809a());
            }
            if (d()) {
                cVar.m669a(4, m812b());
            }
            if (f()) {
                cVar.m673a(5, e());
            }
            if (g()) {
                cVar.m668a(6, c());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m811a() {
            return this.f295a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = m811a() ? com.xiaomi.push.c.a(1, m810a()) : 0;
            if (m814b()) {
                iA += com.xiaomi.push.c.a(2, m813b());
            }
            if (m815c()) {
                iA += com.xiaomi.push.c.a(3, m809a());
            }
            if (d()) {
                iA += com.xiaomi.push.c.a(4, m812b());
            }
            if (f()) {
                iA += com.xiaomi.push.c.a(5, e());
            }
            if (g()) {
                iA += com.xiaomi.push.c.a(6, c());
            }
            this.b = iA;
            return iA;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public long m812b() {
            return this.f296b;
        }

        public k b(long j) {
            this.d = true;
            this.f296b = j;
            return this;
        }

        public k b(String str) {
            this.f298b = true;
            this.f297b = str;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m813b() {
            return this.f297b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m814b() {
            return this.f298b;
        }

        public int c() {
            return this.a;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m815c() {
            return this.c;
        }

        public boolean d() {
            return this.d;
        }

        public boolean e() {
            return this.f;
        }

        public boolean f() {
            return this.e;
        }

        public boolean g() {
            return this.g;
        }
    }
}
