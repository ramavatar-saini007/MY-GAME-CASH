package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class A6 extends AbstractC0172k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final E6 f916k;

    public A6(E6 e6) {
        super("internal.registerCallback");
        this.f916k = e6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0172k
    public final r a(R1 r1, List list) {
        AbstractC0230s2.h(this.f1382i, 3, list);
        String strG = r1.b((r) list.get(0)).g();
        r rVarB = r1.b((r) list.get(1));
        if (!(rVarB instanceof C0214q)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        r rVarB2 = r1.b((r) list.get(2));
        if (!(rVarB2 instanceof C0200o)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        C0200o c0200o = (C0200o) rVarB2;
        if (!c0200o.j("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.f916k.a(strG, c0200o.j("priority") ? AbstractC0230s2.b(c0200o.p("priority").f().doubleValue()) : 1000, (C0214q) rVarB, c0200o.p("type").g());
        return r.f1470a;
    }
}
