package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class R3 extends AbstractC0172k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0113c f1213k;

    public R3(C0113c c0113c) {
        super("internal.eventLogger");
        this.f1213k = c0113c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0172k
    public final r a(R1 r1, List list) {
        AbstractC0230s2.h(this.f1382i, 3, list);
        String strG = r1.b((r) list.get(0)).g();
        long jA = (long) AbstractC0230s2.a(r1.b((r) list.get(1)).f().doubleValue());
        r rVarB = r1.b((r) list.get(2));
        this.f1213k.e(strG, jA, rVarB instanceof C0200o ? AbstractC0230s2.g((C0200o) rVarB) : new HashMap());
        return r.f1470a;
    }
}
