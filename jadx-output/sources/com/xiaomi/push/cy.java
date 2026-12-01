package com.xiaomi.push;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
class cy extends cs {
    cs a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ cw f186a;
    final /* synthetic */ cs b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cy(cw cwVar, String str, cs csVar) {
        super(str);
        this.f186a = cwVar;
        this.b = csVar;
        this.a = csVar;
        this.f172b = this.f172b;
        if (csVar != null) {
            this.f = csVar.f;
        }
    }

    @Override // com.xiaomi.push.cs
    public synchronized ArrayList<String> a(boolean z) {
        ArrayList<String> arrayList;
        arrayList = new ArrayList<>();
        cs csVar = this.a;
        if (csVar != null) {
            arrayList.addAll(csVar.a(true));
        }
        synchronized (cw.b) {
            cs csVar2 = cw.b.get(this.f172b);
            if (csVar2 != null) {
                for (String str : csVar2.a(true)) {
                    if (arrayList.indexOf(str) == -1) {
                        arrayList.add(str);
                    }
                }
                arrayList.remove(this.f172b);
                arrayList.add(this.f172b);
            }
        }
        return arrayList;
    }

    @Override // com.xiaomi.push.cs
    public synchronized void a(String str, cr crVar) {
        cs csVar = this.a;
        if (csVar != null) {
            csVar.a(str, crVar);
        }
    }

    @Override // com.xiaomi.push.cs
    public boolean b() {
        return false;
    }
}
