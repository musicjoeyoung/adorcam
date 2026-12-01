package com.xiaomi.push;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ee {

    public static final class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f236a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f237b;
        private boolean d;
        private boolean e;
        private int a = 0;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f238c = false;
        private int b = 0;
        private boolean f = false;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private List<String> f235a = Collections.emptyList();
        private int c = -1;

        public static a a(byte[] bArr) {
            return (a) new a().a(bArr);
        }

        public static a b(b bVar) {
            return new a().a(bVar);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.c < 0) {
                b();
            }
            return this.c;
        }

        public a a(int i) {
            this.f236a = true;
            this.a = i;
            return this;
        }

        @Override // com.xiaomi.push.e
        public a a(b bVar) throws d {
            while (true) {
                int iM625a = bVar.m625a();
                if (iM625a == 0) {
                    return this;
                }
                if (iM625a == 8) {
                    a(bVar.c());
                } else if (iM625a == 16) {
                    a(bVar.m631a());
                } else if (iM625a == 24) {
                    b(bVar.m634b());
                } else if (iM625a == 32) {
                    b(bVar.m631a());
                } else if (iM625a == 42) {
                    a(bVar.m628a());
                } else if (!a(bVar, iM625a)) {
                    return this;
                }
            }
        }

        public a a(String str) {
            str.getClass();
            if (this.f235a.isEmpty()) {
                this.f235a = new ArrayList();
            }
            this.f235a.add(str);
            return this;
        }

        public a a(boolean z) {
            this.f237b = true;
            this.f238c = z;
            return this;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public List<String> m740a() {
            return this.f235a;
        }

        @Override // com.xiaomi.push.e
        public void a(c cVar) {
            if (m741a()) {
                cVar.m681b(1, c());
            }
            if (m743c()) {
                cVar.m673a(2, m742b());
            }
            if (m744d()) {
                cVar.m668a(3, d());
            }
            if (f()) {
                cVar.m673a(4, m745e());
            }
            Iterator<String> it = m740a().iterator();
            while (it.hasNext()) {
                cVar.m672a(5, it.next());
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m741a() {
            return this.f236a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int iA = 0;
            int iB = m741a() ? c.b(1, c()) : 0;
            if (m743c()) {
                iB += c.a(2, m742b());
            }
            if (m744d()) {
                iB += c.a(3, d());
            }
            if (f()) {
                iB += c.a(4, m745e());
            }
            Iterator<String> it = m740a().iterator();
            while (it.hasNext()) {
                iA += c.a(it.next());
            }
            int size = iB + iA + m740a().size();
            this.c = size;
            return size;
        }

        public a b(int i) {
            this.d = true;
            this.b = i;
            return this;
        }

        public a b(boolean z) {
            this.e = true;
            this.f = z;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m742b() {
            return this.f238c;
        }

        public int c() {
            return this.a;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m743c() {
            return this.f237b;
        }

        public int d() {
            return this.b;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m744d() {
            return this.d;
        }

        public int e() {
            return this.f235a.size();
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m745e() {
            return this.f;
        }

        public boolean f() {
            return this.e;
        }
    }
}
