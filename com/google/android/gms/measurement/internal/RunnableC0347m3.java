package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.m3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0347m3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ boolean f2233j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ C0298d f2234k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ C0298d f2235l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ C0396w3 f2236m;

    RunnableC0347m3(C0396w3 c0396w3, boolean z2, o4 o4Var, boolean z3, C0298d c0298d, C0298d c0298d2) {
        this.f2236m = c0396w3;
        this.f2232i = o4Var;
        this.f2233j = z3;
        this.f2234k = c0298d;
        this.f2235l = c0298d2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0396w3 c0396w3 = this.f2236m;
        W.f fVar = c0396w3.f2480d;
        if (fVar == null) {
            c0396w3.f2093a.f().r().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        AbstractC0066n.i(this.f2232i);
        this.f2236m.r(fVar, this.f2233j ? null : this.f2234k, this.f2232i);
        this.f2236m.E();
    }
}
