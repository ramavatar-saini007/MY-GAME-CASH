package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class y6 extends AbstractC0172k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final w6 f1571k;

    public y6(w6 w6Var) {
        super("internal.logger");
        this.f1571k = w6Var;
        this.f1383j.put("log", new x6(this, false, true));
        this.f1383j.put("silent", new C0120c6(this, "silent"));
        ((AbstractC0172k) this.f1383j.get("silent")).r("log", new x6(this, true, true));
        this.f1383j.put("unmonitored", new v6(this, "unmonitored"));
        ((AbstractC0172k) this.f1383j.get("unmonitored")).r("log", new x6(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0172k
    public final r a(R1 r1, List list) {
        return r.f1470a;
    }
}
