package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class Y2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f1989i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ boolean f1990j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ e4 f1991k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ C0396w3 f1992l;

    Y2(C0396w3 c0396w3, o4 o4Var, boolean z2, e4 e4Var) {
        this.f1992l = c0396w3;
        this.f1989i = o4Var;
        this.f1990j = z2;
        this.f1991k = e4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0396w3 c0396w3 = this.f1992l;
        W.f fVar = c0396w3.f2480d;
        if (fVar == null) {
            c0396w3.f2093a.f().r().a("Discarding data. Failed to set user property");
            return;
        }
        AbstractC0066n.i(this.f1989i);
        this.f1992l.r(fVar, this.f1990j ? null : this.f1991k, this.f1989i);
        this.f1992l.E();
    }
}
