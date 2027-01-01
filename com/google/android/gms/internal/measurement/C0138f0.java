package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0138f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C0216q1 f1339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    R1 f1340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final C0113c f1341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E6 f1342d;

    public C0138f0() {
        C0216q1 c0216q1 = new C0216q1();
        this.f1339a = c0216q1;
        this.f1340b = c0216q1.f1428b.a();
        this.f1341c = new C0113c();
        this.f1342d = new E6();
        c0216q1.f1430d.a("internal.registerCallback", new Callable() { // from class: com.google.android.gms.internal.measurement.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f1284a.b();
            }
        });
        c0216q1.f1430d.a("internal.eventLogger", new Callable() { // from class: com.google.android.gms.internal.measurement.C
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new R3(this.f922a.f1341c);
            }
        });
    }

    public final C0113c a() {
        return this.f1341c;
    }

    final /* synthetic */ AbstractC0172k b() {
        return new A6(this.f1342d);
    }

    public final void c(C0182l2 c0182l2) throws C0277z0 {
        AbstractC0172k abstractC0172k;
        try {
            this.f1340b = this.f1339a.f1428b.a();
            if (this.f1339a.a(this.f1340b, (C0217q2[]) c0182l2.F().toArray(new C0217q2[0])) instanceof C0151h) {
                throw new IllegalStateException("Program loading failed");
            }
            for (C0168j2 c0168j2 : c0182l2.D().G()) {
                List listF = c0168j2.F();
                String strE = c0168j2.E();
                Iterator it = listF.iterator();
                while (it.hasNext()) {
                    r rVarA = this.f1339a.a(this.f1340b, (C0217q2) it.next());
                    if (!(rVarA instanceof C0200o)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    R1 r1 = this.f1340b;
                    if (r1.h(strE)) {
                        r rVarD = r1.d(strE);
                        if (!(rVarD instanceof AbstractC0172k)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strE)));
                        }
                        abstractC0172k = (AbstractC0172k) rVarD;
                    } else {
                        abstractC0172k = null;
                    }
                    if (abstractC0172k == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strE)));
                    }
                    abstractC0172k.a(this.f1340b, Collections.singletonList(rVarA));
                }
            }
        } catch (Throwable th) {
            throw new C0277z0(th);
        }
    }

    public final void d(String str, Callable callable) {
        this.f1339a.f1430d.a(str, callable);
    }

    public final boolean e(C0105b c0105b) throws C0277z0 {
        try {
            this.f1341c.d(c0105b);
            this.f1339a.f1429c.g("runtime.counter", new C0165j(Double.valueOf(0.0d)));
            this.f1342d.b(this.f1340b.a(), this.f1341c);
            return g() || f();
        } catch (Throwable th) {
            throw new C0277z0(th);
        }
    }

    public final boolean f() {
        return !this.f1341c.c().isEmpty();
    }

    public final boolean g() {
        C0113c c0113c = this.f1341c;
        return !c0113c.b().equals(c0113c.a());
    }
}
