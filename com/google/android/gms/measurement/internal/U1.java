package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import W.C0079b;

/* JADX INFO: loaded from: classes.dex */
final class U1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f1851i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f1852j;

    U1(BinderC0296c2 binderC0296c2, o4 o4Var) {
        this.f1852j = binderC0296c2;
        this.f1851i = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1852j.f2069a.b();
        b4 b4Var = this.f1852j.f2069a;
        o4 o4Var = this.f1851i;
        b4Var.c().h();
        b4Var.g();
        AbstractC0066n.e(o4Var.f2306i);
        C0079b c0079bB = C0079b.b(o4Var.f2303D);
        C0079b c0079bV = b4Var.V(o4Var.f2306i);
        b4Var.f().v().c("Setting consent, package, consent", o4Var.f2306i, c0079bB);
        b4Var.A(o4Var.f2306i, c0079bB);
        if (c0079bB.k(c0079bV)) {
            b4Var.v(o4Var);
        }
    }
}
