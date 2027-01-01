package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0214q extends AbstractC0172k implements InterfaceC0193n {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final List f1416k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final List f1417l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected R1 f1418m;

    private C0214q(C0214q c0214q) {
        super(c0214q.f1382i);
        ArrayList arrayList = new ArrayList(c0214q.f1416k.size());
        this.f1416k = arrayList;
        arrayList.addAll(c0214q.f1416k);
        ArrayList arrayList2 = new ArrayList(c0214q.f1417l.size());
        this.f1417l = arrayList2;
        arrayList2.addAll(c0214q.f1417l);
        this.f1418m = c0214q.f1418m;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0172k
    public final r a(R1 r1, List list) {
        R1 r1A = this.f1418m.a();
        for (int i2 = 0; i2 < this.f1416k.size(); i2++) {
            if (i2 < list.size()) {
                r1A.e((String) this.f1416k.get(i2), r1.b((r) list.get(i2)));
            } else {
                r1A.e((String) this.f1416k.get(i2), r.f1470a);
            }
        }
        for (r rVar : this.f1417l) {
            r rVarB = r1A.b(rVar);
            if (rVarB instanceof C0227s) {
                rVarB = r1A.b(rVar);
            }
            if (rVarB instanceof C0151h) {
                return ((C0151h) rVarB).a();
            }
        }
        return r.f1470a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0172k, com.google.android.gms.internal.measurement.r
    public final r d() {
        return new C0214q(this);
    }

    public C0214q(String str, List list, List list2, R1 r1) {
        super(str);
        this.f1416k = new ArrayList();
        this.f1418m = r1;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f1416k.add(((r) it.next()).g());
            }
        }
        this.f1417l = new ArrayList(list2);
    }
}
