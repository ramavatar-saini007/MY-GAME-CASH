package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0276z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f1572a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final M f1573b = new M();

    public C0276z() {
        b(new C0262x());
        b(new A());
        b(new B());
        b(new F());
        b(new K());
        b(new L());
        b(new N());
    }

    public final r a(R1 r1, r rVar) {
        AbstractC0230s2.c(r1);
        if (!(rVar instanceof C0227s)) {
            return rVar;
        }
        C0227s c0227s = (C0227s) rVar;
        ArrayList arrayListB = c0227s.b();
        String strA = c0227s.a();
        return (this.f1572a.containsKey(strA) ? (AbstractC0269y) this.f1572a.get(strA) : this.f1573b).a(strA, r1, arrayListB);
    }

    final void b(AbstractC0269y abstractC0269y) {
        Iterator it = abstractC0269y.f1555a.iterator();
        while (it.hasNext()) {
            this.f1572a.put(((O) it.next()).b().toString(), abstractC0269y);
        }
    }
}
