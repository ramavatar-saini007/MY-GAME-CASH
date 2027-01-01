package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class x6 extends AbstractC0172k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f1552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final boolean f1553l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ y6 f1554m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(y6 y6Var, boolean z2, boolean z3) {
        super("log");
        this.f1554m = y6Var;
        this.f1552k = z2;
        this.f1553l = z3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0172k
    public final r a(R1 r1, List list) {
        int i2;
        AbstractC0230s2.i("log", 1, list);
        if (list.size() == 1) {
            this.f1554m.f1571k.a(3, r1.b((r) list.get(0)).g(), Collections.emptyList(), this.f1552k, this.f1553l);
            return r.f1470a;
        }
        int iB = AbstractC0230s2.b(r1.b((r) list.get(0)).f().doubleValue());
        if (iB == 2) {
            i2 = 4;
        } else if (iB == 3) {
            i2 = 1;
        } else if (iB != 5) {
            i2 = iB != 6 ? 3 : 2;
        } else {
            i2 = 5;
        }
        String strG = r1.b((r) list.get(1)).g();
        if (list.size() == 2) {
            this.f1554m.f1571k.a(i2, strG, Collections.emptyList(), this.f1552k, this.f1553l);
            return r.f1470a;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 2; i3 < Math.min(list.size(), 5); i3++) {
            arrayList.add(r1.b((r) list.get(i3)).g());
        }
        this.f1554m.f1571k.a(i2, strG, arrayList, this.f1552k, this.f1553l);
        return r.f1470a;
    }
}
