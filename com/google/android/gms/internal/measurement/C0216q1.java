package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0216q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C0276z f1427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final R1 f1428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final R1 f1429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final C0238t3 f1430d;

    public C0216q1() {
        C0276z c0276z = new C0276z();
        this.f1427a = c0276z;
        R1 r1 = new R1(null, c0276z);
        this.f1429c = r1;
        this.f1428b = r1.a();
        C0238t3 c0238t3 = new C0238t3();
        this.f1430d = c0238t3;
        r1.g("require", new B6(c0238t3));
        c0238t3.a("internal.platform", new Callable() { // from class: com.google.android.gms.internal.measurement.P0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new D6();
            }
        });
        r1.g("runtime.counter", new C0165j(Double.valueOf(0.0d)));
    }

    public final r a(R1 r1, C0217q2... c0217q2Arr) {
        r rVarA = r.f1470a;
        for (C0217q2 c0217q2 : c0217q2Arr) {
            rVarA = T2.a(c0217q2);
            AbstractC0230s2.c(this.f1429c);
            if ((rVarA instanceof C0227s) || (rVarA instanceof C0214q)) {
                rVarA = this.f1427a.a(r1, rVarA);
            }
        }
        return rVarA;
    }
}
