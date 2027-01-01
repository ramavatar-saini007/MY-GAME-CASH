package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class T1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f1836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f1837j;

    T1(BinderC0296c2 binderC0296c2, o4 o4Var) {
        this.f1837j = binderC0296c2;
        this.f1836i = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1837j.f2069a.b();
        b4 b4Var = this.f1837j.f2069a;
        o4 o4Var = this.f1836i;
        b4Var.c().h();
        b4Var.g();
        AbstractC0066n.e(o4Var.f2306i);
        b4Var.S(o4Var);
    }
}
