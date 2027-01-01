package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class Z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.gms.internal.measurement.V1 f1999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List f2000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    List f2001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f2002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ b4 f2003e;

    /* synthetic */ Z3(b4 b4Var, W.A a2) {
        this.f2003e = b4Var;
    }

    private static final long b(com.google.android.gms.internal.measurement.K1 k1) {
        return ((k1.G() / 1000) / 60) / 60;
    }

    public final boolean a(long j2, com.google.android.gms.internal.measurement.K1 k1) {
        AbstractC0066n.i(k1);
        if (this.f2001c == null) {
            this.f2001c = new ArrayList();
        }
        if (this.f2000b == null) {
            this.f2000b = new ArrayList();
        }
        if (!this.f2001c.isEmpty() && b((com.google.android.gms.internal.measurement.K1) this.f2001c.get(0)) != b(k1)) {
            return false;
        }
        long jD = this.f2002d + ((long) k1.d());
        this.f2003e.U();
        if (jD >= Math.max(0, ((Integer) V0.f1903j.a(null)).intValue())) {
            return false;
        }
        this.f2002d = jD;
        this.f2001c.add(k1);
        this.f2000b.add(Long.valueOf(j2));
        int size = this.f2001c.size();
        this.f2003e.U();
        return size < Math.max(1, ((Integer) V0.f1905k.a(null)).intValue());
    }
}
